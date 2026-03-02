package com.stravacoach.presentation.viewmodel;

import com.stravacoach.domain.repository.RunRepository;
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
    "KotlinInternalInJava",
    "cast",
    "deprecation"
})
public final class CoachViewModel_Factory implements Factory<CoachViewModel> {
  private final Provider<RunRepository> runRepositoryProvider;

  public CoachViewModel_Factory(Provider<RunRepository> runRepositoryProvider) {
    this.runRepositoryProvider = runRepositoryProvider;
  }

  @Override
  public CoachViewModel get() {
    return newInstance(runRepositoryProvider.get());
  }

  public static CoachViewModel_Factory create(Provider<RunRepository> runRepositoryProvider) {
    return new CoachViewModel_Factory(runRepositoryProvider);
  }

  public static CoachViewModel newInstance(RunRepository runRepository) {
    return new CoachViewModel(runRepository);
  }
}
