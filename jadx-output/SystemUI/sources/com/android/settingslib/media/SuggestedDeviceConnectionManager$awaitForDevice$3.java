package com.android.settingslib.media;

import com.android.settingslib.media.LocalMediaManager;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SuggestedDeviceConnectionManager$awaitForDevice$3 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<LocalMediaManager.DeviceCallback> $callback;
    final /* synthetic */ String $suggestedRouteId;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitForDevice$3(Ref$ObjectRef ref$ObjectRef, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, String str, Continuation continuation) {
        super(2, continuation);
        this.$callback = ref$ObjectRef;
        this.this$0 = suggestedDeviceConnectionManager;
        this.$suggestedRouteId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuggestedDeviceConnectionManager$awaitForDevice$3(this.$callback, this.this$0, this.$suggestedRouteId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitForDevice$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitForDevice$3$1$1, java.lang.Object] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        Ref$ObjectRef<LocalMediaManager.DeviceCallback> ref$ObjectRef = this.$callback;
        SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.this$0;
        String str = this.$suggestedRouteId;
        this.L$0 = ref$ObjectRef;
        this.L$1 = suggestedDeviceConnectionManager;
        this.L$2 = str;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        ?? suggestedDeviceConnectionManager$awaitForDevice$3$1$1 = new SuggestedDeviceConnectionManager$awaitForDevice$3$1$1();
        suggestedDeviceConnectionManager$awaitForDevice$3$1$1.this$0 = suggestedDeviceConnectionManager;
        suggestedDeviceConnectionManager$awaitForDevice$3$1$1.$suggestedRouteId = str;
        suggestedDeviceConnectionManager$awaitForDevice$3$1$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = suggestedDeviceConnectionManager$awaitForDevice$3$1$1;
        suggestedDeviceConnectionManager.localMediaManager.registerCallback(ref$ObjectRef.element);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }
}
