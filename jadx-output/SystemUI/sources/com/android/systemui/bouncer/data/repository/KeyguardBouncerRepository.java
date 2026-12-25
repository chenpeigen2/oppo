package com.android.systemui.bouncer.data.repository;

import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.bouncer.shared.model.BouncerDismissActionModel;
import com.android.systemui.bouncer.shared.model.BouncerShowMessageModel;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface KeyguardBouncerRepository {
    StateFlow getAlternateBouncerVisible();

    BouncerDismissActionModel getBouncerDismissActionModel();

    StateFlow getKeyguardAuthenticatedBiometrics();

    Flow getKeyguardAuthenticatedPrimaryAuth();

    StateFlow getKeyguardPosition();

    long getLastAlternateBouncerVisibleTime();

    StateFlow getLastShownSecurityMode();

    StateFlow getPanelExpansionAmount();

    StateFlow getPrimaryBouncerScrimmed();

    StateFlow getPrimaryBouncerShow();

    StateFlow getPrimaryBouncerShowingSoon();

    MutableSharedFlow getPrimaryBouncerStartingDisappearAnimation();

    StateFlow getPrimaryBouncerStartingToHide();

    StateFlow getResourceUpdateRequests();

    StateFlow getShowMessage();

    Flow getUserRequestedBouncerWhenAlreadyAuthenticated();

    StateFlow isBackButtonEnabled();

    void setAlternateVisible(boolean z);

    void setBouncerDismissActionModel(BouncerDismissActionModel bouncerDismissActionModel);

    void setIsBackButtonEnabled(boolean z);

    void setKeyguardAuthenticatedBiometrics(Boolean bool);

    Object setKeyguardAuthenticatedPrimaryAuth(int i, Continuation continuation);

    void setKeyguardPosition(float f);

    void setLastAlternateBouncerVisibleTime(long j);

    void setLastShownSecurityMode(KeyguardSecurityModel.SecurityMode securityMode);

    void setPanelExpansion(float f);

    void setPrimaryScrimmed(boolean z);

    void setPrimaryShow(boolean z);

    void setPrimaryShowingSoon(boolean z);

    void setPrimaryStartDisappearAnimation(Runnable runnable);

    void setPrimaryStartingToHide(boolean z);

    void setResourceUpdateRequests(boolean z);

    void setShowMessage(BouncerShowMessageModel bouncerShowMessageModel);

    Object setUserRequestedBouncerWhenAlreadyAuthenticated(int i, Continuation continuation);
}
