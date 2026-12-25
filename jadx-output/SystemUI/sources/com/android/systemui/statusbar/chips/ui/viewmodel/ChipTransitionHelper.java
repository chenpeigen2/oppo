package com.android.systemui.statusbar.chips.ui.viewmodel;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChipTransitionHelper {
    public static final Companion Companion = new Companion();

    @SuppressLint({"SharedFlowCreation"})
    private final MutableSharedFlow activityStoppedFromDialogEvent;
    private final CoroutineScope scope;
    private final Flow wasActivityRecentlyStoppedFromDialog;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes6.dex */
        public interface TransitionAwareChipModel {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class Active implements TransitionAwareChipModel {
                private final ComponentName component;
                private final ActivityTransitionAnimator.TransitionCookie cookie;
                public final boolean isAppVisible;
                private final Integer launchCujType;
                private final Integer returnCujType;

                public Active(ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, boolean z, Integer num, Integer num2) {
                    this.cookie = transitionCookie;
                    this.component = componentName;
                    this.isAppVisible = z;
                    this.launchCujType = num;
                    this.returnCujType = num2;
                }

                public final ActivityTransitionAnimator.TransitionCookie component1() {
                    return this.cookie;
                }

                public final ComponentName component2() {
                    return this.component;
                }

                public final Integer component4() {
                    return this.launchCujType;
                }

                public final Integer component5() {
                    return this.returnCujType;
                }

                public final Active copy(ActivityTransitionAnimator.TransitionCookie transitionCookie, ComponentName componentName, boolean z, Integer num, Integer num2) {
                    return new Active(transitionCookie, componentName, z, num, num2);
                }

                public boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (!(obj instanceof Active)) {
                        return false;
                    }
                    Active active = (Active) obj;
                    return Intrinsics.areEqual(this.cookie, active.cookie) && Intrinsics.areEqual(this.component, active.component) && this.isAppVisible == active.isAppVisible && Intrinsics.areEqual(this.launchCujType, active.launchCujType) && Intrinsics.areEqual(this.returnCujType, active.returnCujType);
                }

                public final ComponentName getComponent() {
                    return this.component;
                }

                @Override // com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper.Companion.TransitionAwareChipModel
                public ActivityTransitionAnimator.TransitionCookie getCookie() {
                    return this.cookie;
                }

                public final Integer getLaunchCujType() {
                    return this.launchCujType;
                }

                public final Integer getReturnCujType() {
                    return this.returnCujType;
                }

                public final int hashCode() {
                    int iHashCode = this.cookie.hashCode() * 31;
                    ComponentName componentName = this.component;
                    int iM = ChangeSize$$ExternalSyntheticOutline0.m((iHashCode + (componentName == null ? 0 : componentName.hashCode())) * 31, 31, this.isAppVisible);
                    Integer num = this.launchCujType;
                    int iHashCode2 = (iM + (num == null ? 0 : num.hashCode())) * 31;
                    Integer num2 = this.returnCujType;
                    return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
                }

                public String toString() {
                    return "Active(cookie=" + this.cookie + ", component=" + this.component + ", isAppVisible=" + this.isAppVisible + ", launchCujType=" + this.launchCujType + ", returnCujType=" + this.returnCujType + ")";
                }
            }

            ActivityTransitionAnimator.TransitionCookie getCookie();
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public interface TransitionState {

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes6.dex */
            public final class LaunchRequested implements TransitionState {
                public static final LaunchRequested INSTANCE = new LaunchRequested();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof LaunchRequested);
                }

                public final int hashCode() {
                    return -1705719335;
                }

                public String toString() {
                    return "LaunchRequested";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes6.dex */
            public final class Launching implements TransitionState {
                public static final Launching INSTANCE = new Launching();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof Launching);
                }

                public final int hashCode() {
                    return 1375678125;
                }

                public String toString() {
                    return "Launching";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class NoTransition implements TransitionState {
                public static final NoTransition INSTANCE = new NoTransition();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof NoTransition);
                }

                public final int hashCode() {
                    return -1798538792;
                }

                public String toString() {
                    return "NoTransition";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class ReturnRequested implements TransitionState {
                public static final ReturnRequested INSTANCE = new ReturnRequested();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof ReturnRequested);
                }

                public final int hashCode() {
                    return -144175876;
                }

                public String toString() {
                    return "ReturnRequested";
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* loaded from: classes6.dex */
            public final class Returning implements TransitionState {
                public static final Returning INSTANCE = new Returning();

                public boolean equals(Object obj) {
                    return this == obj || (obj instanceof Returning);
                }

                public final int hashCode() {
                    return 1124091920;
                }

                public String toString() {
                    return "Returning";
                }
            }
        }

        public final OngoingActivityChipModel.TransitionManager buildTransitionManager(TransitionAwareChipModel transitionAwareChipModel, TransitionState transitionState, Function1 function1, CoroutineScope coroutineScope, ComposableControllerFactory composableControllerFactory, ActivityStarter activityStarter) {
            return null;
        }

        public final boolean shouldChipBeHidden(TransitionAwareChipModel transitionAwareChipModel, TransitionAwareChipModel.Active active, TransitionState transitionState, TransitionState transitionState2) {
            if (!active.isAppVisible) {
                return false;
            }
            if (!(transitionAwareChipModel instanceof TransitionAwareChipModel.Active)) {
                return true;
            }
            if ((transitionState2 instanceof TransitionState.LaunchRequested) || (transitionState2 instanceof TransitionState.Launching) || (transitionState2 instanceof TransitionState.ReturnRequested) || (transitionState2 instanceof TransitionState.Returning)) {
                return false;
            }
            if (((TransitionAwareChipModel.Active) transitionAwareChipModel).isAppVisible) {
                return !Intrinsics.areEqual(transitionState, TransitionState.Returning.INSTANCE);
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper$createChipFlow$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj2).booleanValue();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (OngoingActivityChipModel) obj;
            anonymousClass1.Z$0 = zBooleanValue;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OngoingActivityChipModel ongoingActivityChipModel = (OngoingActivityChipModel) this.L$0;
            boolean z = this.Z$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return z ? new OngoingActivityChipModel.Inactive(2) : ongoingActivityChipModel;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.chips.ui.viewmodel.ChipTransitionHelper$onActivityStoppedFromDialog$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes6.dex */
    final class C16281 extends SuspendLambda implements Function2 {
        int label;

        public C16281(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ChipTransitionHelper.this.new C16281(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16281) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MutableSharedFlow mutableSharedFlow = ChipTransitionHelper.this.activityStoppedFromDialogEvent;
                Unit unit = Unit.INSTANCE;
                this.label = 1;
                if (mutableSharedFlow.emit(unit, this) == coroutine_suspended) {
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

    public ChipTransitionHelper(CoroutineScope coroutineScope) {
        this.scope = coroutineScope;
        MutableSharedFlow mutableSharedFlowMutableSharedFlow$default = SharedFlowKt.MutableSharedFlow$default(0, 0, null, 7);
        this.activityStoppedFromDialogEvent = mutableSharedFlowMutableSharedFlow$default;
        this.wasActivityRecentlyStoppedFromDialog = FlowKt.stateIn(FlowKt.transformLatest(mutableSharedFlowMutableSharedFlow$default, new ChipTransitionHelper$wasActivityRecentlyStoppedFromDialog$1(3, null)), coroutineScope, SharingStarted.Companion.getLazily(), Boolean.FALSE);
    }

    public final StateFlow createChipFlow(Flow flow) {
        return FlowKt.stateIn(FlowKt.combine(flow, this.wasActivityRecentlyStoppedFromDialog, new AnonymousClass1(3, null)), this.scope, SharingStarted.Companion.WhileSubscribed$default(SharingStarted.Companion, 0L, 3), new OngoingActivityChipModel.Inactive(3));
    }

    public final void onActivityStoppedFromDialog() {
        CoroutineTracingKt.launchTraced$default(this.scope, null, null, null, new C16281(null), 7);
    }
}
