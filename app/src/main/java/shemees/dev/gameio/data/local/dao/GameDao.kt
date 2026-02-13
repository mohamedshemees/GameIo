package shemees.dev.gameio.data.local.dao

//import androidx.room.Dao
//import androidx.room.Insert
//import androidx.room.OnConflictStrategy
//import androidx.room.Query
//import shemees.dev.gameio.data.local.model.GameEntity
//
//@Dao
//interface GameDao {
//    @Insert(onConflict = OnConflictStrategy.REPLACE)
//    suspend fun insertGames(games: List<GameEntity>)
//
//    @Query("SELECT * FROM games LIMIT :limit OFFSET :offset")
//    suspend fun getAllGames(limit: Int, offset: Int): List<GameEntity>
//
//    @Query("DELETE FROM games")
//    suspend fun clearAllGames()
//}
