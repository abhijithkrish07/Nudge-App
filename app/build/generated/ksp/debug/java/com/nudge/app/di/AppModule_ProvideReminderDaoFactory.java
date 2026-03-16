package com.nudge.app.di;

import com.nudge.app.data.database.AppDatabase;
import com.nudge.app.data.database.ReminderDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideReminderDaoFactory implements Factory<ReminderDao> {
  private final Provider<AppDatabase> dbProvider;

  public AppModule_ProvideReminderDaoFactory(Provider<AppDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public ReminderDao get() {
    return provideReminderDao(dbProvider.get());
  }

  public static AppModule_ProvideReminderDaoFactory create(Provider<AppDatabase> dbProvider) {
    return new AppModule_ProvideReminderDaoFactory(dbProvider);
  }

  public static ReminderDao provideReminderDao(AppDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideReminderDao(db));
  }
}
