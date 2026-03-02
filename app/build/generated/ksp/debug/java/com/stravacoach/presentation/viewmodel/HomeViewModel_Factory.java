package com.stravacoach.presentation.viewmodel;

import com.stravacoach.domain.repository.RunRepository;
import com.stravacoach.domain.usecase.ParseFitFileUseCase;
import com.stravacoach.domain.usecase.SaveRunUseCase;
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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<RunRepository> runRepositoryProvider;

  private final Provider<ParseFitFileUseCase> parseFitFileUseCaseProvider;

  private final Provider<SaveRunUseCase> saveRunUseCaseProvider;

  public HomeViewModel_Factory(Provider<RunRepository> runRepositoryProvider,
      Provider<ParseFitFileUseCase> parseFitFileUseCaseProvider,
      Provider<SaveRunUseCase> saveRunUseCaseProvider) {
    this.runRepositoryProvider = runRepositoryProvider;
    this.parseFitFileUseCaseProvider = parseFitFileUseCaseProvider;
    this.saveRunUseCaseProvider = saveRunUseCaseProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(runRepositoryProvider.get(), parseFitFileUseCaseProvider.get(), saveRunUseCaseProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<RunRepository> runRepositoryProvider,
      Provider<ParseFitFileUseCase> parseFitFileUseCaseProvider,
      Provider<SaveRunUseCase> saveRunUseCaseProvider) {
    return new HomeViewModel_Factory(runRepositoryProvider, parseFitFileUseCaseProvider, saveRunUseCaseProvider);
  }

  public static HomeViewModel newInstance(RunRepository runRepository,
      ParseFitFileUseCase parseFitFileUseCase, SaveRunUseCase saveRunUseCase) {
    return new HomeViewModel(runRepository, parseFitFileUseCase, saveRunUseCase);
  }
}
