package com.andersenlab.easyfin.datastore.data.database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoEntity
import com.andersenlab.easyfin.datastore.data.database.entitiy.PhotoType

@Dao
interface PhotoDao {

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertPhoto(photo: PhotoEntity)

    @Query("SELECT * FROM photos WHERE photoType = :photoType LIMIT 1")
    suspend fun getPhotoByType(photoType: PhotoType): PhotoEntity?

    @Query("DELETE FROM photos")
    suspend fun deleteAllPhotos()
}
