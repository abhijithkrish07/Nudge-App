package com.nudge.app.ui.habits;

import com.nudge.app.data.repository.ReminderRepository;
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
public final class HabitsViewModel_Factory implements Factory<HabitsViewModel> {
  private final Provider<ReminderRepository> repositoryProvider;

  public HabitsViewModel_Factory(Provider<ReminderRepository> repositoryProvider) {
    this.repositoryProvider = repositoryProvider;
  }

  @Override
  public HabitsViewModel get() {
    return newInstance(repositoryProvider.get());
  }

  public static HabitsViewModel_Factory create(Provider<ReminderRepository> repositoryProvider) {
    return new HabitsViewModel_Factory(repositoryProvider);
  }

  public static HabitsViewModel newInstance(ReminderRepository repository) {
    return new HabitsViewModel(repository);
  }
}
