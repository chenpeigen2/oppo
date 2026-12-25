package com.android.systemui.screenrecord.data.repository;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ScreenRecordingServiceRepository$special$$inlined$map$2$2 implements FlowCollector {
    public /* synthetic */ FlowCollector $this_unsafeFlow;

    /* renamed from: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2$1, reason: invalid class name */
    public final class AnonymousClass1 extends ContinuationImpl {
        int I$0;
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ScreenRecordingServiceRepository$special$$inlined$map$2$2.this.emit(null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.lang.Object r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2$1 r0 = (com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2$1 r0 = new com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L38
            if (r2 != r4) goto L32
            java.lang.Object r7 = r0.L$3
            kotlinx.coroutines.flow.FlowCollector r7 = (kotlinx.coroutines.flow.FlowCollector) r7
            java.lang.Object r7 = r0.L$1
            com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2$1 r7 = (com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2.AnonymousClass1) r7
            kotlin.ResultKt.throwOnFailure(r9)
            goto L85
        L32:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            return r3
        L38:
            kotlin.ResultKt.throwOnFailure(r9)
            kotlinx.coroutines.flow.FlowCollector r7 = r7.$this_unsafeFlow
            r9 = r8
            com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus r9 = (com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus) r9
            boolean r2 = r9 instanceof com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus.Starting
            if (r2 == 0) goto L54
            com.android.systemui.screenrecord.data.model.ScreenRecordModel$Starting r2 = new com.android.systemui.screenrecord.data.model.ScreenRecordModel$Starting
            com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus$Starting r9 = (com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus.Starting) r9
            long r5 = r9.m6632getUntilStartedUwyO8pc()
            long r5 = kotlin.time.Duration.m11083getInWholeMillisecondsimpl(r5)
            r2.<init>(r5)
            goto L61
        L54:
            boolean r2 = r9 instanceof com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus.Started
            if (r2 == 0) goto L5b
            com.android.systemui.screenrecord.data.model.ScreenRecordModel$Recording r2 = com.android.systemui.screenrecord.data.model.ScreenRecordModel.Recording.INSTANCE
            goto L61
        L5b:
            boolean r9 = r9 instanceof com.android.systemui.screenrecord.shared.model.ScreenRecordingStatus.Stopped
            if (r9 == 0) goto L88
            com.android.systemui.screenrecord.data.model.ScreenRecordModel$DoingNothing r2 = com.android.systemui.screenrecord.data.model.ScreenRecordModel.DoingNothing.INSTANCE
        L61:
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$0 = r9
            java.lang.Object r9 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r0.L$1 = r9
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$2 = r8
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$3 = r8
            r8 = 0
            r0.I$0 = r8
            r0.label = r4
            java.lang.Object r7 = r7.emit(r2, r0)
            if (r7 != r1) goto L85
            return r1
        L85:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        L88:
            kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m()
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screenrecord.data.repository.ScreenRecordingServiceRepository$special$$inlined$map$2$2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
