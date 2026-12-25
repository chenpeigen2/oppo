package com.oplus.systemui.statusbar.notification.helper;

import android.util.Log;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
final class NotificationCenterConnectImpl$runWithRestart$2 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ Ref$ObjectRef<Function1> $doAction;
    final /* synthetic */ Object $normalValue;
    int I$0;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ NotificationCenterConnectImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCenterConnectImpl$runWithRestart$2(Ref$ObjectRef ref$ObjectRef, NotificationCenterConnectImpl notificationCenterConnectImpl, Object obj, Function1 function1, Continuation continuation) {
        super(2, continuation);
        this.$doAction = ref$ObjectRef;
        this.this$0 = notificationCenterConnectImpl;
        this.$normalValue = obj;
        this.$callback = function1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationCenterConnectImpl$runWithRestart$2(this.$doAction, this.this$0, this.$normalValue, this.$callback, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationCenterConnectImpl$runWithRestart$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [T, com.oplus.systemui.statusbar.notification.helper.NotificationCenterConnectImpl$runWithRestart$2$1$1, java.lang.Object] */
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
        Ref$ObjectRef<Function1> ref$ObjectRef = this.$doAction;
        NotificationCenterConnectImpl notificationCenterConnectImpl = this.this$0;
        Object obj2 = this.$normalValue;
        Function1 function1 = this.$callback;
        this.L$0 = ref$ObjectRef;
        this.L$1 = notificationCenterConnectImpl;
        this.L$2 = obj2;
        this.L$3 = function1;
        this.I$0 = 0;
        this.label = 1;
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
        cancellableContinuationImpl.initCancellability();
        ?? notificationCenterConnectImpl$runWithRestart$2$1$1 = new NotificationCenterConnectImpl$runWithRestart$2$1$1();
        notificationCenterConnectImpl$runWithRestart$2$1$1.$consumer = cancellableContinuationImpl;
        notificationCenterConnectImpl$runWithRestart$2$1$1.$callback = function1;
        VarHandle.storeStoreFence();
        ref$ObjectRef.element = notificationCenterConnectImpl$runWithRestart$2$1$1;
        Boxing.boxBoolean(notificationCenterConnectImpl.waitQueue.add(notificationCenterConnectImpl$runWithRestart$2$1$1));
        if (!NotificationCenterConnectImpl.access$bind(notificationCenterConnectImpl)) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "NotificationCenterConnect-->runWithRestart: bind fail");
            }
            cancellableContinuationImpl.resumeWith(Result.m10817constructorimpl(obj2));
        }
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return result == coroutine_suspended ? coroutine_suspended : result;
    }
}
