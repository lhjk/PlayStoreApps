package com.tipcalculator.pro.ui.viewmodel;

import com.tipcalculator.pro.domain.repository.SettingsRepository;
import com.tipcalculator.pro.domain.usecase.CalculateTipUseCase;
import com.tipcalculator.pro.domain.usecase.SaveCalculationUseCase;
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
public final class CalculatorViewModel_Factory implements Factory<CalculatorViewModel> {
  private final Provider<CalculateTipUseCase> calculateTipUseCaseProvider;

  private final Provider<SaveCalculationUseCase> saveCalculationUseCaseProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public CalculatorViewModel_Factory(Provider<CalculateTipUseCase> calculateTipUseCaseProvider,
      Provider<SaveCalculationUseCase> saveCalculationUseCaseProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.calculateTipUseCaseProvider = calculateTipUseCaseProvider;
    this.saveCalculationUseCaseProvider = saveCalculationUseCaseProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public CalculatorViewModel get() {
    return newInstance(calculateTipUseCaseProvider.get(), saveCalculationUseCaseProvider.get(), settingsRepositoryProvider.get());
  }

  public static CalculatorViewModel_Factory create(
      Provider<CalculateTipUseCase> calculateTipUseCaseProvider,
      Provider<SaveCalculationUseCase> saveCalculationUseCaseProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new CalculatorViewModel_Factory(calculateTipUseCaseProvider, saveCalculationUseCaseProvider, settingsRepositoryProvider);
  }

  public static CalculatorViewModel newInstance(CalculateTipUseCase calculateTipUseCase,
      SaveCalculationUseCase saveCalculationUseCase, SettingsRepository settingsRepository) {
    return new CalculatorViewModel(calculateTipUseCase, saveCalculationUseCase, settingsRepository);
  }
}
