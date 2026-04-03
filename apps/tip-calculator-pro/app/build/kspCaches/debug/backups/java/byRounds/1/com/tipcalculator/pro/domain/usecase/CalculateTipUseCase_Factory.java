package com.tipcalculator.pro.domain.usecase;

import com.tipcalculator.pro.domain.repository.SettingsRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava"
})
public final class CalculateTipUseCase_Factory implements Factory<CalculateTipUseCase> {
  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public CalculateTipUseCase_Factory(Provider<SettingsRepository> settingsRepositoryProvider) {
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public CalculateTipUseCase get() {
    return newInstance(settingsRepositoryProvider.get());
  }

  public static CalculateTipUseCase_Factory create(
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new CalculateTipUseCase_Factory(settingsRepositoryProvider);
  }

  public static CalculateTipUseCase newInstance(SettingsRepository settingsRepository) {
    return new CalculateTipUseCase(settingsRepository);
  }
}
