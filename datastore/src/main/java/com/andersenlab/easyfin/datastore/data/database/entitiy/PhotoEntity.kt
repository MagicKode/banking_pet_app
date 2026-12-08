package com.andersenlab.easyfin.datastore.data.database.entitiy

import androidx.room.ColumnInfo
import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "photos", indices = [Index(value = ["photoType"], unique = true)])
data class PhotoEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    @ColumnInfo("url")
    val url: String,
    @ColumnInfo("photoType")
    val photoType: PhotoType,
    @ColumnInfo("originalFilename")
    val originalFilename: String,
    @ColumnInfo("contentType")
    val contentType: String,
    @ColumnInfo("fileSize")
    val fileSize: Int,
)
