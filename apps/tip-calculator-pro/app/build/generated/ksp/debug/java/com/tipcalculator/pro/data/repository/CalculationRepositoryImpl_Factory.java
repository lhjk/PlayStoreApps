package com.tipcalculator.pro.data.repository;

import com.tipcalculator.pro.data.local.CalculationHistoryDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class CalculationRepositoryImpl_Factory implements Factory<CalculationRepositoryImpl> {
  private final Provider<CalculationHistoryDao> calculationHistoryDaoProvider;

  public CalculationRepositoryImpl_Factory(
      Provider<CalculationHistoryDao> calculationHistoryDaoProvider) {
    this.calculationHistoryDaoProvider = calculationHistoryDaoProvider;
  }

  @Override
  public CalculationRepositoryImpl get() {
    return newInstance(calculationHistoryDaoProvider.get());
  }

  public static CalculationRepositoryImpl_Factory create(
      Provider<CalculationHistoryDao> calculationHistoryDaoProvider) {
    return new CalculationRepositoryImpl_Factory(calculationHistoryDaoProvider);
  }

  public static CalculationRepositoryImpl newInstance(CalculationHistoryDao calculationHistoryDao) {
    return new CalculationRepositoryImpl(calculationHistoryDao);
  }
}
