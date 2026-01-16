package `in`.appworkd.rakeshdemo.data.localdb
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BookmarkDao {

    @Query("SELECT * FROM bookmarks")
    fun getBookmarks(): Flow<List<ArticleEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insert(entity: ArticleEntity)

    @Delete
    suspend fun delete(entity: ArticleEntity)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE url = :url)")
    suspend fun isBookmarked(url: String): Boolean

    @Query("SELECT url FROM bookmarks")
    fun getBookmarkedUrls(): Flow<List<String>>
}


