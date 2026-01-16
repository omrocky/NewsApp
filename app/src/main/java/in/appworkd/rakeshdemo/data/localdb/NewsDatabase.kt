package `in`.appworkd.rakeshdemo.data.localdb

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [ArticleEntity::class],
    version = 2, // IMPORTANT: version bumped to 2
    exportSchema = true
)
abstract class NewsDatabase : RoomDatabase() {

    abstract fun bookmarkDao(): BookmarkDao

    companion object {

        /**
         * Migration from version 1 → 2
         * No schema change yet, but required by assignment
         */
        val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                // No-op migration
                // Example future change:
                // db.execSQL("ALTER TABLE bookmarks ADD COLUMN author TEXT")
            }
        }
    }
}



