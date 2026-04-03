package com.tipcalculator.pro.di;

import com.tipcalculator.pro.data.repository.CalculationRepositoryImpl;
import com.tipcalculator.pro.domain.repository.CalculationRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideCalculationRepositoryFactory implements Factory<CalculationRepository> {
  private final Provider<CalculationRepositoryImpl> implProvider;

  public AppModule_ProvideCalculationRepositoryFactory(
      Provider<CalculationRepositoryImpl> implProvider) {
    this.implProvider = implProvider;
  }

  @Override
  public CalculationRepository get() {
    return provideCalculationRepository(implProvider.get());
  }

  public static AppModule_ProvideCalculationRepositoryFactory create(
      Provider<CalculationRepositoryImpl> implProvider) {
    return new AppModule_ProvideCalculationRepositoryFactory(implProvider);
  }

  public static CalculationRepository provideCalculationRepository(CalculationRepositoryImpl impl) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCalculationRepository(impl));
  }
}
