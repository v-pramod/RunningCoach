package com.stravacoach.domain.usecase;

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
public final class SaveRunUseCase_Factory implements Factory<SaveRunUseCase> {
  private final Provider<RunRepository> runRepositoryProvider;

  private final Provider<AnalyzeRunUseCase> analyzeRunUseCaseProvider;

  public SaveRunUseCase_Factory(Provider<RunRepository> runRepositoryProvider,
      Provider<AnalyzeRunUseCase> analyzeRunUseCaseProvider) {
    this.runRepositoryProvider = runRepositoryProvider;
    this.analyzeRunUseCaseProvider = analyzeRunUseCaseProvider;
  }

  @Override
  public SaveRunUseCase get() {
    return newInstance(runRepositoryProvider.get(), analyzeRunUseCaseProvider.get());
  }

  public static SaveRunUseCase_Factory create(Provider<RunRepository> runRepositoryProvider,
      Provider<AnalyzeRunUseCase> analyzeRunUseCaseProvider) {
    return new SaveRunUseCase_Factory(runRepositoryProvider, analyzeRunUseCaseProvider);
  }

  public static SaveRunUseCase newInstance(RunRepository runRepository,
      AnalyzeRunUseCase analyzeRunUseCase) {
    return new SaveRunUseCase(runRepository, analyzeRunUseCase);
  }
}
