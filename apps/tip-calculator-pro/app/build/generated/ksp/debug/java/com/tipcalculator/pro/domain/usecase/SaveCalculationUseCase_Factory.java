package com.tipcalculator.pro.domain.usecase;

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
public final class SaveCalculationUseCase_Factory implements Factory<SaveCalculationUseCase> {
  private final Provider<CalculationRepository> calculationRepositoryProvider;

  public SaveCalculationUseCase_Factory(
      Provider<CalculationRepository> calculationRepositoryProvider) {
    this.calculationRepositoryProvider = calculationRepositoryProvider;
  }

  @Override
  public SaveCalculationUseCase get() {
    return newInstance(calculationRepositoryProvider.get());
  }

  public static SaveCalculationUseCase_Factory create(
      Provider<CalculationRepository> calculationRepositoryProvider) {
    return new SaveCalculationUseCase_Factory(calculationRepositoryProvider);
  }

  public static SaveCalculationUseCase newInstance(CalculationRepository calculationRepository) {
    return new SaveCalculationUseCase(calculationRepository);
  }
}
