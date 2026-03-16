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
public final class BootReceiver_MembersInjector implements MembersInjector<BootReceiver> {
  private final Provider<ReminderRepository> repositoryProvider;

  private final Provider<ReminderScheduler> schedulerProvider;

  public BootReceiver_MembersInjector(Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    this.repositoryProvider = repositoryProvider;
    this.schedulerProvider = schedulerProvider;
  }

  public static MembersInjector<BootReceiver> create(
      Provider<ReminderRepository> repositoryProvider,
      Provider<ReminderScheduler> schedulerProvider) {
    return new BootReceiver_MembersInjector(repositoryProvider, schedulerProvider);
  }

  @Override
  public void injectMembers(BootReceiver instance) {
    injectRepository(instance, repositoryProvider.get());
    injectScheduler(instance, schedulerProvider.get());
  }

  @InjectedFieldSignature("com.nudge.app.scheduler.BootReceiver.repository")
  public static void injectRepository(BootReceiver instance, ReminderRepository repository) {
    instance.repository = repository;
  }

  @InjectedFieldSignature("com.nudge.app.scheduler.BootReceiver.scheduler")
  public static void injectScheduler(BootReceiver instance, ReminderScheduler scheduler) {
    instance.scheduler = scheduler;
  }
}
