package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1;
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
/* loaded from: classes8.dex */
final class OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$3 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusStatusBarMobileViewBinder.Os17Binding this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$3(OplusStatusBarMobileViewBinder.Os17Binding os17Binding, Continuation continuation) {
        super(2, continuation);
        this.this$0 = os17Binding;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$3(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$3) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            StateFlow stateFlowIsRoaming = this.this$0.getOplusViewModel().isRoaming();
            OplusStatusBarMobileViewBinder.Os17Binding os17Binding = this.this$0;
            OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1.AnonymousClass1 anonymousClass1 = new OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1.AnonymousClass1(2);
            anonymousClass1.this$0 = os17Binding;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (stateFlowIsRoaming.collect(anonymousClass1, this) == coroutine_suspended) {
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
