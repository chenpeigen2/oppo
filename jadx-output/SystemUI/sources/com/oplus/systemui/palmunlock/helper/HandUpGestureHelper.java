package com.oplus.systemui.palmunlock.helper;

import android.content.Context;
import android.hardware.face.OplusFaceManager;
import android.os.PowerManager;
import android.util.Log;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.RepeatOnLifecycleKt;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dependency;
import com.oplus.systemui.palmunlock.domain.HandUpInteractor;
import com.oplus.systemui.palmunlock.utils.CoroutineScopeProvider;
import com.oplus.systemui.palmunlock.utils.LifecycleWrapper;
import com.oplus.systemui.palmunlock.utils.OplusFaceManagerHelper$Cmd;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class HandUpGestureHelper {
    public static final Companion Companion = new Companion();
    private static final String TAG = "HandUpGestureHelper";
    public static final String WAKE_LOCK_TIMEOUT_TAG = "PALM_DETECT_TIMEOUT_TAG";
    private static final String WAKE_TAG_HAND_UP_GESTURE = "oplus.wakeup.gesture:HAND_UP";
    private final Context context;
    private final HandUpInteractor handUpInteractor;
    private OplusFaceManager mOplusFaceManager;
    private final PowerManager mPowerManager;
    private PowerManager.WakeLock mWakeLock;
    private Job palmDetectTimeOutJob;
    private final LifecycleWrapper palmUnlockLifecycle = new LifecycleWrapper();
    private final LifecycleWrapper screenTurnOnStateLifecycle = new LifecycleWrapper();
    private final LifecycleWrapper handUpSensorLifecycle = new LifecycleWrapper();
    private final LifecycleWrapper palmUnlockRunningLifecycle = new LifecycleWrapper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$1$1, reason: invalid class name and collision with other inner class name */
        public final class C07891 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ HandUpGestureHelper this$0;

            public /* synthetic */ C07891(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.palmUnlockLifecycle.getLifecycleRegistry().setCurrentState(((Boolean) obj).booleanValue() ? Lifecycle.State.RESUMED : Lifecycle.State.STARTED);
                        break;
                    case 1:
                        this.this$0.handUpSensorLifecycle.getLifecycleRegistry().setCurrentState(((Boolean) obj).booleanValue() ? Lifecycle.State.RESUMED : Lifecycle.State.STARTED);
                        break;
                    case 2:
                        boolean zBooleanValue = ((Boolean) obj).booleanValue();
                        OplusFaceManagerHelper$Cmd oplusFaceManagerHelper$Cmd = OplusFaceManagerHelper$Cmd.INSTANCE;
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        oplusFaceManagerHelper$Cmd.sendCmdScreenState(handUpGestureHelper.mOplusFaceManager, zBooleanValue);
                        handUpGestureHelper.screenTurnOnStateLifecycle.getLifecycleRegistry().setCurrentState(zBooleanValue ? Lifecycle.State.STARTED : Lifecycle.State.RESUMED);
                        break;
                    case 3:
                        boolean zBooleanValue2 = ((Boolean) obj).booleanValue();
                        HandUpGestureHelper handUpGestureHelper2 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("PalmUnlockRunningStateModel collect , running = ", "HandUpGestureHelper-->", "SystemUi--Keyguard", zBooleanValue2);
                        }
                        if (zBooleanValue2) {
                            HandUpGestureHelper.access$startPalmDetectTimeout(handUpGestureHelper2);
                        } else {
                            HandUpGestureHelper.access$removePalmDetectTimeout(handUpGestureHelper2);
                        }
                        handUpGestureHelper2.palmUnlockRunningLifecycle.getLifecycleRegistry().setCurrentState(zBooleanValue2 ? Lifecycle.State.RESUMED : Lifecycle.State.STARTED);
                        break;
                    case 4:
                        float fFloatValue = ((Number) obj).floatValue();
                        HandUpGestureHelper handUpGestureHelper3 = this.this$0;
                        if (fFloatValue != -1.0f && fFloatValue <= 2.0f) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "HandUpGestureHelper-->".concat("LightSensorModel collect , light = " + fFloatValue + " "));
                            }
                            handUpGestureHelper3.mWakeLock.acquire(100L);
                            HandUpGestureHelper.access$removePalmDetectTimeout(handUpGestureHelper3);
                        }
                        break;
                    case 5:
                        boolean zBooleanValue3 = ((Boolean) obj).booleanValue();
                        HandUpGestureHelper handUpGestureHelper4 = this.this$0;
                        if (zBooleanValue3 && !((Boolean) handUpGestureHelper4.handUpInteractor.getScreenTurnedOnModel().getValue()).booleanValue()) {
                            handUpGestureHelper4.mWakeLock.acquire(100L);
                            HandUpGestureHelper.access$removePalmDetectTimeout(handUpGestureHelper4);
                        }
                        break;
                    default:
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        long jLongValue = ((Number) this.this$0.handUpInteractor.getGestureSleepTimeStamp().getValue()).longValue();
                        long j = jCurrentTimeMillis - jLongValue;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jCurrentTimeMillis, "HandUpSensorTrigger collect return ! curStamp = ", " , gestureStamp = ");
                            sbM.append(jLongValue);
                            sbM.append(" , diff = ");
                            sbM.append(j);
                            Log.d("SystemUi--Keyguard", "HandUpGestureHelper-->".concat(sbM.toString()));
                        }
                        if (j >= 3000) {
                            ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).requestFaceAuth("Face auth start because hand up");
                            break;
                        } else {
                            break;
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
            return HandUpGestureHelper.this.new AnonymousClass1(continuation);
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
                StateFlow palmUnlockEnableModel = HandUpGestureHelper.this.handUpInteractor.getPalmUnlockEnableModel();
                HandUpGestureHelper handUpGestureHelper = HandUpGestureHelper.this;
                C07891 c07891 = new C07891(0);
                c07891.this$0 = handUpGestureHelper;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (palmUnlockEnableModel.collect(c07891, this) == coroutine_suspended) {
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
    /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HandUpGestureHelper this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$2$1$1, reason: invalid class name and collision with other inner class name */
            final class C07901 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
                /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$2$1$1$1, reason: invalid class name and collision with other inner class name */
                public final class C07911 implements FlowCollector {
                    public static final C07911 INSTANCE = new C07911();

                    @Override // kotlinx.coroutines.flow.FlowCollector
                    public final Object emit(Object obj, Continuation continuation) {
                        ((Number) obj).longValue();
                        return Unit.INSTANCE;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07901(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07901(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07901) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow gestureSleepTimeStamp = this.this$0.handUpInteractor.getGestureSleepTimeStamp();
                        this.label = 1;
                        if (gestureSleepTimeStamp.collect(C07911.INSTANCE, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$2$1$2, reason: invalid class name and collision with other inner class name */
            final class C07922 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07922(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07922(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07922) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    int i2 = 1;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow handUpGestureEnableModel = this.this$0.handUpInteractor.getHandUpGestureEnableModel();
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        AnonymousClass1.C07891 c07891 = new AnonymousClass1.C07891(i2);
                        c07891.this$0 = handUpGestureHelper;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (handUpGestureEnableModel.collect(c07891, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$2$1$4, reason: invalid class name */
            final class AnonymousClass4 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass4(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass4(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow screenTurnedOnModel = this.this$0.handUpInteractor.getScreenTurnedOnModel();
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        AnonymousClass1.C07891 c07891 = new AnonymousClass1.C07891(2);
                        c07891.this$0 = handUpGestureHelper;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (screenTurnedOnModel.collect(c07891, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                super(2, continuation);
                this.this$0 = handUpGestureHelper;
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
                BuildersKt.launch$default(coroutineScope, null, null, new C07901(this.this$0, null), 3);
                Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new C07922(this.this$0, null), 3);
                HandUpGestureHelper handUpGestureHelper = this.this$0;
                HandUpGestureHelper$$ExternalSyntheticLambda0 handUpGestureHelper$$ExternalSyntheticLambda0 = new HandUpGestureHelper$$ExternalSyntheticLambda0(1);
                handUpGestureHelper$$ExternalSyntheticLambda0.f$0 = handUpGestureHelper;
                VarHandle.storeStoreFence();
                jobLaunch$default.invokeOnCompletion(handUpGestureHelper$$ExternalSyntheticLambda0);
                Job jobLaunch$default2 = BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass4(this.this$0, null), 3);
                HandUpGestureHelper handUpGestureHelper2 = this.this$0;
                HandUpGestureHelper$$ExternalSyntheticLambda0 handUpGestureHelper$$ExternalSyntheticLambda02 = new HandUpGestureHelper$$ExternalSyntheticLambda0(2);
                handUpGestureHelper$$ExternalSyntheticLambda02.f$0 = handUpGestureHelper2;
                VarHandle.storeStoreFence();
                jobLaunch$default2.invokeOnCompletion(handUpGestureHelper$$ExternalSyntheticLambda02);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HandUpGestureHelper.this.new AnonymousClass2(continuation);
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
                LifecycleWrapper lifecycleWrapper = HandUpGestureHelper.this.palmUnlockLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(HandUpGestureHelper.this, null);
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
    /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$3, reason: invalid class name */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$3$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HandUpGestureHelper this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$3$1$1, reason: invalid class name and collision with other inner class name */
            final class C07931 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07931(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07931(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07931) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow palmUnlockRunningStateModel = this.this$0.handUpInteractor.getPalmUnlockRunningStateModel();
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        AnonymousClass1.C07891 c07891 = new AnonymousClass1.C07891(3);
                        c07891.this$0 = handUpGestureHelper;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (palmUnlockRunningStateModel.collect(c07891, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                super(2, continuation);
                this.this$0 = handUpGestureHelper;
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
                Job jobLaunch$default = BuildersKt.launch$default(coroutineScope, null, null, new C07931(this.this$0, null), 3);
                HandUpGestureHelper handUpGestureHelper = this.this$0;
                HandUpGestureHelper$$ExternalSyntheticLambda0 handUpGestureHelper$$ExternalSyntheticLambda0 = new HandUpGestureHelper$$ExternalSyntheticLambda0(3);
                handUpGestureHelper$$ExternalSyntheticLambda0.f$0 = handUpGestureHelper;
                VarHandle.storeStoreFence();
                jobLaunch$default.invokeOnCompletion(handUpGestureHelper$$ExternalSyntheticLambda0);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HandUpGestureHelper.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleWrapper lifecycleWrapper = HandUpGestureHelper.this.screenTurnOnStateLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(HandUpGestureHelper.this, null);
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
    /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$4, reason: invalid class name */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$4$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HandUpGestureHelper this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$4$1$1, reason: invalid class name and collision with other inner class name */
            final class C07941 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07941(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07941(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07941) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        StateFlow lightSensorModel = this.this$0.handUpInteractor.getLightSensorModel();
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        AnonymousClass1.C07891 c07891 = new AnonymousClass1.C07891(4);
                        c07891.this$0 = handUpGestureHelper;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (lightSensorModel.collect(c07891, this) == coroutine_suspended) {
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
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$4$1$2, reason: invalid class name */
            final class AnonymousClass2 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass2(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new AnonymousClass2(this.this$0, continuation);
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
                        StateFlow stateFlowIsPalmAcquired = this.this$0.handUpInteractor.isPalmAcquired();
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        AnonymousClass1.C07891 c07891 = new AnonymousClass1.C07891(5);
                        c07891.this$0 = handUpGestureHelper;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (stateFlowIsPalmAcquired.collect(c07891, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                super(2, continuation);
                this.this$0 = handUpGestureHelper;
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
                BuildersKt.launch$default(coroutineScope, null, null, new C07941(this.this$0, null), 3);
                BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass2(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HandUpGestureHelper.this.new AnonymousClass4(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass4) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleWrapper lifecycleWrapper = HandUpGestureHelper.this.palmUnlockRunningLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(HandUpGestureHelper.this, null);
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
    /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$5, reason: invalid class name */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$5$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            private /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ HandUpGestureHelper this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.oplus.systemui.palmunlock.helper.HandUpGestureHelper$5$1$1, reason: invalid class name and collision with other inner class name */
            final class C07951 extends SuspendLambda implements Function2 {
                int label;
                final /* synthetic */ HandUpGestureHelper this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C07951(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = handUpGestureHelper;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C07951(this.this$0, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C07951) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    int i = this.label;
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        SharedFlow handUpSensorTrigger = this.this$0.handUpInteractor.getHandUpSensorTrigger();
                        HandUpGestureHelper handUpGestureHelper = this.this$0;
                        AnonymousClass1.C07891 c07891 = new AnonymousClass1.C07891(6);
                        c07891.this$0 = handUpGestureHelper;
                        VarHandle.storeStoreFence();
                        this.label = 1;
                        if (handUpSensorTrigger.collect(c07891, this) == coroutine_suspended) {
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

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(HandUpGestureHelper handUpGestureHelper, Continuation continuation) {
                super(2, continuation);
                this.this$0 = handUpGestureHelper;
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
                BuildersKt.launch$default(coroutineScope, null, null, new C07951(this.this$0, null), 3);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return HandUpGestureHelper.this.new AnonymousClass5(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass5) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                LifecycleWrapper lifecycleWrapper = HandUpGestureHelper.this.handUpSensorLifecycle;
                Lifecycle.State state = Lifecycle.State.RESUMED;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(HandUpGestureHelper.this, null);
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

    public HandUpGestureHelper(Context context, HandUpInteractor handUpInteractor) {
        this.context = context;
        this.handUpInteractor = handUpInteractor;
        this.mWakeLock = ((PowerManager) context.getSystemService("power")).newWakeLock(268435466, "oplus.wakeup.gesture:HAND_UP");
        this.mOplusFaceManager = new OplusFaceManager(context);
        this.mPowerManager = (PowerManager) context.getSystemService("power");
        CoroutineScopeProvider coroutineScopeProvider = CoroutineScopeProvider.INSTANCE;
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass1(null), 3);
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass2(null), 3);
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass3(null), 3);
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass4(null), 3);
        BuildersKt.launch$default(coroutineScopeProvider.getMainScope(), null, null, new AnonymousClass5(null), 3);
    }

    public static final void access$removePalmDetectTimeout(HandUpGestureHelper handUpGestureHelper) {
        handUpGestureHelper.getClass();
        BuildersKt.launch$default(CoroutineScopeProvider.INSTANCE.getIoScope(), null, null, new HandUpGestureHelper$removePalmDetectTimeout$1(handUpGestureHelper, null), 3);
    }

    public static final void access$startPalmDetectTimeout(HandUpGestureHelper handUpGestureHelper) {
        if (((Boolean) handUpGestureHelper.handUpInteractor.getScreenTurnedOnModel().getValue()).booleanValue()) {
            return;
        }
        PowerManager.WakeLock wakeLockNewWakeLock = handUpGestureHelper.mPowerManager.newWakeLock(1, WAKE_LOCK_TIMEOUT_TAG);
        Job job = handUpGestureHelper.palmDetectTimeOutJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        Job jobLaunch$default = BuildersKt.launch$default(CoroutineScopeProvider.INSTANCE.getIoScope(), null, null, new HandUpGestureHelper$startPalmDetectTimeout$1(wakeLockNewWakeLock, null), 3);
        HandUpGestureHelper$$ExternalSyntheticLambda0 handUpGestureHelper$$ExternalSyntheticLambda0 = new HandUpGestureHelper$$ExternalSyntheticLambda0(0);
        handUpGestureHelper$$ExternalSyntheticLambda0.f$0 = wakeLockNewWakeLock;
        VarHandle.storeStoreFence();
        jobLaunch$default.invokeOnCompletion(handUpGestureHelper$$ExternalSyntheticLambda0);
        handUpGestureHelper.palmDetectTimeOutJob = jobLaunch$default;
    }

    public final Context getContext() {
        return this.context;
    }
}
