package com.android.settingslib.media;

import android.media.RoutingChangeInfo;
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
final class SuggestedDeviceConnectionManager$awaitConnectToDevice$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Ref$ObjectRef<LocalMediaManager.DeviceCallback> $callback;
    final /* synthetic */ String $deviceId;
    final /* synthetic */ MediaDevice $deviceToConnect;
    final /* synthetic */ RoutingChangeInfo $routingChangeInfo;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;
    final /* synthetic */ SuggestedDeviceConnectionManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SuggestedDeviceConnectionManager$awaitConnectToDevice$2(Ref$ObjectRef ref$ObjectRef, SuggestedDeviceConnectionManager suggestedDeviceConnectionManager, MediaDevice mediaDevice, RoutingChangeInfo routingChangeInfo, String str, Continuation continuation) {
        super(2, continuation);
        this.$callback = ref$ObjectRef;
        this.this$0 = suggestedDeviceConnectionManager;
        this.$deviceToConnect = mediaDevice;
        this.$routingChangeInfo = routingChangeInfo;
        this.$deviceId = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new SuggestedDeviceConnectionManager$awaitConnectToDevice$2(this.$callback, this.this$0, this.$deviceToConnect, this.$routingChangeInfo, this.$deviceId, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((SuggestedDeviceConnectionManager$awaitConnectToDevice$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.android.settingslib.media.SuggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1, java.lang.Object] */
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
        MediaDevice mediaDevice = this.$deviceToConnect;
        RoutingChangeInfo routingChangeInfo = this.$routingChangeInfo;
        String str = this.$deviceId;
        this.L$0 = ref$ObjectRef;
        this.L$1 = suggestedDeviceConnectionManager;
        this.L$2 = mediaDevice;
        this.L$3 = routingChangeInfo;
        this.L$4 = str;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        ?? suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1 = new SuggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1();
        suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1.this$0 = suggestedDeviceConnectionManager;
        suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1.$deviceId = str;
        suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = suggestedDeviceConnectionManager$awaitConnectToDevice$2$1$1;
        suggestedDeviceConnectionManager.localMediaManager.registerCallback(ref$ObjectRef.element);
        suggestedDeviceConnectionManager.localMediaManager.connectDevice(mediaDevice, routingChangeInfo);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }
}
