package com.stravacoach.di;

import com.stravacoach.data.local.StravaCoachDatabase;
import com.stravacoach.data.local.dao.RunDao;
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
public final class DatabaseModule_ProvideRunDaoFactory implements Factory<RunDao> {
  private final Provider<StravaCoachDatabase> databaseProvider;

  public DatabaseModule_ProvideRunDaoFactory(Provider<StravaCoachDatabase> databaseProvider) {
    this.databaseProvider = databaseProvider;
  }

  @Override
  public RunDao get() {
    return provideRunDao(databaseProvider.get());
  }

  public static DatabaseModule_ProvideRunDaoFactory create(
      Provider<StravaCoachDatabase> databaseProvider) {
    return new DatabaseModule_ProvideRunDaoFactory(databaseProvider);
  }

  public static RunDao provideRunDao(StravaCoachDatabase database) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideRunDao(database));
  }
}
