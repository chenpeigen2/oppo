package com.android.systemui.statusbar.phone;

import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.hardware.biometrics.BiometricSourceType;
import android.os.Trace;
import android.util.Log;
import com.android.app.tracing.TraceUtilsKt;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.biometrics.BiometricMessageDeferral$$ExternalSyntheticOutline0;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.NotificationLockscreenUserManager;
import com.android.systemui.statusbar.NotificationLockscreenUserManagerImpl;
import com.android.systemui.statusbar.StatusBarState;
import com.android.systemui.statusbar.notification.stack.StackScrollAlgorithm;
import com.android.systemui.statusbar.policy.DevicePostureController;
import com.android.systemui.statusbar.policy.DevicePostureControllerImpl;
import com.android.systemui.statusbar.policy.KeyguardStateController;
import com.android.systemui.statusbar.policy.KeyguardStateControllerImpl;
import com.android.systemui.tuner.TunerService;
import dagger.Lazy;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardBypassController implements Dumpable, StackScrollAlgorithm.BypassController {
    public static final Companion Companion = new Companion();
    private final CoroutineScope applicationScope;
    public boolean bouncerShowing;
    private final KeyguardBypassController$faceAuthEnabledChangedCallback$1 faceAuthEnabledChangedCallback;
    public final boolean hasFaceFeature;
    public boolean isPulseExpanding;
    private final KeyguardStateController keyguardStateController;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    public boolean launchingAffordance;
    public final Set listeners = Collections.newSetFromMap(new ConcurrentHashMap());
    private PendingUnlock pendingUnlock;
    public int postureState;
    public boolean qsExpanded;
    private final Lazy shadeInteractorLazy;
    private final StatusBarStateController statusBarStateController;
    public BiometricUnlockController unlockController;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    public final class AnonymousClass1 implements DevicePostureController.Callback {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.statusbar.policy.DevicePostureController.Callback
        public final void onPostureChanged(int i) {
            KeyguardBypassController keyguardBypassController = this.this$0;
            if (keyguardBypassController.postureState != i) {
                keyguardBypassController.postureState = i;
                KeyguardBypassController.access$notifyListeners(keyguardBypassController);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$2, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass2 implements StatusBarStateController.StateListener {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.plugins.statusbar.StatusBarStateController.StateListener
        public final void onStateChanged(int i) {
            if (i != 1) {
                this.this$0.pendingUnlock = null;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements TunerService.Tunable {
        public /* synthetic */ int $dismissByDefault;
        public /* synthetic */ TunerService $tunerService;
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.tuner.TunerService.Tunable
        public final void onTuningChanged(String str, String str2) {
            this.$tunerService.getValue(this.$dismissByDefault, str);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements NotificationLockscreenUserManager.UserChangedListener {
        public /* synthetic */ KeyguardBypassController this$0;

        @Override // com.android.systemui.statusbar.NotificationLockscreenUserManager.UserChangedListener
        public final void onUserChanged(int i) {
            this.this$0.pendingUnlock = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnBypassStateChangedListener {
        void onBypassStateChanged(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public final class PendingUnlock {
        public final boolean isStrongBiometric;
        private final BiometricSourceType pendingUnlockType;

        public PendingUnlock(BiometricSourceType biometricSourceType, boolean z) {
            this.pendingUnlockType = biometricSourceType;
            this.isStrongBiometric = z;
        }

        public final BiometricSourceType component1() {
            return this.pendingUnlockType;
        }

        public final PendingUnlock copy(BiometricSourceType biometricSourceType, boolean z) {
            return new PendingUnlock(biometricSourceType, z);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PendingUnlock)) {
                return false;
            }
            PendingUnlock pendingUnlock = (PendingUnlock) obj;
            return this.pendingUnlockType == pendingUnlock.pendingUnlockType && this.isStrongBiometric == pendingUnlock.isStrongBiometric;
        }

        public final BiometricSourceType getPendingUnlockType() {
            return this.pendingUnlockType;
        }

        public final int hashCode() {
            return Boolean.hashCode(this.isStrongBiometric) + (this.pendingUnlockType.hashCode() * 31);
        }

        public String toString() {
            return "PendingUnlock(pendingUnlockType=" + this.pendingUnlockType + ", isStrongBiometric=" + this.isStrongBiometric + ")";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$listenForQsExpandedChange$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes4.dex */
    final class C16501 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.KeyguardBypassController$listenForQsExpandedChange$1$2, reason: invalid class name */
        public final class AnonymousClass2 implements FlowCollector {
            public /* synthetic */ KeyguardBypassController this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                boolean zBooleanValue = ((Boolean) obj).booleanValue();
                KeyguardBypassController keyguardBypassController = this.this$0;
                boolean z = keyguardBypassController.getQsExpanded() != zBooleanValue;
                keyguardBypassController.setQsExpanded(zBooleanValue);
                if (z && !zBooleanValue) {
                    keyguardBypassController.maybePerformPendingUnlock();
                }
                return Unit.INSTANCE;
            }
        }

        public C16501(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardBypassController.this.new C16501(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16501) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow qsExpansion = ((ShadeInteractor) KeyguardBypassController.this.shadeInteractorLazy.get()).getQsExpansion();
                KeyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1 keyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1 = new KeyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1();
                keyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1.$this_unsafeTransform$inlined = qsExpansion;
                VarHandle.storeStoreFence();
                Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(keyguardBypassController$listenForQsExpandedChange$1$invokeSuspend$$inlined$map$1);
                KeyguardBypassController keyguardBypassController = KeyguardBypassController.this;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2();
                anonymousClass2.this$0 = keyguardBypassController;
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

    public KeyguardBypassController(Resources resources, PackageManager packageManager, CoroutineScope coroutineScope, TunerService tunerService, StatusBarStateController statusBarStateController, NotificationLockscreenUserManager notificationLockscreenUserManager, KeyguardStateController keyguardStateController, Lazy lazy, DevicePostureController devicePostureController, KeyguardTransitionInteractor keyguardTransitionInteractor, DumpManager dumpManager) throws Resources.NotFoundException {
        this.applicationScope = coroutineScope;
        this.statusBarStateController = statusBarStateController;
        this.keyguardStateController = keyguardStateController;
        this.shadeInteractorLazy = lazy;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        KeyguardBypassController$faceAuthEnabledChangedCallback$1 keyguardBypassController$faceAuthEnabledChangedCallback$1 = new KeyguardBypassController$faceAuthEnabledChangedCallback$1();
        keyguardBypassController$faceAuthEnabledChangedCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.faceAuthEnabledChangedCallback = keyguardBypassController$faceAuthEnabledChangedCallback$1;
        resources.getInteger(R.integer.config_face_unlock_bypass_override);
        int integer = resources.getInteger(R.integer.config_face_auth_supported_posture);
        boolean zHasSystemFeature = packageManager.hasSystemFeature("android.hardware.biometrics.face");
        this.hasFaceFeature = zHasSystemFeature;
        if (zHasSystemFeature) {
            if (integer != 0) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1();
                anonymousClass1.this$0 = this;
                VarHandle.storeStoreFence();
                ((DevicePostureControllerImpl) devicePostureController).addCallback(anonymousClass1);
            }
            dumpManager.registerNormalDumpable("KeyguardBypassController", this);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            statusBarStateController.addCallback(anonymousClass2);
            boolean z = resources.getBoolean(android.R.bool.config_magnification_area);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            anonymousClass3.$tunerService = tunerService;
            anonymousClass3.$dismissByDefault = z ? 1 : 0;
            VarHandle.storeStoreFence();
            tunerService.addTunable(anonymousClass3, "face_unlock_dismisses_keyguard");
            AnonymousClass4 anonymousClass4 = new AnonymousClass4();
            anonymousClass4.this$0 = this;
            VarHandle.storeStoreFence();
            ((NotificationLockscreenUserManagerImpl) notificationLockscreenUserManager).addUserChangedListener(anonymousClass4);
        }
    }

    public static final void access$notifyListeners(KeyguardBypassController keyguardBypassController) {
        for (Object obj : keyguardBypassController.listeners) {
            String strConcat = Trace.isTagEnabled(4096L) ? "KeyguardBypassController#".concat(((Class) new KeyguardBypassController$notifyListeners$$inlined$forEachTraced$1(obj, JvmClassMappingKt.class, "javaClass", "getJavaClass(Ljava/lang/Object;)Ljava/lang/Class;", 1).get()).getName()) : null;
            boolean z = strConcat != null;
            if (z) {
                TraceUtilsKt.beginSlice(4096L, strConcat);
            }
            try {
                ((OnBypassStateChangedListener) obj).onBypassStateChanged(keyguardBypassController.getBypassEnabled());
                if (z) {
                    Trace.traceEnd(4096L);
                }
            } finally {
            }
        }
    }

    private static /* synthetic */ void getBypassOverride$annotations() {
    }

    private static /* synthetic */ void getConfigFaceAuthSupportedPosture$annotations() {
    }

    private static /* synthetic */ void getPostureState$annotations() {
    }

    public final boolean canBypass() {
        if (getBypassEnabled()) {
            if (this.bouncerShowing || this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.ALTERNATE_BOUNCER) {
                return true;
            }
            if (this.statusBarStateController.getState() == 1 && !this.launchingAffordance && !this.isPulseExpanding && !this.qsExpanded) {
                return true;
            }
        }
        return false;
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("KeyguardBypassController:");
        PendingUnlock pendingUnlock = this.pendingUnlock;
        if (pendingUnlock != null) {
            pendingUnlock.getClass();
            printWriter.println("  mPendingUnlock.pendingUnlockType: " + pendingUnlock.getPendingUnlockType());
            PendingUnlock pendingUnlock2 = this.pendingUnlock;
            pendingUnlock2.getClass();
            OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  mPendingUnlock.isStrongBiometric: ", pendingUnlock2.isStrongBiometric);
        } else {
            printWriter.println("  mPendingUnlock: " + pendingUnlock);
        }
        printWriter.println("  bypassEnabled: " + getBypassEnabled());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  canBypass: ", canBypass());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  bouncerShowing: ", this.bouncerShowing);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  altBouncerShowing: ", this.keyguardTransitionInteractor.getCurrentState() == KeyguardState.ALTERNATE_BOUNCER);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  isPulseExpanding: ", this.isPulseExpanding);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  launchingAffordance: ", this.launchingAffordance);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  qSExpanded: ", this.qsExpanded);
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "  hasFaceFeature: ", this.hasFaceFeature);
        BiometricMessageDeferral$$ExternalSyntheticOutline0.m("  postureState: ", this.postureState, printWriter);
    }

    public final boolean getBouncerShowing() {
        return this.bouncerShowing;
    }

    public final boolean getBypassEnabled() {
        return false;
    }

    public final boolean getLaunchingAffordance() {
        return this.launchingAffordance;
    }

    public final boolean getQsExpanded() {
        return this.qsExpanded;
    }

    public final BiometricUnlockController getUnlockController() {
        BiometricUnlockController biometricUnlockController = this.unlockController;
        if (biometricUnlockController != null) {
            return biometricUnlockController;
        }
        return null;
    }

    public final Job listenForQsExpandedChange() {
        return CoroutineTracingKt.launchTraced$default(this.applicationScope, "listenForQsExpandedChange", null, null, new C16501(null), 6);
    }

    public final void maybePerformPendingUnlock() {
        PendingUnlock pendingUnlock = this.pendingUnlock;
        if (pendingUnlock != null) {
            pendingUnlock.getClass();
            BiometricSourceType pendingUnlockType = pendingUnlock.getPendingUnlockType();
            PendingUnlock pendingUnlock2 = this.pendingUnlock;
            pendingUnlock2.getClass();
            if (onBiometricAuthenticated(pendingUnlockType, pendingUnlock2.isStrongBiometric)) {
                BiometricUnlockController unlockController = getUnlockController();
                PendingUnlock pendingUnlock3 = this.pendingUnlock;
                pendingUnlock3.getClass();
                BiometricSourceType pendingUnlockType2 = pendingUnlock3.getPendingUnlockType();
                PendingUnlock pendingUnlock4 = this.pendingUnlock;
                pendingUnlock4.getClass();
                unlockController.startWakeAndUnlock(pendingUnlockType2, pendingUnlock4.isStrongBiometric);
                this.pendingUnlock = null;
            }
        }
    }

    public final boolean onBiometricAuthenticated(BiometricSourceType biometricSourceType, boolean z) {
        if (biometricSourceType != BiometricSourceType.FACE || !getBypassEnabled()) {
            return true;
        }
        boolean zCanBypass = canBypass();
        if (!zCanBypass) {
            String string = StatusBarState.toString(this.statusBarStateController.getState());
            boolean z2 = this.launchingAffordance;
            boolean z3 = this.isPulseExpanding;
            boolean z4 = this.qsExpanded;
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("abort wakeAndUnlock statusBarStateController.state=", string, " launchingAffordance=", z2, " isPulseExpanding=");
            sbM.append(z3);
            sbM.append(" qsExpanded=");
            sbM.append(z4);
            Log.d("KeyguardBypassController", sbM.toString());
            if (this.isPulseExpanding || this.qsExpanded) {
                this.pendingUnlock = new PendingUnlock(biometricSourceType, z);
            }
        }
        return zCanBypass;
    }

    public final void onStartedGoingToSleep() {
        this.pendingUnlock = null;
    }

    public final void registerOnBypassStateChangedListener(OnBypassStateChangedListener onBypassStateChangedListener) {
        boolean zIsEmpty = this.listeners.isEmpty();
        this.listeners.add(onBypassStateChangedListener);
        if (zIsEmpty) {
            ((KeyguardStateControllerImpl) this.keyguardStateController).addCallback((Object) this.faceAuthEnabledChangedCallback);
        }
    }

    public final void setBouncerShowing(boolean z) {
        this.bouncerShowing = z;
    }

    public final void setLaunchingAffordance(boolean z) {
        this.launchingAffordance = z;
    }

    public final void setPulseExpanding(boolean z) {
        this.isPulseExpanding = z;
    }

    public final void setQsExpanded(boolean z) {
        this.qsExpanded = z;
    }

    public final void setUnlockController(BiometricUnlockController biometricUnlockController) {
        this.unlockController = biometricUnlockController;
    }

    public final void unregisterOnBypassStateChangedListener(OnBypassStateChangedListener onBypassStateChangedListener) {
        this.listeners.remove(onBypassStateChangedListener);
        if (this.listeners.isEmpty()) {
            ((KeyguardStateControllerImpl) this.keyguardStateController).removeCallback(this.faceAuthEnabledChangedCallback);
        }
    }
}
