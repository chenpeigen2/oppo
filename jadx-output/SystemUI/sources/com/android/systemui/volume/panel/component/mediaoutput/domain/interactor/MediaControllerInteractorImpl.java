package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.session.MediaController;
import android.os.Handler;
import com.android.systemui.utils.coroutines.flow.FlowConflatedKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaControllerInteractorImpl implements MediaControllerInteractor {
    private final CoroutineContext backgroundCoroutineContext;
    private final Handler backgroundHandler;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaControllerInteractorImpl$stateChanges$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ MediaController $mediaController;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;
        final /* synthetic */ MediaControllerInteractorImpl this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaController mediaController, MediaControllerInteractorImpl mediaControllerInteractorImpl, Continuation continuation) {
            super(2, continuation);
            this.$mediaController = mediaController;
            this.this$0 = mediaControllerInteractorImpl;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$mediaController, this.this$0, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ProducerScope producerScope = (ProducerScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                MediaControllerCallbackProducer mediaControllerCallbackProducer = new MediaControllerCallbackProducer(producerScope);
                this.$mediaController.registerCallback(mediaControllerCallbackProducer, this.this$0.backgroundHandler);
                MediaController mediaController = this.$mediaController;
                MediaControllerInteractorImpl$stateChanges$1$$ExternalSyntheticLambda0 mediaControllerInteractorImpl$stateChanges$1$$ExternalSyntheticLambda0 = new MediaControllerInteractorImpl$stateChanges$1$$ExternalSyntheticLambda0();
                mediaControllerInteractorImpl$stateChanges$1$$ExternalSyntheticLambda0.f$0 = mediaController;
                mediaControllerInteractorImpl$stateChanges$1$$ExternalSyntheticLambda0.f$1 = mediaControllerCallbackProducer;
                VarHandle.storeStoreFence();
                this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
                this.L$1 = SpillingKt.nullOutSpilledVariable(mediaControllerCallbackProducer);
                this.label = 1;
                if (ProduceKt.awaitClose(producerScope, mediaControllerInteractorImpl$stateChanges$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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

    public MediaControllerInteractorImpl(Handler handler, CoroutineContext coroutineContext) {
        this.backgroundHandler = handler;
        this.backgroundCoroutineContext = coroutineContext;
    }

    @Override // com.android.systemui.volume.panel.component.mediaoutput.domain.interactor.MediaControllerInteractor
    public Flow stateChanges(MediaController mediaController) {
        return FlowKt.flowOn(FlowConflatedKt.conflatedCallbackFlow(new AnonymousClass1(mediaController, this, null)), this.backgroundCoroutineContext);
    }
}
