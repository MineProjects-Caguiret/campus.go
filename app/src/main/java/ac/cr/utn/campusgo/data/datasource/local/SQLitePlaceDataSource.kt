package ac.cr.utn.campusgo.data.datasource.local

import ac.cr.utn.campusgo.domain.entities.Place
import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

class SQLitePlaceDataSource(
    context: Context
) : SQLiteOpenHelper(
    context.applicationContext,
    DATABASE_NAME,
    null,
    DATABASE_VERSION
) {

    private val legacyDataSource =
        SharedPreferencesPlaceDataSource(context.applicationContext)

    companion object {
        private const val DATABASE_NAME = "campusgo.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_PLACES = "places"
    }

    override fun onCreate(db: SQLiteDatabase) {
        db.execSQL(
            """
            CREATE TABLE $TABLE_PLACES (
                id TEXT PRIMARY KEY NOT NULL,
                name TEXT NOT NULL,
                category TEXT NOT NULL,
                description TEXT NOT NULL,
                latitude REAL,
                longitude REAL,
                imageUri TEXT
            )
            """.trimIndent()
        )

        legacyDataSource.readAll().forEach { place ->
            val migratedPlace = place.copy(
                imageUri = place.imageUri?.takeUnless { it == "null" }
            )

            db.insertOrThrow(
                TABLE_PLACES,
                null,
                toContentValues(migratedPlace)
            )
        }
    }

    override fun onUpgrade(
        db: SQLiteDatabase,
        oldVersion: Int,
        newVersion: Int
    ) {
        throw IllegalStateException(
            "Unsupported database upgrade: $oldVersion to $newVersion"
        )
    }

    fun readAll(): List<Place> {
        val places = mutableListOf<Place>()

        readableDatabase.query(
            TABLE_PLACES,
            null,
            null,
            null,
            null,
            null,
            "rowid ASC"
        ).use { cursor ->

            val idIndex = cursor.getColumnIndexOrThrow("id")
            val nameIndex = cursor.getColumnIndexOrThrow("name")
            val categoryIndex = cursor.getColumnIndexOrThrow("category")
            val descriptionIndex = cursor.getColumnIndexOrThrow("description")
            val latitudeIndex = cursor.getColumnIndexOrThrow("latitude")
            val longitudeIndex = cursor.getColumnIndexOrThrow("longitude")
            val imageUriIndex = cursor.getColumnIndexOrThrow("imageUri")

            while (cursor.moveToNext()) {
                places.add(
                    Place(
                        id = cursor.getString(idIndex),
                        name = cursor.getString(nameIndex),
                        category = cursor.getString(categoryIndex),
                        description = cursor.getString(descriptionIndex),
                        latitude = if (cursor.isNull(latitudeIndex)) {
                            null
                        } else {
                            cursor.getDouble(latitudeIndex)
                        },
                        longitude = if (cursor.isNull(longitudeIndex)) {
                            null
                        } else {
                            cursor.getDouble(longitudeIndex)
                        },
                        imageUri = if (cursor.isNull(imageUriIndex)) {
                            null
                        } else {
                            cursor.getString(imageUriIndex)
                        }
                    )
                )
            }
        }

        return places
    }

    fun save(place: Place) {
        val db = writableDatabase
        val values = toContentValues(place)

        db.beginTransaction()

        try {
            val updatedRows = db.update(
                TABLE_PLACES,
                values,
                "id = ?",
                arrayOf(place.id)
            )

            if (updatedRows == 0) {
                db.insertOrThrow(
                    TABLE_PLACES,
                    null,
                    values
                )
            }

            db.setTransactionSuccessful()
        } finally {
            db.endTransaction()
        }
    }

    fun delete(id: String) {
        writableDatabase.delete(
            TABLE_PLACES,
            "id = ?",
            arrayOf(id)
        )
    }

    private fun toContentValues(place: Place): ContentValues {
        return ContentValues().apply {
            put("id", place.id)
            put("name", place.name)
            put("category", place.category)
            put("description", place.description)
            put("latitude", place.latitude)
            put("longitude", place.longitude)
            put("imageUri", place.imageUri)
        }
    }
}
