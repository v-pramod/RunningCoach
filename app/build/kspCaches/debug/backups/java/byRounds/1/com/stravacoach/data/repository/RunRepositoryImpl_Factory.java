package com.stravacoach.data.repository;

import com.stravacoach.data.local.dao.RunDao;
import com.stravacoach.data.local.dao.RunDetailDao;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class RunRepositoryImpl_Factory implements Factory<RunRepositoryImpl> {
  private final Provider<RunDao> runDaoProvider;

  private final Provider<RunDetailDao> runDetailDaoProvider;

  public RunRepositoryImpl_Factory(Provider<RunDao> runDaoProvider,
      Provider<RunDetailDao> runDetailDaoProvider) {
    this.runDaoProvider = runDaoProvider;
    this.runDetailDaoProvider = runDetailDaoProvider;
  }

  @Override
  public RunRepositoryImpl get() {
    return newInstance(runDaoProvider.get(), runDetailDaoProvider.get());
  }

  public static RunRepositoryImpl_Factory create(Provider<RunDao> runDaoProvider,
      Provider<RunDetailDao> runDetailDaoProvider) {
    return new RunRepositoryImpl_Factory(runDaoProvider, runDetailDaoProvider);
  }

  public static RunRepositoryImpl newInstance(RunDao runDao, RunDetailDao runDetailDao) {
    return new RunRepositoryImpl(runDao, runDetailDao);
  }
}
