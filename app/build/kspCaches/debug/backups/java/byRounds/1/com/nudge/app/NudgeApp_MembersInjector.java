package com.nudge.app;

import androidx.hilt.work.HiltWorkerFactory;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class NudgeApp_MembersInjector implements MembersInjector<NudgeApp> {
  private final Provider<HiltWorkerFactory> workerFactoryProvider;

  public NudgeApp_MembersInjector(Provider<HiltWorkerFactory> workerFactoryProvider) {
    this.workerFactoryProvider = workerFactoryProvider;
  }

  public static MembersInjector<NudgeApp> create(
      Provider<HiltWorkerFactory> workerFactoryProvider) {
    return new NudgeApp_MembersInjector(workerFactoryProvider);
  }

  @Override
  public void injectMembers(NudgeApp instance) {
    injectWorkerFactory(instance, workerFactoryProvider.get());
  }

  @InjectedFieldSignature("com.nudge.app.NudgeApp.workerFactory")
  public static void injectWorkerFactory(NudgeApp instance, HiltWorkerFactory workerFactory) {
    instance.workerFactory = workerFactory;
  }
}
