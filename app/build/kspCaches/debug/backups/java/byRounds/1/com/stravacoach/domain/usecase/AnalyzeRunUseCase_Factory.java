package com.stravacoach.domain.usecase;

import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;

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
public final class AnalyzeRunUseCase_Factory implements Factory<AnalyzeRunUseCase> {
  @Override
  public AnalyzeRunUseCase get() {
    return newInstance();
  }

  public static AnalyzeRunUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static AnalyzeRunUseCase newInstance() {
    return new AnalyzeRunUseCase();
  }

  private static final class InstanceHolder {
    private static final AnalyzeRunUseCase_Factory INSTANCE = new AnalyzeRunUseCase_Factory();
  }
}
