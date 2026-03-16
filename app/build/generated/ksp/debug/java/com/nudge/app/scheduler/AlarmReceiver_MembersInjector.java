package com.nudge.app.scheduler;

import com.nudge.app.data.repository.ReminderRepository;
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
public final class AlarmReceiver_MembersInjector implements MembersInjector<AlarmReceiver> {
  private final Provider<ReminderRepository> repositoryProvider;

  private final Provider<ReminderScheduler> schedulerProvider;

  public AlarmReceiver_MembersInjector(Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.schedulerProvider = schedulerProvider;
  }

  public static MembersInjector<AlarmReceiver> create(
      Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    return new AlarmReceiver_MembersInjector(repositoryProvider, schedulerProvider);
  }

  @Override
  public void injectMembers(AlarmReceiver instance) {
    injectRepository(instance, repositoryProvider.get());
    injectScheduler(instance, schedulerProvider.get());
  }

  @InjectedFieldSignature("com.nudge.app.scheduler.AlarmReceiver.repository")
  public static void injectRepository(AlarmReceiver instance, ReminderRepository repository) {
    instance.repository = repository;
  }

  @InjectedFieldSignature("com.nudge.app.scheduler.AlarmReceiver.scheduler")
  public static void injectScheduler(AlarmReceiver instance, ReminderScheduler scheduler) {
    instance.scheduler = scheduler;
  }
}
