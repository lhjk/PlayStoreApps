package com.tipcalculator.pro.ui.viewmodel;

import com.tipcalculator.pro.domain.repository.CalculationRepository;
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
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<CalculationRepository> calculationRepositoryProvider;

  public HistoryViewModel_Factory(Provider<CalculationRepository> calculationRepositoryProvider) {
    this.calculationRepositoryProvider = calculationRepositoryProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(calculationRepositoryProvider.get());
  }

  public static HistoryViewModel_Factory create(
      Provider<CalculationRepository> calculationRepositoryProvider) {
    return new HistoryViewModel_Factory(calculationRepositoryProvider);
  }

  public static HistoryViewModel newInstance(CalculationRepository calculationRepository) {
    return new HistoryViewModel(calculationRepository);
  }
}
