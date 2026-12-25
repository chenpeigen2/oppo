package com.android.systemui.bouncer.data.repository;

import android.annotation.SuppressLint;
import android.os.Build;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.keyguard.KeyguardSecurityModel;
import com.android.systemui.bouncer.shared.model.BouncerDismissActionModel;
import com.android.systemui.bouncer.shared.model.BouncerShowMessageModel;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class KeyguardBouncerRepositoryImpl implements KeyguardBouncerRepository {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardBouncerRepositoryImpl";
    private final MutableStateFlow _alternateBouncerVisible;
    private final MutableStateFlow _isBackButtonEnabled;
    private final MutableStateFlow _keyguardAuthenticatedBiometrics;
    private final MutableSharedFlow _keyguardAuthenticatedPrimaryAuth;
    private final MutableStateFlow _keyguardPosition;
    private final MutableStateFlow _lastShownSecurityMode;
    private final MutableStateFlow _panelExpansionAmount;
    private final MutableStateFlow _primaryBouncerScrimmed;
    private final MutableStateFlow _primaryBouncerShow;
    private final MutableStateFlow _primaryBouncerShowingSoon;
    private final MutableStateFlow _primaryBouncerStartingToHide;
    private final MutableStateFlow _resourceUpdateRequests;
    private final MutableStateFlow _showMessage;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow _userRequestedBouncerWhenAlreadyAuthenticated;
    private final StateFlow alternateBouncerVisible;
    private final CoroutineScope backgroundScope;
    private BouncerDismissActionModel bouncerDismissActionModel;
    private final TableLogBuffer buffer;
    private final SystemClock clock;
    private final StateFlow isBackButtonEnabled;
    private final StateFlow keyguardAuthenticatedBiometrics;
    private final Flow keyguardAuthenticatedPrimaryAuth;
    private final StateFlow keyguardPosition;
    private final Lazy keyguardUpdateMonitor;
    public long lastAlternateBouncerVisibleTime;
    private final StateFlow lastShownSecurityMode;
    private final StateFlow panelExpansionAmount;
    private final StateFlow primaryBouncerScrimmed;
    private final StateFlow primaryBouncerShow;
    private final StateFlow primaryBouncerShowingSoon;

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow primaryBouncerStartingDisappearAnimation;
    private final StateFlow primaryBouncerStartingToHide;
    private final StateFlow resourceUpdateRequests;
    private final StateFlow showMessage;
    private final Flow userRequestedBouncerWhenAlreadyAuthenticated;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    public KeyguardBouncerRepositoryImpl(SystemClock systemClock, CoroutineScope coroutineScope, TableLogBuffer tableLogBuffer, Lazy lazy) {
        this.clock = systemClock;
        this.backgroundScope = coroutineScope;
        this.buffer = tableLogBuffer;
        this.keyguardUpdateMonitor = lazy;
        Boolean bool = Boolean.FALSE;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerShow = MutableStateFlow;
        this.primaryBouncerShow = FlowKt.asStateFlow(MutableStateFlow);
        MutableStateFlow MutableStateFlow2 = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerShowingSoon = MutableStateFlow2;
        this.primaryBouncerShowingSoon = FlowKt.asStateFlow(MutableStateFlow2);
        MutableStateFlow MutableStateFlow3 = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerStartingToHide = MutableStateFlow3;
        this.primaryBouncerStartingToHide = FlowKt.asStateFlow(MutableStateFlow3);
        this.primaryBouncerStartingDisappearAnimation = SharedFlowKt.MutableSharedFlow$default(1, 2, null, 4);
        MutableStateFlow MutableStateFlow4 = StateFlowKt.MutableStateFlow(bool);
        this._primaryBouncerScrimmed = MutableStateFlow4;
        this.primaryBouncerScrimmed = FlowKt.asStateFlow(MutableStateFlow4);
        MutableStateFlow MutableStateFlow5 = StateFlowKt.MutableStateFlow(Float.valueOf(1.0f));
        this._panelExpansionAmount = MutableStateFlow5;
        this.panelExpansionAmount = FlowKt.asStateFlow(MutableStateFlow5);
        MutableStateFlow MutableStateFlow6 = StateFlowKt.MutableStateFlow(null);
        this._keyguardPosition = MutableStateFlow6;
        this.keyguardPosition = FlowKt.asStateFlow(MutableStateFlow6);
        MutableStateFlow MutableStateFlow7 = StateFlowKt.MutableStateFlow(null);
        this._isBackButtonEnabled = MutableStateFlow7;
        this.isBackButtonEnabled = FlowKt.asStateFlow(MutableStateFlow7);
        MutableStateFlow MutableStateFlow8 = StateFlowKt.MutableStateFlow(null);
        this._keyguardAuthenticatedBiometrics = MutableStateFlow8;
        this.keyguardAuthenticatedBiometrics = FlowKt.asStateFlow(MutableStateFlow8);
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._keyguardAuthenticatedPrimaryAuth = mutableSharedFlowMutableSharedFlow$default;
        this.keyguardAuthenticatedPrimaryAuth = FlowExtKt.asSharedFlowTraced(mutableSharedFlowMutableSharedFlow$default, "keyguardAuthenticatedPrimaryAuth");
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default2 = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this._userRequestedBouncerWhenAlreadyAuthenticated = mutableSharedFlowMutableSharedFlow$default2;
        this.userRequestedBouncerWhenAlreadyAuthenticated = FlowExtKt.asSharedFlowTraced(mutableSharedFlowMutableSharedFlow$default2, "userRequestedBouncerWhenAlreadyAuthenticated");
        MutableStateFlow MutableStateFlow9 = StateFlowKt.MutableStateFlow(null);
        this._showMessage = MutableStateFlow9;
        this.showMessage = FlowKt.asStateFlow(MutableStateFlow9);
        MutableStateFlow MutableStateFlow10 = StateFlowKt.MutableStateFlow(KeyguardSecurityModel.SecurityMode.Invalid);
        this._lastShownSecurityMode = MutableStateFlow10;
        this.lastShownSecurityMode = FlowKt.asStateFlow(MutableStateFlow10);
        MutableStateFlow MutableStateFlow11 = StateFlowKt.MutableStateFlow(bool);
        this._resourceUpdateRequests = MutableStateFlow11;
        this.resourceUpdateRequests = FlowKt.asStateFlow(MutableStateFlow11);
        MutableStateFlow MutableStateFlow12 = StateFlowKt.MutableStateFlow(bool);
        this._alternateBouncerVisible = MutableStateFlow12;
        this.alternateBouncerVisible = FlowKt.asStateFlow(MutableStateFlow12);
        this.lastAlternateBouncerVisibleTime = -1L;
        if (Build.IS_DEBUGGABLE) {
            FlowKt.launchIn(FlowKt.onEach(DiffableExtensionsKt.logDiffsForTable((Flow) getPrimaryBouncerShow(), tableLogBuffer, "", "PrimaryBouncerShow", false), new KeyguardBouncerRepositoryImpl$setUpLogging$1(2, null)), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) getPrimaryBouncerShowingSoon(), tableLogBuffer, "", "PrimaryBouncerShowingSoon", false), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) getPrimaryBouncerStartingToHide(), tableLogBuffer, "", "PrimaryBouncerStartingToHide", false), coroutineScope);
            MutableSharedFlow primaryBouncerStartingDisappearAnimation = getPrimaryBouncerStartingDisappearAnimation();
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1(0);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1.$this_unsafeTransform$inlined = primaryBouncerStartingDisappearAnimation;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1, tableLogBuffer, "", "PrimaryBouncerStartingDisappearAnimation", false), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) getPrimaryBouncerScrimmed(), tableLogBuffer, "", "PrimaryBouncerScrimmed", false), coroutineScope);
            StateFlow panelExpansionAmount = getPanelExpansionAmount();
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2(0);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2.$this_unsafeTransform$inlined = panelExpansionAmount;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2, tableLogBuffer, "", "PanelExpansionAmountMillis", -1), coroutineScope);
            Flow flowFilterNotNull = FlowKt.filterNotNull(getKeyguardPosition());
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$12 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$1(1);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$12.$this_unsafeTransform$inlined = flowFilterNotNull;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$12, tableLogBuffer, "", "KeyguardPosition", -1), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(FlowKt.filterNotNull(isBackButtonEnabled()), tableLogBuffer, "", "IsBackButtonEnabled", false), coroutineScope);
            StateFlow showMessage = getShowMessage();
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$22 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2(1);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$22.$this_unsafeTransform$inlined = showMessage;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$22, tableLogBuffer, "", "ShowMessage", (String) null), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) getResourceUpdateRequests(), tableLogBuffer, "", "ResourceUpdateRequests", false), coroutineScope);
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable((Flow) getAlternateBouncerVisible(), tableLogBuffer, "", "AlternateBouncerVisible", false), coroutineScope);
            StateFlow lastShownSecurityMode = getLastShownSecurityMode();
            KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2 keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$23 = new KeyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$2(2);
            keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$23.$this_unsafeTransform$inlined = lastShownSecurityMode;
            VarHandle.storeStoreFence();
            FlowKt.launchIn(DiffableExtensionsKt.logDiffsForTable(keyguardBouncerRepositoryImpl$setUpLogging$$inlined$map$23, tableLogBuffer, "", "lastShownSecurityMode", (String) null), coroutineScope);
        }
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getAlternateBouncerVisible() {
        return this.alternateBouncerVisible;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public BouncerDismissActionModel getBouncerDismissActionModel() {
        return this.bouncerDismissActionModel;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getKeyguardAuthenticatedBiometrics() {
        return this.keyguardAuthenticatedBiometrics;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public Flow getKeyguardAuthenticatedPrimaryAuth() {
        return this.keyguardAuthenticatedPrimaryAuth;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getKeyguardPosition() {
        return this.keyguardPosition;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public long getLastAlternateBouncerVisibleTime() {
        return this.lastAlternateBouncerVisibleTime;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getLastShownSecurityMode() {
        return this.lastShownSecurityMode;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getPanelExpansionAmount() {
        return this.panelExpansionAmount;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getPrimaryBouncerScrimmed() {
        return this.primaryBouncerScrimmed;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getPrimaryBouncerShow() {
        return this.primaryBouncerShow;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getPrimaryBouncerShowingSoon() {
        return this.primaryBouncerShowingSoon;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public MutableSharedFlow getPrimaryBouncerStartingDisappearAnimation() {
        return this.primaryBouncerStartingDisappearAnimation;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getPrimaryBouncerStartingToHide() {
        return this.primaryBouncerStartingToHide;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getResourceUpdateRequests() {
        return this.resourceUpdateRequests;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow getShowMessage() {
        return this.showMessage;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public Flow getUserRequestedBouncerWhenAlreadyAuthenticated() {
        return this.userRequestedBouncerWhenAlreadyAuthenticated;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public StateFlow isBackButtonEnabled() {
        return this.isBackButtonEnabled;
    }

    public final boolean isPrimaryBouncerStartingDisappearAnimation() {
        List replayCache = getPrimaryBouncerStartingDisappearAnimation().getReplayCache();
        return (replayCache.isEmpty() || CollectionsKt___CollectionsKt.last(replayCache) == null) ? false : true;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setAlternateVisible(boolean z) {
        if (z && !((Boolean) this._alternateBouncerVisible.getValue()).booleanValue()) {
            ((SystemClockImpl) this.clock).getClass();
            setLastAlternateBouncerVisibleTime(android.os.SystemClock.uptimeMillis());
        } else if (!z) {
            setLastAlternateBouncerVisibleTime(-1L);
        }
        this._alternateBouncerVisible.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setBouncerDismissActionModel(BouncerDismissActionModel bouncerDismissActionModel) {
        this.bouncerDismissActionModel = bouncerDismissActionModel;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setIsBackButtonEnabled(boolean z) {
        this._isBackButtonEnabled.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setKeyguardAuthenticatedBiometrics(Boolean bool) {
        this._keyguardAuthenticatedBiometrics.setValue(bool);
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public Object setKeyguardAuthenticatedPrimaryAuth(int i, Continuation continuation) {
        Object objEmit = this._keyguardAuthenticatedPrimaryAuth.emit(Boxing.boxInt(i), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setKeyguardPosition(float f) {
        this._keyguardPosition.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setLastAlternateBouncerVisibleTime(long j) {
        this.lastAlternateBouncerVisibleTime = j;
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setLastShownSecurityMode(KeyguardSecurityModel.SecurityMode securityMode) {
        this._lastShownSecurityMode.setValue(securityMode);
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setPanelExpansion(float f) {
        this._panelExpansionAmount.setValue(Float.valueOf(f));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setPrimaryScrimmed(boolean z) {
        this._primaryBouncerScrimmed.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setPrimaryShow(boolean z) {
        this._primaryBouncerShow.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setPrimaryShowingSoon(boolean z) {
        this._primaryBouncerShowingSoon.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setPrimaryStartDisappearAnimation(Runnable runnable) {
        getPrimaryBouncerStartingDisappearAnimation().tryEmit(runnable);
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setPrimaryStartingToHide(boolean z) {
        this._primaryBouncerStartingToHide.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setResourceUpdateRequests(boolean z) {
        this._resourceUpdateRequests.setValue(Boolean.valueOf(z));
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public void setShowMessage(BouncerShowMessageModel bouncerShowMessageModel) {
        this._showMessage.setValue(bouncerShowMessageModel);
    }

    @Override // com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository
    public Object setUserRequestedBouncerWhenAlreadyAuthenticated(int i, Continuation continuation) {
        Object objEmit = this._userRequestedBouncerWhenAlreadyAuthenticated.emit(Boxing.boxInt(i), continuation);
        return objEmit == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objEmit : Unit.INSTANCE;
    }
}
