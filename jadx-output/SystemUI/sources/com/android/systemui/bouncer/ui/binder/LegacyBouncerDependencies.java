package com.android.systemui.bouncer.ui.binder;

import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.dagger.KeyguardBouncerComponent;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LegacyBouncerDependencies {
    private final BouncerLogger bouncerLogger;
    private final BouncerMessageInteractor bouncerMessageInteractor;
    private final KeyguardBouncerComponent.Factory componentFactory;
    private final GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel;
    private final CoroutineDispatcher mainDispatcher;
    private final KeyguardMessageAreaController.Factory messageAreaControllerFactory;
    private final PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel;
    private final PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel;
    private final SelectedUserInteractor selectedUserInteractor;
    private final KeyguardBouncerViewModel viewModel;

    public LegacyBouncerDependencies(CoroutineDispatcher coroutineDispatcher, KeyguardBouncerViewModel keyguardBouncerViewModel, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, KeyguardBouncerComponent.Factory factory, KeyguardMessageAreaController.Factory factory2, BouncerMessageInteractor bouncerMessageInteractor, BouncerLogger bouncerLogger, SelectedUserInteractor selectedUserInteractor) {
        this.mainDispatcher = coroutineDispatcher;
        this.viewModel = keyguardBouncerViewModel;
        this.primaryBouncerToDreamingTransitionViewModel = primaryBouncerToDreamingTransitionViewModel;
        this.primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.glanceableHubToPrimaryBouncerTransitionViewModel = glanceableHubToPrimaryBouncerTransitionViewModel;
        this.componentFactory = factory;
        this.messageAreaControllerFactory = factory2;
        this.bouncerMessageInteractor = bouncerMessageInteractor;
        this.bouncerLogger = bouncerLogger;
        this.selectedUserInteractor = selectedUserInteractor;
    }

    public final CoroutineDispatcher component1() {
        return this.mainDispatcher;
    }

    public final SelectedUserInteractor component10() {
        return this.selectedUserInteractor;
    }

    public final KeyguardBouncerViewModel component2() {
        return this.viewModel;
    }

    public final PrimaryBouncerToDreamingTransitionViewModel component3() {
        return this.primaryBouncerToDreamingTransitionViewModel;
    }

    public final PrimaryBouncerToGoneTransitionViewModel component4() {
        return this.primaryBouncerToGoneTransitionViewModel;
    }

    public final GlanceableHubToPrimaryBouncerTransitionViewModel component5() {
        return this.glanceableHubToPrimaryBouncerTransitionViewModel;
    }

    public final KeyguardBouncerComponent.Factory component6() {
        return this.componentFactory;
    }

    public final KeyguardMessageAreaController.Factory component7() {
        return this.messageAreaControllerFactory;
    }

    public final BouncerMessageInteractor component8() {
        return this.bouncerMessageInteractor;
    }

    public final BouncerLogger component9() {
        return this.bouncerLogger;
    }

    public final LegacyBouncerDependencies copy(CoroutineDispatcher coroutineDispatcher, KeyguardBouncerViewModel keyguardBouncerViewModel, PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel, KeyguardBouncerComponent.Factory factory, KeyguardMessageAreaController.Factory factory2, BouncerMessageInteractor bouncerMessageInteractor, BouncerLogger bouncerLogger, SelectedUserInteractor selectedUserInteractor) {
        return new LegacyBouncerDependencies(coroutineDispatcher, keyguardBouncerViewModel, primaryBouncerToDreamingTransitionViewModel, primaryBouncerToGoneTransitionViewModel, glanceableHubToPrimaryBouncerTransitionViewModel, factory, factory2, bouncerMessageInteractor, bouncerLogger, selectedUserInteractor);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LegacyBouncerDependencies)) {
            return false;
        }
        LegacyBouncerDependencies legacyBouncerDependencies = (LegacyBouncerDependencies) obj;
        return Intrinsics.areEqual(this.mainDispatcher, legacyBouncerDependencies.mainDispatcher) && Intrinsics.areEqual(this.viewModel, legacyBouncerDependencies.viewModel) && Intrinsics.areEqual(this.primaryBouncerToDreamingTransitionViewModel, legacyBouncerDependencies.primaryBouncerToDreamingTransitionViewModel) && Intrinsics.areEqual(this.primaryBouncerToGoneTransitionViewModel, legacyBouncerDependencies.primaryBouncerToGoneTransitionViewModel) && Intrinsics.areEqual(this.glanceableHubToPrimaryBouncerTransitionViewModel, legacyBouncerDependencies.glanceableHubToPrimaryBouncerTransitionViewModel) && Intrinsics.areEqual(this.componentFactory, legacyBouncerDependencies.componentFactory) && Intrinsics.areEqual(this.messageAreaControllerFactory, legacyBouncerDependencies.messageAreaControllerFactory) && Intrinsics.areEqual(this.bouncerMessageInteractor, legacyBouncerDependencies.bouncerMessageInteractor) && Intrinsics.areEqual(this.bouncerLogger, legacyBouncerDependencies.bouncerLogger) && Intrinsics.areEqual(this.selectedUserInteractor, legacyBouncerDependencies.selectedUserInteractor);
    }

    public final BouncerLogger getBouncerLogger() {
        return this.bouncerLogger;
    }

    public final BouncerMessageInteractor getBouncerMessageInteractor() {
        return this.bouncerMessageInteractor;
    }

    public final KeyguardBouncerComponent.Factory getComponentFactory() {
        return this.componentFactory;
    }

    public final GlanceableHubToPrimaryBouncerTransitionViewModel getGlanceableHubToPrimaryBouncerTransitionViewModel() {
        return this.glanceableHubToPrimaryBouncerTransitionViewModel;
    }

    public final CoroutineDispatcher getMainDispatcher() {
        return this.mainDispatcher;
    }

    public final KeyguardMessageAreaController.Factory getMessageAreaControllerFactory() {
        return this.messageAreaControllerFactory;
    }

    public final PrimaryBouncerToDreamingTransitionViewModel getPrimaryBouncerToDreamingTransitionViewModel() {
        return this.primaryBouncerToDreamingTransitionViewModel;
    }

    public final PrimaryBouncerToGoneTransitionViewModel getPrimaryBouncerToGoneTransitionViewModel() {
        return this.primaryBouncerToGoneTransitionViewModel;
    }

    public final SelectedUserInteractor getSelectedUserInteractor() {
        return this.selectedUserInteractor;
    }

    public final KeyguardBouncerViewModel getViewModel() {
        return this.viewModel;
    }

    public final int hashCode() {
        return this.selectedUserInteractor.hashCode() + ((this.bouncerLogger.hashCode() + ((this.bouncerMessageInteractor.hashCode() + ((this.messageAreaControllerFactory.hashCode() + ((this.componentFactory.hashCode() + ((this.glanceableHubToPrimaryBouncerTransitionViewModel.hashCode() + ((this.primaryBouncerToGoneTransitionViewModel.hashCode() + ((this.primaryBouncerToDreamingTransitionViewModel.hashCode() + ((this.viewModel.hashCode() + (this.mainDispatcher.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public String toString() {
        return "LegacyBouncerDependencies(mainDispatcher=" + this.mainDispatcher + ", viewModel=" + this.viewModel + ", primaryBouncerToDreamingTransitionViewModel=" + this.primaryBouncerToDreamingTransitionViewModel + ", primaryBouncerToGoneTransitionViewModel=" + this.primaryBouncerToGoneTransitionViewModel + ", glanceableHubToPrimaryBouncerTransitionViewModel=" + this.glanceableHubToPrimaryBouncerTransitionViewModel + ", componentFactory=" + this.componentFactory + ", messageAreaControllerFactory=" + this.messageAreaControllerFactory + ", bouncerMessageInteractor=" + this.bouncerMessageInteractor + ", bouncerLogger=" + this.bouncerLogger + ", selectedUserInteractor=" + this.selectedUserInteractor + ")";
    }
}
