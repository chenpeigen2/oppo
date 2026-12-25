package com.android.systemui.bouncer.ui.binder;

import android.view.ViewGroup;
import com.android.keyguard.KeyguardMessageAreaController;
import com.android.keyguard.dagger.KeyguardBouncerComponent;
import com.android.systemui.biometrics.plugins.AuthContextPlugins;
import com.android.systemui.bouncer.domain.interactor.BouncerMessageInteractor;
import com.android.systemui.bouncer.ui.viewmodel.KeyguardBouncerViewModel;
import com.android.systemui.keyguard.ui.viewmodel.GlanceableHubToPrimaryBouncerTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToDreamingTransitionViewModel;
import com.android.systemui.keyguard.ui.viewmodel.PrimaryBouncerToGoneTransitionViewModel;
import com.android.systemui.log.BouncerLogger;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import dagger.Lazy;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.util.Optional;
import kotlinx.coroutines.CoroutineDispatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class BouncerViewBinder {
    private final Optional<AuthContextPlugins> contextPlugins;
    private final Lazy legacyBouncerDependencies;

    public BouncerViewBinder(Lazy lazy, Optional<AuthContextPlugins> optional) {
        this.legacyBouncerDependencies = lazy;
        this.contextPlugins = optional;
    }

    public final void bind(ViewGroup viewGroup) {
        LegacyBouncerDependencies legacyBouncerDependencies = (LegacyBouncerDependencies) this.legacyBouncerDependencies.get();
        CoroutineDispatcher mainDispatcher = legacyBouncerDependencies.getMainDispatcher();
        KeyguardBouncerViewModel viewModel = legacyBouncerDependencies.getViewModel();
        PrimaryBouncerToDreamingTransitionViewModel primaryBouncerToDreamingTransitionViewModel = legacyBouncerDependencies.getPrimaryBouncerToDreamingTransitionViewModel();
        PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel = legacyBouncerDependencies.getPrimaryBouncerToGoneTransitionViewModel();
        GlanceableHubToPrimaryBouncerTransitionViewModel glanceableHubToPrimaryBouncerTransitionViewModel = legacyBouncerDependencies.getGlanceableHubToPrimaryBouncerTransitionViewModel();
        KeyguardBouncerComponent.Factory componentFactory = legacyBouncerDependencies.getComponentFactory();
        KeyguardMessageAreaController.Factory messageAreaControllerFactory = legacyBouncerDependencies.getMessageAreaControllerFactory();
        BouncerMessageInteractor bouncerMessageInteractor = legacyBouncerDependencies.getBouncerMessageInteractor();
        BouncerLogger bouncerLogger = legacyBouncerDependencies.getBouncerLogger();
        SelectedUserInteractor selectedUserInteractor = legacyBouncerDependencies.getSelectedUserInteractor();
        if (this.contextPlugins.orElse(null) == null) {
            KeyguardBouncerViewBinder.bind(mainDispatcher, viewGroup, viewModel, primaryBouncerToDreamingTransitionViewModel, primaryBouncerToGoneTransitionViewModel, glanceableHubToPrimaryBouncerTransitionViewModel, componentFactory, messageAreaControllerFactory, bouncerMessageInteractor, bouncerLogger, selectedUserInteractor, null);
        } else {
            Status$$ExternalSyntheticBUOutline0.m();
        }
    }
}
