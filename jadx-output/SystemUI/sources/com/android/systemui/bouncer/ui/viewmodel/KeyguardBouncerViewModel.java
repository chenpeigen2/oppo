package com.android.systemui.bouncer.ui.viewmodel;

import androidx.lifecycle.ViewModel;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.ui.BouncerView;
import com.android.systemui.bouncer.ui.BouncerViewDelegate;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.securelockdevice.domain.interactor.SecureLockDeviceInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardBouncerViewModel extends ViewModel {
    private final Flow bouncerExpansionAmount;
    private final Flow bouncerShowMessage;
    private final PrimaryBouncerInteractor interactor;
    private final Flow isInteractable;
    private final Flow isReadyToDismissSecureLockDeviceOnUnlock;
    private final Flow isShowing;
    private final Flow isTransitionToGoneFinished;
    private final Flow keyguardAuthenticated;
    private final Flow keyguardPosition;
    private final StateFlow lastShownSecurityMode;
    private final Flow requiresPrimaryAuthForSecureLockDevice;
    private final Flow requiresStrongBiometricAuthForSecureLockDevice;
    private final Flow showConfirmBiometricAuthButton;
    private final Flow showTryAgainButton;
    private final Flow showingError;
    private final Flow startDisappearAnimation;
    private final Flow startingToHide;
    private final Flow updateResources;
    private final BouncerView view;

    public KeyguardBouncerViewModel(BouncerView bouncerView, PrimaryBouncerInteractor primaryBouncerInteractor, Lazy lazy, Lazy lazy2) {
        this.view = bouncerView;
        this.interactor = primaryBouncerInteractor;
        this.bouncerExpansionAmount = primaryBouncerInteractor.getPanelExpansionAmount();
        this.isInteractable = primaryBouncerInteractor.isInteractable();
        this.isShowing = primaryBouncerInteractor.isShowing();
        this.requiresPrimaryAuthForSecureLockDevice = ((SecureLockDeviceInteractor) lazy.get()).getRequiresPrimaryAuthForSecureLockDevice();
        this.requiresStrongBiometricAuthForSecureLockDevice = ((SecureLockDeviceInteractor) lazy.get()).getRequiresStrongBiometricAuthForSecureLockDevice();
        this.isTransitionToGoneFinished = ((KeyguardTransitionInteractor) lazy2.get()).isFinishedIn(Scenes.Gone, KeyguardState.GONE);
        this.lastShownSecurityMode = primaryBouncerInteractor.getLastShownSecurityMode();
        this.isReadyToDismissSecureLockDeviceOnUnlock = ((SecureLockDeviceInteractor) lazy.get()).isFullyUnlockedAndReadyToDismiss();
        this.showConfirmBiometricAuthButton = ((SecureLockDeviceInteractor) lazy.get()).getShowConfirmBiometricAuthButton();
        this.showingError = ((SecureLockDeviceInteractor) lazy.get()).getShowingError();
        this.showTryAgainButton = ((SecureLockDeviceInteractor) lazy.get()).getShowTryAgainButton();
        this.startingToHide = primaryBouncerInteractor.getStartingToHide();
        this.startDisappearAnimation = primaryBouncerInteractor.getStartingDisappearAnimation();
        this.keyguardPosition = primaryBouncerInteractor.getKeyguardPosition();
        this.updateResources = primaryBouncerInteractor.getResourceUpdateRequests();
        this.bouncerShowMessage = primaryBouncerInteractor.getShowMessage();
        this.keyguardAuthenticated = primaryBouncerInteractor.getKeyguardAuthenticatedBiometrics();
    }

    public final Flow getBouncerExpansionAmount() {
        return this.bouncerExpansionAmount;
    }

    public final Flow getBouncerShowMessage() {
        return this.bouncerShowMessage;
    }

    public final Flow getKeyguardAuthenticated() {
        return this.keyguardAuthenticated;
    }

    public final Flow getKeyguardPosition() {
        return this.keyguardPosition;
    }

    public final StateFlow getLastShownSecurityMode() {
        return this.lastShownSecurityMode;
    }

    public final Flow getRequiresPrimaryAuthForSecureLockDevice() {
        return this.requiresPrimaryAuthForSecureLockDevice;
    }

    public final Flow getRequiresStrongBiometricAuthForSecureLockDevice() {
        return this.requiresStrongBiometricAuthForSecureLockDevice;
    }

    public final Flow getShowConfirmBiometricAuthButton() {
        return this.showConfirmBiometricAuthButton;
    }

    public final Flow getShowTryAgainButton() {
        return this.showTryAgainButton;
    }

    public final Flow getShowingError() {
        return this.showingError;
    }

    public final Flow getStartDisappearAnimation() {
        return this.startDisappearAnimation;
    }

    public final Flow getStartingToHide() {
        return this.startingToHide;
    }

    public final Flow getUpdateResources() {
        return this.updateResources;
    }

    public final Flow isInteractable() {
        return this.isInteractable;
    }

    public final Flow isReadyToDismissSecureLockDeviceOnUnlock() {
        return this.isReadyToDismissSecureLockDeviceOnUnlock;
    }

    public final Flow isShowing() {
        return this.isShowing;
    }

    public final Flow isTransitionToGoneFinished() {
        return this.isTransitionToGoneFinished;
    }

    public final void notifyKeyguardAuthenticated() {
        this.interactor.notifyKeyguardAuthenticatedHandled();
    }

    public final void notifyUpdateResources() {
        this.interactor.notifyUpdatedResources();
    }

    public final Flow observeOnIsBackButtonEnabled(Function0 function0) {
        Flow flowIsBackButtonEnabled = this.interactor.isBackButtonEnabled();
        KeyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1 keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1 = new KeyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1();
        keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1.$this_unsafeTransform$inlined = flowIsBackButtonEnabled;
        keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1.$systemUiVisibility$inlined = function0;
        VarHandle.storeStoreFence();
        return keyguardBouncerViewModel$observeOnIsBackButtonEnabled$$inlined$map$1;
    }

    public final void onMessageShown() {
        this.interactor.onMessageShown();
    }

    public final void setBouncerViewDelegate(BouncerViewDelegate bouncerViewDelegate) {
        this.view.setDelegate(bouncerViewDelegate);
    }
}
