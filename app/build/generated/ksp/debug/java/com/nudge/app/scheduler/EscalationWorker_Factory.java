package com.nudge.app.scheduler;

import android.content.Context;
import androidx.work.WorkerParameters;
import dagger.internal.DaggerGenerated;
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
public final class EscalationWorker_Factory {
  public EscalationWorker get(Context appContext, WorkerParameters params) {
    return newInstance(appContext, params);
  }

  public static EscalationWorker_Factory create() {
    return InstanceHolder.INSTANCE;
  }

  public static EscalationWorker newInstance(Context appContext, WorkerParameters params) {
    return new EscalationWorker(appContext, params);
  }

  private static final class InstanceHolder {
    private static final EscalationWorker_Factory INSTANCE = new EscalationWorker_Factory();
  }
}
