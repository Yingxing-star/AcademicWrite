package com.example.academicwrite.data.local

import android.content.Context
import androidx.room.Room

object DatabaseProvider {

    @Volatile
    private var INSTANCE: AcademicWriteDatabase? = null

    fun getDatabase(context: Context): AcademicWriteDatabase {

        return INSTANCE ?: synchronized(this) {

            val instance = Room.databaseBuilder(
                context.applicationContext,
                AcademicWriteDatabase::class.java,
                "academicwrite_database"
            ).build()

            INSTANCE = instance

            instance
        }
    }
}
