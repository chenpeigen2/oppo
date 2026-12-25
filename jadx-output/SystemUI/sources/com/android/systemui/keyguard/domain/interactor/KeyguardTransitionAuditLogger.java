package com.android.systemui.keyguard.domain.interactor;

import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.keyguard.logging.KeyguardLogger;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryInteractor;
import com.android.systemui.keyguard.data.model.ShowWhenLockedActivityInfoModel;
import com.android.systemui.keyguard.shared.model.BurnInModel;
import com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel;
import com.android.systemui.keyguard.shared.model.DozeTransitionModel;
import com.android.systemui.keyguard.ui.viewmodel.AodBurnInViewModel;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.power.domain.interactor.PowerInteractor;
import com.android.systemui.power.shared.model.WakefulnessModel;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.statusbar.notification.stack.ui.viewmodel.SharedNotificationContainerViewModel;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardTransitionAuditLogger {
    private final AodBurnInViewModel aodBurnInViewModel;
    private final DeviceEntryInteractor deviceEntryInteractor;
    private final KeyguardTransitionInteractor interactor;
    private final KeyguardEnabledInteractor keyguardEnabledInteractor;
    private final KeyguardInteractor keyguardInteractor;
    private final KeyguardOcclusionInteractor keyguardOcclusionInteractor;
    private final KeyguardRootViewModel keyguardRootViewModel;
    private final KeyguardLogger logger;
    private final PowerInteractor powerInteractor;
    private final CoroutineScope scope;
    private final ShadeInteractor shadeInteractor;
    private final SharedNotificationContainerViewModel sharedNotificationContainerViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$1$1, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        public final class C02171 implements FlowCollector {
            public final /* synthetic */ int $r8$classId;
            public /* synthetic */ KeyguardTransitionAuditLogger this$0;

            public /* synthetic */ C02171(int i) {
                this.$r8$classId = i;
            }

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                switch (this.$r8$classId) {
                    case 0:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "WakefulnessModel", (WakefulnessModel) obj);
                        break;
                    case 1:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDozing", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 2:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDreaming", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 3:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDreamingWithOverlay", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 4:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDreamingNotDozing", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 5:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isKeyguardGoingAway", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 6:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, SeedlingMediaDataHandleUtils.KEY_IS_OCCLUDED, Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 7:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "keyguardTranslationY", Boxing.boxFloat(((Number) obj).floatValue()));
                        break;
                    case 8:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "BurnInModel (debounced)", (BurnInModel) obj);
                        break;
                    case 9:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isDismissible", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 10:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isShowing", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 11:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Notif: isOnLockscreen", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 12:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Doze transition", (DozeTransitionModel) obj);
                        break;
                    case 13:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "onCameraLaunchDetected", (CameraLaunchSourceModel) obj);
                        break;
                    case 14:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "showWhenLockedActivityInfo", (ShowWhenLockedActivityInfoModel) obj);
                        break;
                    case 15:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Shade: isUserInteracting", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 16:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Notif: bounds (debounced)", (NotificationContainerBounds) obj);
                        break;
                    case 17:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Notif: isOnLockscreenWithoutShade", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 18:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "DeviceEntry isUnlocked", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 19:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "isKeyguardEnabled", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    case 20:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Primary bouncer showing", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
                        break;
                    default:
                        this.this$0.logger.log(KeyguardTransitionAuditLoggerKt.TAG, LogLevel.VERBOSE, "Alternate bouncer showing", Boxing.boxBoolean(((Boolean) obj).booleanValue()));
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
            return KeyguardTransitionAuditLogger.this.new AnonymousClass1(continuation);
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
                StateFlow detailedWakefulness = KeyguardTransitionAuditLogger.this.powerInteractor.getDetailedWakefulness();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                C02171 c02171 = new C02171(0);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (detailedWakefulness.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$10, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass10 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass10(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass10(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass10) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsDozing = KeyguardTransitionAuditLogger.this.keyguardInteractor.isDozing();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(i2);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsDozing.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$11, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass11 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass11(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass11(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass11) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsDreaming = KeyguardTransitionAuditLogger.this.keyguardInteractor.isDreaming();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(2);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsDreaming.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$12, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass12 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass12(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass12(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass12) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowIsDreamingWithOverlay = KeyguardTransitionAuditLogger.this.keyguardInteractor.isDreamingWithOverlay();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(3);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsDreamingWithOverlay.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$13, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass13 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass13(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass13(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass13) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsDreamingNotDozing = KeyguardTransitionAuditLogger.this.keyguardInteractor.isDreamingNotDozing();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(4);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsDreamingNotDozing.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$14, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass14 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass14(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass14(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass14) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                SharedFlow sharedFlowIsKeyguardGoingAway = KeyguardTransitionAuditLogger.this.keyguardInteractor.isKeyguardGoingAway();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(5);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (sharedFlowIsKeyguardGoingAway.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$15, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass15 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass15(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass15(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass15) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardOccluded = KeyguardTransitionAuditLogger.this.keyguardInteractor.isKeyguardOccluded();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(6);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardOccluded.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$16, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass16 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass16(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass16(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass16) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow keyguardTranslationY = KeyguardTransitionAuditLogger.this.keyguardInteractor.getKeyguardTranslationY();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(7);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (keyguardTranslationY.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$17, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass17 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass17(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass17(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass17) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowDebounce = FlowKt.debounce(KeyguardTransitionAuditLogger.this.aodBurnInViewModel.getMovement(), 20L);
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(8);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDebounce.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$18, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass18 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass18(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass18(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass18) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardDismissible = KeyguardTransitionAuditLogger.this.keyguardInteractor.isKeyguardDismissible();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(9);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardDismissible.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$19, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass19 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass19(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass19(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass19) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardShowing = KeyguardTransitionAuditLogger.this.keyguardInteractor.isKeyguardShowing();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(10);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardShowing.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass2(continuation);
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
                Flow flowIsOnLockscreen = KeyguardTransitionAuditLogger.this.sharedNotificationContainerViewModel.isOnLockscreen();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(11);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowIsOnLockscreen.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$20, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass20 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass20(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass20(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass20) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow dozeTransitionModel = KeyguardTransitionAuditLogger.this.keyguardInteractor.getDozeTransitionModel();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(12);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (dozeTransitionModel.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$21, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass21 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass21(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass21(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass21) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow onCameraLaunchDetected = KeyguardTransitionAuditLogger.this.keyguardInteractor.getOnCameraLaunchDetected();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(13);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (onCameraLaunchDetected.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$22, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass22 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass22(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass22(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass22) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow showWhenLockedActivityInfo = KeyguardTransitionAuditLogger.this.keyguardOcclusionInteractor.getShowWhenLockedActivityInfo();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(14);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (showWhenLockedActivityInfo.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$3, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass3 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass3(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass3(continuation);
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
                StateFlow stateFlowIsUserInteracting = KeyguardTransitionAuditLogger.this.shadeInteractor.isUserInteracting();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(15);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsUserInteracting.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass4(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass4(continuation);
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
                Flow flowDebounce = FlowKt.debounce(KeyguardTransitionAuditLogger.this.sharedNotificationContainerViewModel.getBounds(), 20L);
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(16);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (flowDebounce.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$5, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass5 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass5(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass5(continuation);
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
                StateFlow stateFlowIsOnLockscreenWithoutShade = KeyguardTransitionAuditLogger.this.sharedNotificationContainerViewModel.isOnLockscreenWithoutShade();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(17);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsOnLockscreenWithoutShade.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$6, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass6 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass6(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass6(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass6) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsUnlocked = KeyguardTransitionAuditLogger.this.deviceEntryInteractor.isUnlocked();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(18);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsUnlocked.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$7, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass7 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass7(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass7(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass7) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlowIsKeyguardEnabled = KeyguardTransitionAuditLogger.this.keyguardEnabledInteractor.isKeyguardEnabled();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(19);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlowIsKeyguardEnabled.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$8, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass8 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass8(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass8(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass8) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow stateFlow = KeyguardTransitionAuditLogger.this.keyguardInteractor.primaryBouncerShowing;
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(20);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (stateFlow.collect(c02171, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardTransitionAuditLogger$start$9, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass9 extends SuspendLambda implements Function2 {
        int label;

        public AnonymousClass9(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyguardTransitionAuditLogger.this.new AnonymousClass9(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass9) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                StateFlow alternateBouncerShowing = KeyguardTransitionAuditLogger.this.keyguardInteractor.getAlternateBouncerShowing();
                KeyguardTransitionAuditLogger keyguardTransitionAuditLogger = KeyguardTransitionAuditLogger.this;
                AnonymousClass1.C02171 c02171 = new AnonymousClass1.C02171(21);
                c02171.this$0 = keyguardTransitionAuditLogger;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (alternateBouncerShowing.collect(c02171, this) == coroutine_suspended) {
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

    public KeyguardTransitionAuditLogger(CoroutineScope coroutineScope, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardInteractor keyguardInteractor, KeyguardLogger keyguardLogger, PowerInteractor powerInteractor, SharedNotificationContainerViewModel sharedNotificationContainerViewModel, KeyguardRootViewModel keyguardRootViewModel, AodBurnInViewModel aodBurnInViewModel, ShadeInteractor shadeInteractor, KeyguardOcclusionInteractor keyguardOcclusionInteractor, DeviceEntryInteractor deviceEntryInteractor, KeyguardEnabledInteractor keyguardEnabledInteractor) {
        this.scope = coroutineScope;
        this.interactor = keyguardTransitionInteractor;
        this.keyguardInteractor = keyguardInteractor;
        this.logger = keyguardLogger;
        this.powerInteractor = powerInteractor;
        this.sharedNotificationContainerViewModel = sharedNotificationContainerViewModel;
        this.keyguardRootViewModel = keyguardRootViewModel;
        this.aodBurnInViewModel = aodBurnInViewModel;
        this.shadeInteractor = shadeInteractor;
        this.keyguardOcclusionInteractor = keyguardOcclusionInteractor;
        this.deviceEntryInteractor = deviceEntryInteractor;
        this.keyguardEnabledInteractor = keyguardEnabledInteractor;
    }

    public final void start() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass1(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass2(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass3(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass4(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass5(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass6(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass7(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass8(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass9(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass10(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass11(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass12(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass13(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass14(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass15(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass16(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass17(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass18(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass19(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass20(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass21(null), 7);
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new AnonymousClass22(null), 7);
    }
}
