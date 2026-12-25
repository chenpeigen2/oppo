package com.android.systemui.keyguard.ui.viewmodel;

import android.graphics.Point;
import com.android.app.tracing.coroutines.flow.FlowExtKt;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.common.shared.model.NotificationContainerBounds;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.deviceentry.domain.interactor.DeviceEntryBypassInteractor;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.domain.interactor.PulseExpansionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.minmode.MinModeManager;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationsKeyguardInteractor;
import com.android.systemui.statusbar.notification.icon.ui.viewmodel.NotificationIconContainerAlwaysOnDisplayViewModel;
import com.android.systemui.statusbar.notification.promoted.domain.interactor.AODPromotedNotificationInteractor;
import com.android.systemui.statusbar.phone.DozeParameters;
import com.android.systemui.statusbar.phone.ScreenOffAnimationController;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import com.android.systemui.util.kotlin.FlowDumperImpl;
import com.android.systemui.util.ui.AnimatedValue;
import com.android.systemui.util.ui.AnimatedValueKt;
import com.android.systemui.utils.coroutines.flow.LatestConflatedKt;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.Optional;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function5;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class KeyguardRootViewModel extends FlowDumperImpl {
    public static final Companion Companion = new Companion();
    private static final String TAG = "KeyguardRootViewModel";
    private final Flow alphaOnShadeExpansion;
    private final Flow alphaOnShadeExpansionOnLockscreen;
    private final AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel;
    private final AlternateBouncerToDozingTransitionViewModel alternateBouncerToDozingTransitionViewModel;
    private final AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel;
    private final AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel;
    private final AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel;
    private final AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel;
    private final AodBurnInViewModel aodBurnInViewModel;
    private final AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel;
    private final AodToGoneTransitionViewModel aodToGoneTransitionViewModel;
    private final AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel;
    private final AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel;
    private final AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel;
    private final CoroutineScope applicationScope;
    private final Flow burnInLayerVisibility;
    private final DeviceEntryBypassInteractor deviceEntryBypassInteractor;
    private final DozeParameters dozeParameters;
    private final DozingToDreamingTransitionViewModel dozingToDreamingTransitionViewModel;
    private final DozingToGoneTransitionViewModel dozingToGoneTransitionViewModel;
    private final DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel;
    private final DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel;
    private final DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel;
    private final DreamingToAodTransitionViewModel dreamingToAodTransitionViewModel;
    private final DreamingToGoneTransitionViewModel dreamingToGoneTransitionViewModel;
    private final DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel;
    private final GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel;
    private final GlanceableHubToDozingTransitionViewModel glanceableHubToDozingTransitionViewModel;
    private final GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel;
    private final Flow goneToAodTransition;
    private final Flow goneToAodTransitionRunning;
    private final GoneToAodTransitionViewModel goneToAodTransitionViewModel;
    private final GoneToDozingTransitionViewModel goneToDozingTransitionViewModel;
    private final GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel;
    private final GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel;
    private final Flow hideKeyguard;
    private final StateFlow isAodPromotedNotifVisible;
    private final StateFlow isNotifIconContainerVisible;
    private final Flow isOnOrGoingToLockscreen;
    private final KeyguardInteractor keyguardInteractor;
    private final Flow lastRootViewTapPosition;
    private final LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel;
    private final LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel;
    private final LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel;
    private final LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel;
    private final LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel;
    private final LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel;
    private final LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel;
    private final Optional<MinModeManager> minModeManager;
    private final Flow nonAuthUIAlpha;
    private final NotificationsKeyguardInteractor notificationsKeyguardInteractor;
    private final OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel;
    private final OccludedToAodTransitionViewModel occludedToAodTransitionViewModel;
    private final OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel;
    private final OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel;
    private final OccludedToPrimaryBouncerTransitionViewModel occludedToPrimaryBouncerTransitionViewModel;
    private final OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel;
    private final PrimaryBouncerToAodTransitionViewModel primaryBouncerToAodTransitionViewModel;
    private final PrimaryBouncerToDozingTransitionViewModel primaryBouncerToDozingTransitionViewModel;
    private final PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel;
    private final PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel;
    private final PulseExpansionInteractor pulseExpansionInteractor;
    private final Flow scale;
    private final Flow scaleFromZoomOut;
    private final ScreenOffAnimationController screenOffAnimationController;
    private final ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel;
    private final ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel;
    private final ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel;
    private final Flow topClippingBounds;
    private final Flow translationX;
    private final Flow translationY;
    private final Flow zoomOutFromGlanceableHub;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static /* synthetic */ void getPUSHBACK_SCALE_FOR_LOCKSCREEN$annotations() {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$alpha$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(2, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Float fBoxFloat = Boxing.boxFloat(0.0f);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(fBoxFloat, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$alpha$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ float F$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            float fFloatValue = ((Number) obj2).floatValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.F$0 = fFloatValue;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            float f = this.F$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            if (z) {
                f = 0.0f;
            }
            return Boxing.boxFloat(f);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$areNotifsFullyHiddenAnimated$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14192 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14192 c14192 = new C14192(2, continuation);
            c14192.L$0 = obj;
            return c14192;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14192) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnimatedValue.NotAnimating notAnimating = new AnimatedValue.NotAnimating(Boxing.boxBoolean(false));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(notAnimating, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$isAodPromotedNotifVisible$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14202 extends SuspendLambda implements Function5 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function5
        public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj4).booleanValue();
            C14202 c14202 = new C14202(5, (Continuation) obj5);
            c14202.Z$0 = zBooleanValue;
            c14202.L$0 = (AnimatedValue) obj2;
            c14202.L$1 = (AnimatedValue) obj3;
            c14202.Z$1 = zBooleanValue2;
            return c14202.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object value;
            Object value2;
            boolean z = this.Z$0;
            AnimatedValue animatedValue = (AnimatedValue) this.L$0;
            AnimatedValue animatedValue2 = (AnimatedValue) this.L$1;
            boolean z2 = this.Z$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            boolean z3 = animatedValue instanceof AnimatedValue.Animating;
            if (z3) {
                value = ((AnimatedValue.Animating) animatedValue).getValue();
            } else {
                if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                value = ((AnimatedValue.NotAnimating) animatedValue).getValue();
            }
            boolean z4 = animatedValue2 instanceof AnimatedValue.Animating;
            if (z4) {
                value2 = ((AnimatedValue.Animating) animatedValue2).getValue();
            } else {
                if (!(animatedValue2 instanceof AnimatedValue.NotAnimating)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                value2 = ((AnimatedValue.NotAnimating) animatedValue2).getValue();
            }
            int i = 0;
            Boolean boolBoxBoolean = Boxing.boxBoolean(z && ((Boolean) value).booleanValue() && !((Boolean) value2).booleanValue() && z2);
            if (z3) {
                if (z4) {
                    return new AnimatedValue.Animating(boolBoxBoolean, new AnimatedValueKt.C17611(animatedValue, animatedValue2, i));
                }
                if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
                    return new AnimatedValue.Animating(boolBoxBoolean, ((AnimatedValue.Animating) animatedValue).getOnStopAnimating());
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (!(animatedValue instanceof AnimatedValue.NotAnimating)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            if (z4) {
                return new AnimatedValue.Animating(boolBoxBoolean, ((AnimatedValue.Animating) animatedValue2).getOnStopAnimating());
            }
            if (animatedValue2 instanceof AnimatedValue.NotAnimating) {
                return new AnimatedValue.NotAnimating(boolBoxBoolean);
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$isNotifIconContainerVisible$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14212 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14212 c14212 = new C14212(2, continuation);
            c14212.L$0 = obj;
            return c14212;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14212) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Boolean boolBoxBoolean = Boxing.boxBoolean(true);
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(boolBoxBoolean, this) == coroutine_suspended) {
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
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.KeyguardRootViewModel$isPulseExpandingAnimated$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes3.dex */
    final class C14222 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C14222 c14222 = new C14222(2, continuation);
            c14222.L$0 = obj;
            return c14222;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C14222) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                AnimatedValue.NotAnimating notAnimating = new AnimatedValue.NotAnimating(Boxing.boxBoolean(false));
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (flowCollector.emit(notAnimating, this) == coroutine_suspended) {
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

    public KeyguardRootViewModel(CoroutineScope coroutineScope, DeviceEntryBypassInteractor deviceEntryBypassInteractor, DozeParameters dozeParameters, KeyguardInteractor keyguardInteractor, CommunalInteractor communalInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, NotificationsKeyguardInteractor notificationsKeyguardInteractor, PulseExpansionInteractor pulseExpansionInteractor, NotificationShadeWindowModel notificationShadeWindowModel, AODPromotedNotificationInteractor aODPromotedNotificationInteractor, NotificationIconContainerAlwaysOnDisplayViewModel notificationIconContainerAlwaysOnDisplayViewModel, AlternateBouncerToAodTransitionViewModel alternateBouncerToAodTransitionViewModel, AlternateBouncerToGoneTransitionViewModel alternateBouncerToGoneTransitionViewModel, AlternateBouncerToLockscreenTransitionViewModel alternateBouncerToLockscreenTransitionViewModel, AlternateBouncerToOccludedTransitionViewModel alternateBouncerToOccludedTransitionViewModel, AlternateBouncerToPrimaryBouncerTransitionViewModel alternateBouncerToPrimaryBouncerTransitionViewModel, AodToGoneTransitionViewModel aodToGoneTransitionViewModel, AodToLockscreenTransitionViewModel aodToLockscreenTransitionViewModel, AodToOccludedTransitionViewModel aodToOccludedTransitionViewModel, AodToPrimaryBouncerTransitionViewModel aodToPrimaryBouncerTransitionViewModel, AodToGlanceableHubTransitionViewModel aodToGlanceableHubTransitionViewModel, DozingToDreamingTransitionViewModel dozingToDreamingTransitionViewModel, DozingToGoneTransitionViewModel dozingToGoneTransitionViewModel, DozingToLockscreenTransitionViewModel dozingToLockscreenTransitionViewModel, DozingToOccludedTransitionViewModel dozingToOccludedTransitionViewModel, DozingToPrimaryBouncerTransitionViewModel dozingToPrimaryBouncerTransitionViewModel, DreamingToAodTransitionViewModel dreamingToAodTransitionViewModel, DreamingToGoneTransitionViewModel dreamingToGoneTransitionViewModel, DreamingToLockscreenTransitionViewModel dreamingToLockscreenTransitionViewModel, GlanceableHubToLockscreenTransitionViewModel glanceableHubToLockscreenTransitionViewModel, GlanceableHubToAodTransitionViewModel glanceableHubToAodTransitionViewModel, GoneToAodTransitionViewModel goneToAodTransitionViewModel, GoneToDozingTransitionViewModel goneToDozingTransitionViewModel, GoneToDreamingTransitionViewModel goneToDreamingTransitionViewModel, GoneToLockscreenTransitionViewModel goneToLockscreenTransitionViewModel, LockscreenToAodTransitionViewModel lockscreenToAodTransitionViewModel, LockscreenToDozingTransitionViewModel lockscreenToDozingTransitionViewModel, LockscreenToDreamingTransitionViewModel lockscreenToDreamingTransitionViewModel, LockscreenToGlanceableHubTransitionViewModel lockscreenToGlanceableHubTransitionViewModel, LockscreenToGoneTransitionViewModel lockscreenToGoneTransitionViewModel, LockscreenToOccludedTransitionViewModel lockscreenToOccludedTransitionViewModel, LockscreenToPrimaryBouncerTransitionViewModel lockscreenToPrimaryBouncerTransitionViewModel, OccludedToAlternateBouncerTransitionViewModel occludedToAlternateBouncerTransitionViewModel, OccludedToAodTransitionViewModel occludedToAodTransitionViewModel, OccludedToDozingTransitionViewModel occludedToDozingTransitionViewModel, OccludedToLockscreenTransitionViewModel occludedToLockscreenTransitionViewModel, OccludedToPrimaryBouncerTransitionViewModel occludedToPrimaryBouncerTransitionViewModel, OffToLockscreenTransitionViewModel offToLockscreenTransitionViewModel, PrimaryBouncerToAodTransitionViewModel primaryBouncerToAodTransitionViewModel, PrimaryBouncerToGoneTransitionViewModel primaryBouncerToGoneTransitionViewModel, PrimaryBouncerToLockscreenTransitionViewModel primaryBouncerToLockscreenTransitionViewModel, PrimaryBouncerToDozingTransitionViewModel primaryBouncerToDozingTransitionViewModel, AlternateBouncerToDozingTransitionViewModel alternateBouncerToDozingTransitionViewModel, GlanceableHubToDozingTransitionViewModel glanceableHubToDozingTransitionViewModel, ToLockscreenEndStateTransitionViewModel toLockscreenEndStateTransitionViewModel, ToAodEndStateTransitionViewModel toAodEndStateTransitionViewModel, ToDozingEndStateTransitionViewModel toDozingEndStateTransitionViewModel, ScreenOffAnimationController screenOffAnimationController, AodBurnInViewModel aodBurnInViewModel, ShadeInteractor shadeInteractor, DumpManager dumpManager, Optional<MinModeManager> optional) {
        super(dumpManager, null);
        this.applicationScope = coroutineScope;
        this.deviceEntryBypassInteractor = deviceEntryBypassInteractor;
        this.dozeParameters = dozeParameters;
        this.keyguardInteractor = keyguardInteractor;
        this.notificationsKeyguardInteractor = notificationsKeyguardInteractor;
        this.pulseExpansionInteractor = pulseExpansionInteractor;
        this.alternateBouncerToAodTransitionViewModel = alternateBouncerToAodTransitionViewModel;
        this.alternateBouncerToGoneTransitionViewModel = alternateBouncerToGoneTransitionViewModel;
        this.alternateBouncerToLockscreenTransitionViewModel = alternateBouncerToLockscreenTransitionViewModel;
        this.alternateBouncerToOccludedTransitionViewModel = alternateBouncerToOccludedTransitionViewModel;
        this.alternateBouncerToPrimaryBouncerTransitionViewModel = alternateBouncerToPrimaryBouncerTransitionViewModel;
        this.aodToGoneTransitionViewModel = aodToGoneTransitionViewModel;
        this.aodToLockscreenTransitionViewModel = aodToLockscreenTransitionViewModel;
        this.aodToOccludedTransitionViewModel = aodToOccludedTransitionViewModel;
        this.aodToPrimaryBouncerTransitionViewModel = aodToPrimaryBouncerTransitionViewModel;
        this.aodToGlanceableHubTransitionViewModel = aodToGlanceableHubTransitionViewModel;
        this.dozingToDreamingTransitionViewModel = dozingToDreamingTransitionViewModel;
        this.dozingToGoneTransitionViewModel = dozingToGoneTransitionViewModel;
        this.dozingToLockscreenTransitionViewModel = dozingToLockscreenTransitionViewModel;
        this.dozingToOccludedTransitionViewModel = dozingToOccludedTransitionViewModel;
        this.dozingToPrimaryBouncerTransitionViewModel = dozingToPrimaryBouncerTransitionViewModel;
        this.dreamingToAodTransitionViewModel = dreamingToAodTransitionViewModel;
        this.dreamingToGoneTransitionViewModel = dreamingToGoneTransitionViewModel;
        this.dreamingToLockscreenTransitionViewModel = dreamingToLockscreenTransitionViewModel;
        this.glanceableHubToLockscreenTransitionViewModel = glanceableHubToLockscreenTransitionViewModel;
        this.glanceableHubToAodTransitionViewModel = glanceableHubToAodTransitionViewModel;
        this.goneToAodTransitionViewModel = goneToAodTransitionViewModel;
        this.goneToDozingTransitionViewModel = goneToDozingTransitionViewModel;
        this.goneToDreamingTransitionViewModel = goneToDreamingTransitionViewModel;
        this.goneToLockscreenTransitionViewModel = goneToLockscreenTransitionViewModel;
        this.lockscreenToAodTransitionViewModel = lockscreenToAodTransitionViewModel;
        this.lockscreenToDozingTransitionViewModel = lockscreenToDozingTransitionViewModel;
        this.lockscreenToDreamingTransitionViewModel = lockscreenToDreamingTransitionViewModel;
        this.lockscreenToGlanceableHubTransitionViewModel = lockscreenToGlanceableHubTransitionViewModel;
        this.lockscreenToGoneTransitionViewModel = lockscreenToGoneTransitionViewModel;
        this.lockscreenToOccludedTransitionViewModel = lockscreenToOccludedTransitionViewModel;
        this.lockscreenToPrimaryBouncerTransitionViewModel = lockscreenToPrimaryBouncerTransitionViewModel;
        this.occludedToAlternateBouncerTransitionViewModel = occludedToAlternateBouncerTransitionViewModel;
        this.occludedToAodTransitionViewModel = occludedToAodTransitionViewModel;
        this.occludedToDozingTransitionViewModel = occludedToDozingTransitionViewModel;
        this.occludedToLockscreenTransitionViewModel = occludedToLockscreenTransitionViewModel;
        this.occludedToPrimaryBouncerTransitionViewModel = occludedToPrimaryBouncerTransitionViewModel;
        this.offToLockscreenTransitionViewModel = offToLockscreenTransitionViewModel;
        this.primaryBouncerToAodTransitionViewModel = primaryBouncerToAodTransitionViewModel;
        this.primaryBouncerToGoneTransitionViewModel = primaryBouncerToGoneTransitionViewModel;
        this.primaryBouncerToLockscreenTransitionViewModel = primaryBouncerToLockscreenTransitionViewModel;
        this.primaryBouncerToDozingTransitionViewModel = primaryBouncerToDozingTransitionViewModel;
        this.alternateBouncerToDozingTransitionViewModel = alternateBouncerToDozingTransitionViewModel;
        this.glanceableHubToDozingTransitionViewModel = glanceableHubToDozingTransitionViewModel;
        this.toLockscreenEndStateTransitionViewModel = toLockscreenEndStateTransitionViewModel;
        this.toAodEndStateTransitionViewModel = toAodEndStateTransitionViewModel;
        this.toDozingEndStateTransitionViewModel = toDozingEndStateTransitionViewModel;
        this.screenOffAnimationController = screenOffAnimationController;
        this.aodBurnInViewModel = aodBurnInViewModel;
        this.minModeManager = optional;
        StateFlow startedKeyguardTransitionStep = keyguardTransitionInteractor.getStartedKeyguardTransitionStep();
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$7 = new KeyguardRootViewModel$special$$inlined$map$7(1);
        keyguardRootViewModel$special$$inlined$map$7.$this_unsafeTransform$inlined = startedKeyguardTransitionStep;
        VarHandle.storeStoreFence();
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$72 = new KeyguardRootViewModel$special$$inlined$map$7(4);
        keyguardRootViewModel$special$$inlined$map$72.$this_unsafeTransform$inlined = keyguardRootViewModel$special$$inlined$map$7;
        VarHandle.storeStoreFence();
        this.burnInLayerVisibility = dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$72, "burnInLayerVisibility");
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        KeyguardState keyguardState = KeyguardState.AOD;
        Edge.ContentToState contentToStateCreate = companion.create(sceneKey, keyguardState);
        KeyguardState keyguardState2 = KeyguardState.GONE;
        Flow flowDumpWhileCollecting = dumpWhileCollecting(keyguardTransitionInteractor.transition(contentToStateCreate, companion.create(keyguardState2, keyguardState)), "goneToAodTransition");
        this.goneToAodTransition = flowDumpWhileCollecting;
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$2 = new KeyguardRootViewModel$special$$inlined$map$2(0);
        keyguardRootViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowDumpWhileCollecting;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$2, new KeyguardRootViewModel$goneToAodTransitionRunning$2(2, null)));
        this.goneToAodTransitionRunning = flowDistinctUntilChanged;
        KeyguardState keyguardState3 = KeyguardState.LOCKSCREEN;
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(keyguardState3);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$22 = new KeyguardRootViewModel$special$$inlined$map$2(6);
        keyguardRootViewModel$special$$inlined$map$22.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged2 = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardRootViewModel$special$$inlined$map$22, keyguardTransitionInteractor.isInTransition(Edge.Companion.create$default(companion, null, keyguardState3, 1), null), new KeyguardRootViewModel$isOnOrGoingToLockscreen$2(3, null)));
        this.isOnOrGoingToLockscreen = flowDistinctUntilChanged2;
        this.alphaOnShadeExpansion = FlowKt.transformLatest(flowDistinctUntilChanged2, new KeyguardRootViewModel$special$$inlined$flatMapLatest$1(this, null));
        this.alphaOnShadeExpansionOnLockscreen = FlowKt.distinctUntilChanged(FlowKt.combineTransform(keyguardTransitionInteractor.isInTransition(companion.create(Overlays.Bouncer, keyguardState3), companion.create(KeyguardState.PRIMARY_BOUNCER, keyguardState3)), shadeInteractor.getQsExpansion(), shadeInteractor.getShadeExpansion(), shadeInteractor.getSeparateQsExpansion(), new KeyguardRootViewModel$alphaOnShadeExpansionOnLockscreen$1(null)));
        Flow flowIsMinModeInForegroundFlow = optional.isPresent() ? optional.get().isMinModeInForegroundFlow() : FlowKt.flowOf(Boolean.FALSE);
        Flow flowIsKeyguardOccluded = notificationShadeWindowModel.isKeyguardOccluded();
        StateFlow stateFlowIsIdleOnCommunal = communalInteractor.isIdleOnCommunal();
        Flow flowTransitionValue2 = keyguardTransitionInteractor.transitionValue(KeyguardState.OFF);
        KeyguardRootViewModel$special$$inlined$map$4 keyguardRootViewModel$special$$inlined$map$4 = new KeyguardRootViewModel$special$$inlined$map$4(0);
        keyguardRootViewModel$special$$inlined$map$4.$this_unsafeTransform$inlined = flowTransitionValue2;
        keyguardRootViewModel$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$4, new KeyguardRootViewModel$hideKeyguard$2(2, null));
        Flow flowTransitionValue3 = keyguardTransitionInteractor.transitionValue(sceneKey, keyguardState2);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$23 = new KeyguardRootViewModel$special$$inlined$map$2(7);
        keyguardRootViewModel$special$$inlined$map$23.$this_unsafeTransform$inlined = flowTransitionValue3;
        VarHandle.storeStoreFence();
        this.hideKeyguard = BooleanFlowOperators.anyOf(flowIsMinModeInForegroundFlow, flowIsKeyguardOccluded, stateFlowIsIdleOnCommunal, flowOnStart, FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$23, new KeyguardRootViewModel$hideKeyguard$4(2, null)));
        Flow flowDumpWhileCollecting2 = dumpWhileCollecting(FlowKt.distinctUntilChanged(LatestConflatedKt.flatMapLatestConflated(communalInteractor.isCommunalVisible(), new KeyguardRootViewModel$zoomOutFromGlanceableHub$1(this, null))), "zoomOutFromGlanceableHub");
        this.zoomOutFromGlanceableHub = flowDumpWhileCollecting2;
        this.lastRootViewTapPosition = dumpWhileCollecting(keyguardInteractor.getLastRootViewTapPosition(), "lastRootViewTapPosition");
        this.topClippingBounds = dumpWhileCollecting(FlowKt.combine(keyguardInteractor.getTopClippingBounds(), shadeInteractor.isShadeAnyExpanded(), new KeyguardRootViewModel$topClippingBounds$1(3, null)), "topClippingBounds");
        this.nonAuthUIAlpha = FlowKt.merge(alternateBouncerToDozingTransitionViewModel.getNonAuthUIAlpha(), glanceableHubToDozingTransitionViewModel.getNonAuthUIAlpha(), goneToDozingTransitionViewModel.getNonAuthUIAlpha(), lockscreenToDozingTransitionViewModel.getNonAuthUIAlpha(), occludedToDozingTransitionViewModel.getNonAuthUIAlpha(), primaryBouncerToDozingTransitionViewModel.getNonAuthUIAlpha(), dozingToDreamingTransitionViewModel.getNonAuthUIAlpha(), dozingToGoneTransitionViewModel.getNonAuthUIAlpha(), dozingToLockscreenTransitionViewModel.getNonAuthUIAlpha(), dozingToOccludedTransitionViewModel.getNonAuthUIAlpha(), dozingToPrimaryBouncerTransitionViewModel.getNonAuthUIAlpha());
        Flow flowMerge = FlowKt.merge(keyguardInteractor.getZoomOut(), flowDumpWhileCollecting2);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$24 = new KeyguardRootViewModel$special$$inlined$map$2(8);
        keyguardRootViewModel$special$$inlined$map$24.$this_unsafeTransform$inlined = flowMerge;
        VarHandle.storeStoreFence();
        this.scaleFromZoomOut = dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$24, "scaleFromZoomOut");
        StateFlow movement = aodBurnInViewModel.getMovement();
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$73 = new KeyguardRootViewModel$special$$inlined$map$7(0);
        keyguardRootViewModel$special$$inlined$map$73.$this_unsafeTransform$inlined = movement;
        VarHandle.storeStoreFence();
        this.translationY = dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$73, MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y);
        StateFlow movement2 = aodBurnInViewModel.getMovement();
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$74 = new KeyguardRootViewModel$special$$inlined$map$7(2);
        keyguardRootViewModel$special$$inlined$map$74.$this_unsafeTransform$inlined = movement2;
        VarHandle.storeStoreFence();
        this.translationX = dumpWhileCollecting(FlowKt.merge(keyguardRootViewModel$special$$inlined$map$74, lockscreenToGlanceableHubTransitionViewModel.getKeyguardTranslationX(), glanceableHubToLockscreenTransitionViewModel.getKeyguardTranslationX()), MultiAnimViewDelegate.PROPERTY_TRANSLATION_X);
        StateFlow movement3 = aodBurnInViewModel.getMovement();
        int i = 3;
        KeyguardRootViewModel$special$$inlined$map$7 keyguardRootViewModel$special$$inlined$map$75 = new KeyguardRootViewModel$special$$inlined$map$7(i);
        keyguardRootViewModel$special$$inlined$map$75.$this_unsafeTransform$inlined = movement3;
        VarHandle.storeStoreFence();
        this.scale = dumpWhileCollecting(keyguardRootViewModel$special$$inlined$map$75, SurfaceAnimValueHolder.PROPERTY_SCALE);
        Flow flowTransitionValue4 = keyguardTransitionInteractor.transitionValue(keyguardState);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$25 = new KeyguardRootViewModel$special$$inlined$map$2(i);
        keyguardRootViewModel$special$$inlined$map$25.$this_unsafeTransform$inlined = flowTransitionValue4;
        VarHandle.storeStoreFence();
        Flow flowCombine = FlowKt.combine(FlowKt.distinctUntilChanged(keyguardRootViewModel$special$$inlined$map$25), areNotifsFullyHiddenAnimated(), isPulseExpandingAnimated(), aODPromotedNotificationInteractor.isPresent(), new C14202(5, null));
        SharingStarted.Companion companion2 = SharingStarted.Companion;
        SharingStarted sharingStartedWhileSubscribed$default = SharingStarted.Companion.WhileSubscribed$default(companion2, 0L, 3);
        Boolean bool = Boolean.FALSE;
        this.isAodPromotedNotifVisible = FlowExtKt.traceAs(dumpValue(FlowKt.stateIn(flowCombine, coroutineScope, sharingStartedWhileSubscribed$default, new AnimatedValue.NotAnimating(bool)), "isAodPromotedNotifVisible"), "KeyguardRootVM#aodRONVisible");
        Flow flowTransitionValue5 = keyguardTransitionInteractor.transitionValue(keyguardState3);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$26 = new KeyguardRootViewModel$special$$inlined$map$2(4);
        keyguardRootViewModel$special$$inlined$map$26.$this_unsafeTransform$inlined = flowTransitionValue5;
        VarHandle.storeStoreFence();
        Flow flowOnStart2 = FlowKt.onStart(keyguardRootViewModel$special$$inlined$map$26, new C14212(2, null));
        Flow flowIsFinishedIn = keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState2);
        StateFlow stateFlowIsBypassEnabled = deviceEntryBypassInteractor.isBypassEnabled();
        Flow flowAreNotifsFullyHiddenAnimated = areNotifsFullyHiddenAnimated();
        Flow flowIsPulseExpandingAnimated = isPulseExpandingAnimated();
        Flow icons = notificationIconContainerAlwaysOnDisplayViewModel.getIcons();
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$27 = new KeyguardRootViewModel$special$$inlined$map$2(5);
        keyguardRootViewModel$special$$inlined$map$27.$this_unsafeTransform$inlined = icons;
        VarHandle.storeStoreFence();
        Flow[] flowArr = {flowDistinctUntilChanged, flowOnStart2, flowIsFinishedIn, stateFlowIsBypassEnabled, flowAreNotifsFullyHiddenAnimated, flowIsPulseExpandingAnimated, keyguardRootViewModel$special$$inlined$map$27};
        KeyguardRootViewModel$special$$inlined$map$4 keyguardRootViewModel$special$$inlined$map$42 = new KeyguardRootViewModel$special$$inlined$map$4(2);
        keyguardRootViewModel$special$$inlined$map$42.$this_unsafeTransform$inlined = flowArr;
        keyguardRootViewModel$special$$inlined$map$42.this$0 = this;
        VarHandle.storeStoreFence();
        this.isNotifIconContainerVisible = dumpValue(FlowKt.stateIn(keyguardRootViewModel$special$$inlined$map$42, coroutineScope, SharingStarted.Companion.WhileSubscribed$default(companion2, 0L, 3), new AnimatedValue.NotAnimating(bool)), "isNotifIconContainerVisible");
    }

    public final Flow alpha(ViewStateAccessor viewStateAccessor) {
        Flow flow = this.hideKeyguard;
        Flow flow2 = this.alphaOnShadeExpansion;
        Flow dismissAlpha = this.keyguardInteractor.getDismissAlpha();
        Flow flowLockscreenAlpha = this.alternateBouncerToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow lockscreenAlpha = this.alternateBouncerToDozingTransitionViewModel.getLockscreenAlpha();
        Flow flowLockscreenAlpha2 = this.alternateBouncerToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha3 = this.alternateBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow lockscreenAlpha2 = this.alternateBouncerToPrimaryBouncerTransitionViewModel.getLockscreenAlpha();
        Flow lockscreenAlpha3 = this.alternateBouncerToOccludedTransitionViewModel.getLockscreenAlpha();
        Flow flowLockscreenAlpha4 = this.aodToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha5 = this.aodToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flowLockscreenAlpha6 = this.aodToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow lockscreenAlpha4 = this.aodToPrimaryBouncerTransitionViewModel.getLockscreenAlpha();
        Flow flowLockscreenAlpha7 = this.aodToGlanceableHubTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow lockscreenAlpha5 = this.dozingToDreamingTransitionViewModel.getLockscreenAlpha();
        Flow flowLockscreenAlpha8 = this.dozingToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor);
        Flow flow3 = this.alphaOnShadeExpansion;
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$2 = new KeyguardRootViewModel$special$$inlined$map$2(1);
        keyguardRootViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flow3;
        VarHandle.storeStoreFence();
        return dumpWhileCollecting(FlowKt.distinctUntilChanged(FlowKt.combine(flow, FlowKt.onStart(FlowKt.merge(flow2, dismissAlpha, flowLockscreenAlpha, lockscreenAlpha, flowLockscreenAlpha2, flowLockscreenAlpha3, lockscreenAlpha2, lockscreenAlpha3, flowLockscreenAlpha4, flowLockscreenAlpha5, flowLockscreenAlpha6, lockscreenAlpha4, flowLockscreenAlpha7, lockscreenAlpha5, flowLockscreenAlpha8, FlowKt.transformLatest(FlowKt.onStart(FlowKt.distinctUntilChanged(keyguardRootViewModel$special$$inlined$map$2), new KeyguardRootViewModel$dozingToLockscreenAlpha$2(2, null)), new KeyguardRootViewModel$dozingToLockscreenAlpha$$inlined$flatMapLatest$1(null, this, viewStateAccessor)), this.dozingToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.dozingToPrimaryBouncerTransitionViewModel.getLockscreenAlpha(), this.dreamingToAodTransitionViewModel.getLockscreenAlpha(), this.dreamingToGoneTransitionViewModel.getLockscreenAlpha(), this.dreamingToLockscreenTransitionViewModel.getLockscreenAlpha(), this.glanceableHubToDozingTransitionViewModel.getLockscreenAlpha(), this.glanceableHubToLockscreenTransitionViewModel.getKeyguardAlpha(), this.glanceableHubToAodTransitionViewModel.getLockscreenAlpha(), this.goneToAodTransitionViewModel.getEnterFromTopAnimationAlpha(), this.goneToDozingTransitionViewModel.getLockscreenAlpha(), this.goneToDreamingTransitionViewModel.lockscreenAlpha(), this.goneToLockscreenTransitionViewModel.getLockscreenAlpha(), this.lockscreenToAodTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.lockscreenToAodTransitionViewModel.getLockscreenAlphaOnFold(), this.lockscreenToDozingTransitionViewModel.getLockscreenAlpha(), this.lockscreenToDreamingTransitionViewModel.getLockscreenAlpha(), this.lockscreenToGlanceableHubTransitionViewModel.getKeyguardAlpha(), this.lockscreenToGoneTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.lockscreenToOccludedTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.lockscreenToPrimaryBouncerTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.occludedToAlternateBouncerTransitionViewModel.getLockscreenAlpha(), this.occludedToAodTransitionViewModel.getLockscreenAlpha(), this.occludedToDozingTransitionViewModel.getLockscreenAlpha(), this.occludedToLockscreenTransitionViewModel.getLockscreenAlpha(), this.occludedToPrimaryBouncerTransitionViewModel.getLockscreenAlpha(), this.offToLockscreenTransitionViewModel.getLockscreenAlpha(), this.primaryBouncerToAodTransitionViewModel.getLockscreenAlpha(), this.primaryBouncerToDozingTransitionViewModel.getLockscreenAlpha(), this.primaryBouncerToGoneTransitionViewModel.getLockscreenAlpha(), this.primaryBouncerToLockscreenTransitionViewModel.lockscreenAlpha(viewStateAccessor), this.toLockscreenEndStateTransitionViewModel.getLockscreenAlpha(), this.toAodEndStateTransitionViewModel.getLockscreenAlpha(), this.toDozingEndStateTransitionViewModel.getLockscreenAlpha()), new AnonymousClass1(2, null)), new AnonymousClass2(3, null))), "alpha");
    }

    public final Flow areNotifsFullyHiddenAnimated() {
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(this.notificationsKeyguardInteractor.getAreNotificationsFullyHidden(), null);
        KeyguardRootViewModel$special$$inlined$map$4 keyguardRootViewModel$special$$inlined$map$4 = new KeyguardRootViewModel$special$$inlined$map$4(1);
        keyguardRootViewModel$special$$inlined$map$4.$this_unsafeTransform$inlined = flowPairwise;
        keyguardRootViewModel$special$$inlined$map$4.this$0 = this;
        VarHandle.storeStoreFence();
        return FlowKt.onStart(AnimatedValueKt.toAnimatedValueFlow(keyguardRootViewModel$special$$inlined$map$4), new C14192(2, null));
    }

    public final Flow getBurnInLayerVisibility() {
        return this.burnInLayerVisibility;
    }

    public final Flow getGoneToAodTransition() {
        return this.goneToAodTransition;
    }

    public final Flow getLastRootViewTapPosition() {
        return this.lastRootViewTapPosition;
    }

    public final Flow getNonAuthUIAlpha() {
        return this.nonAuthUIAlpha;
    }

    public final Flow getScale() {
        return this.scale;
    }

    public final Flow getScaleFromZoomOut() {
        return this.scaleFromZoomOut;
    }

    public final Flow getTopClippingBounds() {
        return this.topClippingBounds;
    }

    public final Flow getTranslationX() {
        return this.translationX;
    }

    public final Flow getTranslationY() {
        return this.translationY;
    }

    public final StateFlow isAodPromotedNotifVisible() {
        return this.isAodPromotedNotifVisible;
    }

    public final StateFlow isNotifIconContainerVisible() {
        return this.isNotifIconContainerVisible;
    }

    public final Flow isPulseExpandingAnimated() {
        Flow flowPairwise = com.android.systemui.util.kotlin.FlowKt.pairwise(this.pulseExpansionInteractor.isPulseExpanding(), null);
        KeyguardRootViewModel$special$$inlined$map$2 keyguardRootViewModel$special$$inlined$map$2 = new KeyguardRootViewModel$special$$inlined$map$2(2);
        keyguardRootViewModel$special$$inlined$map$2.$this_unsafeTransform$inlined = flowPairwise;
        VarHandle.storeStoreFence();
        return FlowKt.onStart(AnimatedValueKt.toAnimatedValueFlow(keyguardRootViewModel$special$$inlined$map$2), new C14222(2, null));
    }

    public final void onNotificationContainerBoundsChanged(float f, float f2, boolean z) {
        this.keyguardInteractor.setNotificationContainerBounds(new NotificationContainerBounds(f, f2, z));
    }

    public final void setRootViewLastTapPosition(Point point) {
        this.keyguardInteractor.setLastRootViewTapPosition(point);
    }

    public final void updateBurnInParams(BurnInParameters burnInParameters) {
        this.aodBurnInViewModel.updateBurnInParams(burnInParameters);
    }
}
