package com.ar.smartphonecleaner.core.di

import com.ar.smartphonecleaner.core.datastore.AppDataStore
import com.ar.smartphonecleaner.data.apps.AppsRepository
import com.ar.smartphonecleaner.data.media.DuplicateScanner
import com.ar.smartphonecleaner.data.scanner.JunkScanner
import com.ar.smartphonecleaner.domain.JunkViewModel
import com.ar.smartphonecleaner.data.image.PhotoCompressor
import com.ar.smartphonecleaner.data.ai.AiCleanupScanner
import com.ar.smartphonecleaner.data.battery.BatteryRepository
import com.ar.smartphonecleaner.data.device.DeviceInfoRepository
import com.ar.smartphonecleaner.data.files.FilesRepository
import com.ar.smartphonecleaner.data.whatsapp.WhatsAppScanner
import com.ar.smartphonecleaner.data.process.ProcessRepository
import com.ar.smartphonecleaner.core.remote.SplashDesignProvider
import com.ar.smartphonecleaner.core.remote.SplashDesignProviderImpl
import com.ar.smartphonecleaner.core.utils.NetworkObserver
import com.ar.smartphonecleaner.core.utils.NetworkObserverImpl
import com.ar.smartphonecleaner.domain.AppsViewModel
import com.ar.smartphonecleaner.domain.DuplicatesViewModel
import com.ar.smartphonecleaner.domain.FeedbackViewModel
import com.ar.smartphonecleaner.domain.HomeViewModel
import com.ar.smartphonecleaner.domain.LanguageViewModel
import com.ar.smartphonecleaner.domain.ProcessViewModel
import com.ar.smartphonecleaner.domain.WhatsAppViewModel
import com.ar.smartphonecleaner.domain.PhotoCompressorViewModel
import com.ar.smartphonecleaner.domain.AiCategoryViewModel
import com.ar.smartphonecleaner.domain.AiCleanupViewModel
import com.ar.smartphonecleaner.domain.FileCategoryViewModel
import com.ar.smartphonecleaner.domain.FilesViewModel
import com.ar.smartphonecleaner.domain.StorageBrowserViewModel
import com.ar.smartphonecleaner.domain.SettingViewModel
import com.ar.smartphonecleaner.domain.viewmodel.BannerAdViewModel
import com.ar.smartphonecleaner.domain.viewmodel.LanguageAdsViewModel
import com.ar.smartphonecleaner.domain.viewmodel.PremiumViewModel
import com.ar.smartphonecleaner.domain.viewmodel.SharedNativeAdVM
import com.ar.smartphonecleaner.domain.viewmodel.SplashVM
import org.koin.android.ext.koin.androidApplication
import org.koin.android.ext.koin.androidContext
import org.koin.core.module.dsl.viewModel
import org.koin.dsl.module

val databaseModule = module {
    single<AppDataStore> { AppDataStore(androidContext()) }
    single { AppsRepository(androidContext()) }
    single { ProcessRepository(androidContext()) }
    single { JunkScanner(androidContext()) }
    single { DuplicateScanner(androidContext(), get()) }
    single { WhatsAppScanner(androidContext()) }
    single { PhotoCompressor(androidContext()) }
    single { FilesRepository(androidContext()) }
    single { BatteryRepository(androidContext(), get()) }
    single { DeviceInfoRepository(androidContext()) }
    single { AiCleanupScanner(androidContext(), get()) }
}

val viewModelModule = module {
    viewModel { SharedNativeAdVM() }
    viewModel { SplashVM(androidApplication(), get()) }
    viewModel { PremiumViewModel(androidApplication()) }
    viewModel { SettingViewModel(get(), androidContext()) }
    viewModel { LanguageViewModel(get(), androidContext()) }
    viewModel { BannerAdViewModel() }
    viewModel { LanguageAdsViewModel() }
    viewModel { FeedbackViewModel() }
    viewModel { HomeViewModel(get(), get()) }
    viewModel { AppsViewModel(get()) }
    viewModel { ProcessViewModel(get()) }
    viewModel { DuplicatesViewModel(get()) }
    viewModel { WhatsAppViewModel(get()) }
    viewModel { PhotoCompressorViewModel(get()) }
    viewModel { FilesViewModel(get(), get()) }
    viewModel { FileCategoryViewModel(get(), get()) }
    viewModel { StorageBrowserViewModel(get(), get()) }
    viewModel { JunkViewModel(get()) }
    viewModel { AiCleanupViewModel(get()) }
    viewModel { AiCategoryViewModel(get()) }
}

val utilsModule = module {
    single<NetworkObserver> { NetworkObserverImpl(androidContext()) }
    single<SplashDesignProvider> { SplashDesignProviderImpl() }
}

val appModules = listOf(
    databaseModule, viewModelModule, utilsModule
)
