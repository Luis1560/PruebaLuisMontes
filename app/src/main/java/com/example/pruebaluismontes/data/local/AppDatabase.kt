package com.example.pruebaluismontes.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.pruebaluismontes.data.local.dao.FavoriteCharacterDao
import com.example.pruebaluismontes.data.local.dao.UserDao
import com.example.pruebaluismontes.data.local.entity.FavoriteCharacterEntity
import com.example.pruebaluismontes.data.local.entity.UserEntity

@Database(
    entities = [FavoriteCharacterEntity::class, UserEntity::class],
    version = 2,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {
    abstract fun favoriteCharacterDao(): FavoriteCharacterDao
    abstract fun userDao(): UserDao
}