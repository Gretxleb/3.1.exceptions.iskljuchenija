import exceptions.CommentNotFoundException
import exceptions.InvalidReasonException
import exceptions.PostNotFoundException
import models.Report

class WallService {
    private var posts = emptyArray<Post>()
    private var comments = emptyArray<Comment>()
    private var reports = emptyArray<Report>()
    private var lastPostId = 0
    private val validReasons = setOf(0, 1, 2, 3, 4, 5, 6, 8)

    fun add(post: Post): Post {
        lastPostId++
        val newPost = post.copy(id = lastPostId)
        posts += newPost
        return newPost
    }

    fun update(newPost: Post): Boolean {
        for ((index, post) in posts.withIndex()) {
            if (post.id == newPost.id) {
                posts[index] = newPost.copy(
                    ownerId = post.ownerId,
                    date = post.date
                )
                return true
            }
        }
        return false
    }

    // Задача №1: Добавление комментария с PostNotFoundException
    fun createComment(postId: Int, comment: Comment): Comment {
        // Ищем пост. Если не найден, выбрасываем исключение.
        val post = posts.find { it.id == postId } ?: throw PostNotFoundException("Post with ID $postId not found.")

        comments += comment
        return comment
    }

    // Задача №3: Добавление жалобы с CommentNotFoundException и InvalidReasonException
    fun reportComment(commentId: Int, reason: Int): Int {
        // 1. Проверяем валидность причины
        if (reason !in validReasons) {
            throw InvalidReasonException("Invalid reason code: $reason. Must be one of $validReasons")
        }

        // 2. Проверяем существование комментария
        val comment = comments.find { it.id == commentId } ?: throw CommentNotFoundException("Comment with ID $commentId not found.")

        // 3. Создаем и добавляем жалобу
        val report = Report(ownerId = comment.fromId, commentId = commentId, reason = reason)
        reports += report

        return 1
    }

    fun clear() {
        posts = emptyArray()
        comments = emptyArray()
        reports = emptyArray()
        lastPostId = 0
    }
}