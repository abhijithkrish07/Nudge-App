package com.nudge.app.ui.add;

import com.nudge.app.data.repository.ReminderRepository;
import com.nudge.app.scheduler.ReminderScheduler;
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
public final class AddReminderViewModel_Factory implements Factory<AddReminderViewModel> {
  private final Provider<ReminderRepository> repositoryProvider;

  private final Provider<ReminderScheduler> schedulerProvider;

  public AddReminderViewModel_Factory(Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.schedulerProvider = schedulerProvider;
  }

  @Override
  public AddReminderViewModel get() {
    return newInstance(repositoryProvider.get(), schedulerProvider.get());
  }

  public static AddReminderViewModel_Factory create(Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    return new AddReminderViewModel_Factory(repositoryProvider, schedulerProvider);
  }

  public static AddReminderViewModel newInstance(ReminderRepository repository,
      ReminderScheduler scheduler) {
    return new AddReminderViewModel(repository, scheduler);
  }
}
