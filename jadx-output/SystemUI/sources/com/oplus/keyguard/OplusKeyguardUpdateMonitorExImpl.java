package com.oplus.keyguard;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.hardware.face.FaceManager;
import android.hardware.fingerprint.FingerprintManager;
import android.hardware.fingerprint.OplusFingerprint;
import android.os.Handler;
import android.os.ParcelUuid;
import android.os.Process;
import android.os.SystemClock;
import android.os.SystemProperties;
import android.os.Trace;
import android.provider.Settings;
import android.telephony.ServiceState;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusKeyguardUpdateMonitorEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.devicesettings.DeviceSettingItem$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.lifecycle.UnlockViewLifecycleOwner$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OlockStateUtil;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx;
import com.android.systemui.user.domain.interactor.SelectedUserInteractor;
import com.android.systemui.util.Assert;
import com.android.systemui.util.JankUtils;
import com.oplus.keyguard.powersave.KeyguardSuperPowerSaveCtrl;
import com.oplus.keyguard.security.KeyguardSecurityStatistic;
import com.oplus.keyguard.security.verify.OplusKeyguardVerifyManagerExImpl;
import com.oplus.keyguard.security.view.helper.OplusKeyguardPatternViewHelper;
import com.oplus.keyguard.settings.proxy.KeyguardSettingStatistic;
import com.oplus.keyguard.utils.KeyguardPasswordUtils;
import com.oplus.keyguard.utils.KeyguardRapidUnlockUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.keyguard.utils.OplusSwitchUserUtil;
import com.oplus.multiuser.OplusMultiUserManager;
import com.oplus.systemui.aod.aodclock.util.AodThreadUtil;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic;
import com.oplus.systemui.aod.aodclock.util.AodUploadStatistic$$ExternalSyntheticLambda1;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.OplusBiometricAuthController;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockStatistic;
import com.oplus.systemui.biometrics.face.KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda1;
import com.oplus.systemui.biometrics.finger.FingerPrintTimeStat;
import com.oplus.systemui.biometrics.finger.FingerSwitchHelper;
import com.oplus.systemui.biometrics.finger.udfps.OnScreenFpStatistic;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.OplusQuickLaunchHelper;
import com.oplus.systemui.common.flavor.OplusFlavorManager;
import com.oplus.systemui.keyguard.OplusKeyguardStudySpace;
import com.oplus.systemui.keyguard.familymode.OplusFamilyModeHelper;
import com.oplus.systemui.keyguard.lockdead.LockDeadUtil;
import com.oplus.systemui.keyguard.smartlock.OplusSmartlockController;
import com.oplus.systemui.keyguard.telephony.SimStateHelper;
import com.oplus.systemui.keyguard.underagemode.UnderageModeHelper;
import com.oplus.systemui.keyguard.wallpaper.KeyguardWallpaperStatistic;
import com.oplus.systemui.qs.pipeline.data.repository.SuperPowerSaveRepositoryImpl;
import com.oplus.systemui.scene.OplusSceneModeObserver;
import com.oplus.systemui.subdisplay.OplusSubDisplayUtils;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.statistic.KeyguardStatistic$$ExternalSyntheticLambda0;
import com.oplusos.keyguard.statistic.UnlockTimeStat;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.feature.FlavorOneFeatureOption;
import com.oplusos.systemui.common.feature.KeyguardFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import com.oplusos.systemui.util.OpUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.StringsKt___StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardUpdateMonitorExImpl extends OplusKeyguardUpdateMonitorEx implements OplusKeyguardStateControllerEx.Callback {
    private static final String ACTION_DEEP_PROTECT_OPEN_HIDE_APP = "com.oplus.engineer.OpenHideApp";
    public static final String ACTION_SKIN_CHANGED = "oplus.intent.action.SKIN_CHANGED";
    public static final Companion Companion = new Companion();
    private static final String IS_FROM_SELL_MODE = "isSellMode";
    private static final String OPLUS_KEYGUARD_OCCLUDED = "persist.sys.oplus.keyguard.occluded";
    private static final String OPLUS_KEYGUARD_SHOWING = "persist.sys.oplus.keyguard.showing";
    private static final String PRIVACY_FINGER_EXTRA = "finger_print_id";
    private static final String PRIVACY_SPACE_OPEN_HIDE_APP = "hide_app_shortcut_finger";
    private static final String PRIVACY_SPACE_PKG = "com.oplus.safecenter";
    private static final String TAG = "OplusKeyguardUpdateMonitorExImpl";
    public static final String THEME_SKIN_CHANGED = "theme_skin_changed";
    private final BroadcastDispatcher broadcastDispatcher;
    private final CoroutineScope coroutineScope;
    public boolean isKeyguardToNotificationCenter;
    private final Lazy keyguardSuperPowerSaveCtrl;
    private final Lazy keyguardVerifyManager;
    private final Lazy lockscreenShadeTransitionControllerEx;
    private final Context mContext;
    public Handler mHandler;
    public KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    private SimStateHelper mSimStateHelper;
    private String mWakeupReason;
    private final Lazy oplusBiometricAuthControllerLazy;
    private final OplusFamilyModeHelper oplusFamilyModeHelper;
    private final Lazy oplusFlavorManagerLazy;
    private final Lazy oplusPowerBlockController;
    private final Runnable retryListeningFace;
    private final SelectedUserInteractor selectedUserInteractor;
    private final Runnable startBiometricWatchdogRunnable;
    private final Lazy switchUserUtilLazy;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$handleDreamingStateChanged$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $dreamStart;
        public /* synthetic */ OplusKeyguardUpdateMonitorExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$dreamStart == 0 && OplusSubDisplayUtils.Companion.getInstance(this.this$0.mContext).getSubDisplayShow()) {
                AodUploadStatistic.writeEventTrackingData(this.this$0.mContext, "key_xz_aod_to_display_count", true);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$initialize$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C19741 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$initialize$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ OplusKeyguardUpdateMonitorExImpl this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                OplusKeyguardUpdateMonitorExImpl oplusKeyguardUpdateMonitorExImpl = this.this$0;
                oplusKeyguardUpdateMonitorExImpl.isKeyguardToNotificationCenter = zBooleanValue;
                KeyguardUpdateMonitor keyguardUpdateMonitor = oplusKeyguardUpdateMonitorExImpl.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor == null) {
                    keyguardUpdateMonitor = null;
                }
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
                return Unit.INSTANCE;
            }
        }

        public C19741(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return OplusKeyguardUpdateMonitorExImpl.this.new C19741(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C19741) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow lockscreenAnimFraction = ((OplusLockscreenShadeTransitionControllerEx) OplusKeyguardUpdateMonitorExImpl.this.lockscreenShadeTransitionControllerEx.get()).getLockscreenAnimFraction();
                OplusKeyguardUpdateMonitorExImpl$initialize$1$invokeSuspend$$inlined$map$1 oplusKeyguardUpdateMonitorExImpl$initialize$1$invokeSuspend$$inlined$map$1 = new OplusKeyguardUpdateMonitorExImpl$initialize$1$invokeSuspend$$inlined$map$1();
                oplusKeyguardUpdateMonitorExImpl$initialize$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = lockscreenAnimFraction;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(oplusKeyguardUpdateMonitorExImpl$initialize$1$invokeSuspend$$inlined$map$1);
                OplusKeyguardUpdateMonitorExImpl oplusKeyguardUpdateMonitorExImpl = OplusKeyguardUpdateMonitorExImpl.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = oplusKeyguardUpdateMonitorExImpl;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDistinctUntilChanged.collect(anonymousClass2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$initialize$2, reason: invalid class name */
    public final class AnonymousClass2 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardUpdateMonitorExImpl this$0;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            z = false;
            boolean z = false;
            z = false;
            boolean z2 = false;
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.getKeyguardStateController().getEx().addCallback(this.this$0);
                    break;
                case 1:
                    AodUploadStatistic.writeEventTrackingData(this.this$0.mContext, "key_xz_off_display_count", true);
                    break;
                case 2:
                    KgdLogUtil.i(OplusKeyguardUpdateMonitorExImpl.TAG, "FingerprintManager, onAuthenticationError, errMsgId=2000, errString= can not switch user in SuperPowerSavingMode");
                    KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor != null ? keyguardUpdateMonitor : null).handleFingerprintError(2000, "can not switch user in SuperPowerSavingMode");
                    break;
                case 3:
                    KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0.mKeyguardUpdateMonitor;
                    KeyguardUpdateMonitor keyguardUpdateMonitor3 = keyguardUpdateMonitor2 != null ? keyguardUpdateMonitor2 : null;
                    for (int i = 0; i < keyguardUpdateMonitor3.mCallbacks.size(); i++) {
                    }
                    break;
                case 4:
                    OplusPowerBlockController oplusPowerBlockController = (OplusPowerBlockController) this.this$0.oplusPowerBlockController.get();
                    oplusPowerBlockController.getClass();
                    if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing && oplusPowerBlockController.mFpAuthInScreenOff) {
                        z2 = true;
                    }
                    oplusPowerBlockController.fpUnlockingInScreenOff = z2;
                    break;
                case 5:
                    KgdLogUtil.i(OplusKeyguardUpdateMonitorExImpl.TAG, "onUserSwitchingByFp");
                    OplusPowerBlockController oplusPowerBlockController2 = (OplusPowerBlockController) this.this$0.oplusPowerBlockController.get();
                    oplusPowerBlockController2.getClass();
                    if (((KeyguardStateControllerImpl) ((KeyguardStateController) Dependency.sDependency.getDependencyInner(KeyguardStateController.class))).mShowing && oplusPowerBlockController2.mFpAuthInScreenOff) {
                        z = true;
                    }
                    oplusPowerBlockController2.fpUnlockingInScreenOff = z;
                    break;
                case 6:
                    KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor4 != null ? keyguardUpdateMonitor4 : null).updateFingerprintListeningState(2);
                    break;
                case 7:
                    OplusKeyguardUpdateMonitorExImpl oplusKeyguardUpdateMonitorExImpl = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        KeyguardService$$ExternalSyntheticOutline0.m(oplusKeyguardUpdateMonitorExImpl.getFaceCameraOccupiedRetryCount(), "Retrying face after camera occupied, attempt ", "OplusKeyguardUpdateMonitorExImpl-->", "SystemUi--Keyguard");
                    }
                    KeyguardUpdateMonitor keyguardUpdateMonitor5 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor5 == null) {
                        keyguardUpdateMonitor5 = null;
                    }
                    keyguardUpdateMonitor5.cancelFaceAuth();
                    KeyguardUpdateMonitor keyguardUpdateMonitor6 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor6 != null ? keyguardUpdateMonitor6 : null).requestFaceAuth("Face auth start because face retry");
                    break;
                default:
                    Trace.beginSection("#startBiometricWatchdog");
                    KeyguardUpdateMonitor keyguardUpdateMonitor7 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor7 == null) {
                        keyguardUpdateMonitor7 = null;
                    }
                    if (keyguardUpdateMonitor7.getFingerprintManager() != null) {
                        KeyguardUpdateMonitor keyguardUpdateMonitor8 = this.this$0.mKeyguardUpdateMonitor;
                        if (keyguardUpdateMonitor8 == null) {
                            keyguardUpdateMonitor8 = null;
                        }
                        if (keyguardUpdateMonitor8.hasFingerprintCancelSignal()) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "OplusKeyguardUpdateMonitorExImpl-->scheduleWatchdog: fingerprint");
                            }
                            KeyguardUpdateMonitor keyguardUpdateMonitor9 = this.this$0.mKeyguardUpdateMonitor;
                            FingerprintManager fingerprintManager = (keyguardUpdateMonitor9 != null ? keyguardUpdateMonitor9 : null).getFingerprintManager();
                            if (fingerprintManager != null) {
                                fingerprintManager.scheduleWatchdog();
                            }
                        }
                    }
                    Trace.endSection();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$onFpAuthenticationSucceeded$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC19751 implements Runnable {
        public /* synthetic */ FingerprintManager.AuthenticationCallback $callback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusKeyguardUpdateMonitorExImpl this$0;

        public /* synthetic */ RunnableC19751(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor == null) {
                        keyguardUpdateMonitor = null;
                    }
                    keyguardUpdateMonitor.setFingerprintRunningState(0);
                    KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor2 != null ? keyguardUpdateMonitor2 : null).updateFingerprintListeningState(0);
                    this.$callback.onAuthenticationFailed();
                    break;
                case 1:
                    KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor3 == null) {
                        keyguardUpdateMonitor3 = null;
                    }
                    keyguardUpdateMonitor3.setFingerprintRunningState(0);
                    KeyguardUpdateMonitor keyguardUpdateMonitor4 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor4 != null ? keyguardUpdateMonitor4 : null).updateFingerprintListeningState(0);
                    this.$callback.onAuthenticationFailed();
                    break;
                case 2:
                    KeyguardUpdateMonitor keyguardUpdateMonitor5 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor5 == null) {
                        keyguardUpdateMonitor5 = null;
                    }
                    keyguardUpdateMonitor5.setFingerprintRunningState(0);
                    KeyguardUpdateMonitor keyguardUpdateMonitor6 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor6 != null ? keyguardUpdateMonitor6 : null).updateFingerprintListeningState(0);
                    ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).setShowUnderageTip(true);
                    ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).setCurFailUdfps(true);
                    this.$callback.onAuthenticationFailed();
                    break;
                default:
                    KeyguardUpdateMonitor keyguardUpdateMonitor7 = this.this$0.mKeyguardUpdateMonitor;
                    if (keyguardUpdateMonitor7 == null) {
                        keyguardUpdateMonitor7 = null;
                    }
                    keyguardUpdateMonitor7.setFingerprintRunningState(0);
                    KeyguardUpdateMonitor keyguardUpdateMonitor8 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor8 != null ? keyguardUpdateMonitor8 : null).updateFingerprintListeningState(0);
                    this.$callback.onAuthenticationFailed();
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$onFpAuthenticationSucceeded$9, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass9 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Object $result;
        public /* synthetic */ OplusKeyguardUpdateMonitorExImpl this$0;

        public /* synthetic */ AnonymousClass9(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    Trace.traceBegin(8L, "KeyguardUpdateMonitor#onAuthenticationSucceeded#onFp");
                    JankUtils.latencySceneBegin(this.this$0.mContext, 10, JankUtils.FINGERPRINT_UNLOCK_DESC, 1000L);
                    KgdLogUtil.i(OplusKeyguardUpdateMonitorExImpl.TAG, "FingerprintManager, onAuthenticationSucceeded");
                    if (!((OplusSwitchUserUtil) this.this$0.switchUserUtilLazy.get()).shouldStopKeyguardDone(this.this$0.mContext)) {
                        KeyguardRapidUnlockUtils.Companion.hideShadeForLandscapeAodUnlockIfNeeded(this.this$0.mContext);
                        SmoothTransitionController.Companion.getInstance(this.this$0.mContext).notifyFingerprintAuthenticatedOfSMT();
                        KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
                        (keyguardUpdateMonitor != null ? keyguardUpdateMonitor : null).handleFingerprintAuthenticated(((FingerprintManager.AuthenticationResult) this.$result).getUserId(), ((FingerprintManager.AuthenticationResult) this.$result).isStrongBiometric());
                    }
                    OplusKeyguardUpdateMonitorExImpl.access$privacyFingerOpenHideApp(this.this$0, ((FingerprintManager.AuthenticationResult) this.$result).getFingerprint().getBiometricId());
                    JankUtils.latencySceneEnd(this.this$0.mContext, 10);
                    Trace.traceEnd(8L);
                    this.this$0.handOlockExit();
                    break;
                default:
                    Trace.traceBegin(8L, "KeyguardUpdateMonitor#onAuthenticationSucceeded#onFace");
                    JankUtils.latencySceneBegin(this.this$0.mContext, 11, JankUtils.FACE_UNLOCK_DESC, 1000L);
                    KgdLogUtil.i(OplusKeyguardUpdateMonitorExImpl.TAG, "FaceManager, onAuthenticationSucceeded executeInMainThread");
                    KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.this$0.mKeyguardUpdateMonitor;
                    (keyguardUpdateMonitor2 != null ? keyguardUpdateMonitor2 : null).handleFaceAuthenticated(((FaceManager.AuthenticationResult) this.$result).getUserId(), ((FaceManager.AuthenticationResult) this.$result).isStrongBiometric());
                    this.this$0.setFaceCameraOccupiedRetryCount(0);
                    JankUtils.latencySceneEnd(this.this$0.mContext, 11);
                    Trace.traceEnd(8L);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$onKeyguardFpSuppressStateChanged$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class RunnableC19761 implements Runnable {
        public /* synthetic */ boolean $isSuppress;
        public /* synthetic */ OplusKeyguardUpdateMonitorExImpl this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$isSuppress == this.this$0.getKeyguardStateController().getEx().isKeyguardFpSuppressed()) {
                KeyguardUpdateMonitor keyguardUpdateMonitor = this.this$0.mKeyguardUpdateMonitor;
                if (keyguardUpdateMonitor == null) {
                    keyguardUpdateMonitor = null;
                }
                keyguardUpdateMonitor.updateFingerprintListeningState(2);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$onKeyguardShowingChanged$1, reason: invalid class name and case insensitive filesystem */
    public final class RunnableC19771 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ boolean $showing;

        public /* synthetic */ RunnableC19771(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    SystemProperties.set(OplusKeyguardUpdateMonitorExImpl.OPLUS_KEYGUARD_SHOWING, String.valueOf(this.$showing));
                    break;
                default:
                    SystemProperties.set(OplusKeyguardUpdateMonitorExImpl.OPLUS_KEYGUARD_OCCLUDED, String.valueOf(this.$showing));
                    break;
            }
        }
    }

    public OplusKeyguardUpdateMonitorExImpl(Context context, BroadcastDispatcher broadcastDispatcher, Lazy lazy, Lazy lazy2, Lazy lazy3, Lazy lazy4, OplusFamilyModeHelper oplusFamilyModeHelper, Lazy lazy5, Lazy lazy6, Lazy lazy7, CoroutineScope coroutineScope, Lazy lazy8, SelectedUserInteractor selectedUserInteractor) {
        super(lazy8);
        this.mContext = context;
        this.broadcastDispatcher = broadcastDispatcher;
        this.keyguardVerifyManager = lazy;
        this.oplusBiometricAuthControllerLazy = lazy2;
        this.keyguardSuperPowerSaveCtrl = lazy3;
        this.switchUserUtilLazy = lazy4;
        this.oplusFamilyModeHelper = oplusFamilyModeHelper;
        this.oplusFlavorManagerLazy = lazy5;
        this.lockscreenShadeTransitionControllerEx = lazy6;
        this.oplusPowerBlockController = lazy7;
        this.coroutineScope = coroutineScope;
        this.selectedUserInteractor = selectedUserInteractor;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(7);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.retryListeningFace = anonymousClass2;
        AnonymousClass2 anonymousClass22 = new AnonymousClass2(8);
        anonymousClass22.this$0 = this;
        VarHandle.storeStoreFence();
        this.startBiometricWatchdogRunnable = anonymousClass22;
        this.mWakeupReason = "";
        this.mSimStateHelper = SimStateHelper.Companion.getInstance(context);
    }

    public static final void access$privacyFingerOpenHideApp(OplusKeyguardUpdateMonitorExImpl oplusKeyguardUpdateMonitorExImpl, int i) {
        FlavorOneFeatureOption.INSTANCE.getClass();
        if (FlavorOneFeatureOption.isFlavorOneDevice() && TextUtils.equals(Settings.Secure.getString(oplusKeyguardUpdateMonitorExImpl.mContext.getContentResolver(), PRIVACY_SPACE_OPEN_HIDE_APP), String.valueOf(i))) {
            Intent intent = new Intent(ACTION_DEEP_PROTECT_OPEN_HIDE_APP);
            intent.putExtra(PRIVACY_FINGER_EXTRA, String.valueOf(i));
            intent.setPackage("com.oplus.safecenter");
            oplusKeyguardUpdateMonitorExImpl.mContext.sendBroadcast(intent);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean canSkipBouncer() {
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        if (!keyguardUpdateMonitor.canSkipBouncer(KeyguardUpdateMonitor.getCurrentUser())) {
            return false;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
        return !(keyguardUpdateMonitor2 != null ? keyguardUpdateMonitor2 : null).isSimPinSecure();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void clearBiometricsWatchDog() {
        if (AodThreadUtil.sWorkHandler.hasCallbacks(this.startBiometricWatchdogRunnable)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardUpdateMonitorExImpl-->remove BiometricWatchdog");
            }
            AodThreadUtil.removeCallbacksInWorkThread(this.startBiometricWatchdogRunnable);
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public int getMainOrSubUserFingerprints(int i, List<OplusFingerprint> list) {
        boolean zIsMultiSystemUserId = OplusMultiUserManager.getInstance().isMultiSystemUserId(i);
        Lazy lazy = this.switchUserUtilLazy;
        return zIsMultiSystemUserId ? ((OplusSwitchUserUtil) lazy.get()).numOfSubUserFingerprints(list) : ((OplusSwitchUserUtil) lazy.get()).numOfMainUserFingerprints(list);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean getMultiUserBeginSwitch() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).mMultiUserBeginSwitch;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean getPasswordVerifying() {
        return KeyguardPasswordUtils.getPasswordVerifying();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public long getPasswordVerifyingStartTime() {
        return KeyguardPasswordUtils.getPasswordVerifyingStartTime();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final int getSimStateForSlotId(int i) {
        if (!this.isFinishedSimStateChanged) {
            return this.mSimStateHelper.getSimStateBySlotId(i);
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        return keyguardUpdateMonitor.getSimStateForSlotId(i);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean getUserUnlockedWithBiometricAndIsBypassing(boolean z, boolean z2) {
        boolean z3 = FaceSwitchHelper.getInstance(this.mContext).mFaceUnlockStayOn;
        boolean zIsFingerprintUnlockEnterDesktop = FingerSwitchHelper.Companion.getInstance(this.mContext).isFingerprintUnlockEnterDesktop();
        if (z && zIsFingerprintUnlockEnterDesktop) {
            return true;
        }
        return z2 && !z3;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public String getWakeupReason() {
        return this.mWakeupReason;
    }

    public final void handOlockExit() {
        if (!OlockStateUtil.INSTANCE.getSafeModeEnable()) {
            KgdLogUtil.e(TAG, "OlockStateUtil.safeModeEnable = false");
            return;
        }
        OlockStateUtil.safeModeEnable = false;
        OlockStateUtil.isInOlockHomePage = false;
        OlockStateUtil.isNeedShowFingerprint = true;
        OlockStateUtil.lockoutMode = 0;
        OlockStateUtil.olockTriggerMode = 0;
        OlockStateUtil.notifyOlockStateChanged();
        OlockStateUtil.callSafeCenterExitSafeMode(this.mContext);
        KgdLogUtil.i(TAG, "olock_systemui onAuthenticationSucceeded exit safemode");
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void handleDreamingStateChanged(int i) throws Throwable {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$dreamStart = i;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(anonymousClass1);
        KeyguardVFXController companion = KeyguardVFXController.Companion.getInstance(this.mContext);
        boolean z = i == 1;
        OlockStateUtil$$ExternalSyntheticOutline0.m("onDreamingStateChanged dreaming: ", " mPowerBlock: ", "KeyguardVFXController", z, companion.mPowerBlock);
        if (companion.mDreaming != z) {
            companion.mDreaming = z;
            if (z) {
                return;
            }
            companion.updateWakingUpState();
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean handleFaceError(int i) {
        if (i != 17) {
            return false;
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        keyguardUpdateMonitor.getClass();
        setFaceCameraOccupiedRetryCount(getFaceCameraOccupiedRetryCount() + 1);
        if (getFaceCameraOccupiedRetryCount() > 1) {
            return false;
        }
        Handler handler = this.mHandler;
        if (handler == null) {
            handler = null;
        }
        handler.removeCallbacks(this.retryListeningFace);
        Log.d(TAG, "in the handleFaceError retry auth");
        Handler handler2 = this.mHandler;
        (handler2 != null ? handler2 : null).postDelayed(this.retryListeningFace, 50L);
        return true;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void handleScreenTurnedOff() {
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(1);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(anonymousClass2);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public void handleServiceStateChanged(int i, ServiceState serviceState) {
        this.mSimStateHelper.handleServiceStateChanged(i, serviceState);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void handleSimStateChanged(int i, int i2, int i3) {
        this.mSimStateHelper.handleSimStateChanged(i, i2, i3);
        this.mSimStateHelper.setSecurityMode();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "OplusKeyguardUpdateMonitorExImpl-->handleSimStateChange");
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void handleTimeUpdate() {
        statisticTimeChanged();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void handleTimeZoneUpdate() {
        statisticTimeChanged();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public void initialize(KeyguardUpdateMonitor keyguardUpdateMonitor, final Handler handler) {
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mHandler = handler;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.keyguard.OplusKeyguardUpdateMonitorExImpl$initialize$skinChangedReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                if (intent == null || !intent.getBooleanExtra("theme_skin_changed", false)) {
                    return;
                }
                handler.sendEmptyMessage(600);
            }
        };
        BroadcastDispatcher broadcastDispatcher = this.broadcastDispatcher;
        IntentFilter intentFilter = new IntentFilter(ACTION_SKIN_CHANGED);
        Handler handler2 = this.mHandler;
        if (handler2 == null) {
            handler2 = null;
        }
        BroadcastDispatcher.registerReceiverWithHandler$default(broadcastDispatcher, broadcastReceiver, intentFilter, handler2, null, 0, 56);
        ((KeyguardSuperPowerSaveCtrl) this.keyguardSuperPowerSaveCtrl.get()).registerSuperPowerSaveObserver(keyguardUpdateMonitor);
        OplusKeyguardVerifyManagerExImpl oplusKeyguardVerifyManagerExImpl = (OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManager.get();
        KeyguardUpdateMonitor keyguardUpdateMonitor2 = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor2 == null) {
            keyguardUpdateMonitor2 = null;
        }
        oplusKeyguardVerifyManagerExImpl.init(keyguardUpdateMonitor2);
        OplusSmartlockController.Companion.getInstance(this.mContext).initialize(keyguardUpdateMonitor);
        OplusKeyguardPatternViewHelper.INSTANCE.init(this.mContext);
        OpUtils.initOpFaceUnlock(this.mContext);
        if (Process.myUserHandle().isSystem()) {
            BuildersKt.launch$default(this.coroutineScope, Dispatchers.getMain(), null, new C19741(null), 2);
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(0);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        handler.postDelayed(anonymousClass2, 500L);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isFaceGoingToSleep() {
        KeyguardRapidUnlockUtils.Companion.getInstance().getClass();
        return ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusBiometricAuthController().isFaceGoingToSleep();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isFingerprintUnlockPossible(int i) {
        boolean zIsUnlockWithFingerprintPossible;
        FingerprintManager fingerprintManager;
        if (OplusMultiUserManager.getInstance().hasMultiSystemUser() && (i == OplusMultiUserManager.getInstance().getMultiSystemUserId() || i == 0)) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            KeyguardUpdateMonitor keyguardUpdateMonitor2 = keyguardUpdateMonitor != null ? keyguardUpdateMonitor : null;
            zIsUnlockWithFingerprintPossible = keyguardUpdateMonitor2.isFingerprintSupported() && !keyguardUpdateMonitor2.isFingerprintDisabled(i) && (fingerprintManager = keyguardUpdateMonitor2.mFpm) != null && fingerprintManager.hasEnrolledTemplates(i);
        } else {
            KeyguardUpdateMonitor keyguardUpdateMonitor3 = this.mKeyguardUpdateMonitor;
            zIsUnlockWithFingerprintPossible = (keyguardUpdateMonitor3 != null ? keyguardUpdateMonitor3 : null).isUnlockWithFingerprintPossible(i);
        }
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("isFingerprintUnlockPossible:", TAG, zIsUnlockWithFingerprintPossible);
        return zIsUnlockWithFingerprintPossible;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isKeyguardLowFpHidden() {
        if (((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).isFingerprintIconReallyVisible()) {
            return false;
        }
        ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getClass();
        return ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).getFpType() == 3;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isKeyguardToNotificationCenterScene() {
        return this.isKeyguardToNotificationCenter;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isLockDeadState() {
        LockDeadUtil.INSTANCE.getClass();
        return LockDeadUtil.isLockDeadState;
    }

    public final boolean isMultiSystemFpAuth(FingerprintManager.AuthenticationResult authenticationResult) {
        if (!OplusMultiUserManager.getInstance().hasMultiSystemUser()) {
            return false;
        }
        if (authenticationResult.getUserId() == 0 || OplusMultiUserManager.getInstance().isMultiSystemUserId(authenticationResult.getUserId())) {
            return authenticationResult.getUserId() != this.oplusFamilyModeHelper.getKeyguardFingerUserId(authenticationResult.getFingerprint().getBiometricId());
        }
        return false;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isRequiredSimPinAlreadyUnlocked(int i, int i2) {
        if (i != 2) {
            return false;
        }
        boolean zIsSimPinAlreadyUnlocked = this.mSimStateHelper.isSimPinAlreadyUnlocked(i2);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("isRequiredSimPinAlreadyUnlocked:", "OplusKeyguardUpdateMonitorExImpl-->", "SystemUi--Keyguard", zIsSimPinAlreadyUnlocked);
        }
        return zIsSimPinAlreadyUnlocked;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean isSimPinSecure() {
        if (!this.isFinishedSimStateChanged) {
            return this.mSimStateHelper.isSimPinSecure();
        }
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        return keyguardUpdateMonitor.isSimPinSecure();
    }

    public final String maskTrailingCharacters(String str, int i, char c) {
        return (str == null || StringsKt__StringsKt.isBlank(str) || i >= str.length()) ? "" : Bundler$$ExternalSyntheticOutline0.m(StringsKt___StringsKt.take(str, i), StringsKt__StringsJVMKt.repeat(String.valueOf(c), str.length() - i));
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean onFaceAuthenticationCheck(FaceManager.AuthenticationResult authenticationResult) {
        FeatureOption.INSTANCE.getClass();
        if (!FeatureOption.isStudyCenterFaceSupport()) {
            return false;
        }
        FaceSwitchHelper faceSwitchHelper = FaceSwitchHelper.getInstance(this.mContext);
        OplusKeyguardStudySpace companion = OplusKeyguardStudySpace.Companion.getInstance();
        if (FaceSwitchHelper.isIncludeFace(authenticationResult.getFace().getBiometricId(), faceSwitchHelper.mMainFaceIdInfo) && !faceSwitchHelper.mFaceUnlockEnable) {
            return true;
        }
        if (!FaceSwitchHelper.isIncludeFace(authenticationResult.getFace().getBiometricId(), faceSwitchHelper.mStudyCenterFaceIdInfo)) {
            return false;
        }
        OplusBiometricAuthController oplusBiometricAuthController = (OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get();
        if (faceSwitchHelper.mStudyCenterFaceUnlockSwitchEnable && companion.checkStudySpaceEnable(this.mContext)) {
            return oplusBiometricAuthController.primaryBouncerWillDismissWithAction() && !companion.isClickStudySpace;
        }
        return true;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean onFaceAuthenticationSucceeded(FaceManager.AuthenticationResult authenticationResult, boolean z) {
        KgdLogUtil.i(TAG, "FaceManager, onAuthenticationSucceeded");
        int i = 1;
        if (!z) {
            KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
            if (keyguardUpdateMonitor == null) {
                keyguardUpdateMonitor = null;
            }
            OlockStateUtil$$ExternalSyntheticOutline0.m("Face authenticated return, isFaceDetectionRunning=", ",isKeyguardShowing=", TAG, keyguardUpdateMonitor.isFaceAuthOrDetectionRunning(), z);
            return true;
        }
        ((OplusFlavorManager) this.oplusFlavorManagerLazy.get()).getPalmUnlockController().onFaceAuthenticationSucceeded(authenticationResult);
        AnonymousClass9 anonymousClass9 = new AnonymousClass9(i);
        anonymousClass9.this$0 = this;
        anonymousClass9.$result = authenticationResult;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass9);
        OplusQuickLaunchHelper.Companion.getInstance(this.mContext).qlmDismissQuickLaunchTips();
        if (UnlockTimeStat.Companion.getInstance(this.mContext) != null) {
            UnlockTimeStat.recordAuthenticatedTime(3);
        }
        FaceSwitchHelper faceSwitchHelper = FaceSwitchHelper.getInstance(this.mContext);
        int biometricId = authenticationResult.getFace().getBiometricId();
        faceSwitchHelper.getClass();
        boolean zIsIncludeFace = faceSwitchHelper.isStudyCenterFaceUnlockEnable() ? FaceSwitchHelper.isIncludeFace(biometricId, faceSwitchHelper.mStudyCenterFaceIdInfo) : false;
        if (zIsIncludeFace) {
            OplusKeyguardStudySpace.Companion companion = OplusKeyguardStudySpace.Companion;
            companion.getInstance().launchStudySpaceApp(this.mContext);
            companion.getInstance().setClickStudySpace(false);
            return true;
        }
        boolean zOnUserSwitchingByFp = ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).onUserSwitchingByFp();
        boolean zIsFaceAuthStayOnKeyguard = ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).isFaceAuthStayOnKeyguard(true);
        boolean zIsFaceGoingToSleep = isFaceGoingToSleep();
        boolean zPrimaryBouncerWillDismissWithAction = ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).primaryBouncerWillDismissWithAction();
        UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", primaryBouncerWillDismissWithAction=", TAG, TextFieldImplKt$$ExternalSyntheticOutline0.m("handleFaceUnlockResumeDecision: userSwitchingByFp=", ", faceAuthStayOnKeyguard=", ", faceGoingToSleep=", zOnUserSwitchingByFp, zIsFaceAuthStayOnKeyguard), zIsFaceGoingToSleep, zPrimaryBouncerWillDismissWithAction);
        if (!zOnUserSwitchingByFp && !zIsFaceAuthStayOnKeyguard && !zIsFaceGoingToSleep && !zPrimaryBouncerWillDismissWithAction) {
            KgdLogUtil.i(TAG, "handleFaceUnlockResumeDecision: rapid unlock");
            KeyguardUtils.Companion.getKeyguardUtils(this.mContext).setStartTime(KeyguardUtils.UNLOCK_BY_FA);
            KeyguardRapidUnlockUtils.Companion.getInstance().resumeActivityForBiometricsUnlock(this.mContext, true, 2);
        } else if (zOnUserSwitchingByFp || zIsFaceGoingToSleep || !zPrimaryBouncerWillDismissWithAction) {
            UnlockViewLifecycleOwner$$ExternalSyntheticOutline0.m(", primaryBouncerWillDismissWithAction=", TAG, TextFieldImplKt$$ExternalSyntheticOutline0.m("handleFaceUnlockResumeDecision: skip unlock, userSwitchingByFp=", ", faceAuthStayOnKeyguard=", ", faceGoingToSleep=", zOnUserSwitchingByFp, zIsFaceAuthStayOnKeyguard), zIsFaceGoingToSleep, zPrimaryBouncerWillDismissWithAction);
            OplusQuickLaunchHelper.Companion.getInstance(this.mContext).qlmUnregisterInputEvent();
        } else {
            OplusLockIconView$$ExternalSyntheticOutline0.m5137m("handleFaceUnlockResumeDecision: dismiss action unlock, faceAuthStayOnKeyguard=", TAG, zIsFaceAuthStayOnKeyguard);
            KeyguardUtils.Companion.getKeyguardUtils(this.mContext).setStartTime(KeyguardUtils.UNLOCK_BY_FA);
            ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).notifyKeyguardAuthenticatedByFaceWithDismissAction();
        }
        return true;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onFingerprintAuthenticationAcquired() {
        FingerPrintTimeStat.Companion.getInstance(this.mContext).getClass();
        if (FingerPrintTimeStat.fingerprintFirstPressedDown) {
            FingerPrintTimeStat.onAcquiredImageTime = SystemClock.elapsedRealtime();
            FingerPrintTimeStat.fingerprintFirstPressedDown = false;
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onFingerprintAuthenticationError() {
        FingerPrintTimeStat.Companion.getInstance(this.mContext).getClass();
        FingerPrintTimeStat.resetStat();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onFingerprintFingerAuthenticationFailed() {
        FingerPrintTimeStat.Companion.getInstance(this.mContext).getClass();
        FingerPrintTimeStat.resetStat();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean onFpAuthenticationSucceeded(FingerprintManager.AuthenticationResult authenticationResult, boolean z, FingerprintManager.AuthenticationCallback authenticationCallback) {
        FingerPrintTimeStat.Companion.getInstance(this.mContext).getClass();
        FingerPrintTimeStat.onAuthenticatedTime = SystemClock.elapsedRealtime();
        int i = 1;
        FingerPrintTimeStat.authenticatedByFingerprint = true;
        int i2 = 5;
        if (UnlockTimeStat.Companion.getInstance(this.mContext) != null) {
            UnlockTimeStat.recordAuthenticatedTime(5);
        }
        if (!z) {
            KeyguardFeatureOption.INSTANCE.getClass();
            if (KeyguardFeatureOption.isSupportUdfps()) {
                KgdLogUtil.i(TAG, "Fingerprint authenticated successful but Keyguard is not showing");
                return true;
            }
        }
        int i3 = 0;
        if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()) != null) {
            int keyguardFingerUserId = this.oplusFamilyModeHelper.getKeyguardFingerUserId(authenticationResult.getFingerprint().getBiometricId());
            this.oplusFamilyModeHelper.getClass();
            boolean zIsKeyguardFamilyOpen = OplusFamilyModeHelper.isKeyguardFamilyOpen(keyguardFingerUserId);
            SuperPowerSaveRepositoryImpl.Companion.getClass();
            boolean zIsSuperPowerSaveModel = SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                int userId = authenticationResult.getUserId();
                KeyguardFeatureOption.INSTANCE.getClass();
                boolean zIsSupportUdfps = KeyguardFeatureOption.isSupportUdfps();
                boolean zIsSupportSidefps = KeyguardFeatureOption.isSupportSidefps();
                int targetUserId = ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).getTargetUserId();
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onAuthenticationSucceeded: getUserId=", userId, keyguardFingerUserId, " ; fingerUserId=", " ; familyOpen=");
                KeyguardLogger$$ExternalSyntheticOutline0.m(" ; superPowerSaveModel=", " ; isSupportOnScreenFingerprint=", sbM, zIsKeyguardFamilyOpen, zIsSuperPowerSaveModel);
                KeyguardLogger$$ExternalSyntheticOutline0.m(" ; isSupportSideFingerprint=", " ; getTargetUserId=", sbM, zIsSupportUdfps, zIsSupportSidefps);
                MobileInputLogger$$ExternalSyntheticOutline0.m(targetUserId, "OplusKeyguardUpdateMonitorExImpl-->", "SystemUi--Keyguard", sbM);
            }
            if (zIsKeyguardFamilyOpen && !zIsSuperPowerSaveModel) {
                KgdLogUtil.i(TAG, "current is family mode");
                this.oplusFamilyModeHelper.setShowFamilyOpenTip(true);
                this.oplusFamilyModeHelper.setCurFailUdfps(true);
                this.oplusFamilyModeHelper.setCurFailSidefp(true);
                RunnableC19751 runnableC19751 = new RunnableC19751(i3);
                runnableC19751.this$0 = this;
                runnableC19751.$callback = authenticationCallback;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThreadAtFront(runnableC19751);
                return true;
            }
        }
        if (OlockStateUtil.INSTANCE.getSafeModeEnable() && isMultiSystemFpAuth(authenticationResult)) {
            KgdLogUtil.i(TAG, "olock_systemui Fingerprint authenticated but safemode stop muti");
            RunnableC19751 runnableC197512 = new RunnableC19751(i);
            runnableC197512.this$0 = this;
            runnableC197512.$callback = authenticationCallback;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(runnableC197512);
            return true;
        }
        ((UnderageModeHelper) DependencyEx.sDependency.getDependency(UnderageModeHelper.class)).getClass();
        int i4 = 2;
        if (UnderageModeHelper.isKeyguardUnderageOpen()) {
            SuperPowerSaveRepositoryImpl.Companion.getClass();
            if (!SuperPowerSaveRepositoryImpl.Companion.isSuperPowerSaveModel()) {
                boolean zIsSubUserFingerprint$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic = ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).isSubUserFingerprint$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).getMEnrolledFingerLists$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic(), authenticationResult.getFingerprint().getBiometricId());
                if (this.selectedUserInteractor.getSelectedUserId() == 0 && zIsSubUserFingerprint$vendor__oplus__packages__apps__systemui__oplus_systemui__android_common__Oplus_SystemUI_application_domestic) {
                    RunnableC19751 runnableC197513 = new RunnableC19751(i4);
                    runnableC197513.this$0 = this;
                    runnableC197513.$callback = authenticationCallback;
                    VarHandle.storeStoreFence();
                    SystemUIThreadUtil.runOnUiThreadAtFront(runnableC197513);
                    return true;
                }
            }
        }
        int i5 = 3;
        if (OplusSceneModeObserver.Companion.getInstance(this.mContext).isInBrickMode && isMultiSystemFpAuth(authenticationResult)) {
            KgdLogUtil.w(TAG, "switchToUserByFp : isInBrickMode");
            RunnableC19751 runnableC197514 = new RunnableC19751(i5);
            runnableC197514.this$0 = this;
            runnableC197514.$callback = authenticationCallback;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(runnableC197514);
            return true;
        }
        if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).switchToUserByFp(this.mContext, authenticationResult.getFingerprint().getBiometricId())) {
            ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).cancelBiometric("CannotSwitchUser", 2);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(i4);
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass2);
            return true;
        }
        if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).onUserSwitchingByFp()) {
            AnonymousClass2 anonymousClass22 = new AnonymousClass2(i5);
            anonymousClass22.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass22);
        }
        if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).onUserSwitchingByFp() || !FingerSwitchHelper.Companion.getInstance(this.mContext).isFingerprintUnlockEnterDesktop() || ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).primaryBouncerWillDismissWithAction()) {
            if (((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).onUserSwitchingByFp()) {
                AnonymousClass2 anonymousClass23 = new AnonymousClass2(i2);
                anonymousClass23.this$0 = this;
                VarHandle.storeStoreFence();
                SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass23);
            }
            OplusQuickLaunchHelper.Companion.getInstance(this.mContext).qlmUnregisterInputEvent();
        } else {
            KeyguardUtils.Companion.getKeyguardUtils(this.mContext).setStartTime(KeyguardUtils.UNLOCK_BY_FP);
            AnonymousClass2 anonymousClass24 = new AnonymousClass2(4);
            anonymousClass24.this$0 = this;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass24);
            KeyguardRapidUnlockUtils.Companion.getInstance().resumeActivityForBiometricsUnlock(this.mContext, true, 1);
        }
        AnonymousClass9 anonymousClass9 = new AnonymousClass9(i3);
        anonymousClass9.this$0 = this;
        anonymousClass9.$result = authenticationResult;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThreadAtFront(anonymousClass9);
        return true;
    }

    @Override // com.android.systemui.statusbar.policy.OplusKeyguardStateControllerEx.Callback
    public final void onKeyguardFpSuppressStateChanged(boolean z) {
        Handler handler = this.mHandler;
        if (handler == null) {
            handler = null;
        }
        RunnableC19761 runnableC19761 = new RunnableC19761();
        runnableC19761.$isSuppress = z;
        runnableC19761.this$0 = this;
        VarHandle.storeStoreFence();
        handler.post(runnableC19761);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onKeyguardOccludedChanged(boolean z) {
        RunnableC19771 runnableC19771 = new RunnableC19771(1);
        runnableC19771.$showing = z;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(runnableC19771);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onKeyguardShowingChanged(boolean z) {
        RunnableC19771 runnableC19771 = new RunnableC19771(0);
        runnableC19771.$showing = z;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnWorkThread(runnableC19771);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onRefreshSimState(int i, int i2, int i3, boolean z) {
        if (z) {
            this.mSimStateHelper.refreshSimState(i, i2, i3);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "OplusKeyguardUpdateMonitorExImpl-->refreshSimState");
            }
            this.mSimStateHelper.setSecurityMode();
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onScreenTurningOn() {
        LockDeadUtil.sendScreenOnBroadcast(this.mContext);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void onSystemRebooted() {
        LockDeadUtil.updateLockDeadState(this.mContext);
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManager.get()).handleSystemRebooted();
        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
        if (keyguardUpdateMonitor == null) {
            keyguardUpdateMonitor = null;
        }
        keyguardUpdateMonitor.setSystemRebooting(false);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(6);
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThread(anonymousClass2);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean onUdfpsPointerDownOrUp(boolean z, ArrayList<WeakReference<KeyguardUpdateMonitorCallback>> arrayList) {
        Assert.isMainThread();
        if (z) {
            FingerPrintTimeStat.Companion.getInstance(this.mContext).getClass();
            FingerPrintTimeStat.resetStat();
            FingerPrintTimeStat.fingerprintFirstPressedDown = true;
            FingerPrintTimeStat.onTouchDownTime = SystemClock.elapsedRealtime();
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            KeyguardUpdateMonitorCallback keyguardUpdateMonitorCallback = arrayList.get(i).get();
            if (keyguardUpdateMonitorCallback != null) {
                keyguardUpdateMonitorCallback.onUdfpsPointerDownOrUp(z);
            }
        }
        return true;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean onUserSwitchingByFp() {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).onUserSwitchingByFp();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void resetPassUsingOldSuccessWhenFbe() {
        ((OplusKeyguardVerifyManagerExImpl) this.keyguardVerifyManager.get()).checkLockPatternSuccess();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public void setMultiUserBeginSwitch(boolean z) {
        ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).setMultiUserBeginSwitch(z);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public void setWakeupReason(String str) {
        this.mWakeupReason = str;
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public boolean shouldStopKeyguardDone(Context context) {
        return ((OplusSwitchUserUtil) this.switchUserUtilLazy.get()).shouldStopKeyguardDone(context);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final boolean startBiometricWatchdog() {
        AodThreadUtil.runOnWorkThreadAtFront(this.startBiometricWatchdogRunnable);
        return true;
    }

    public final void statisticTimeChanged() {
        Context context = this.mContext;
        HashMap map = KeyguardStatistic.NEED_DURABLE_COUNT_EVENTS;
        KeyguardStatistic$$ExternalSyntheticLambda0 keyguardStatistic$$ExternalSyntheticLambda0 = new KeyguardStatistic$$ExternalSyntheticLambda0();
        keyguardStatistic$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnWorkThread(keyguardStatistic$$ExternalSyntheticLambda0);
        OnScreenFpStatistic.INSTANCE.onTimeChanged(this.mContext);
        Context context2 = this.mContext;
        boolean z = AodUploadStatistic.ENABLE_ZX_AOD_TRACKING_DATA;
        AodUploadStatistic$$ExternalSyntheticLambda1 aodUploadStatistic$$ExternalSyntheticLambda1 = new AodUploadStatistic$$ExternalSyntheticLambda1(0);
        aodUploadStatistic$$ExternalSyntheticLambda1.f$0 = context2;
        VarHandle.storeStoreFence();
        AodThreadUtil.runOnWorkThread(aodUploadStatistic$$ExternalSyntheticLambda1);
        KeyguardSettingStatistic.onTimeChanged(this.mContext);
        KeyguardSecurityStatistic.onTimeChanged(this.mContext);
        Context context3 = this.mContext;
        Map map2 = KeyguardFaceUnlockStatistic.sFaceUnlockFailReasonCntMap;
        KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda1 keyguardFaceUnlockStatistic$$ExternalSyntheticLambda1 = new KeyguardFaceUnlockStatistic$$ExternalSyntheticLambda1();
        keyguardFaceUnlockStatistic$$ExternalSyntheticLambda1.f$0 = context3;
        VarHandle.storeStoreFence();
        KeyguardThreadUtil.runOnWorkThread(keyguardFaceUnlockStatistic$$ExternalSyntheticLambda1);
        KeyguardWallpaperStatistic.INSTANCE.onTimeChanged(this.mContext);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public String subscriptionInfoToString(SubscriptionInfo subscriptionInfo) {
        String printableId = SubscriptionInfo.getPrintableId(subscriptionInfo.getIccId());
        String printableId2 = SubscriptionInfo.getPrintableId(subscriptionInfo.getCardString());
        int subscriptionId = subscriptionInfo.getSubscriptionId();
        String strMaskTrailingCharacters = maskTrailingCharacters(printableId, 6, '*');
        int simSlotIndex = subscriptionInfo.getSimSlotIndex();
        int portIndex = subscriptionInfo.getPortIndex();
        boolean zIsEmbedded = subscriptionInfo.isEmbedded();
        int carrierId = subscriptionInfo.getCarrierId();
        boolean zIsOpportunistic = subscriptionInfo.isOpportunistic();
        ParcelUuid groupUuid = subscriptionInfo.getGroupUuid();
        String groupOwner = subscriptionInfo.getGroupOwner();
        boolean zIsGroupDisabled = subscriptionInfo.isGroupDisabled();
        String strDisplayNameSourceToString = SubscriptionManager.displayNameSourceToString(subscriptionInfo.getDisplayNameSource());
        int iconTint = subscriptionInfo.getIconTint();
        int dataRoaming = subscriptionInfo.getDataRoaming();
        String strMaskTrailingCharacters2 = maskTrailingCharacters(printableId2, 6, '*');
        int cardId = subscriptionInfo.getCardId();
        String countryIso = subscriptionInfo.getCountryIso();
        int profileClass = subscriptionInfo.getProfileClass();
        String strSubscriptionTypeToString = SubscriptionManager.subscriptionTypeToString(subscriptionInfo.getSubscriptionType());
        boolean zIsOnlyNonTerrestrialNetwork = subscriptionInfo.isOnlyNonTerrestrialNetwork();
        int transferStatus = subscriptionInfo.getTransferStatus();
        boolean zIsSatelliteESOSSupported = subscriptionInfo.isSatelliteESOSSupported();
        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(subscriptionId, "[SubscriptionInfo: id=", " iccId=", strMaskTrailingCharacters, " simSlotIndex=");
        RectList$$ExternalSyntheticOutline0.m(simSlotIndex, portIndex, " portIndex=", " isEmbedded=", sbM);
        PromptIconState$$ExternalSyntheticOutline0.m(carrierId, " carrierId=", " isOpportunistic=", sbM, zIsEmbedded);
        sbM.append(zIsOpportunistic);
        sbM.append(" groupUuid=");
        sbM.append(groupUuid);
        sbM.append(" groupOwner=");
        DeviceSettingItem$$ExternalSyntheticOutline0.m(groupOwner, " isGroupDisabled=", " displayNameSource=", sbM, zIsGroupDisabled);
        ConstraintWidget$$ExternalSyntheticOutline0.m(iconTint, strDisplayNameSourceToString, " iconTint=", " dataRoaming=", sbM);
        BluetoothUtils$$ExternalSyntheticOutline0.m(dataRoaming, " cardString=", strMaskTrailingCharacters2, " cardId=", sbM);
        BluetoothUtils$$ExternalSyntheticOutline0.m(cardId, " countryIso=", countryIso, " profileClass=", sbM);
        BluetoothUtils$$ExternalSyntheticOutline0.m(profileClass, " mType=", strSubscriptionTypeToString, " isOnlyNonTerrestrialNetwork=", sbM);
        PromptIconState$$ExternalSyntheticOutline0.m(transferStatus, " transferStatus=", " isSatelliteESOSSupported=", sbM, zIsOnlyNonTerrestrialNetwork);
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m("]", sbM, zIsSatelliteESOSSupported);
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public void updateFaceAuthStateWithRunning(FaceAuthUiEvent faceAuthUiEvent) {
        if (faceAuthUiEvent != FaceAuthUiEvent.FACE_AUTH_TRIGGERED_FACE_RETRY) {
            ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).setFaceStartType(faceAuthUiEvent);
            ((OplusBiometricAuthController) this.oplusBiometricAuthControllerLazy.get()).startFaceAuth();
        }
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void updateGlobalThemeFeature() throws Resources.NotFoundException {
        KeyguardUtils.Companion.getKeyguardUtils(this.mContext).updateGlobalThemeFeature();
    }

    @Override // com.android.keyguard.OplusKeyguardUpdateMonitorEx
    public final void updateUserUnLockState(boolean z) {
        AODDisplayUtil.getInstance(this.mContext).setIsUserUnlocked(z);
    }
}
