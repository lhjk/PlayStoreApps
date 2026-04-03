package com.tipcalculator.pro.di;

import com.tipcalculator.pro.data.local.AppDatabase;
import com.tipcalculator.pro.data.local.CalculationHistoryDao;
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
public final class AppModule_ProvideCalculationHistoryDaoFactory implements Factory<CalculationHistoryDao> {
  private final Provider<AppDatabase> databaseProvider;

  public AppModule_ProvideCalculationHistoryDaoFactory(Provider<AppDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public CalculationHistoryDao get() {
    return provideCalculationHistoryDao(databaseProvider.get());
  }

  public static AppModule_ProvideCalculationHistoryDaoFactory create(
      Provider<AppDatabase> databaseProvider) {
    return new AppModule_ProvideCalculationHistoryDaoFactory(databaseProvider);
  }

  public static CalculationHistoryDao provideCalculationHistoryDao(AppDatabase database) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideCalculationHistoryDao(database));
  }
}
