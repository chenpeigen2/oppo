package com.android.systemui.doze;

import android.hardware.display.AmbientDisplayConfiguration;
import android.text.TextUtils;
import com.android.systemui.doze.DozeHost;
import com.android.systemui.doze.DozeMachine;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.BiometricUnlockController;
import com.android.systemui.statusbar.phone.DozeServiceHost;
import com.android.systemui.statusbar.policy.BatteryControllerImpl;
import com.android.systemui.statusbar.policy.DeviceProvisionedControllerImpl;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class DozeSuppressor implements DozeMachine.Part {
    public final Lazy mBiometricUnlockControllerLazy;
    public final AmbientDisplayConfiguration mConfig;
    public final DozeHost mDozeHost;
    public final DozeLog mDozeLog;
    public final AnonymousClass1 mHostCallback;
    public DozeMachine mMachine;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.doze.DozeSuppressor$1, reason: invalid class name */
    public final class AnonymousClass1 implements DozeHost.Callback {
        public /* synthetic */ DozeSuppressor this$0;

        @Override // com.android.systemui.doze.DozeHost.Callback
        public final void onAlwaysOnSuppressedChanged(boolean z) {
            DozeSuppressor dozeSuppressor = this.this$0;
            DozeMachine.State state = (!dozeSuppressor.mConfig.alwaysOnEnabled(dozeSuppressor.mUserTracker.getUserId()) || z) ? DozeMachine.State.DOZE : DozeMachine.State.DOZE_AOD;
            dozeSuppressor.mDozeLog.mLogger.logAlwaysOnSuppressedChange(z, state);
            dozeSuppressor.mMachine.requestState(state);
        }

        @Override // com.android.systemui.doze.DozeHost.Callback
        public final void onPowerSaveChanged() {
            DozeSuppressor dozeSuppressor = this.this$0;
            DozeHost dozeHost = dozeSuppressor.mDozeHost;
            boolean z = ((BatteryControllerImpl) ((DozeServiceHost) dozeHost).mBatteryController).mAodPowerSave;
            DozeMachine.State state = DozeMachine.State.DOZE;
            if (!z) {
                state = (dozeSuppressor.mMachine.getState() == state && dozeSuppressor.mConfig.alwaysOnEnabled(dozeSuppressor.mUserTracker.getUserId())) ? DozeMachine.State.DOZE_AOD : null;
            }
            if (state != null) {
                dozeSuppressor.mDozeLog.mLogger.logPowerSaveChanged(((BatteryControllerImpl) ((DozeServiceHost) dozeHost).mBatteryController).mAodPowerSave, state);
                dozeSuppressor.mMachine.requestState(state);
            }
        }
    }

    public DozeSuppressor(DozeHost dozeHost, AmbientDisplayConfiguration ambientDisplayConfiguration, DozeLog dozeLog, Lazy lazy, UserTracker userTracker) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mHostCallback = anonymousClass1;
        this.mDozeHost = dozeHost;
        this.mConfig = ambientDisplayConfiguration;
        this.mDozeLog = dozeLog;
        this.mBiometricUnlockControllerLazy = lazy;
        this.mUserTracker = userTracker;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public void setDozeMachine(DozeMachine dozeMachine) {
        this.mMachine = dozeMachine;
    }

    @Override // com.android.systemui.doze.DozeMachine.Part
    public final void transitionTo(DozeMachine.State state, DozeMachine.State state2) {
        String str;
        int iOrdinal = state2.ordinal();
        AnonymousClass1 anonymousClass1 = this.mHostCallback;
        DozeHost dozeHost = this.mDozeHost;
        if (iOrdinal != 1) {
            if (iOrdinal != 11) {
                return;
            }
            DozeServiceHost dozeServiceHost = (DozeServiceHost) dozeHost;
            dozeServiceHost.getClass();
            Assert.isMainThread();
            dozeServiceHost.mCallbacks.remove(anonymousClass1);
            return;
        }
        DozeServiceHost dozeServiceHost2 = (DozeServiceHost) dozeHost;
        dozeServiceHost2.getClass();
        Assert.isMainThread();
        dozeServiceHost2.mCallbacks.addIfAbsent(anonymousClass1);
        DeviceProvisionedControllerImpl deviceProvisionedControllerImpl = (DeviceProvisionedControllerImpl) dozeServiceHost2.mDeviceProvisionedController;
        if (deviceProvisionedControllerImpl.isDeviceProvisioned() && deviceProvisionedControllerImpl.isCurrentUserSetup()) {
            BiometricUnlockController biometricUnlockController = (BiometricUnlockController) this.mBiometricUnlockControllerLazy.get();
            str = (biometricUnlockController.mPendingAuthenticated != null && biometricUnlockController.mUpdateMonitor.isUnlockingWithBiometricAllowed() && biometricUnlockController.mPendingAuthenticated.userId == ((SelectedUserInteractor) biometricUnlockController.mSelectedUserInteractor.get()).getSelectedUserId()) ? "has_pending_auth" : null;
        } else {
            str = "device_unprovisioned";
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.mDozeLog.mLogger.logImmediatelyEndDoze(str);
        this.mMachine.requestState(DozeMachine.State.FINISH);
    }
}
