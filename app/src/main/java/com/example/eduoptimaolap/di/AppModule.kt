package com.example.eduoptimaolap.di

import com.example.eduoptimaolap.data.remote.api.transaccional.ApiClient
import com.example.eduoptimaolap.data.remote.api.mongodb.MongoAuthService
import com.example.eduoptimaolap.data.remote.api.mongodb.MongoEventoService
import com.example.eduoptimaolap.data.remote.api.olap.DashboardService
import com.example.eduoptimaolap.data.remote.api.olap.ReportesService
import com.example.eduoptimaolap.data.remote.api.transaccional.AuthService
import com.example.eduoptimaolap.data.remote.api.transaccional.EstudianteService
import com.example.eduoptimaolap.data.remote.api.transaccional.MatriculaService
import com.example.eduoptimaolap.data.remote.api.transaccional.NotaService
import com.example.eduoptimaolap.data.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    // 🔄 SERVICIOS TRANSACCIONALES
    @Provides
    @Singleton
    fun provideAuthService(): AuthService =
        ApiClient.createTransaccionalService(AuthService::class.java)

    @Provides
    @Singleton
    fun provideEstudianteService(): EstudianteService =
        ApiClient.createTransaccionalService(EstudianteService::class.java)

    @Provides
    @Singleton
    fun provideMatriculaService(): MatriculaService =
        ApiClient.createTransaccionalService(MatriculaService::class.java)

    @Provides
    @Singleton
    fun provideNotaService(): NotaService =
        ApiClient.createTransaccionalService(NotaService::class.java)

    // 📊 SERVICIOS OLAP
    @Provides
    @Singleton
    fun provideDashboardService(): DashboardService =
        ApiClient.createOlapService(DashboardService::class.java)

    @Provides
    @Singleton
    fun provideReportesService(): ReportesService =
        ApiClient.createOlapService(ReportesService::class.java)

    // 🍃 SERVICIOS MONGODB
    @Provides
    @Singleton
    fun provideMongoAuthService(): MongoAuthService =
        ApiClient.createMongoService(MongoAuthService::class.java)

    @Provides
    @Singleton
    fun provideMongoEventoService(): MongoEventoService =
        ApiClient.createMongoService(MongoEventoService::class.java)

    // 📦 REPOSITORIOS (CONEXIONES SEPARADAS)
    @Provides
    @Singleton
    fun provideAuthRepository(
        authService: AuthService,
        mongoAuthService: MongoAuthService
    ): AuthRepository = AuthRepository(authService, mongoAuthService)

    @Provides
    @Singleton
    fun provideEstudianteRepository(estudianteService: EstudianteService): EstudianteRepository =
        EstudianteRepository(estudianteService)

    @Provides
    @Singleton
    fun provideMatriculaRepository(matriculaService: MatriculaService): MatriculaRepository =
        MatriculaRepository(matriculaService)

    @Provides
    @Singleton
    fun provideNotaRepository(notaService: NotaService): NotaRepository =
        NotaRepository(notaService)

    @Provides
    @Singleton
    fun provideDashboardRepository(
        dashboardService: DashboardService,
        reportesService: ReportesService
    ): DashboardRepository = DashboardRepository(dashboardService, reportesService)
}