package com.android.systemui.keyguard.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.communal.domain.interactor.CommunalInteractor;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.keyguard.domain.interactor.KeyguardInteractor;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.keyguard.shared.model.StatusBarState;
import com.android.systemui.keyguard.ui.viewmodel.KeyguardTouchHandlingViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AccessibilityActionsViewModel {
    private final Flow accessibilityOverlayBoundsWhenListeningForUdfps;
    private final CommunalInteractor communalInteractor;
    private final Flow isCommunalAvailable;
    private final Flow isOnKeyguard;
    private final KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.ui.viewmodel.AccessibilityActionsViewModel$isOnKeyguard$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ boolean Z$0;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(3, (Continuation) obj3);
            anonymousClass2.Z$0 = zBooleanValue;
            anonymousClass2.L$0 = (StatusBarState) obj2;
            return anonymousClass2.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            boolean z = this.Z$0;
            StatusBarState statusBarState = (StatusBarState) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return Boxing.boxBoolean(z && statusBarState == StatusBarState.KEYGUARD);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public AccessibilityActionsViewModel(CommunalInteractor communalInteractor, KeyguardInteractor keyguardInteractor, KeyguardTransitionInteractor keyguardTransitionInteractor, KeyguardTouchHandlingViewModel.Factory factory) {
        this.communalInteractor = communalInteractor;
        KeyguardTouchHandlingViewModel keyguardTouchHandlingViewModelCreate = factory.create();
        this.keyguardTouchHandlingViewModel = keyguardTouchHandlingViewModelCreate;
        this.accessibilityOverlayBoundsWhenListeningForUdfps = keyguardTouchHandlingViewModelCreate.getAccessibilityOverlayBoundsWhenListeningForUdfps();
        this.isCommunalAvailable = communalInteractor.isCommunalAvailable();
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(KeyguardState.LOCKSCREEN);
        AccessibilityActionsViewModel$special$$inlined$map$1 accessibilityActionsViewModel$special$$inlined$map$1 = new AccessibilityActionsViewModel$special$$inlined$map$1();
        accessibilityActionsViewModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        this.isOnKeyguard = FlowKt.distinctUntilChanged(FlowKt.combine(accessibilityActionsViewModel$special$$inlined$map$1, keyguardInteractor.getStatusBarState(), new AnonymousClass2(3, null)));
    }

    public final Flow getAccessibilityOverlayBoundsWhenListeningForUdfps() {
        return this.accessibilityOverlayBoundsWhenListeningForUdfps;
    }

    public final Flow isCommunalAvailable() {
        return this.isCommunalAvailable;
    }

    public final Flow isOnKeyguard() {
        return this.isOnKeyguard;
    }

    public final void openCommunalHub() {
        CommunalInteractor communalInteractor = this.communalInteractor;
        SceneKey sceneKey = CommunalScenes.Communal;
        CommunalInteractor.Companion companion = CommunalInteractor.Companion;
        communalInteractor.changeScene(sceneKey, "accessibility", null);
    }

    public final void openCustomizeLockScreen() {
        this.keyguardTouchHandlingViewModel.onLongPress();
    }
}
