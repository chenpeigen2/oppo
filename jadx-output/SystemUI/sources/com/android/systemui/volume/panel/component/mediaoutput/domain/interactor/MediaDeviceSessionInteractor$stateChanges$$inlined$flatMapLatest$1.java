package com.android.systemui.volume.panel.component.mediaoutput.domain.interactor;

import android.media.session.MediaController;
import com.android.systemui.volume.panel.component.mediaoutput.shared.model.MediaDeviceSession;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1 extends SuspendLambda implements Function3 {
    final /* synthetic */ Function3 $onStart$inlined;
    final /* synthetic */ MediaDeviceSession $session$inlined;
    private /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MediaDeviceSessionInteractor this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1(Continuation continuation, MediaDeviceSessionInteractor mediaDeviceSessionInteractor, MediaDeviceSession mediaDeviceSession, Function3 function3) {
        super(3, continuation);
        this.this$0 = mediaDeviceSessionInteractor;
        this.$session$inlined = mediaDeviceSession;
        this.$onStart$inlined = function3;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1 mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1 = new MediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1((Continuation) obj3, this.this$0, this.$session$inlined, this.$onStart$inlined);
        mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1.L$0 = (FlowCollector) obj;
        mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1.L$1 = obj2;
        return mediaDeviceSessionInteractor$stateChanges$$inlined$flatMapLatest$1.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object obj2 = this.L$1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaController mediaControllerAccess$findControllerForSession = MediaDeviceSessionInteractor.access$findControllerForSession(this.this$0, (List) obj2, this.$session$inlined);
            Flow flowFlowOf = mediaControllerAccess$findControllerForSession == null ? FlowKt.flowOf((Object) null) : FlowKt.onStart(this.this$0.mediaControllerInteractor.stateChanges(mediaControllerAccess$findControllerForSession), new MediaDeviceSessionInteractor$stateChanges$1$1(this.$onStart$inlined, mediaControllerAccess$findControllerForSession, null));
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.L$1 = SpillingKt.nullOutSpilledVariable(obj2);
            this.label = 1;
            if (FlowKt.emitAll(flowCollector, flowFlowOf, this) == coroutine_suspended) {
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
