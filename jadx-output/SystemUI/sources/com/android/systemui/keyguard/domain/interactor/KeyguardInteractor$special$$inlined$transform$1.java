package com.android.systemui.keyguard.domain.interactor;

import com.android.systemui.shade.data.repository.ShadeRepository;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyguardInteractor$special$$inlined$transform$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ ShadeRepository $shadeRepository$inlined;
    final /* synthetic */ Flow $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ KeyguardInteractor this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$transform$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements FlowCollector {
        public /* synthetic */ FlowCollector $$this$flow;
        public /* synthetic */ ShadeRepository $shadeRepository$inlined;
        public /* synthetic */ KeyguardInteractor this$0;

        /* renamed from: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$transform$1$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02141 extends ContinuationImpl {
            float F$0;
            int I$0;
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            boolean Z$0;
            boolean Z$1;
            int label;
            /* synthetic */ Object result;

            public C02141(Continuation continuation) {
                super(continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                this.result = obj;
                this.label |= Integer.MIN_VALUE;
                return AnonymousClass1.this.emit(null, this);
            }
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x00db, code lost:
        
            if (r14.emit(r12, r1) == r2) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:37:0x0115, code lost:
        
            if (r14.emit(r12, r1) == r2) goto L38;
         */
        /* JADX WARN: Code restructure failed: missing block: B:38:0x0117, code lost:
        
            return r2;
         */
        /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
        @Override // kotlinx.coroutines.flow.FlowCollector
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r13, kotlin.coroutines.Continuation r14) {
            /*
                Method dump skipped, instructions count: 283
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyguard.domain.interactor.KeyguardInteractor$special$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyguardInteractor$special$$inlined$transform$1(Flow flow, Continuation continuation, KeyguardInteractor keyguardInteractor, ShadeRepository shadeRepository) {
        super(2, continuation);
        this.$this_transform = flow;
        this.this$0 = keyguardInteractor;
        this.$shadeRepository$inlined = shadeRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        KeyguardInteractor$special$$inlined$transform$1 keyguardInteractor$special$$inlined$transform$1 = new KeyguardInteractor$special$$inlined$transform$1(this.$this_transform, continuation, this.this$0, this.$shadeRepository$inlined);
        keyguardInteractor$special$$inlined$transform$1.L$0 = obj;
        return keyguardInteractor$special$$inlined$transform$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((KeyguardInteractor$special$$inlined$transform$1) create((FlowCollector) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        FlowCollector flowCollector = (FlowCollector) this.L$0;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            Flow flow = this.$this_transform;
            KeyguardInteractor keyguardInteractor = this.this$0;
            ShadeRepository shadeRepository = this.$shadeRepository$inlined;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = keyguardInteractor;
            anonymousClass1.$shadeRepository$inlined = shadeRepository;
            anonymousClass1.$$this$flow = flowCollector;
            VarHandle.storeStoreFence();
            this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
            this.label = 1;
            if (flow.collect(anonymousClass1, this) == coroutine_suspended) {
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
