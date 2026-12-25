package com.android.systemui.volume.panel.component.mediainput.data.repository;

import com.android.systemui.kairos.BuildScopeKt;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.channels.ProducerScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
final class MediaInputComponentRepositoryImpl$currentInputDevice$1 extends SuspendLambda implements Function2 {
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;
    final /* synthetic */ MediaInputComponentRepositoryImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaInputComponentRepositoryImpl$currentInputDevice$1(MediaInputComponentRepositoryImpl mediaInputComponentRepositoryImpl, Continuation continuation) {
        super(2, continuation);
        this.this$0 = mediaInputComponentRepositoryImpl;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        MediaInputComponentRepositoryImpl$currentInputDevice$1 mediaInputComponentRepositoryImpl$currentInputDevice$1 = new MediaInputComponentRepositoryImpl$currentInputDevice$1(this.this$0, continuation);
        mediaInputComponentRepositoryImpl$currentInputDevice$1.L$0 = obj;
        return mediaInputComponentRepositoryImpl$currentInputDevice$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((MediaInputComponentRepositoryImpl$currentInputDevice$1) create((ProducerScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        ProducerScope producerScope = (ProducerScope) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            MediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1 mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1 = new MediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1();
            mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1.$$this$conflatedCallbackFlow = producerScope;
            VarHandle.storeStoreFence();
            this.this$0.inputRouteManager.registerCallback(mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1);
            MediaInputComponentRepositoryImpl mediaInputComponentRepositoryImpl = this.this$0;
            MediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0 mediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0 = new MediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0();
            mediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0.f$0 = mediaInputComponentRepositoryImpl;
            mediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0.f$1 = mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(producerScope);
            this.L$1 = SpillingKt.nullOutSpilledVariable(mediaInputComponentRepositoryImpl$currentInputDevice$1$inputDeviceCallback$1);
            this.label = 1;
            if (BuildScopeKt.awaitClose(mediaInputComponentRepositoryImpl$currentInputDevice$1$$ExternalSyntheticLambda0, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
        }
        Regex$$ExternalSyntheticBUOutline0.m$1();
        return null;
    }
}
