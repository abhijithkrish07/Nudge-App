package com.nudge.app.ui.alarm;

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
public final class AlarmActivity_MembersInjector implements MembersInjector<AlarmActivity> {
  private final Provider<ReminderRepository> repositoryProvider;

  public AlarmActivity_MembersInjector(Provider<ReminderRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  public static MembersInjector<AlarmActivity> create(
      Provider<ReminderRepository> repositoryProvider) {
    return new AlarmActivity_MembersInjector(repositoryProvider);
  }

  @Override
  public void injectMembers(AlarmActivity instance) {
    injectRepository(instance, repositoryProvider.get());
  }

  @InjectedFieldSignature("com.nudge.app.ui.alarm.AlarmActivity.repository")
  public static void injectRepository(AlarmActivity instance, ReminderRepository repository) {
    instance.repository = repository;
  }
}
