package ac.cr.utn.campusgo.data.repositories

import ac.cr.utn.campusgo.data.datasource.local.SQLitePlaceDataSource
import ac.cr.utn.campusgo.domain.entities.Place
import ac.cr.utn.campusgo.domain.repositories.PlaceRepository

class PlaceRepositoryImpl(
    private val localDataSource: SQLitePlaceDataSource
) : PlaceRepository {

    override fun getAll(): List<Place> {
        return localDataSource.readAll()
    }

    override fun save(place: Place) {
        localDataSource.save(place)
    }

    override fun delete(id: String) {
        localDataSource.delete(id)
    }
}
