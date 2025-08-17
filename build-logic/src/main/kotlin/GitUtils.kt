import org.eclipse.jgit.api.Git
import org.eclipse.jgit.revwalk.DepthWalk
import java.io.File

internal fun gitCommitCount(rootDir: File): Int = Git.init()
    .setDirectory(rootDir)
    .call()
    .repository
    .use { repository ->
        val headId = repository.resolve("HEAD") ?: return 1 // fallback if no commits yet

        DepthWalk.RevWalk(repository, 10).use { walk ->
            walk.markStart(walk.parseCommit(headId))
            var count = 0
            for (@Suppress("unused") w in walk) {
                count++
            }
            count.coerceAtLeast(1)
        }
    }
