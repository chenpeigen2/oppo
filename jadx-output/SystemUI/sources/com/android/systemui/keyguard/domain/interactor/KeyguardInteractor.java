package com.android.systemui.keyguard.domain.interactor;

import android.graphics.Point;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.android.systemui.bouncer.data.repository.KeyguardBouncerRepository;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.common.ui.domain.interactor.ConfigurationInteractor;
import com.android.systemui.keyguard.data.repository.KeyguardOcclusionRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepository;
import com.android.systemui.keyguard.data.repository.KeyguardRepositoryImpl;
import com.android.systemui.keyguard.data.repository.KeyguardTransitionRepository;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.CameraLaunchSourceModel;
import com.android.systemui.keyguard.shared.model.CameraLaunchType;
import com.android.systemui.keyguard.shared.model.DozeStateModel;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.TransitionInfo;
import com.android.systemui.keyguard.shared.model.TransitionStep;
import com.android.systemui.log.table.DiffableExtensionsKt;
import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.data.repository.ShadeConfigRepository;
import com.android.systemui.shade.data.repository.ShadeRepository;
import com.android.systemui.wallpapers.domain.interactor.WallpaperFocalAreaInteractor;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharedFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardInteractor {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardInteractor";
    private final MutableStateFlow _notificationPlaceholderBounds = StateFlowKt.MutableStateFlow(new NotificationContainerBounds());
    private final StateFlow alternateBouncerShowing;
    private final Flow ambientIndicationVisible;
    private final Lazy animateDozingTransitions$delegate;
    private final CoroutineScope applicationScope;
    private final StateFlow asleepKeyguardState;
    private final StateFlow biometricUnlockState;
    private final Flow dismissAlpha;
    private Job dismissKeyguardUserSwitchRetryJob;
    private final Flow dozeAmount;
    private final Flow dozeTimeTick;
    private final StateFlow dozeTransitionModel;
    private final Flow faceSensorLocation;
    private final Flow fingerprintSensorLocation;
    private final Provider fromAlternateBouncerTransitionInteractor;
    private final Provider fromDreamingTransitionInteractor;
    private final Provider fromGoneTransitionInteractor;
    private final Provider fromLockscreenTransitionInteractor;
    private final Provider fromOccludedTransitionInteractor;
    private final Provider fromPrimaryBouncerTransitionInteractor;
    private final StateFlow hasTrust;
    private final StateFlow isAodAvailable;
    private final StateFlow isAodIsShow;
    private final StateFlow isDozing;
    private final StateFlow isDreaming;
    private final Flow isDreamingAny;
    private final StateFlow isDreamingNotDozing;
    private final Flow isDreamingWithOverlay;
    private final Flow isEncryptedOrLockdown;
    private final StateFlow isKeyguardDismissible;
    private final SharedFlow isKeyguardGoingAway;
    private final StateFlow isKeyguardOccluded;
    private final StateFlow isKeyguardShowing;
    private final Flow isKeyguardVisible;
    private final Flow isLockscreenCameraActive;
    private final Flow isPulsing;
    private final Flow isQuickSettingsVisible;
    private final Flow isSecureCameraActive;
    private final KeyguardOcclusionRepository keyguardOcclusionRepository;
    private final KeyguardTransitionInteractor keyguardTransitionInteractor;
    private final KeyguardTransitionRepository keyguardTransitionRepository;
    private final Flow keyguardTranslationY;
    private final dagger.Lazy keyguardUpdateMonitor;
    private final Flow lastRootViewTapPosition;
    private final LockPatternUtils lockPatternUtils;
    private final Lazy notificationContainerBounds$delegate;
    private final Flow onCameraLaunchDetected;
    private final StateFlow panelAlpha;
    public final StateFlow primaryBouncerShowing;
    private final KeyguardRepository repository;
    private final Flow showDismissibleKeyguard;
    private final StateFlow statusBarState;
    private final Lazy topClippingBounds$delegate;
    private final WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor;
    private final StateFlow zoomOut;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    final class LockscreenCameraRelatedEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LockscreenCameraRelatedEventType[] $VALUES;
        public static final LockscreenCameraRelatedEventType LockscreenCameraLaunched;
        public static final LockscreenCameraRelatedEventType ShowWhenLockedLeftTop;

        static {
            LockscreenCameraRelatedEventType lockscreenCameraRelatedEventType = new LockscreenCameraRelatedEventType("LockscreenCameraLaunched", 0);
            LockscreenCameraLaunched = lockscreenCameraRelatedEventType;
            LockscreenCameraRelatedEventType lockscreenCameraRelatedEventType2 = new LockscreenCameraRelatedEventType("ShowWhenLockedLeftTop", 1);
            ShowWhenLockedLeftTop = lockscreenCameraRelatedEventType2;
            LockscreenCameraRelatedEventType[] lockscreenCameraRelatedEventTypeArr = {lockscreenCameraRelatedEventType, lockscreenCameraRelatedEventType2};
            $VALUES = lockscreenCameraRelatedEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(lockscreenCameraRelatedEventTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LockscreenCameraRelatedEventType valueOf(String str) {
            return (LockscreenCameraRelatedEventType) Enum.valueOf(LockscreenCameraRelatedEventType.class, str);
        }

        public static LockscreenCameraRelatedEventType[] values() {
            return (LockscreenCameraRelatedEventType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    final class SecureCameraRelatedEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ SecureCameraRelatedEventType[] $VALUES;
        public static final SecureCameraRelatedEventType InGoneState;
        public static final SecureCameraRelatedEventType KeyguardBecameVisible;
        public static final SecureCameraRelatedEventType PrimaryBouncerBecameVisible;
        public static final SecureCameraRelatedEventType SecureCameraLaunched;

        static {
            SecureCameraRelatedEventType secureCameraRelatedEventType = new SecureCameraRelatedEventType("KeyguardBecameVisible", 0);
            KeyguardBecameVisible = secureCameraRelatedEventType;
            SecureCameraRelatedEventType secureCameraRelatedEventType2 = new SecureCameraRelatedEventType("PrimaryBouncerBecameVisible", 1);
            PrimaryBouncerBecameVisible = secureCameraRelatedEventType2;
            SecureCameraRelatedEventType secureCameraRelatedEventType3 = new SecureCameraRelatedEventType("SecureCameraLaunched", 2);
            SecureCameraLaunched = secureCameraRelatedEventType3;
            SecureCameraRelatedEventType secureCameraRelatedEventType4 = new SecureCameraRelatedEventType("InGoneState", 3);
            InGoneState = secureCameraRelatedEventType4;
            SecureCameraRelatedEventType[] secureCameraRelatedEventTypeArr = {secureCameraRelatedEventType, secureCameraRelatedEventType2, secureCameraRelatedEventType3, secureCameraRelatedEventType4};
            $VALUES = secureCameraRelatedEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(secureCameraRelatedEventTypeArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static SecureCameraRelatedEventType valueOf(String str) {
            return (SecureCameraRelatedEventType) Enum.valueOf(SecureCameraRelatedEventType.class, str);
        }

        public static SecureCameraRelatedEventType[] values() {
            return (SecureCameraRelatedEventType[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$hydrateTableLogBuffer$2, reason: invalid class name */
    /* loaded from: classes6.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ TableLogBuffer $tableLogBuffer;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$hydrateTableLogBuffer$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            final /* synthetic */ TableLogBuffer $tableLogBuffer;
            int label;
            final /* synthetic */ KeyguardInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(KeyguardInteractor keyguardInteractor, TableLogBuffer tableLogBuffer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardInteractor;
                this.$tableLogBuffer = tableLogBuffer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass1(this.this$0, this.$tableLogBuffer, continuation);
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
                    Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(this.this$0.isDozing(), this.$tableLogBuffer, "", "isDozing", ((Boolean) this.this$0.isDozing().getValue()).booleanValue());
                    this.label = 1;
                    if (FlowKt.collect(flowLogDiffsForTable, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$hydrateTableLogBuffer$2$2, reason: invalid class name and collision with other inner class name */
        final class C02152 extends SuspendLambda implements Function2 {
            final /* synthetic */ TableLogBuffer $tableLogBuffer;
            int label;
            final /* synthetic */ KeyguardInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02152(KeyguardInteractor keyguardInteractor, TableLogBuffer tableLogBuffer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardInteractor;
                this.$tableLogBuffer = tableLogBuffer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02152(this.this$0, this.$tableLogBuffer, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02152) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(this.this$0.isSecureCameraActive(), this.$tableLogBuffer, "", "isSecureCameraActive", false);
                    this.label = 1;
                    if (FlowKt.collect(flowLogDiffsForTable, this) == coroutine_suspended) {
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
        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$hydrateTableLogBuffer$2$3, reason: invalid class name */
        final class AnonymousClass3 extends SuspendLambda implements Function2 {
            final /* synthetic */ TableLogBuffer $tableLogBuffer;
            int label;
            final /* synthetic */ KeyguardInteractor this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass3(KeyguardInteractor keyguardInteractor, TableLogBuffer tableLogBuffer, Continuation continuation) {
                super(2, continuation);
                this.this$0 = keyguardInteractor;
                this.$tableLogBuffer = tableLogBuffer;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new AnonymousClass3(this.this$0, this.$tableLogBuffer, continuation);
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
                    Flow flowLogDiffsForTable = DiffableExtensionsKt.logDiffsForTable(this.this$0.isLockscreenCameraActive(), this.$tableLogBuffer, "", "isLockscreenCameraActive", false);
                    this.label = 1;
                    if (FlowKt.collect(flowLogDiffsForTable, this) == coroutine_suspended) {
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
        public AnonymousClass2(TableLogBuffer tableLogBuffer, Continuation continuation) {
            super(2, continuation);
            this.$tableLogBuffer = tableLogBuffer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = KeyguardInteractor.this.new AnonymousClass2(this.$tableLogBuffer, continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(KeyguardInteractor.this, this.$tableLogBuffer, null), 3);
            BuildersKt.launch$default(coroutineScope, null, null, new C02152(KeyguardInteractor.this, this.$tableLogBuffer, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass3(KeyguardInteractor.this, this.$tableLogBuffer, null), 3);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$isKeyguardVisible$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.Z$0 = zBooleanValue;
            anonymousClass1.Z$1 = zBooleanValue2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && !z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$isLockscreenCameraActive$4, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass4 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass4 anonymousClass4 = new AnonymousClass4(3, (Continuation) obj3);
            anonymousClass4.L$0 = (Pair) obj;
            anonymousClass4.Z$0 = zBooleanValue;
            return anonymousClass4.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Pair pair = (Pair) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new Pair(pair.getSecond(), Boxing.boxBoolean(z));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$isLockscreenCameraActive$9, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass9 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass9 anonymousClass9 = new AnonymousClass9(2, continuation);
            anonymousClass9.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass9;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass9) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            KgdLogUtil.i(KeyguardInteractor.TAG, "isLockscreenCameraActive: " + z);
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$isSecureCameraActive$10, reason: invalid class name */
    final class AnonymousClass10 extends SuspendLambda implements Function2 {
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass10 anonymousClass10 = new AnonymousClass10(2, continuation);
            anonymousClass10.Z$0 = ((Boolean) obj).booleanValue();
            return anonymousClass10;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            Boolean bool = (Boolean) obj;
            bool.booleanValue();
            return ((AnonymousClass10) create(bool, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Unit.INSTANCE;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public static Flow $r8$lambda$K5D6dwJn4anz1qLUh2HscUVtkw0(KeyguardInteractor keyguardInteractor) {
        Flow flowTransitionValue = keyguardInteractor.keyguardTransitionInteractor.transitionValue(Scenes.Gone, KeyguardState.GONE);
        KeyguardInteractor$special$$inlined$map$7 keyguardInteractor$special$$inlined$map$7 = new KeyguardInteractor$special$$inlined$map$7(5);
        keyguardInteractor$special$$inlined$map$7.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(FlowKt.combineTransform(FlowKt.distinctUntilChanged(FlowKt.onStart(keyguardInteractor$special$$inlined$map$7, new KeyguardInteractor$topClippingBounds$2$2(2, null))), keyguardInteractor.repository.getTopClippingBounds(), new KeyguardInteractor$topClippingBounds$2$3(4, null)));
    }

    public static StateFlow $r8$lambda$KJEh6JPKu1xOLgji2Ba9QDlDMrA(KeyguardInteractor keyguardInteractor, ShadeConfigRepository shadeConfigRepository, ConfigurationInteractor configurationInteractor) {
        MutableStateFlow mutableStateFlow = keyguardInteractor._notificationPlaceholderBounds;
        KeyguardTransitionInteractor keyguardTransitionInteractor = keyguardInteractor.keyguardTransitionInteractor;
        Edge.StateToState stateToStateCreate = Edge.Companion.create(KeyguardState.LOCKSCREEN, KeyguardState.AOD);
        KeyguardTransitionInteractor.Companion companion = KeyguardTransitionInteractor.Companion;
        return FlowKt.stateIn(FlowKt.combineTransform(mutableStateFlow, keyguardTransitionInteractor.isInTransition(stateToStateCreate, null), shadeConfigRepository.getLegacyUseSplitShade(), configurationInteractor.dimensionPixelSize(R.dimen.keyguard_split_shade_top_margin), new KeyguardInteractor$notificationContainerBounds$2$1(null)), keyguardInteractor.applicationScope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new NotificationContainerBounds());
    }

    public KeyguardInteractor(KeyguardRepository keyguardRepository, KeyguardBouncerRepository keyguardBouncerRepository, WallpaperFocalAreaInteractor wallpaperFocalAreaInteractor, ConfigurationInteractor configurationInteractor, ShadeRepository shadeRepository, ShadeConfigRepository shadeConfigRepository, KeyguardTransitionInteractor keyguardTransitionInteractor, Provider provider, Provider provider2, Provider provider3, Provider provider4, Provider provider5, Provider provider6, LockPatternUtils lockPatternUtils, CoroutineScope coroutineScope, dagger.Lazy lazy, KeyguardTransitionRepository keyguardTransitionRepository, Provider provider7, KeyguardOcclusionRepository keyguardOcclusionRepository) {
        this.repository = keyguardRepository;
        this.wallpaperFocalAreaInteractor = wallpaperFocalAreaInteractor;
        this.keyguardTransitionInteractor = keyguardTransitionInteractor;
        this.fromGoneTransitionInteractor = provider2;
        this.fromLockscreenTransitionInteractor = provider3;
        this.fromOccludedTransitionInteractor = provider4;
        this.fromDreamingTransitionInteractor = provider5;
        this.fromAlternateBouncerTransitionInteractor = provider6;
        this.lockPatternUtils = lockPatternUtils;
        this.applicationScope = coroutineScope;
        this.keyguardUpdateMonitor = lazy;
        this.keyguardTransitionRepository = keyguardTransitionRepository;
        this.fromPrimaryBouncerTransitionInteractor = provider7;
        this.keyguardOcclusionRepository = keyguardOcclusionRepository;
        KeyguardInteractor$$ExternalSyntheticLambda0 keyguardInteractor$$ExternalSyntheticLambda0 = new KeyguardInteractor$$ExternalSyntheticLambda0();
        keyguardInteractor$$ExternalSyntheticLambda0.f$0 = this;
        keyguardInteractor$$ExternalSyntheticLambda0.f$1 = shadeConfigRepository;
        keyguardInteractor$$ExternalSyntheticLambda0.f$2 = configurationInteractor;
        VarHandle.storeStoreFence();
        this.notificationContainerBounds$delegate = LazyKt__LazyJVMKt.lazy(keyguardInteractor$$ExternalSyntheticLambda0);
        this.isDozing = keyguardRepository.isDozing();
        this.isAodIsShow = keyguardRepository.getAodIsShow();
        this.dozeTimeTick = keyguardRepository.getDozeTimeTick();
        StateFlow stateFlowIsAodAvailable = keyguardRepository.isAodAvailable();
        this.isAodAvailable = stateFlowIsAodAvailable;
        this.dozeAmount = FlowKt.transformLatest(stateFlowIsAodAvailable, new KeyguardInteractor$special$$inlined$flatMapLatest$2(this, null));
        StateFlow dozeTransitionModel = keyguardRepository.getDozeTransitionModel();
        this.dozeTransitionModel = dozeTransitionModel;
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$1 = new KeyguardInteractor$special$$inlined$map$1(0);
        keyguardInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = dozeTransitionModel;
        VarHandle.storeStoreFence();
        this.isPulsing = keyguardInteractor$special$$inlined$map$1;
        this.isDreamingWithOverlay = keyguardRepository.isDreamingWithOverlay();
        Flow flowMerge = FlowKt.merge(keyguardRepository.isDreaming(), keyguardRepository.isDreamingWithOverlay());
        SharingStarted.Companion companion = SharingStarted.Companion;
        SharingStarted eagerly = companion.getEagerly();
        Boolean bool = Boolean.FALSE;
        this.isDreaming = FlowKt.stateIn(flowMerge, coroutineScope, eagerly, bool);
        this.isDreamingAny = keyguardRepository.isDreaming();
        MutableStateFlow onCameraLaunchDetected = keyguardRepository.getOnCameraLaunchDetected();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$3 = new KeyguardInteractor$special$$inlined$map$3(1);
        keyguardInteractor$special$$inlined$map$3.$this_unsafeTransform$inlined = onCameraLaunchDetected;
        VarHandle.storeStoreFence();
        this.onCameraLaunchDetected = keyguardInteractor$special$$inlined$map$3;
        this.showDismissibleKeyguard = FlowKt.asStateFlow(keyguardRepository.getShowDismissibleKeyguard());
        this.isDreamingNotDozing = FlowKt.stateIn(FlowKt.transformLatest(dozeTransitionModel, new KeyguardInteractor$special$$inlined$flatMapLatest$3(this, null)), coroutineScope, companion.getEagerly(), bool);
        StateFlow stateFlowIsKeyguardShowing = keyguardRepository.isKeyguardShowing();
        this.isKeyguardShowing = stateFlowIsKeyguardShowing;
        this.isKeyguardDismissible = keyguardRepository.isKeyguardDismissible();
        this.hasTrust = keyguardRepository.getHasTrust();
        StateFlow stateFlowIsKeyguardOccluded = keyguardRepository.isKeyguardOccluded();
        this.isKeyguardOccluded = stateFlowIsKeyguardOccluded;
        this.isKeyguardGoingAway = FlowKt.asSharedFlow(keyguardRepository.isKeyguardGoingAway());
        KeyguardInteractor$$ExternalSyntheticLambda1 keyguardInteractor$$ExternalSyntheticLambda1 = new KeyguardInteractor$$ExternalSyntheticLambda1();
        keyguardInteractor$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        this.topClippingBounds$delegate = LazyKt__LazyJVMKt.lazy(keyguardInteractor$$ExternalSyntheticLambda1);
        this.lastRootViewTapPosition = FlowKt.asStateFlow(keyguardRepository.getLastRootViewTapPosition());
        this.ambientIndicationVisible = FlowKt.asStateFlow(keyguardRepository.getAmbientIndicationVisible());
        StateFlow stateFlowStateIn = FlowKt.stateIn(FlowKt.combine(keyguardBouncerRepository.getPrimaryBouncerShow(), keyguardBouncerRepository.getPrimaryBouncerShowingSoon(), new KeyguardInteractor$primaryBouncerShowing$2(3, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.primaryBouncerShowing = stateFlowStateIn;
        this.alternateBouncerShowing = keyguardBouncerRepository.getAlternateBouncerVisible();
        this.statusBarState = keyguardRepository.getStatusBarState();
        this.biometricUnlockState = keyguardRepository.getBiometricUnlockState();
        Flow flowCombine = FlowKt.combine(stateFlowIsKeyguardShowing, stateFlowIsKeyguardOccluded, new AnonymousClass1(3, null));
        this.isKeyguardVisible = flowCombine;
        int i = 0;
        KeyguardInteractor$special$$inlined$filter$2 keyguardInteractor$special$$inlined$filter$2 = new KeyguardInteractor$special$$inlined$filter$2(i);
        keyguardInteractor$special$$inlined$filter$2.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$3;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$32 = new KeyguardInteractor$special$$inlined$map$3(i);
        keyguardInteractor$special$$inlined$map$32.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$filter$2;
        VarHandle.storeStoreFence();
        int i2 = 1;
        KeyguardInteractor$special$$inlined$map$7 keyguardInteractor$special$$inlined$map$7 = new KeyguardInteractor$special$$inlined$map$7(i2);
        keyguardInteractor$special$$inlined$map$7.$this_unsafeTransform$inlined = flowCombine;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$33 = new KeyguardInteractor$special$$inlined$map$3(3);
        keyguardInteractor$special$$inlined$map$33.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$7;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$12 = new KeyguardInteractor$special$$inlined$map$1(i2);
        keyguardInteractor$special$$inlined$map$12.$this_unsafeTransform$inlined = stateFlowStateIn;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$34 = new KeyguardInteractor$special$$inlined$map$3(4);
        keyguardInteractor$special$$inlined$map$34.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$12;
        VarHandle.storeStoreFence();
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(Scenes.Gone, KeyguardState.GONE);
        int i3 = 2;
        KeyguardInteractor$special$$inlined$map$7 keyguardInteractor$special$$inlined$map$72 = new KeyguardInteractor$special$$inlined$map$7(i3);
        keyguardInteractor$special$$inlined$map$72.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$35 = new KeyguardInteractor$special$$inlined$map$3(5);
        keyguardInteractor$special$$inlined$map$35.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$72;
        VarHandle.storeStoreFence();
        Flow flowMerge2 = FlowKt.merge(keyguardInteractor$special$$inlined$map$32, keyguardInteractor$special$$inlined$map$33, keyguardInteractor$special$$inlined$map$34, keyguardInteractor$special$$inlined$map$35);
        KeyguardInteractor$special$$inlined$map$7 keyguardInteractor$special$$inlined$map$73 = new KeyguardInteractor$special$$inlined$map$7(0);
        keyguardInteractor$special$$inlined$map$73.$this_unsafeTransform$inlined = flowMerge2;
        VarHandle.storeStoreFence();
        this.isSecureCameraActive = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(keyguardInteractor$special$$inlined$map$73), new AnonymousClass10(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        KeyguardInteractor$special$$inlined$filter$2 keyguardInteractor$special$$inlined$filter$22 = new KeyguardInteractor$special$$inlined$filter$2(1);
        keyguardInteractor$special$$inlined$filter$22.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$3;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$36 = new KeyguardInteractor$special$$inlined$map$3(6);
        keyguardInteractor$special$$inlined$map$36.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$filter$22;
        VarHandle.storeStoreFence();
        StateFlow showWhenLockedActivityInfo = keyguardOcclusionRepository.getShowWhenLockedActivityInfo();
        int i4 = 3;
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$13 = new KeyguardInteractor$special$$inlined$map$1(i4);
        keyguardInteractor$special$$inlined$map$13.$this_unsafeTransform$inlined = showWhenLockedActivityInfo;
        VarHandle.storeStoreFence();
        Flow flowScan = FlowKt.scan(FlowKt.distinctUntilChanged(keyguardInteractor$special$$inlined$map$13), new Pair(bool, bool), new AnonymousClass4(3, null));
        KeyguardInteractor$special$$inlined$map$7 keyguardInteractor$special$$inlined$map$74 = new KeyguardInteractor$special$$inlined$map$7(i4);
        keyguardInteractor$special$$inlined$map$74.$this_unsafeTransform$inlined = flowScan;
        VarHandle.storeStoreFence();
        KeyguardInteractor$special$$inlined$map$3 keyguardInteractor$special$$inlined$map$37 = new KeyguardInteractor$special$$inlined$map$3(i3);
        keyguardInteractor$special$$inlined$map$37.$this_unsafeTransform$inlined = keyguardInteractor$special$$inlined$map$74;
        VarHandle.storeStoreFence();
        Flow flowMerge3 = FlowKt.merge(keyguardInteractor$special$$inlined$map$36, keyguardInteractor$special$$inlined$map$37);
        KeyguardInteractor$special$$inlined$map$7 keyguardInteractor$special$$inlined$map$75 = new KeyguardInteractor$special$$inlined$map$7(4);
        keyguardInteractor$special$$inlined$map$75.$this_unsafeTransform$inlined = flowMerge3;
        VarHandle.storeStoreFence();
        this.isLockscreenCameraActive = FlowKt.stateIn(FlowKt.onEach(FlowKt.distinctUntilChanged(FlowKt.transformLatest(keyguardInteractor$special$$inlined$map$75, new KeyguardInteractor$special$$inlined$flatMapLatest$4(3, null))), new AnonymousClass9(2, null)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), bool);
        this.fingerprintSensorLocation = keyguardRepository.getFingerprintSensorLocation();
        this.faceSensorLocation = keyguardRepository.getFaceSensorLocation();
        this.panelAlpha = FlowKt.asStateFlow(keyguardRepository.getPanelAlpha());
        this.zoomOut = keyguardRepository.getZoomOut();
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(shadeRepository.getLegacyShadeExpansion(), keyguardTransitionInteractor.isFinishedIn(Scenes.Communal, KeyguardState.GLANCEABLE_HUB), KeyguardInteractor$dismissAlpha$3.INSTANCE);
        KeyguardInteractor$special$$inlined$filter$8 keyguardInteractor$special$$inlined$filter$8 = new KeyguardInteractor$special$$inlined$filter$8(0);
        keyguardInteractor$special$$inlined$filter$8.$this_unsafeTransform$inlined = flowSample;
        keyguardInteractor$special$$inlined$filter$8.this$0 = this;
        VarHandle.storeStoreFence();
        this.dismissAlpha = FlowKt.distinctUntilChanged(FlowKt.onStart(FlowKt.flow(new KeyguardInteractor$special$$inlined$transform$1(keyguardInteractor$special$$inlined$filter$8, null, this, shadeRepository)), new KeyguardInteractor$dismissAlpha$6(2, null)));
        this.keyguardTranslationY = FlowKt.stateIn(FlowKt.transformLatest(configurationInteractor.dimensionPixelSize(R.dimen.keyguard_translate_distance_on_swipe_up), new KeyguardInteractor$special$$inlined$flatMapLatest$5(null, shadeRepository, this)), coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion, 0L, 3), Float.valueOf(0.0f));
        KeyguardInteractor$$ExternalSyntheticLambda2 keyguardInteractor$$ExternalSyntheticLambda2 = new KeyguardInteractor$$ExternalSyntheticLambda2();
        keyguardInteractor$$ExternalSyntheticLambda2.f$0 = provider;
        keyguardInteractor$$ExternalSyntheticLambda2.f$1 = this;
        VarHandle.storeStoreFence();
        this.animateDozingTransitions$delegate = LazyKt__LazyJVMKt.lazy(keyguardInteractor$$ExternalSyntheticLambda2);
        StateFlow stateFlowIsAodAvailable2 = keyguardRepository.isAodAvailable();
        KeyguardInteractor$special$$inlined$map$1 keyguardInteractor$special$$inlined$map$14 = new KeyguardInteractor$special$$inlined$map$1(i3);
        keyguardInteractor$special$$inlined$map$14.$this_unsafeTransform$inlined = stateFlowIsAodAvailable2;
        VarHandle.storeStoreFence();
        this.asleepKeyguardState = FlowKt.stateIn(keyguardInteractor$special$$inlined$map$14, coroutineScope, companion.getEagerly(), KeyguardState.DOZING);
        this.isEncryptedOrLockdown = keyguardRepository.isEncryptedOrLockdown();
        this.isQuickSettingsVisible = keyguardRepository.isQuickSettingsVisible();
    }

    @Deprecated
    public static /* synthetic */ void getPanelAlpha$annotations() {
    }

    public final void dismissKeyguard() {
        int iOrdinal = ((TransitionStep) this.keyguardTransitionInteractor.getTransitionState().getValue()).getTo().ordinal();
        if (iOrdinal == 2) {
            ((FromDreamingTransitionInteractor) this.fromDreamingTransitionInteractor.get()).dismissFromDreaming();
            return;
        }
        if (iOrdinal == 4) {
            ((FromAlternateBouncerTransitionInteractor) this.fromAlternateBouncerTransitionInteractor.get()).dismissAlternateBouncer();
            return;
        }
        if (iOrdinal == 6) {
            ((FromLockscreenTransitionInteractor) this.fromLockscreenTransitionInteractor.get()).dismissKeyguard();
        } else if (iOrdinal != 10) {
            handleDismissKeyguardWhenUserSwitching(true);
        } else {
            ((FromOccludedTransitionInteractor) this.fromOccludedTransitionInteractor.get()).dismissFromOccluded();
        }
    }

    public final Flow dozeTransitionTo(DozeStateModel... dozeStateModelArr) {
        StateFlow stateFlow = this.dozeTransitionModel;
        KeyguardInteractor$special$$inlined$filter$8 keyguardInteractor$special$$inlined$filter$8 = new KeyguardInteractor$special$$inlined$filter$8(1);
        keyguardInteractor$special$$inlined$filter$8.$this_unsafeTransform$inlined = stateFlow;
        keyguardInteractor$special$$inlined$filter$8.this$0 = dozeStateModelArr;
        VarHandle.storeStoreFence();
        return keyguardInteractor$special$$inlined$filter$8;
    }

    public final StateFlow getAlternateBouncerShowing() {
        return this.alternateBouncerShowing;
    }

    public final Flow getAmbientIndicationVisible() {
        return this.ambientIndicationVisible;
    }

    public final Flow getAnimateDozingTransitions() {
        return (Flow) this.animateDozingTransitions$delegate.getValue();
    }

    public final StateFlow getAsleepKeyguardState() {
        return this.asleepKeyguardState;
    }

    public final StateFlow getBiometricUnlockState() {
        return this.biometricUnlockState;
    }

    public final Flow getDismissAlpha() {
        return this.dismissAlpha;
    }

    public final Flow getDozeAmount() {
        return this.dozeAmount;
    }

    public final Flow getDozeTimeTick() {
        return this.dozeTimeTick;
    }

    public final StateFlow getDozeTransitionModel() {
        return this.dozeTransitionModel;
    }

    public final Flow getFaceSensorLocation() {
        return this.faceSensorLocation;
    }

    public final Flow getFingerprintSensorLocation() {
        return this.fingerprintSensorLocation;
    }

    public final StateFlow getHasTrust() {
        return this.hasTrust;
    }

    public final Flow getKeyguardTranslationY() {
        return this.keyguardTranslationY;
    }

    public final Flow getLastRootViewTapPosition() {
        return this.lastRootViewTapPosition;
    }

    public final StateFlow getNotificationContainerBounds() {
        return (StateFlow) this.notificationContainerBounds$delegate.getValue();
    }

    public final Flow getOnCameraLaunchDetected() {
        return this.onCameraLaunchDetected;
    }

    public final StateFlow getPanelAlpha() {
        return this.panelAlpha;
    }

    public final Flow getShowDismissibleKeyguard() {
        return this.showDismissibleKeyguard;
    }

    public final StateFlow getStatusBarState() {
        return this.statusBarState;
    }

    public final Flow getTopClippingBounds() {
        return (Flow) this.topClippingBounds$delegate.getValue();
    }

    public final StateFlow getZoomOut() {
        return this.zoomOut;
    }

    public final boolean handleDismissKeyguardWhenUserSwitching(boolean z) {
        if (!((KeyguardUpdateMonitor) this.keyguardUpdateMonitor.get()).mOplusKeyguardUpdateMonitor.getMultiUserBeginSwitch()) {
            return false;
        }
        TransitionInfo currentTransitionInfo = this.keyguardTransitionRepository.getCurrentTransitionInfo();
        KeyguardState from = currentTransitionInfo.getFrom();
        KeyguardState keyguardState = KeyguardState.PRIMARY_BOUNCER;
        if (from == keyguardState && currentTransitionInfo.getTo() == KeyguardState.LOCKSCREEN) {
            ((FromLockscreenTransitionInteractor) this.fromLockscreenTransitionInteractor.get()).dismissKeyguard();
            KgdLogUtil.i(TAG, "Fixed the issue of switching to system/system_clone via password");
            return true;
        }
        if (((TransitionStep) this.keyguardTransitionInteractor.getTransitionState().getValue()).getTo() != keyguardState) {
            return false;
        }
        ((FromPrimaryBouncerTransitionInteractor) this.fromPrimaryBouncerTransitionInteractor.get()).dismissFromPrimaryBouncer();
        if (!z) {
            return true;
        }
        synchronized (this) {
            Job job = this.dismissKeyguardUserSwitchRetryJob;
            if (job != null) {
                Job.Key key = Job.Key;
                job.cancel(null);
            }
            this.dismissKeyguardUserSwitchRetryJob = BuildersKt.launch$default(this.applicationScope, null, null, new KeyguardInteractor$scheduleDismissKeyguardUserSwitchRetry$1(this, null), 3);
        }
        return true;
    }

    public final Object hydrateTableLogBuffer(TableLogBuffer tableLogBuffer, Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(tableLogBuffer, null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final StateFlow isAodAvailable() {
        return this.isAodAvailable;
    }

    public final StateFlow isAodIsShow() {
        return this.isAodIsShow;
    }

    public final StateFlow isDozing() {
        return this.isDozing;
    }

    public final StateFlow isDreaming() {
        return this.isDreaming;
    }

    public final Flow isDreamingAny() {
        return this.isDreamingAny;
    }

    public final StateFlow isDreamingNotDozing() {
        return this.isDreamingNotDozing;
    }

    public final Flow isDreamingWithOverlay() {
        return this.isDreamingWithOverlay;
    }

    public final Flow isEncryptedOrLockdown() {
        return this.isEncryptedOrLockdown;
    }

    public final boolean isKeyguardCurrentlyShowing() {
        return ((KeyguardRepositoryImpl) this.repository).m5959isKeyguardShowing();
    }

    public final StateFlow isKeyguardDismissible() {
        return this.isKeyguardDismissible;
    }

    public final SharedFlow isKeyguardGoingAway() {
        return this.isKeyguardGoingAway;
    }

    public final StateFlow isKeyguardOccluded() {
        return this.isKeyguardOccluded;
    }

    public final StateFlow isKeyguardShowing() {
        return this.isKeyguardShowing;
    }

    public final Flow isKeyguardVisible() {
        return this.isKeyguardVisible;
    }

    public final Flow isLockscreenCameraActive() {
        return this.isLockscreenCameraActive;
    }

    public final Flow isPulsing() {
        return this.isPulsing;
    }

    public final Flow isQuickSettingsVisible() {
        return this.isQuickSettingsVisible;
    }

    public final Flow isSecureCameraActive() {
        return this.isSecureCameraActive;
    }

    public final void keyguardDoneAnimationsFinished() {
        ((KeyguardRepositoryImpl) this.repository).getKeyguardDoneAnimationsFinished().tryEmit(Unit.INSTANCE);
    }

    public final void notifyWatchDisconnected() {
        this.lockPatternUtils.requireStrongAuth(1024, 0);
    }

    public final void onCameraLaunchDetected(int i, boolean z) {
        CameraLaunchType cameraLaunchType;
        MutableStateFlow onCameraLaunchDetected = this.repository.getOnCameraLaunchDetected();
        if (i == 0) {
            cameraLaunchType = CameraLaunchType.WIGGLE;
        } else if (i == 1) {
            cameraLaunchType = CameraLaunchType.POWER_DOUBLE_TAP;
        } else if (i == 2) {
            cameraLaunchType = CameraLaunchType.LIFT_TRIGGER;
        } else {
            if (i != 3) {
                Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid CameraLaunchType value: "));
                return;
            }
            cameraLaunchType = CameraLaunchType.QUICK_AFFORDANCE;
        }
        onCameraLaunchDetected.setValue(new CameraLaunchSourceModel(cameraLaunchType, z, 4));
    }

    public final void setAmbientIndicationVisible(boolean z) {
        this.repository.getAmbientIndicationVisible().setValue(Boolean.valueOf(z));
    }

    public final void setAnimateDozingTransitions(boolean z) {
        this.repository.setAnimateDozingTransitions(z);
    }

    public final void setDreaming(boolean z) {
        this.repository.setDreaming(z);
    }

    public final void setIsKeyguardGoingAway(boolean z) {
        this.repository.isKeyguardGoingAway().tryEmit(Boolean.valueOf(z));
    }

    public final void setLastRootViewTapPosition(Point point) {
        this.repository.getLastRootViewTapPosition().setValue(point);
    }

    public final void setNotificationContainerBounds(NotificationContainerBounds notificationContainerBounds) {
        this._notificationPlaceholderBounds.setValue(notificationContainerBounds);
    }

    public final void setNotificationStackAbsoluteBottom(float f) {
        this.wallpaperFocalAreaInteractor.setNotificationStackAbsoluteBottom(f);
    }

    public final void setPanelAlpha(float f) {
        this.repository.setPanelAlpha(f);
    }

    public final void setQuickSettingsVisible(boolean z) {
        this.repository.setQuickSettingsVisible(z);
    }

    public final void setShortcutAbsoluteTop(float f) {
        this.wallpaperFocalAreaInteractor.setShortcutTop(f);
    }

    public final void setTopClippingBounds(Integer num) {
        this.repository.getTopClippingBounds().setValue(num);
    }

    public final void setZoomOut(float f) {
        this.repository.setZoomOut(f);
    }

    public final void showDismissibleKeyguard() {
        ((KeyguardRepositoryImpl) this.repository).showDismissibleKeyguard();
    }

    public final void showKeyguard() {
        ((FromGoneTransitionInteractor) this.fromGoneTransitionInteractor.get()).showKeyguard();
    }
}
