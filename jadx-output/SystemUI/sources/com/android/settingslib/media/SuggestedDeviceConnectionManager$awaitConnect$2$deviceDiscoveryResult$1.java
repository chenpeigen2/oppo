package com.android.settingslib.media;

import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
final class SuggestedDeviceConnectionManager$awaitConnect$2$deviceDiscoveryResult$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ String $suggestedRouteId;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnect$2$deviceDiscoveryResult$1(SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, String str, Continuation continuation) {
        super(2, continuation);
        this.this$0 = suggestedDeviceConnectionManager;
        this.$suggestedRouteId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuggestedDeviceConnectionManager$awaitConnect$2$deviceDiscoveryResult$1(this.this$0, this.$suggestedRouteId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitConnect$2$deviceDiscoveryResult$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                return obj;
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        ResultKt.throwOnFailure(obj);
        SuggestedDeviceConnectionManager suggestedDeviceConnectionManager = this.this$0;
        String str = this.$suggestedRouteId;
        this.label = 1;
        Object objAccess$awaitForDevice = SuggestedDeviceConnectionManager.access$awaitForDevice(suggestedDeviceConnectionManager, str, this);
        return objAccess$awaitForDevice == coroutine_suspended ? coroutine_suspended : objAccess$awaitForDevice;
    }
}
