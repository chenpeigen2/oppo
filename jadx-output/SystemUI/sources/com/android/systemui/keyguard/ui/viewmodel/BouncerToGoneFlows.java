package com.android.systemui.keyguard.ui.viewmodel;

import android.content.Context;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.systemui.bouncer.domain.interactor.PrimaryBouncerInteractor;
import com.android.systemui.bouncer.ui.BouncerColors;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.ui.KeyguardTransitionAnimationFlow;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.domain.interactor.ShadeInteractor;
import com.android.systemui.shade.ui.ShadeColors;
import com.android.systemui.statusbar.StatusBarStateControllerImpl;
import com.android.systemui.statusbar.SysuiStatusBarStateController;
import com.android.systemui.window.domain.interactor.WindowRootViewBlurInteractor;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class BouncerToGoneFlows {
    private static final Companion Companion = new Companion();

    @Deprecated
    public static final String TAG = "BouncerToGoneFlows";
    private final KeyguardTransitionAnimationFlow animationFlow;
    private final Context context;
    private final Lazy keyguardDismissActionInteractor;
    private final PrimaryBouncerInteractor primaryBouncerInteractor;
    private final ShadeInteractor shadeInteractor;
    private final SysuiStatusBarStateController statusBarStateController;
    private final WindowRootViewBlurInteractor windowRootViewBlurInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v6, types: [T, com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$StartState, java.lang.Object] */
    public static Unit $r8$lambda$fWK5y83Sm77U8E6hrx909Q_tkrQ(Ref$ObjectRef ref$ObjectRef, BouncerToGoneFlows bouncerToGoneFlows, Function0 function0, boolean z) {
        boolean zLeaveOpenOnKeyguardHide = ((StatusBarStateControllerImpl) bouncerToGoneFlows.statusBarStateController).leaveOpenOnKeyguardHide();
        boolean zBooleanValue = ((Boolean) ((BouncerToGoneFlows$scrimAlpha$2) function0).invoke()).booleanValue();
        boolean zBooleanValue2 = ((Boolean) bouncerToGoneFlows.windowRootViewBlurInteractor.isBlurCurrentlySupported().getValue()).booleanValue();
        StartState startState = new StartState(8, z, zLeaveOpenOnKeyguardHide, zBooleanValue);
        ?? Copy = startState.copy(startState.isShadeExpanded, startState.leaveShadeOpen, startState.willRunDismissFromKeyguard, false, ((ShadeColors.notificationScrim(bouncerToGoneFlows.context, zBooleanValue2) >> 24) & 255) / 255.0f, ((ShadeColors.shadePanel(bouncerToGoneFlows.context, zBooleanValue2, true) >> 24) & 255) / 255.0f, ((BouncerColors.surfaceColor(bouncerToGoneFlows.context, zBooleanValue2) >> 24) & 255) / 255.0f);
        ref$ObjectRef.element = Copy;
        Log.d(TAG, "onStart BouncerToGone with " + ((Object) Copy));
        return Unit.INSTANCE;
    }

    public static Unit $r8$lambda$lZCb3qn7NJFJ86hS85jELFiwHSA(Ref$BooleanRef ref$BooleanRef, BouncerToGoneFlows bouncerToGoneFlows) {
        ref$BooleanRef.element = ((StatusBarStateControllerImpl) bouncerToGoneFlows.statusBarStateController).leaveOpenOnKeyguardHide();
        return Unit.INSTANCE;
    }

    public BouncerToGoneFlows(Context context, SysuiStatusBarStateController sysuiStatusBarStateController, PrimaryBouncerInteractor primaryBouncerInteractor, Lazy lazy, ShadeInteractor shadeInteractor, KeyguardTransitionAnimationFlow keyguardTransitionAnimationFlow, WindowRootViewBlurInteractor windowRootViewBlurInteractor) {
        this.context = context;
        this.statusBarStateController = sysuiStatusBarStateController;
        this.primaryBouncerInteractor = primaryBouncerInteractor;
        this.keyguardDismissActionInteractor = lazy;
        this.shadeInteractor = shadeInteractor;
        this.animationFlow = keyguardTransitionAnimationFlow;
        this.windowRootViewBlurInteractor = windowRootViewBlurInteractor;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.systemui.keyguard.ui.viewmodel.BouncerToGoneFlows$StartState] */
    /* renamed from: scrimAlpha-VtjQ1oo, reason: not valid java name */
    public final Flow m6039scrimAlphaVtjQ1oo(long j, KeyguardState keyguardState) {
        BouncerToGoneFlows$scrimAlpha$2 bouncerToGoneFlows$scrimAlpha$2 = new BouncerToGoneFlows$scrimAlpha$2(0, this.primaryBouncerInteractor, PrimaryBouncerInteractor.class, "willRunDismissFromKeyguard", "willRunDismissFromKeyguard()Z", 0);
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Object[] objArr = 0;
        ref$ObjectRef.element = new StartState(127, false, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.animationFlow.m6020setupVtjQ1oo(j, keyguardState == KeyguardState.PRIMARY_BOUNCER ? Edge.Companion.getINVALID() : Edge.Companion.create(keyguardState, Scenes.Gone)).setupWithoutSceneContainer(Edge.Companion.create(keyguardState, KeyguardState.GONE));
        StateFlow anyExpansion = this.shadeInteractor.getAnyExpansion();
        BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 = new BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1(objArr == true ? 1 : 0);
        bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1.$this_unsafeTransform$inlined = anyExpansion;
        VarHandle.storeStoreFence();
        Flow flowDistinctUntilChanged = FlowKt.distinctUntilChanged(bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1);
        BouncerToGoneFlows$$ExternalSyntheticLambda2 bouncerToGoneFlows$$ExternalSyntheticLambda2 = new BouncerToGoneFlows$$ExternalSyntheticLambda2();
        bouncerToGoneFlows$$ExternalSyntheticLambda2.f$0 = flowBuilder;
        bouncerToGoneFlows$$ExternalSyntheticLambda2.f$1 = j;
        bouncerToGoneFlows$$ExternalSyntheticLambda2.f$2 = ref$ObjectRef;
        bouncerToGoneFlows$$ExternalSyntheticLambda2.f$3 = this;
        bouncerToGoneFlows$$ExternalSyntheticLambda2.f$4 = bouncerToGoneFlows$scrimAlpha$2;
        VarHandle.storeStoreFence();
        return FlowKt.transformLatest(flowDistinctUntilChanged, new BouncerToGoneFlows$flatMapLatestFlow$$inlined$flatMapLatest$1(bouncerToGoneFlows$$ExternalSyntheticLambda2, null));
    }

    /* renamed from: showAllNotifications-VtjQ1oo, reason: not valid java name */
    public final Flow m6040showAllNotificationsVtjQ1oo(long j, KeyguardState keyguardState) {
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        KeyguardTransitionAnimationFlow.FlowBuilder flowBuilder = this.animationFlow.m6020setupVtjQ1oo(j, keyguardState == KeyguardState.PRIMARY_BOUNCER ? Edge.Companion.getINVALID() : Edge.Companion.create(keyguardState, Scenes.Gone)).setupWithoutSceneContainer(Edge.Companion.create(keyguardState, KeyguardState.GONE));
        BouncerToGoneFlows$$ExternalSyntheticLambda0 bouncerToGoneFlows$$ExternalSyntheticLambda0 = new BouncerToGoneFlows$$ExternalSyntheticLambda0();
        bouncerToGoneFlows$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
        VarHandle.storeStoreFence();
        BouncerToGoneFlows$$ExternalSyntheticLambda1 bouncerToGoneFlows$$ExternalSyntheticLambda1 = new BouncerToGoneFlows$$ExternalSyntheticLambda1();
        bouncerToGoneFlows$$ExternalSyntheticLambda1.f$0 = ref$BooleanRef;
        bouncerToGoneFlows$$ExternalSyntheticLambda1.f$1 = this;
        VarHandle.storeStoreFence();
        Flow flowM6021sharedFlow74qcysc$default = KeyguardTransitionAnimationFlow.FlowBuilder.m6021sharedFlow74qcysc$default(flowBuilder, j, bouncerToGoneFlows$$ExternalSyntheticLambda0, 0L, bouncerToGoneFlows$$ExternalSyntheticLambda1, new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), new AlternateBouncerToAodTransitionViewModel$$ExternalSyntheticLambda1(), null, null, 196);
        BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1 = new BouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1(1);
        bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1.$this_unsafeTransform$inlined = flowM6021sharedFlow74qcysc$default;
        VarHandle.storeStoreFence();
        return FlowKt.distinctUntilChanged(bouncerToGoneFlows$createScrimAlphaFlowKLykuaI$$inlined$map$1);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class StartState {
        public final float bouncerBehindAlpha;
        public final boolean isBlurCurrentlySupported;
        public final boolean isShadeExpanded;
        public final boolean leaveShadeOpen;
        public final float shadeBehindAlpha;
        public final float shadeNotifAlpha;
        public final boolean willRunDismissFromKeyguard;

        public /* synthetic */ StartState(int i, boolean z, boolean z2, boolean z3) {
            this((i & 1) != 0 ? false : z, (i & 2) != 0 ? false : z2, (i & 4) != 0 ? false : z3, false, 1.0f, 1.0f, 1.0f);
        }

        public final StartState copy(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, float f3) {
            return new StartState(z, z2, z3, z4, f, f2, f3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof StartState)) {
                return false;
            }
            StartState startState = (StartState) obj;
            return this.isShadeExpanded == startState.isShadeExpanded && this.leaveShadeOpen == startState.leaveShadeOpen && this.willRunDismissFromKeyguard == startState.willRunDismissFromKeyguard && this.isBlurCurrentlySupported == startState.isBlurCurrentlySupported && Float.compare(this.shadeNotifAlpha, startState.shadeNotifAlpha) == 0 && Float.compare(this.shadeBehindAlpha, startState.shadeBehindAlpha) == 0 && Float.compare(this.bouncerBehindAlpha, startState.bouncerBehindAlpha) == 0;
        }

        public final float getBouncerBehindAlpha() {
            return this.bouncerBehindAlpha;
        }

        public final boolean getLeaveShadeOpen() {
            return this.leaveShadeOpen;
        }

        public final float getShadeBehindAlpha() {
            return this.shadeBehindAlpha;
        }

        public final float getShadeNotifAlpha() {
            return this.shadeNotifAlpha;
        }

        public final boolean getWillRunDismissFromKeyguard() {
            return this.willRunDismissFromKeyguard;
        }

        public final int hashCode() {
            return Float.hashCode(this.bouncerBehindAlpha) + ChangeSize$$ExternalSyntheticOutline0.m(this.shadeBehindAlpha, ChangeSize$$ExternalSyntheticOutline0.m(this.shadeNotifAlpha, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.isShadeExpanded) * 31, 31, this.leaveShadeOpen), 31, this.willRunDismissFromKeyguard), 31, this.isBlurCurrentlySupported), 31), 31);
        }

        public String toString() {
            StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("StartState(isShadeExpanded=", ", leaveShadeOpen=", ", willRunDismissFromKeyguard=", this.isShadeExpanded, this.leaveShadeOpen);
            KeyguardLogger$$ExternalSyntheticOutline0.m(", isBlurCurrentlySupported=", ", shadeNotifAlpha=", sbM, this.willRunDismissFromKeyguard, this.isBlurCurrentlySupported);
            VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, this.shadeNotifAlpha, ", shadeBehindAlpha=", this.shadeBehindAlpha, ", bouncerBehindAlpha=");
            return DpCornerSize$$ExternalSyntheticOutline0.m(this.bouncerBehindAlpha, ")", sbM);
        }

        public StartState(boolean z, boolean z2, boolean z3, boolean z4, float f, float f2, float f3) {
            this.isShadeExpanded = z;
            this.leaveShadeOpen = z2;
            this.willRunDismissFromKeyguard = z3;
            this.isBlurCurrentlySupported = z4;
            this.shadeNotifAlpha = f;
            this.shadeBehindAlpha = f2;
            this.bouncerBehindAlpha = f3;
        }
    }
}
