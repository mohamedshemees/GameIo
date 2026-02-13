package shemees.dev.gameio.data.local.dao

//import androidx.room.Dao
//import androidx.room.Insert
//import androidx.room.OnConflictStrategy
//import androidx.room.Query
//import shemees.dev.gameio.data.local.model.GenreEntity
//
//@Dao
//interface GenreDao {
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertGenres(genres: List<GenreEntity>)
//
//    @Query("SELECT * FROM genres")
//    suspend fun getAllGenres(): List<GenreEntity>
//
//    @Query("DELETE FROM genres")
//    suspend fun clearAllGenres()
//}
