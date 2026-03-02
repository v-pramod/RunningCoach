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
public final class HistoryViewModel_Factory implements Factory<HistoryViewModel> {
  private final Provider<RunRepository> runRepositoryProvider;

  public HistoryViewModel_Factory(Provider<RunRepository> runRepositoryProvider) {
    this.runRepositoryProvider = runRepositoryProvider;
  }

  @Override
  public HistoryViewModel get() {
    return newInstance(runRepositoryProvider.get());
  }

  public static HistoryViewModel_Factory create(Provider<RunRepository> runRepositoryProvider) {
    return new HistoryViewModel_Factory(runRepositoryProvider);
  }

  public static HistoryViewModel newInstance(RunRepository runRepository) {
    return new HistoryViewModel(runRepository);
  }
}
