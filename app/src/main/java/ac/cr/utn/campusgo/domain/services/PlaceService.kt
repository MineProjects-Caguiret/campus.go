
package ac.cr.utn.campusgo.domain.services

import ac.cr.utn.campusgo.domain.entities.Place
import ac.cr.utn.campusgo.domain.repositories.PlaceRepository
import android.net.Uri

class PlaceService(
    private val repository: PlaceRepository,
    private val photoService: PhotoService
) {
    fun getPlaces(): List<Place> = repository.getAll()

    fun savePlace(place: Place) {
        val normalizedName = place.name.trim()

        require(normalizedName.isNotEmpty()) {
            "The name is required."
        }
        require(normalizedName.length <= 80) {
            "The name cannot exceed 80 characters."
        }
        require(place.description.length <= 500) {
            "The description cannot exceed 500 characters."
        }

        val latitude = place.latitude
        val longitude = place.longitude

        require((latitude == null) == (longitude == null)) {
            "Enter both latitude and longitude."
        }

        if (latitude != null && longitude != null) {
            require(latitude in -90.0..90.0) {
                "Latitude must be between -90 and 90."
            }
            require(longitude in -180.0..180.0) {
                "Longitude must be between -180 and 180."
            }
        }

        val previousPlace = repository.getAll()
            .firstOrNull { it.id == place.id }

        val normalizedPlace = place.copy(name = normalizedName)

        repository.save(normalizedPlace)

        val previousImage = previousPlace?.imageUri
        val currentImage = normalizedPlace.imageUri

        if (previousImage != null && previousImage != currentImage) {
            photoService.deleteIfUnused(
                Uri.parse(previousImage),
                repository.getAll()
            )
        }
    }

    fun deletePlace(id: String) {
        require(id.isNotBlank()) {
            "The place ID is invalid."
        }

        val placeToDelete = repository.getAll()
            .firstOrNull { it.id == id }
            ?: return

        repository.delete(id)

        photoService.deleteIfUnused(
            placeToDelete.imageUri?.let(Uri::parse),
            repository.getAll()
        )
    }
}
