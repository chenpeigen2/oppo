package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.domain.interactor.KeyguardTransitionInteractor;
import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MediaCarouselController$listenForAnyStateToDozingTransition$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaCarouselController this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.controls.ui.controller.MediaCarouselController$listenForAnyStateToDozingTransition$1$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements FlowCollector {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ MediaCarouselController this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            switch (this.$r8$classId) {
                case 0:
                    ((Boolean) obj).booleanValue();
                    MediaCarouselController mediaCarouselController = this.this$0;
                    if (!mediaCarouselController.allowMediaPlayerOnLockScreen) {
                        mediaCarouselController.getUpdateHostVisibility().invoke();
                    }
                    break;
                case 1:
                    boolean zBooleanValue = ((Boolean) obj).booleanValue();
                    MediaCarouselController mediaCarouselController2 = this.this$0;
                    if (zBooleanValue) {
                        mediaCarouselController2.mediaCarousel.setVisibility(0);
                        mediaCarouselController2.getUpdateHostVisibility().invoke();
                    } else if (!mediaCarouselController2.allowMediaPlayerOnLockScreen) {
                        mediaCarouselController2.getUpdateHostVisibility().invoke();
                    }
                    break;
                default:
                    MediaCarouselController mediaCarouselController3 = this.this$0;
                    if (!mediaCarouselController3.allowMediaPlayerOnLockScreen) {
                        mediaCarouselController3.getUpdateHostVisibility().invoke();
                    }
                    break;
            }
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCarouselController$listenForAnyStateToDozingTransition$1(MediaCarouselController mediaCarouselController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaCarouselController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaCarouselController$listenForAnyStateToDozingTransition$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaCarouselController$listenForAnyStateToDozingTransition$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            KeyguardTransitionInteractor keyguardTransitionInteractor = this.this$0.keyguardTransitionInteractor;
            Edge.StateToState stateToStateCreate$default = Edge.Companion.create$default(Edge.Companion, null, KeyguardState.DOZING, 1);
            KeyguardTransitionInteractor.Companion companion = KeyguardTransitionInteractor.Companion;
            Flow flowIsInTransition = keyguardTransitionInteractor.isInTransition(stateToStateCreate$default, null);
            MediaCarouselController mediaCarouselController = this.this$0;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
            anonymousClass1.this$0 = mediaCarouselController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowIsInTransition.collect(anonymousClass1, this) == coroutine_suspended) {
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
