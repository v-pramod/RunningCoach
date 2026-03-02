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
public final class ParseFitFileUseCase_Factory implements Factory<ParseFitFileUseCase> {
  @Override
  public ParseFitFileUseCase get() {
    return newInstance();
  }

  public static ParseFitFileUseCase_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static ParseFitFileUseCase newInstance() {
    return new ParseFitFileUseCase();
  }

  private static final class InstanceHolder {
    private static final ParseFitFileUseCase_Factory INSTANCE = new ParseFitFileUseCase_Factory();
  }
}
