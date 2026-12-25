package com.android.systemui.statusbar;

import com.android.systemui.statusbar.NotificationShadeDepthController;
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
/* loaded from: classes3.dex */
final class NotificationShadeDepthController$initBlurListeners$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ NotificationShadeDepthController this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationShadeDepthController$initBlurListeners$2(NotificationShadeDepthController notificationShadeDepthController, Continuation continuation) {
        super(2, continuation);
        this.this$0 = notificationShadeDepthController;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new NotificationShadeDepthController$initBlurListeners$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((NotificationShadeDepthController$initBlurListeners$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlowIsBlurCurrentlySupported = this.this$0.windowRootViewBlurInteractor.isBlurCurrentlySupported();
            NotificationShadeDepthController notificationShadeDepthController = this.this$0;
            NotificationShadeDepthController.AnonymousClass2.AnonymousClass1 anonymousClass1 = new NotificationShadeDepthController.AnonymousClass2.AnonymousClass1(2);
            anonymousClass1.this$0 = notificationShadeDepthController;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (stateFlowIsBlurCurrentlySupported.collect(anonymousClass1, this) == coroutine_suspended) {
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
