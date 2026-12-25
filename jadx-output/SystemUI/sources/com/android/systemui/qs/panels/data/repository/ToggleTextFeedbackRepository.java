package com.android.systemui.qs.panels.data.repository;

import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.qs.panels.data.model.TextFeedbackRequestModel;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ToggleTextFeedbackRepository extends ExclusiveActivatable {
    public static final Companion Companion = new Companion();
    private final MutableStateFlow _textFeedback;
    private final AtomicLong seqNumber;
    private final Flow textFeedback;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ToggleTextFeedbackRepository.this.onActivated(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$2, reason: invalid class name */
    public final class AnonymousClass2 implements FlowCollector {
        public /* synthetic */ ToggleTextFeedbackRepository this$0;

        @Override // kotlinx.coroutines.flow.FlowCollector
        public final Object emit(Object obj, Continuation continuation) {
            if (((Number) obj).intValue() == 0) {
                this.this$0.clearTextFeedback();
            }
            return Unit.INSTANCE;
        }
    }

    public ToggleTextFeedbackRepository() {
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(TuplesKt.to(TextFeedbackRequestModel.NoFeedback.INSTANCE, -1L));
        this._textFeedback = MutableStateFlow;
        ToggleTextFeedbackRepository$special$$inlined$map$1 toggleTextFeedbackRepository$special$$inlined$map$1 = new ToggleTextFeedbackRepository$special$$inlined$map$1();
        toggleTextFeedbackRepository$special$$inlined$map$1.$this_unsafeTransform$inlined = MutableStateFlow;
        VarHandle.storeStoreFence();
        this.textFeedback = toggleTextFeedbackRepository$special$$inlined$map$1;
        this.seqNumber = new AtomicLong(0L);
    }

    public final void clearTextFeedback() {
        this._textFeedback.setValue(TuplesKt.to(TextFeedbackRequestModel.NoFeedback.INSTANCE, -1L));
    }

    public final Flow getTextFeedback() {
        return this.textFeedback;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object onActivated(kotlin.coroutines.Continuation r6) {
        /*
            r5 = this;
            boolean r0 = r6 instanceof com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r6
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1 r0 = (com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1 r0 = new com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$1
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L30
            if (r2 == r4) goto L2c
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L2c:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L4c
        L30:
            kotlin.ResultKt.throwOnFailure(r6)
            kotlinx.coroutines.flow.MutableStateFlow r6 = r5._textFeedback
            kotlinx.coroutines.flow.StateFlow r6 = r6.getSubscriptionCount()
            com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$2 r2 = new com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository$onActivated$2
            r2.<init>()
            r2.this$0 = r5
            java.lang.invoke.VarHandle.storeStoreFence()
            r0.label = r4
            java.lang.Object r5 = r6.collect(r2, r0)
            if (r5 != r1) goto L4c
            return r1
        L4c:
            kotlin.text.Regex$$ExternalSyntheticBUOutline0.m$1()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.data.repository.ToggleTextFeedbackRepository.onActivated(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void setTextFeedback(TileSpec tileSpec) {
        this._textFeedback.setValue(TuplesKt.to(new TextFeedbackRequestModel.FeedbackForTile(tileSpec), Long.valueOf(this.seqNumber.getAndIncrement())));
    }
}
