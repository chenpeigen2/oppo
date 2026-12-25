package com.oplus.systemui.statusbar.pipeline.mobile.ui.view;

import android.graphics.Typeface;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.OplusNetworkTypeTextModel;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder;
import com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1;
import java.lang.invoke.VarHandle;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
final class OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$2 extends SuspendLambda implements Function2 {
    int label;
    final /* synthetic */ OplusStatusBarMobileViewBinder.Os17Binding this$0;
    final /* synthetic */ OplusStatusBarMobileViewBinder this$1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.statusbar.pipeline.mobile.ui.view.OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$2$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        int label;

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
            anonymousClass1.L$0 = (OplusNetworkTypeTextModel) obj;
            anonymousClass1.L$1 = (Pair) obj2;
            return anonymousClass1.invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            OplusNetworkTypeTextModel oplusNetworkTypeTextModel = (OplusNetworkTypeTextModel) this.L$0;
            Pair pair = (Pair) this.L$1;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
                ResultKt.throwOnFailure(obj);
                return new Triple(oplusNetworkTypeTextModel, (Typeface) pair.component1(), Boxing.boxInt(((Number) pair.component2()).intValue()));
            }
            Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$2(OplusStatusBarMobileViewBinder.Os17Binding os17Binding, OplusStatusBarMobileViewBinder oplusStatusBarMobileViewBinder, Continuation continuation) {
        super(2, continuation);
        this.this$0 = os17Binding;
        this.this$1 = oplusStatusBarMobileViewBinder;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$2(this.this$0, this.this$1, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flowCombine = FlowKt.combine(this.this$0.getOplusViewModel().getNetworkTypeText(), this.this$1.typefaceCallback, new AnonymousClass1(3, null));
            OplusStatusBarMobileViewBinder.Os17Binding os17Binding = this.this$0;
            OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1.AnonymousClass1 anonymousClass1 = new OplusStatusBarMobileViewBinder$Os17Binding$bindSubclassFlows$1.AnonymousClass1(1);
            anonymousClass1.this$0 = os17Binding;
            VarHandle.storeStoreFence();
            this.label = 1;
            if (flowCombine.collect(anonymousClass1, this) == coroutine_suspended) {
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
