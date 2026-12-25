package com.android.systemui.keyguard.domain.interactor;

import android.content.Context;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.data.repository.KeyguardSurfaceBehindRepository;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.statusbar.notification.domain.interactor.NotificationLaunchAnimationInteractor;
import dagger.Lazy;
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
public final class KeyguardSurfaceBehindInteractor {
    private final Flow isAnimatingSurface;
    private final Flow isNotificationLaunchAnimationRunningOnKeyguard;
    private final KeyguardSurfaceBehindRepository repository;
    private final Flow viewParams;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardSurfaceBehindInteractor$isAnimatingSurface$1, reason: invalid class name */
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
                return Boxing.boxBoolean(z || z2);
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    public KeyguardSurfaceBehindInteractor(KeyguardSurfaceBehindRepository keyguardSurfaceBehindRepository, Context context, KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, SwipeToDismissInteractor swipeToDismissInteractor, NotificationLaunchAnimationInteractor notificationLaunchAnimationInteractor) {
        this.repository = keyguardSurfaceBehindRepository;
        Edge.Companion companion = Edge.Companion;
        SceneKey sceneKey = Scenes.Gone;
        Edge.StateToContent stateToContentCreate = companion.create((KeyguardState) null, sceneKey);
        KeyguardState keyguardState = KeyguardState.GONE;
        this.viewParams = FlowKt.distinctUntilChanged(FlowKt.combine(keyguardTransitionInteractor.isInTransition(stateToContentCreate, Edge.Companion.create$default(companion, null, keyguardState, 1)), keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), notificationLaunchAnimationInteractor.isLaunchAnimationRunning(), new KeyguardSurfaceBehindInteractor$viewParams$1(lazy, context, swipeToDismissInteractor, null)));
        Flow flowSample = com.android.systemui.util.kotlin.FlowKt.sample(notificationLaunchAnimationInteractor.isLaunchAnimationRunning(), keyguardTransitionInteractor.isFinishedIn(sceneKey, keyguardState), KeyguardSurfaceBehindInteractor$isNotificationLaunchAnimationRunningOnKeyguard$3.INSTANCE);
        KeyguardSurfaceBehindInteractor$special$$inlined$map$1 keyguardSurfaceBehindInteractor$special$$inlined$map$1 = new KeyguardSurfaceBehindInteractor$special$$inlined$map$1();
        keyguardSurfaceBehindInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowSample;
        VarHandle.storeStoreFence();
        Flow flowOnStart = FlowKt.onStart(keyguardSurfaceBehindInteractor$special$$inlined$map$1, new KeyguardSurfaceBehindInteractor$isNotificationLaunchAnimationRunningOnKeyguard$5(2, null));
        this.isNotificationLaunchAnimationRunningOnKeyguard = flowOnStart;
        this.isAnimatingSurface = FlowKt.combine(keyguardSurfaceBehindRepository.isAnimatingSurface(), flowOnStart, new AnonymousClass1(3, null));
    }

    public final Flow getViewParams() {
        return this.viewParams;
    }

    public final Flow isAnimatingSurface() {
        return this.isAnimatingSurface;
    }

    public final void setAnimatingSurface(boolean z) {
        this.repository.setAnimatingSurface(z);
    }

    public final void setSurfaceRemoteAnimationTargetAvailable(boolean z) {
        this.repository.setSurfaceRemoteAnimationTargetAvailable(z);
    }
}
