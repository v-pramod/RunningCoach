package com.stravacoach.presentation.viewmodel;

import androidx.lifecycle.SavedStateHandle;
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
public final class DetailViewModel_Factory implements Factory<DetailViewModel> {
  private final Provider<RunRepository> runRepositoryProvider;

  private final Provider<SavedStateHandle> savedStateHandleProvider;

  public DetailViewModel_Factory(Provider<RunRepository> runRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    this.runRepositoryProvider = runRepositoryProvider;
    this.savedStateHandleProvider = savedStateHandleProvider;
  }

  @Override
  public DetailViewModel get() {
    return newInstance(runRepositoryProvider.get(), savedStateHandleProvider.get());
  }

  public static DetailViewModel_Factory create(Provider<RunRepository> runRepositoryProvider,
      Provider<SavedStateHandle> savedStateHandleProvider) {
    return new DetailViewModel_Factory(runRepositoryProvider, savedStateHandleProvider);
  }

  public static DetailViewModel newInstance(RunRepository runRepository,
      SavedStateHandle savedStateHandle) {
    return new DetailViewModel(runRepository, savedStateHandle);
  }
}
