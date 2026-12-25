package com.android.systemui.accessibility.data.repository;

import android.view.accessibility.CaptioningManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
final class CaptioningRepositoryImpl$captioningModel$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ CaptioningManager $this_captioningModel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptioningRepositoryImpl$captioningModel$2(CaptioningManager captioningManager, Continuation continuation) {
        super(2, continuation);
        this.$this_captioningModel = captioningManager;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        CaptioningRepositoryImpl$captioningModel$2 captioningRepositoryImpl$captioningModel$2 = new CaptioningRepositoryImpl$captioningModel$2(this.$this_captioningModel, continuation);
        captioningRepositoryImpl$captioningModel$2.L$0 = obj;
        return captioningRepositoryImpl$captioningModel$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((CaptioningRepositoryImpl$captioningModel$2) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v1, types: [android.view.accessibility.CaptioningManager$CaptioningChangeListener, com.android.systemui.accessibility.data.repository.CaptioningRepositoryImpl$captioningModel$2$listener$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        final ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            ?? r6 = new CaptioningManager.CaptioningChangeListener() { // from class: com.android.systemui.accessibility.data.repository.CaptioningRepositoryImpl$captioningModel$2$listener$1
                @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
                public final void onSystemAudioCaptioningChanged(boolean z) {
                    producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                }

                @Override // android.view.accessibility.CaptioningManager.CaptioningChangeListener
                public final void onSystemAudioCaptioningUiChanged(boolean z) {
                    producerScope.mo11133trySendJP2dKIU(Unit.INSTANCE);
                }
            };
            this.$this_captioningModel.addCaptioningChangeListener(r6);
            CaptioningManager captioningManager = this.$this_captioningModel;
            CaptioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0 captioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0 = new CaptioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0();
            captioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0.f$0 = captioningManager;
            captioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0.f$1 = r6;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(r6);
            this.label = 1;
            if (ProduceKt.awaitClose(producerScope, captioningRepositoryImpl$captioningModel$2$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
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
