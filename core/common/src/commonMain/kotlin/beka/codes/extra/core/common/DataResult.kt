package beka.codes.extra.core.common

/**
 * Result type for the data and domain layers. Unlike [kotlin.Result] the error side is typed,
 * so the presentation layer can map each [DataError] to a message.
 */
sealed interface DataResult<out T, out E : AppError> {
    data class Success<out T>(val data: T) : DataResult<T, Nothing>
    data class Failure<out E : AppError>(val error: E) : DataResult<Nothing, E>
}

inline fun <T, E : AppError, R> DataResult<T, E>.map(transform: (T) -> R): DataResult<R, E> = when (this) {
    is DataResult.Success -> DataResult.Success(transform(data))
    is DataResult.Failure -> this
}

inline fun <T, E : AppError> DataResult<T, E>.onSuccess(action: (T) -> Unit): DataResult<T, E> {
    if (this is DataResult.Success) action(data)
    return this
}

inline fun <T, E : AppError> DataResult<T, E>.onFailure(action: (E) -> Unit): DataResult<T, E> {
    if (this is DataResult.Failure) action(error)
    return this
}

/** A result that carries no data, e.g. for a logout call. */
typealias EmptyResult<E> = DataResult<Unit, E>
