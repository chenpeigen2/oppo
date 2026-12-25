package com.android.systemui.shade;

import com.android.systemui.shade.NotificationsQSContainerController;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class NotificationsQSContainerController$observeSplitShadeState$1 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationsQSContainerController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationsQSContainerController$observeSplitShadeState$1(NotificationsQSContainerController notificationsQSContainerController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationsQSContainerController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationsQSContainerController$observeSplitShadeState$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationsQSContainerController$observeSplitShadeState$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow shadeMode = this.this$0.shadeModeInteractor.getShadeMode();
            NotificationsQSContainerController notificationsQSContainerController = this.this$0;
            NotificationsQSContainerController.AnonymousClass1.C04241.C04251 c04251 = new NotificationsQSContainerController.AnonymousClass1.C04241.C04251(1);
            c04251.this$0 = notificationsQSContainerController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (shadeMode.collect(c04251, this) == coroutine_suspended) {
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
