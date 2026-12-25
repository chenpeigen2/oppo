package com.oplus.systemui.biometrics.finger;

import android.content.Context;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprintManager;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import com.android.internal.app.AssistUtils;
import com.android.internal.app.IVoiceInteractionSessionListener;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.phone.StatusBarKeyguardViewManager;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.sidefps.OtherFpControl;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpControl;
import com.oplus.systemui.keyguard.OplusKeyguardBottomAreaController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class KeyguardFpUnlockHelper {
    public static final Companion Companion = new Companion();
    private static final String FINGERPRINT_SIDE_FP_SCREEN_OFF_CANCEL_REASON = "FINGERPRINT_SIDE_FP_SCREEN_OFF_CANCEL";
    private static final String TAG = "FpUnlockHelper";
    private final AssistUtils assistUtils;
    private final OplusKeyguardBottomAreaController.BottomAreaExpansionListener bottomAreaExpansionListener;
    private final Context context;
    public boolean exeDismiss;
    private final FingerSwitchHelper.FingerSwitchChangeCallback fingerSwitchChangeCallback;
    private FingerSwitchHelper fingerSwitchHelper;
    private final FingerprintManager fingerprintManager;
    private BaseFpControl fpControl;
    public boolean hasInit;
    public boolean isAffordanceSwiping;
    public boolean isHasResetPwd;
    public boolean isQsExpanded;
    public boolean isShowMagazine;
    public boolean isVoiceSessionWindowVisible;
    private final Lazy keyguardStateControllerLazy;
    private final Lazy keyguardUpdateMonitorLazy;
    private final OplusBiometricAuthController oplusBiometricAuthController;
    private final Lazy oplusKeyguardBottomAreaControllerLazy;
    private final ScreenLifecycle screenLifecycle;
    private final ScreenLifecycle.Observer screenObserver;
    private final StatusBarStateController.StateListener stateListener;
    private final Lazy statusBarKeyguardViewManagerLazy;
    public int statusBarState;
    private final StatusBarStateController statusBarStateController;
    private final KeyguardUpdateMonitorCallback updateMonitorCallback;
    private final StatusBarKeyguardViewManager.KeyguardViewManagerCallback viewManagerCallback;
    private final WakefulnessLifecycle wakefulnessLifecycle;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper$cancelFingerprint$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ KeyguardFpUnlockHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).updateFingerprintListeningState(1);
                    break;
                default:
                    ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).updateFingerprintListeningState(2);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper$restartFingerprint$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20201 implements Runnable {
        public /* synthetic */ String $reason;
        public /* synthetic */ KeyguardFpUnlockHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("restartFingerprint for reason : ", this.$reason, KeyguardFpUnlockHelper.TAG);
            ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).stopListeningForFingerprint();
            ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).startListeningForFingerprint(false);
            ((KeyguardUpdateMonitor) this.this$0.keyguardUpdateMonitorLazy.get()).startListeningForFingerprint(false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper$sendFingerprintCmd$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC20211 implements Runnable {
        public /* synthetic */ int $cmdId;
        public /* synthetic */ byte[] $inbuf;
        public /* synthetic */ int $sensorId;
        public /* synthetic */ KeyguardFpUnlockHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            OplusFingerprintManager oplusFingerprintManager;
            byte[] bArr = this.$inbuf;
            if (bArr != null) {
                KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
                int i = this.$sensorId;
                int i2 = this.$cmdId;
                BaseFpControl baseFpControl = keyguardFpUnlockHelper.fpControl;
                if (baseFpControl == null || (oplusFingerprintManager = baseFpControl.getOplusFingerprintManager()) == null) {
                    return;
                }
                oplusFingerprintManager.sendFingerprintCmd(i, i2, bArr);
            }
        }
    }

    public KeyguardFpUnlockHelper(Context context, ScreenLifecycle screenLifecycle, WakefulnessLifecycle wakefulnessLifecycle, Lazy lazy, Lazy lazy2, FingerprintManager fingerprintManager, Lazy lazy3, StatusBarStateController statusBarStateController, OplusBiometricAuthController oplusBiometricAuthController, Lazy lazy4, AssistUtils assistUtils) {
        this.context = context;
        this.screenLifecycle = screenLifecycle;
        this.wakefulnessLifecycle = wakefulnessLifecycle;
        this.keyguardUpdateMonitorLazy = lazy;
        this.statusBarKeyguardViewManagerLazy = lazy2;
        this.fingerprintManager = fingerprintManager;
        this.keyguardStateControllerLazy = lazy3;
        this.statusBarStateController = statusBarStateController;
        this.oplusBiometricAuthController = oplusBiometricAuthController;
        this.oplusKeyguardBottomAreaControllerLazy = lazy4;
        this.assistUtils = assistUtils;
        this.statusBarState = 1;
        KeyguardFpUnlockHelper$wakefulnessObserver$1 keyguardFpUnlockHelper$wakefulnessObserver$1 = new KeyguardFpUnlockHelper$wakefulnessObserver$1();
        keyguardFpUnlockHelper$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = keyguardFpUnlockHelper$wakefulnessObserver$1;
        KeyguardFpUnlockHelper$screenObserver$1 keyguardFpUnlockHelper$screenObserver$1 = new KeyguardFpUnlockHelper$screenObserver$1();
        keyguardFpUnlockHelper$screenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.screenObserver = keyguardFpUnlockHelper$screenObserver$1;
        KeyguardFpUnlockHelper$updateMonitorCallback$1 keyguardFpUnlockHelper$updateMonitorCallback$1 = new KeyguardFpUnlockHelper$updateMonitorCallback$1();
        keyguardFpUnlockHelper$updateMonitorCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.updateMonitorCallback = keyguardFpUnlockHelper$updateMonitorCallback$1;
        KeyguardFpUnlockHelper$viewManagerCallback$1 keyguardFpUnlockHelper$viewManagerCallback$1 = new KeyguardFpUnlockHelper$viewManagerCallback$1();
        keyguardFpUnlockHelper$viewManagerCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.viewManagerCallback = keyguardFpUnlockHelper$viewManagerCallback$1;
        KeyguardFpUnlockHelper$fingerSwitchChangeCallback$1 keyguardFpUnlockHelper$fingerSwitchChangeCallback$1 = new KeyguardFpUnlockHelper$fingerSwitchChangeCallback$1();
        keyguardFpUnlockHelper$fingerSwitchChangeCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.fingerSwitchChangeCallback = keyguardFpUnlockHelper$fingerSwitchChangeCallback$1;
        KeyguardFpUnlockHelper$stateListener$1 keyguardFpUnlockHelper$stateListener$1 = new KeyguardFpUnlockHelper$stateListener$1();
        keyguardFpUnlockHelper$stateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.stateListener = keyguardFpUnlockHelper$stateListener$1;
        KeyguardFpUnlockHelper$bottomAreaExpansionListener$1 keyguardFpUnlockHelper$bottomAreaExpansionListener$1 = new KeyguardFpUnlockHelper$bottomAreaExpansionListener$1();
        keyguardFpUnlockHelper$bottomAreaExpansionListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.bottomAreaExpansionListener = keyguardFpUnlockHelper$bottomAreaExpansionListener$1;
        this.statusBarState = statusBarStateController.getState();
        statusBarStateController.addCallback(keyguardFpUnlockHelper$stateListener$1);
        this.fingerSwitchHelper = FingerSwitchHelper.Companion.getInstance(context);
        assistUtils.registerVoiceInteractionSessionListener(new IVoiceInteractionSessionListener.Stub() { // from class: com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper$registerVoiceInteractionSessionListener$1
            public void onSetInvocationEffectEnabled(boolean z) {
            }

            public void onSetUiHints(Bundle bundle) {
            }

            public void onVoiceSessionHidden() {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", "FpUnlockHelper-->onVoiceSessionHidden");
                }
                KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
                if (keyguardFpUnlockHelper.isVoiceSessionWindowVisible) {
                    keyguardFpUnlockHelper.isVoiceSessionWindowVisible = false;
                    keyguardFpUnlockHelper.updateFingerprintListeningState();
                }
            }

            public void onVoiceSessionShown() {
            }

            public void onVoiceSessionWindowVisibilityChanged(boolean z) {
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("onVoiceSessionWindowVisibilityChanged visible:", "FpUnlockHelper-->", "SystemUi--Keyguard", z);
                }
                KeyguardFpUnlockHelper keyguardFpUnlockHelper = this.this$0;
                if (keyguardFpUnlockHelper.isVoiceSessionWindowVisible != z) {
                    keyguardFpUnlockHelper.isVoiceSessionWindowVisible = z;
                    keyguardFpUnlockHelper.updateFingerprintListeningState();
                }
            }
        });
    }

    public final void aodConfigChanged() {
        BaseFpControl baseFpControl = this.fpControl;
        if (baseFpControl != null) {
            baseFpControl.registerSensorForAod(false);
        }
    }

    public final void cancelFingerprint(String str) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
        KgdLogUtil.i(TAG, "cancelFingerprint for reason : " + str);
    }

    public final void checkFeatureAndInit() {
        KeyguardFpUnlockHelper keyguardFpUnlockHelper;
        KeyguardFeatureOption.INSTANCE.getClass();
        if (!KeyguardFeatureOption.isSupportFpUnlock()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpUnlockHelper-->not support finger unlock!");
                return;
            }
            return;
        }
        synchronized (this) {
            if (this.hasInit) {
                return;
            }
            this.hasInit = true;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "FpUnlockHelper-->FpUnlockHelper, init");
            }
            boolean zIsSupportUdfps = KeyguardFeatureOption.isSupportUdfps();
            Context context = this.context;
            FingerprintManager fingerprintManager = this.fingerprintManager;
            if (zIsSupportUdfps) {
                keyguardFpUnlockHelper = this;
                keyguardFpUnlockHelper.fpControl = new OnScreenFpControl(context, fingerprintManager, keyguardFpUnlockHelper, (KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get(), (KeyguardStateController) this.keyguardStateControllerLazy.get(), this.oplusBiometricAuthController);
            } else {
                keyguardFpUnlockHelper = this;
                keyguardFpUnlockHelper.fpControl = new OtherFpControl(context, fingerprintManager, keyguardFpUnlockHelper, (KeyguardUpdateMonitor) keyguardFpUnlockHelper.keyguardUpdateMonitorLazy.get(), (KeyguardStateController) keyguardFpUnlockHelper.keyguardStateControllerLazy.get(), keyguardFpUnlockHelper.oplusBiometricAuthController);
            }
            FingerSwitchHelper fingerSwitchHelper = keyguardFpUnlockHelper.fingerSwitchHelper;
            if (fingerSwitchHelper != null && fingerSwitchHelper.isFingerprintUnlockEnable()) {
                keyguardFpUnlockHelper.registerLifecycle();
            }
            ((StatusBarKeyguardViewManager) keyguardFpUnlockHelper.statusBarKeyguardViewManagerLazy.get()).addCallback(keyguardFpUnlockHelper.viewManagerCallback);
            ((KeyguardUpdateMonitor) keyguardFpUnlockHelper.keyguardUpdateMonitorLazy.get()).registerCallback(keyguardFpUnlockHelper.updateMonitorCallback);
            FingerSwitchHelper fingerSwitchHelper2 = keyguardFpUnlockHelper.fingerSwitchHelper;
            if (fingerSwitchHelper2 != null) {
                fingerSwitchHelper2.addCallback(keyguardFpUnlockHelper.fingerSwitchChangeCallback);
            }
            ((OplusKeyguardBottomAreaController) keyguardFpUnlockHelper.oplusKeyguardBottomAreaControllerLazy.get()).addBottomAreaExpansionListener(keyguardFpUnlockHelper.bottomAreaExpansionListener);
        }
    }

    public final int getFpFailedAttempts() {
        BaseFpControl baseFpControl = this.fpControl;
        if (baseFpControl == null || baseFpControl == null) {
            return 0;
        }
        return baseFpControl.getFpFailedAttempts();
    }

    public final long getFpLockoutAttemptDeadline() {
        BaseFpControl baseFpControl = this.fpControl;
        if (baseFpControl == null || baseFpControl == null) {
            return 0L;
        }
        return baseFpControl.getFpLockoutAttemptDeadline();
    }

    public final boolean isFpClientStop() {
        BaseFpControl baseFpControl = this.fpControl;
        return baseFpControl != null && baseFpControl.isFpClientStop();
    }

    public final boolean isGlobalActionsVisible() {
        return ((StatusBarKeyguardViewManager) this.statusBarKeyguardViewManagerLazy.get()).mGlobalActionsVisible;
    }

    public final boolean isHandleFingerprintSideFpError(int i) {
        KeyguardFeatureOption.INSTANCE.getClass();
        if ((KeyguardFeatureOption.isSupportSidefps() || KeyguardFeatureOption.isSupportBackTouchFingerprint()) && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isFingerprintDetectionRunning()) {
            return i == 1001 || i == 1002;
        }
        return false;
    }

    public final void notifyHideFp() {
        OplusBiometricAuthController oplusBiometricAuthController = this.oplusBiometricAuthController;
        oplusBiometricAuthController.getClass();
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            OplusBiometricAuthController.RunnableC20151 runnableC20151 = new OplusBiometricAuthController.RunnableC20151(1);
            runnableC20151.this$0 = oplusBiometricAuthController;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20151);
        }
    }

    public final void notifyShowFp() {
        OplusBiometricAuthController oplusBiometricAuthController = this.oplusBiometricAuthController;
        oplusBiometricAuthController.getClass();
        Handler opticalUiUpdateHandler = KeyguardFingerprintUtils.INSTANCE.getOpticalUiUpdateHandler();
        if (opticalUiUpdateHandler != null) {
            OplusBiometricAuthController.RunnableC20151 runnableC20151 = new OplusBiometricAuthController.RunnableC20151(2);
            runnableC20151.this$0 = oplusBiometricAuthController;
            VarHandle.storeStoreFence();
            opticalUiUpdateHandler.post(runnableC20151);
        }
    }

    public final void notifyTouchForSideFp(boolean z) {
        KeyguardUpdateMonitor keyguardUpdateMonitor = (KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get();
        KeyguardUpdateMonitor.AnonymousClass13 anonymousClass13 = keyguardUpdateMonitor.mHandler;
        KeyguardUpdateMonitor.AnonymousClass21 anonymousClass21 = new KeyguardUpdateMonitor.AnonymousClass21(1);
        anonymousClass21.this$0 = keyguardUpdateMonitor;
        anonymousClass21.val$superPowerSave = z;
        VarHandle.storeStoreFence();
        anonymousClass13.post(anonymousClass21);
    }

    public final void onFpTouch(boolean z) {
        BaseFpControl baseFpControl = this.fpControl;
        if (baseFpControl != null) {
            baseFpControl.onFpTouch(z);
        }
    }

    public final void registerLifecycle() {
        synchronized (this) {
        }
        this.wakefulnessLifecycle.addObserver(this.wakefulnessObserver);
        this.screenLifecycle.addObserver(this.screenObserver);
    }

    public final void restartFingerprint(String str) {
        RunnableC20201 runnableC20201 = new RunnableC20201();
        runnableC20201.$reason = str;
        runnableC20201.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(runnableC20201);
    }

    public final void sendFingerprintCmd(int i, int i2, byte[] bArr) {
        RunnableC20211 runnableC20211 = new RunnableC20211();
        runnableC20211.$inbuf = bArr;
        runnableC20211.this$0 = this;
        runnableC20211.$sensorId = i;
        runnableC20211.$cmdId = i2;
        VarHandle.storeStoreFence();
        KeyguardFingerprintUtils.runOnWorkThread(runnableC20211);
    }

    public final void setExeDismiss(boolean z) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FpUnlockHelper-->".concat("setExeDismiss(" + z + ")"));
        }
        this.exeDismiss = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean shouldListenForFingerprint(int r10) {
        /*
            Method dump skipped, instructions count: 222
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.biometrics.finger.KeyguardFpUnlockHelper.shouldListenForFingerprint(int):boolean");
    }

    public final void updateFingerprintListeningState() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass1);
    }
}
