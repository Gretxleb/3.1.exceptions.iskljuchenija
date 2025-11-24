import exceptions.CommentNotFoundException
import exceptions.InvalidReasonException
import exceptions.PostNotFoundException
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.BeforeEach
import org.junit.jupiter.api.Test
import org.junit.jupiter.api.assertThrows

class WallServiceTest {
    private lateinit var service: WallService

    @BeforeEach
    fun setup() {
        // Очищаем сервис перед каждым тестом
        service = WallService()
        service.clear()
    }

    // Задача №2, Тест 1: Успешное добавление комментария
    @Test
    fun createComment_shouldAddCommentToExistingPost() {
        val addedPost = service.add(
            Post(0, 100, 100, 1678886400, "Первый пост")
        )
        val postId = addedPost.id
        val testComment = Comment(1, 200, 1678886500, "Первый комментарий")

        val resultComment = service.createComment(postId, testComment)

        assertEquals(testComment, resultComment)
    }

    // Задача №2, Тест 2: Проверка PostNotFoundException
    @Test
    fun createComment_shouldThrowExceptionForNonExistingPost() {
        service.add(Post(0, 100, 100, 1678886400, "Пост"))
        val nonExistingPostId = 999

        assertThrows<PostNotFoundException> {
            service.createComment(
                nonExistingPostId,
                Comment(1, 200, 1678886500, "Комментарий")
            )
        }
    }

    // Задача №3, Тест 1: Успешное создание жалобы
    @Test
    fun reportComment_shouldCreateReport() {
        val addedPost = service.add(Post(0, 100, 100, 0, "Текст"))
        val testComment = Comment(10, 200, 0, "Комментарий")
        service.createComment(addedPost.id, testComment)

        val result = service.reportComment(10, 0) // Причина 0: Спам

        assertEquals(1, result)
    }

    // Задача №3, Тест 2: Проверка CommentNotFoundException
    @Test
    fun reportComment_shouldThrowExceptionForNonExistingComment() {
        service.add(Post(0, 100, 100, 0, "Текст"))
        val nonExistingCommentId = 999

        assertThrows<CommentNotFoundException> {
            service.reportComment(nonExistingCommentId, 0)
        }
    }

    // Задача №3, Тест 3: Проверка InvalidReasonException
    @Test
    fun reportComment_shouldThrowExceptionForInvalidReason() {
        val addedPost = service.add(Post(0, 100, 100, 0, "Текст"))
        val testComment = Comment(10, 200, 0, "Комментарий")
        service.createComment(addedPost.id, testComment)

        val invalidReason = 7 // Причины 7 нет в списке разрешенных

        assertThrows<InvalidReasonException> {
            service.reportComment(10, invalidReason)
        }
    }
}