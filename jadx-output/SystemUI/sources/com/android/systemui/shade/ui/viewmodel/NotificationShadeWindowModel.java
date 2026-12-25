package com.android.systemui.shade.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.util.kotlin.BooleanFlowOperators;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class NotificationShadeWindowModel {
    private final Flow doesBouncerRequireIme;
    private final Flow isAnimatingGoneToAod;
    private final Flow isBouncerShowing;
    private final Flow isKeyguardOccluded;
    private final Flow isOnOrGoingToDream;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel$isBouncerShowing$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        int label;

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass2(2, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            ((AnonymousClass2) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            throw null;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            throw new IllegalStateException("Consume this flow only when SceneContainerFlag is enabled");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.viewmodel.NotificationShadeWindowModel$isOnOrGoingToDream$2, reason: invalid class name and case insensitive filesystem */
    final class C15982 extends SuspendLambda implements Function3 {
        /* synthetic */ boolean Z$0;
        /* synthetic */ boolean Z$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            boolean zBooleanValue = ((Boolean) obj).booleanValue();
            boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
            C15982 c15982 = new C15982(3, (Continuation) obj3);
            c15982.Z$0 = zBooleanValue;
            c15982.Z$1 = zBooleanValue2;
            return c15982.invokeSuspend(Unit.INSTANCE);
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

    public NotificationShadeWindowModel(KeyguardTransitionInteractor keyguardTransitionInteractor, Lazy lazy, Lazy lazy2) {
        SceneKey sceneKey = Scenes.Occluded;
        KeyguardState keyguardState = KeyguardState.OCCLUDED;
        Flow flowTransitionValue = keyguardTransitionInteractor.transitionValue(sceneKey, keyguardState);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$1 = new NotificationShadeWindowModel$special$$inlined$map$1(0);
        notificationShadeWindowModel$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransitionValue;
        VarHandle.storeStoreFence();
        SceneKey sceneKey2 = Scenes.Dream;
        KeyguardState keyguardState2 = KeyguardState.DREAMING;
        Flow flowTransitionValue2 = keyguardTransitionInteractor.transitionValue(sceneKey2, keyguardState2);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$12 = new NotificationShadeWindowModel$special$$inlined$map$1(1);
        notificationShadeWindowModel$special$$inlined$map$12.$this_unsafeTransform$inlined = flowTransitionValue2;
        VarHandle.storeStoreFence();
        SceneKey sceneKey3 = Scenes.Communal;
        KeyguardState keyguardState3 = KeyguardState.GLANCEABLE_HUB;
        Flow flowTransitionValue3 = keyguardTransitionInteractor.transitionValue(sceneKey3, keyguardState3);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$13 = new NotificationShadeWindowModel$special$$inlined$map$1(2);
        notificationShadeWindowModel$special$$inlined$map$13.$this_unsafeTransform$inlined = flowTransitionValue3;
        VarHandle.storeStoreFence();
        Edge.Companion companion = Edge.Companion;
        this.isKeyguardOccluded = BooleanFlowOperators.any(CollectionsKt__CollectionsKt.listOf((Object[]) new Flow[]{notificationShadeWindowModel$special$$inlined$map$1, notificationShadeWindowModel$special$$inlined$map$12, notificationShadeWindowModel$special$$inlined$map$13, keyguardTransitionInteractor.isInTransition(companion.getINVALID(), companion.create(keyguardState, keyguardState2)), keyguardTransitionInteractor.isInTransition(companion.getINVALID(), companion.create(keyguardState2, keyguardState)), keyguardTransitionInteractor.isInTransition(companion.getINVALID(), companion.create(keyguardState, keyguardState3)), keyguardTransitionInteractor.isInTransition(companion.getINVALID(), companion.create(keyguardState3, keyguardState)), keyguardTransitionInteractor.isInTransition(companion.getINVALID(), companion.create(keyguardState2, keyguardState3)), keyguardTransitionInteractor.isInTransition(companion.getINVALID(), companion.create(keyguardState3, keyguardState2))}));
        this.isBouncerShowing = FlowKt.distinctUntilChanged(FlowKt.flow(new AnonymousClass2(2, null)));
        SceneKey sceneKey4 = Scenes.Gone;
        KeyguardState keyguardState4 = KeyguardState.AOD;
        this.isAnimatingGoneToAod = keyguardTransitionInteractor.isInTransition(companion.create(sceneKey4, keyguardState4), companion.create(KeyguardState.GONE, keyguardState4));
        Flow flowTransitionValue4 = keyguardTransitionInteractor.transitionValue(sceneKey2, keyguardState2);
        NotificationShadeWindowModel$special$$inlined$map$1 notificationShadeWindowModel$special$$inlined$map$14 = new NotificationShadeWindowModel$special$$inlined$map$1(3);
        notificationShadeWindowModel$special$$inlined$map$14.$this_unsafeTransform$inlined = flowTransitionValue4;
        VarHandle.storeStoreFence();
        this.isOnOrGoingToDream = FlowKt.distinctUntilChanged(FlowKt.combine(notificationShadeWindowModel$special$$inlined$map$14, keyguardTransitionInteractor.isInTransition(companion.create((KeyguardState) null, sceneKey2), Edge.Companion.create$default(companion, null, keyguardState2, 1)), new C15982(3, null)));
        this.doesBouncerRequireIme = FlowKt.distinctUntilChanged(FlowKt.flow(new NotificationShadeWindowModel$doesBouncerRequireIme$2(2, null)));
    }

    public final Flow getDoesBouncerRequireIme() {
        return this.doesBouncerRequireIme;
    }

    public final Flow isAnimatingGoneToAod() {
        return this.isAnimatingGoneToAod;
    }

    public final Flow isBouncerShowing() {
        return this.isBouncerShowing;
    }

    public final Flow isKeyguardOccluded() {
        return this.isKeyguardOccluded;
    }

    public final Flow isOnOrGoingToDream() {
        return this.isOnOrGoingToDream;
    }
}
