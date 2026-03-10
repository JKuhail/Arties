package co.uk.arties.data.mappers

/**
 * Generic mapper interface for converting between Entity, Domain, and DTO models
 *
 * @param D Domain model (used in presentation layer)
 * @param E Entity model (used in database)
 * @param Dto Data Transfer Object (used in API)
 */
interface BaseMapper<D, E, Dto> {

    /**
     * Convert database entity to domain model
     */
    fun entityToDomain(entity: E): D

    /**
     * Convert domain model to database entity
     */
    fun domainToEntity(domain: D): E

    /**
     * Convert DTO to domain model
     */
    fun dtoToDomain(dto: Dto): D

    /**
     * Convert domain model to DTO
     */
    fun domainToDto(domain: D): Dto
}

/**
 * Extension functions for safe null handling in mappers
 */
fun <T : Any> T?.orDefault(default: T): T = this ?: default

fun <T : Any> List<T>?.orEmpty(): List<T> = this ?: emptyList()
