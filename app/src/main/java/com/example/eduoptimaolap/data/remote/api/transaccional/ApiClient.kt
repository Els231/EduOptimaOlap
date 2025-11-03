package com.example.eduoptimaolap.data.remote.api.transaccional

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import java.util.concurrent.TimeUnit

object ApiClient {

    // 🔄 CONFIGURACIÓN DE LAS 3 FUENTES DE DATOS - URLs reales para Nicaragua
    private const val BASE_URL_TRANSACCIONAL = "http://192.168.1.100:8080/api/" // Tu API local
    private const val BASE_URL_OLAP = "http://192.168.1.100:8081/api/" // Tu API OLAP
    private const val BASE_URL_MONGODB = "http://192.168.1.100:8082/api/" // Tu API MongoDB

    // URLs de respaldo para desarrollo
    private const val BASE_URL_DEV = "https://jsonplaceholder.typicode.com/" // Solo para desarrollo

    private val client: OkHttpClient by lazy {
        val logging = HttpLoggingInterceptor().apply {
            level = HttpLoggingInterceptor.Level.BODY
        }

        OkHttpClient.Builder()
            .addInterceptor(logging)
            .addInterceptor { chain ->
                val original = chain.request()
                val requestBuilder = original.newBuilder()
                    .header("Content-Type", "application/json")
                    .header("Accept", "application/json")
                    .header("User-Agent", "EduOptima-App/1.0")

                // Aquí podrías agregar el token de autenticación
                // val token = getTokenFromPrefs()
                // if (token != null) {
                //     requestBuilder.header("Authorization", "Bearer $token")
                // }

                val request = requestBuilder.build()
                chain.proceed(request)
            }
            .connectTimeout(30, TimeUnit.SECONDS)
            .readTimeout(30, TimeUnit.SECONDS)
            .writeTimeout(30, TimeUnit.SECONDS)
            .build()
    }

    // 🔗 CLIENTE PARA BD TRANSACCIONAL (MySQL/PostgreSQL)
    val transaccionalRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_TRANSACCIONAL)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // 📊 CLIENTE PARA OLAP (Cubo analítico)
    val olapRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_OLAP)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // 🍃 CLIENTE PARA MONGODB (Datos operativos)
    val mongoRetrofit: Retrofit by lazy {
        Retrofit.Builder()
            .baseUrl(BASE_URL_MONGODB)
            .client(client)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
    }

    // MÉTODOS PARA CREAR SERVICIOS
    fun <T> createTransaccionalService(serviceClass: Class<T>): T {
        return transaccionalRetrofit.create(serviceClass)
    }

    fun <T> createOlapService(serviceClass: Class<T>): T {
        return olapRetrofit.create(serviceClass)
    }

    fun <T> createMongoService(serviceClass: Class<T>): T {
        return mongoRetrofit.create(serviceClass)
    }

    // Método para obtener token (simulado)
    private fun getTokenFromPrefs(): String? {
        // Implementar lógica real para obtener token de SharedPreferences
        return null
    }
}