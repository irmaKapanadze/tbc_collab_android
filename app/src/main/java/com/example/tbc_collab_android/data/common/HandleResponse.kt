package com.example.tbc_collab_android.data.common

import com.example.tbc_collab_android.domain.common.Resource
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import okio.IOException
import retrofit2.HttpException
import retrofit2.Response
import javax.inject.Inject

class HandleResponse @Inject constructor() {
    fun <T : Any> safeApiCall(
        call: suspend () -> Response<T>,
    ): Flow<Resource<T, AppError>> {
        return flow {
            emit(Resource.Loading)
            try {
                val response = call()

                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        emit(Resource.Success(body))
                    } else {
                        emit(Resource.Error(AppError.State))
                    }
                } else {
                    emit(Resource.Error(AppError.Api(response.code())))
                }

            } catch (e: Exception) {
                emit(
                    Resource.Error(
                        when (e) {
                            is IOException -> AppError.Network
                            is HttpException -> AppError.Api(e.code())
                            else -> AppError.Unknown
                        }
                    )
                )
            }
        }
    }
}

