package com.stravacoach.di;

import com.stravacoach.data.local.StravaCoachDatabase;
import com.stravacoach.data.local.dao.RunDetailDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class DatabaseModule_ProvideRunDetailDaoFactory implements Factory<RunDetailDao> {
  private final Provider<StravaCoachDatabase> databaseProvider;

  public DatabaseModule_ProvideRunDetailDaoFactory(Provider<StravaCoachDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public RunDetailDao get() {
    return provideRunDetailDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideRunDetailDaoFactory create(
      Provider<StravaCoachDatabase> databaseProvider) {
    return new DatabaseModule_ProvideRunDetailDaoFactory(databaseProvider);
  }

  public static RunDetailDao provideRunDetailDao(StravaCoachDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideRunDetailDao(database));
  }
}
