package org.project.quitsmoking.features.settings.data.repository

import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.combine
import org.project.quitsmoking.features.settings.data.datasource.ISettingsDiskDataSource
import org.project.quitsmoking.features.settings.data.model.SettingsModel

class SettingsRepository(private val diskDataSource: ISettingsDiskDataSource) :
    ISettingsRepository {

    override val settings: Flow<SettingsModel> = combine(
        diskDataSource.getQuitDate(),
        diskDataSource.getQuitTime(),
        diskDataSource.getDailyCigaretteCount(),
        diskDataSource.getMinutesPerCigarette(),
        diskDataSource.getCostPerCigarette()
    ) { date, time, count, minutes, cost ->
        SettingsModel(
            quitTimestamp = date,
            quitTime = time,
            dailyCigaretteCount = count,
            minutesPerCigarette = minutes,
            costPerCigarette = cost
        )
    }

    override suspend fun updateQuitDate(date: Long): Result<Unit> =
        diskDataSource.setQuitDate(date)

    override suspend fun updateQuitTime(time: String): Result<Unit> =
        diskDataSource.setQuitTime(time)

    override suspend fun updateSmokingHabits(
        cigarettesPerDay: Int,
        minutesPerCigarette: Int,
    ): Result<Unit> =
        diskDataSource.setSmokingHabits(cigarettesPerDay, minutesPerCigarette)

    override suspend fun updateCigaretteCost(cost: Double): Result<Unit> =
        diskDataSource.setCigaretteCost(cost)

    override fun isFirstRun(): Flow<Boolean> = diskDataSource.isFirstRun()

    override suspend fun setFirstRun(isFirstRun: Boolean): Result<Unit> =
        diskDataSource.setFirstRun(isFirstRun)
}