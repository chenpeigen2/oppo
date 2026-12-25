package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.keyguard.shared.model.Edge;
import com.android.systemui.keyguard.shared.model.KeyguardState;
import com.android.systemui.media.controls.ui.controller.MediaCarouselController$listenForAnyStateToDozingTransition$1;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class MediaCarouselController$listenForAnyStateToLockscreenTransition$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ MediaCarouselController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaCarouselController$listenForAnyStateToLockscreenTransition$1(MediaCarouselController mediaCarouselController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaCarouselController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new MediaCarouselController$listenForAnyStateToLockscreenTransition$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaCarouselController$listenForAnyStateToLockscreenTransition$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowTransition = this.this$0.keyguardTransitionInteractor.transition(Edge.Companion.create$default(Edge.Companion, null, KeyguardState.LOCKSCREEN, 1));
            MediaCarouselController mediaCarouselController = this.this$0;
            MediaCarouselController$listenForAnyStateToDozingTransition$1.AnonymousClass1 anonymousClass1 = new MediaCarouselController$listenForAnyStateToDozingTransition$1.AnonymousClass1(2);
            anonymousClass1.this$0 = mediaCarouselController;
            VarHandle.storeStoreFence();
            this.label = 1;
            MediaCarouselController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2 mediaCarouselController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2 = new MediaCarouselController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2();
            mediaCarouselController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2.$this_unsafeFlow = anonymousClass1;
            VarHandle.storeStoreFence();
            Object objCollect = flowTransition.collect(mediaCarouselController$listenForAnyStateToLockscreenTransition$1$invokeSuspend$$inlined$filter$1$2, this);
            if (objCollect != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objCollect = Unit.INSTANCE;
            }
            if (objCollect == coroutine_suspended) {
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
