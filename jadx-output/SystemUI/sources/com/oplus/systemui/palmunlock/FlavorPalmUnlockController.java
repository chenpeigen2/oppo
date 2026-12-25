package com.oplus.systemui.palmunlock;

import android.content.Context;
import android.content.Intent;
import android.hardware.face.FaceManager;
import android.hardware.face.OplusFaceManager;
import android.os.UserHandle;
import android.util.Log;
import android.util.SparseBooleanArray;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.android.systemui.broadcast.BroadcastSender;
import com.android.systemui.deviceentry.shared.FaceAuthUiEvent;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.keyguard.powersave.KeyguardSuperPowerSaveCtrl;
import com.oplus.systemui.biometrics.face.FaceSwitchHelper;
import com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController;
import com.oplus.systemui.palmunlock.domain.PalmStateInteractor;
import com.oplus.systemui.palmunlock.helper.HandUpGestureHelper;
import com.oplus.systemui.palmunlock.utils.CoroutineScopeProvider;
import com.oplus.systemui.palmunlock.utils.LifecycleWrapper;
import com.oplus.systemui.palmunlock.utils.OplusFaceManagerHelper$Call;
import com.oplus.systemui.palmunlock.utils.OplusFaceManagerHelper$Cmd;
import com.oplusos.systemui.common.util.LogUtil;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class FlavorPalmUnlockController extends PalmUnlockController {
    private static final String ACTION_PALM_UNLOCK = "oplus.intent.action.systemui.ACTION_PALM_UNLOCK";
    public static final Companion Companion = new Companion();
    private static final String OPLUS_CUSTOMIZE_PALM_SECURITY_VERIFY_SWITCH = "oplus_customize_palm_security_verify_switch";
    private static final String OPLUS_CUSTOMIZE_PALM_UNLOCK_APP_ENCRYPTION_SWITCH = "oplus_customize_palm_unlock_app_encryption_switch";
    private static final String OPLUS_CUSTOMIZE_PALM_UNLOCK_FILE_ENCRYPTION_SWITCH = "oplus_customize_palm_unlock_file_encryption_switch";
    private static final String OPLUS_CUSTOMIZE_PALM_UNLOCK_SWITCH_SETTINGS = "oplus_customize_palm_unlock_switch";
    private static final String PERMISSION_OPLUS_COMPONENT_SAFE = "oplus.permission.OPLUS_COMPONENT_SAFE";
    private static final String TAG = "FlavorPalmUnlockController";
    private final BroadcastSender broadcastSender;
    private final Context context;
    private final LifecycleWrapper faceErrorListenLifecycle;
    private final HandUpGestureHelper handUpGestureHelper;
    private final Lazy keyguardUpdateMonitorLazy;
    private FaceAuthUiEvent mCurFaceAuthUiEvent;
    private FaceAuthUiEvent mPendingFaceAuthUiEvent;
    private final kotlin.Lazy oplusFaceManager$delegate;
    private final PalmEnrollManager palmEnrollManager;
    private final PalmStateInteractor palmStateInteractor;
    public boolean palmUnlocked;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.FlavorPalmUnlockController$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.FlavorPalmUnlockController$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07871 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ FlavorPalmUnlockController this$0;

            public /* synthetic */ C07871(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.faceErrorListenLifecycle.getLifecycleRegistry().setCurrentState(((Boolean) obj).booleanValue() ? Lifecycle.State.RESUMED : Lifecycle.State.STARTED);
                        break;
                    default:
                        int iIntValue = ((Number) obj).intValue();
                        FlavorPalmUnlockController flavorPalmUnlockController = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            KeyguardService$$ExternalSyntheticOutline0.m(iIntValue, "FaceErrorByCancel() called , collect ", "FlavorPalmUnlockController-->", "SystemUi--Keyguard");
                        }
                        if (iIntValue == 5) {
                            FaceAuthUiEvent faceAuthUiEvent = flavorPalmUnlockController.mPendingFaceAuthUiEvent;
                            if (faceAuthUiEvent != null) {
                                Boxing.boxBoolean(((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).requestFaceAuth(faceAuthUiEvent.getReason()));
                            }
                            flavorPalmUnlockController.mPendingFaceAuthUiEvent = null;
                        }
                        break;
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlavorPalmUnlockController.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow palmHandUpUnlockEnableModel = FlavorPalmUnlockController.this.palmStateInteractor.getPalmHandUpUnlockEnableModel();
                FlavorPalmUnlockController flavorPalmUnlockController = FlavorPalmUnlockController.this;
                C07871 c07871 = new C07871(0);
                c07871.this$0 = flavorPalmUnlockController;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (palmHandUpUnlockEnableModel.collect(c07871, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Regex$$ExternalSyntheticBUOutline0.m$1();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.FlavorPalmUnlockController$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.FlavorPalmUnlockController$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ FlavorPalmUnlockController this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.palmunlock.FlavorPalmUnlockController$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C07881 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ FlavorPalmUnlockController this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07881(FlavorPalmUnlockController flavorPalmUnlockController, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = flavorPalmUnlockController;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07881(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07881) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        Flow faceErrorByCancel = this.this$0.palmStateInteractor.getFaceErrorByCancel();
                        FlavorPalmUnlockController flavorPalmUnlockController = this.this$0;
                        AnonymousClass1.C07871 c07871 = new AnonymousClass1.C07871(i2);
                        c07871.this$0 = flavorPalmUnlockController;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (faceErrorByCancel.collect(c07871, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(FlavorPalmUnlockController flavorPalmUnlockController, Continuation continuation) {
                super(2, continuation);
                this.this$0 = flavorPalmUnlockController;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, continuation);
                anonymousClass1.L$0 = obj;
                return anonymousClass1;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new C07881(this.this$0, null), 3);
                FlavorPalmUnlockController flavorPalmUnlockController = this.this$0;
                FlavorPalmUnlockController$2$1$$ExternalSyntheticLambda0 flavorPalmUnlockController$2$1$$ExternalSyntheticLambda0 = new FlavorPalmUnlockController$2$1$$ExternalSyntheticLambda0();
                flavorPalmUnlockController$2$1$$ExternalSyntheticLambda0.f$0 = flavorPalmUnlockController;
                VarHandle.storeStoreFence();
                jobLaunch$default.invokeOnCompletion(flavorPalmUnlockController$2$1$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlavorPalmUnlockController.this.new AnonymousClass2(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleWrapper lifecycleWrapper = FlavorPalmUnlockController.this.faceErrorListenLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(FlavorPalmUnlockController.this, null);
                this.label = 1;
                if (RepeatOnLifecycleKt.repeatOnLifecycle(lifecycleWrapper, state, anonymousClass1, this) == coroutine_suspended) {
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
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.FlavorPalmUnlockController$faceAuthStart$2, reason: invalid class name and case insensitive filesystem */
    final class C21292 extends SuspendLambda implements Function2 {
        final /* synthetic */ FaceAuthUiEvent $faceAuthUiEvent;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C21292(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
            super(2, continuation);
            this.$faceAuthUiEvent = faceAuthUiEvent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlavorPalmUnlockController.this.new C21292(this.$faceAuthUiEvent, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C21292) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            OplusFaceManagerHelper$Cmd.INSTANCE.sendCmdPalmAuthStart(FlavorPalmUnlockController.this.getOplusFaceManager(), FlavorPalmUnlockController.this.isFaceUnlockEnrolledAndEnable(), ((Boolean) FlavorPalmUnlockController.this.palmStateInteractor.isUnlockValid().getValue()).booleanValue(), this.$faceAuthUiEvent);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: $r8$lambda$-7EfnvgZQxpr2O1h8c9jA6ztMTM, reason: not valid java name */
    public static OplusFaceManager m10353$r8$lambda$7EfnvgZQxpr2O1h8c9jA6ztMTM(FlavorPalmUnlockController flavorPalmUnlockController) {
        return new OplusFaceManager(flavorPalmUnlockController.context);
    }

    public FlavorPalmUnlockController(HandUpGestureHelper handUpGestureHelper, Context context, PalmStateInteractor palmStateInteractor, BroadcastSender broadcastSender, PalmEnrollManager palmEnrollManager, Lazy lazy) {
        this.handUpGestureHelper = handUpGestureHelper;
        this.context = context;
        this.palmStateInteractor = palmStateInteractor;
        this.broadcastSender = broadcastSender;
        this.palmEnrollManager = palmEnrollManager;
        this.keyguardUpdateMonitorLazy = lazy;
        FlavorPalmUnlockController$$ExternalSyntheticLambda0 flavorPalmUnlockController$$ExternalSyntheticLambda0 = new FlavorPalmUnlockController$$ExternalSyntheticLambda0();
        flavorPalmUnlockController$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.oplusFaceManager$delegate = LazyKt__LazyJVMKt.lazy(flavorPalmUnlockController$$ExternalSyntheticLambda0);
        this.faceErrorListenLifecycle = new LifecycleWrapper();
        CoroutineScopeProvider coroutineScopeProvider = CoroutineScopeProvider.INSTANCE;
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass1(null), 3);
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass2(null), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final OplusFaceManager getOplusFaceManager() {
        return (OplusFaceManager) this.oplusFaceManager$delegate.getValue();
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final void faceAuthCancel() {
        OplusFaceManagerHelper$Cmd.INSTANCE.sendCmdPalmAuthCancel(getOplusFaceManager(), ((Boolean) this.palmStateInteractor.isUnlockValid().getValue()).booleanValue());
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public Object faceAuthStart(FaceAuthUiEvent faceAuthUiEvent, Continuation continuation) {
        this.mCurFaceAuthUiEvent = faceAuthUiEvent;
        Object objWithContext = BuildersKt.withContext(Dispatchers.getIO(), new C21292(faceAuthUiEvent, null), continuation);
        return objWithContext == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objWithContext : Unit.INSTANCE;
    }

    public final BroadcastSender getBroadcastSender() {
        return this.broadcastSender;
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public void handleFaceEnrollmentsChanged(int i, SparseBooleanArray sparseBooleanArray) {
        this.palmEnrollManager.handleFaceEnrolledChanged(i, sparseBooleanArray);
    }

    public final boolean isFaceUnlockEnrolledAndEnable() {
        return FaceSwitchHelper.getInstance(this.context).mFaceUnlockEnable && ((KeyguardUpdateMonitor) this.keyguardUpdateMonitorLazy.get()).isFaceEnrolled();
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean isPalmEnrolled(int i) {
        return this.palmEnrollManager.isPalmEnrolled(i);
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean isPalmUnlockFillLightValid() {
        return ((Boolean) this.palmStateInteractor.isFillLightValid().getValue()).booleanValue();
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean isPalmUnlockStayOnValid() {
        return ((Boolean) this.palmStateInteractor.isStayOnValid().getValue()).booleanValue();
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean isPalmUnlockValid() {
        return ((Boolean) this.palmStateInteractor.isUnlockValid().getValue()).booleanValue();
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean isPalmUnlocked() {
        return this.palmUnlocked;
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean isRequestPalmUnlockOnly() {
        return ((Boolean) this.palmStateInteractor.getPalmHandUpUnlockEnableModel().getValue()).booleanValue() && this.mCurFaceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_HAND_UP;
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public boolean needSkipOccluded(FaceAuthUiEvent faceAuthUiEvent) {
        return ((Boolean) this.palmStateInteractor.getPalmHandUpUnlockEnableModel().getValue()).booleanValue() && faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_HAND_UP;
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public void onFaceAuthenticationSucceeded(FaceManager.AuthenticationResult authenticationResult) {
        int biometricId = authenticationResult.getFace().getBiometricId();
        boolean zIsPalmType = OplusFaceManagerHelper$Call.INSTANCE.isPalmType(getOplusFaceManager(), authenticationResult.getFace());
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m("onFaceAuthenticationSucceeded() called with: fid = 0x", Integer.toHexString(biometricId), ", isPalmType = ", zIsPalmType, " , result = ");
            sbM.append(authenticationResult);
            Log.d("SystemUi--Keyguard", "FlavorPalmUnlockController-->".concat(sbM.toString()));
        }
        if (zIsPalmType) {
            this.palmUnlocked = true;
            Intent intent = new Intent();
            intent.setAction(ACTION_PALM_UNLOCK);
            this.broadcastSender.sendBroadcastAsUser(intent, UserHandle.ALL, "oplus.permission.OPLUS_COMPONENT_SAFE");
        }
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public void requestStartListenFaceWhenRunning(FaceAuthUiEvent faceAuthUiEvent, boolean z, boolean z2) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FlavorPalmUnlockController-->".concat("requestStartListenFaceWhenRunning() called , isFaceEnable = " + isFaceUnlockEnrolledAndEnable() + " , isPalmEnable = " + this.palmStateInteractor.isUnlockValid().getValue() + ", curFaceAuthEvent = " + this.mCurFaceAuthUiEvent + " , canRunFaceAuth = " + z + ", cancellationInProgress = " + z2 + ", faceAuthUiEvent = " + faceAuthUiEvent));
        }
        if (z && !z2 && isFaceUnlockEnrolledAndEnable() && ((Boolean) this.palmStateInteractor.isUnlockValid().getValue()).booleanValue() && this.mCurFaceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_HAND_UP) {
            if (faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_SCREEN_ON || faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_LIFT_HAND || faceAuthUiEvent == FaceAuthUiEvent.FACE_AUTH_TRIGGERED_GESTURE_DOUBLE_TAP_SCREEN) {
                this.mPendingFaceAuthUiEvent = faceAuthUiEvent;
                ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).cancelFaceAuth();
            }
        }
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final void resetMode() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "FlavorPalmUnlockController--> resetMode ...");
        }
        this.palmUnlocked = false;
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public final boolean shouldFilterOutAuthVibrate() {
        return !((Boolean) this.palmStateInteractor.isScreenOn().getValue()).booleanValue();
    }

    @Override // com.oplus.systemui.common.flavor.palmunlock.PalmUnlockController
    public void switchPalmUnlockWhenSuperPowerChanged(KeyguardSuperPowerSaveCtrl keyguardSuperPowerSaveCtrl) {
        keyguardSuperPowerSaveCtrl.updateSecurityValueForPalm(OPLUS_CUSTOMIZE_PALM_UNLOCK_SWITCH_SETTINGS);
        keyguardSuperPowerSaveCtrl.updateSecurityValueForPalm(OPLUS_CUSTOMIZE_PALM_UNLOCK_APP_ENCRYPTION_SWITCH);
        keyguardSuperPowerSaveCtrl.updateSecurityValueForPalm(OPLUS_CUSTOMIZE_PALM_UNLOCK_FILE_ENCRYPTION_SWITCH);
        keyguardSuperPowerSaveCtrl.updateSecurityValueForPalm(OPLUS_CUSTOMIZE_PALM_SECURITY_VERIFY_SWITCH);
    }
}
