package com.nudge.app.ui.home;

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
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<ReminderRepository> repositoryProvider;

  private final Provider<ReminderScheduler> schedulerProvider;

  public HomeViewModel_Factory(Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.schedulerProvider = schedulerProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(repositoryProvider.get(), schedulerProvider.get());
  }

  public static HomeViewModel_Factory create(Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    return new HomeViewModel_Factory(repositoryProvider, schedulerProvider);
  }

  public static HomeViewModel newInstance(ReminderRepository repository,
      ReminderScheduler scheduler) {
    return new HomeViewModel(repository, scheduler);
  }
}
