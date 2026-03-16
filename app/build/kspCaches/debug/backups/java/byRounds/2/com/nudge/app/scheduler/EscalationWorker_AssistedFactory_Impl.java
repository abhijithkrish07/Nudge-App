package com.nudge.app.scheduler;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
import dagger.internal.InstanceFactory;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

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
public final class EscalationWorker_AssistedFactory_Impl implements EscalationWorker_AssistedFactory {
  private final EscalationWorker_Factory delegateFactory;

  EscalationWorker_AssistedFactory_Impl(EscalationWorker_Factory delegateFactory) {
    this.delegateFactory = delegateFactory;
  }

  @Override
  public EscalationWorker create(Context p0, WorkerParameters p1) {
    return delegateFactory.get(p0, p1);
  }

  public static Provider<EscalationWorker_AssistedFactory> create(
      EscalationWorker_Factory delegateFactory) {
    return InstanceFactory.create(new EscalationWorker_AssistedFactory_Impl(delegateFactory));
  }

  public static dagger.internal.Provider<EscalationWorker_AssistedFactory> createFactoryProvider(
      EscalationWorker_Factory delegateFactory) {
    return InstanceFactory.create(new EscalationWorker_AssistedFactory_Impl(delegateFactory));
  }
}
