package com.android.systemui.qs.pipeline.domain.interactor;

import java.util.List;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3 implements FlowCollector {
    public /* synthetic */ List $trackIfNotAddedSpecs;
    public /* synthetic */ int $userId;
    public /* synthetic */ AutoAddInteractor this$0;

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.FlowCollector
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object emit(java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1
            if (r0 == 0) goto L13
            r0 = r13
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1 r0 = (com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1 r0 = new com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3$emit$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L4a
            if (r2 != r4) goto L43
            int r11 = r0.I$1
            int r12 = r0.I$0
            java.lang.Object r2 = r0.L$5
            com.android.systemui.qs.pipeline.shared.TileSpec r2 = (com.android.systemui.qs.pipeline.shared.TileSpec) r2
            java.lang.Object r2 = r0.L$3
            java.util.Iterator r2 = (java.util.Iterator) r2
            java.lang.Object r5 = r0.L$2
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor r5 = (com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor) r5
            java.lang.Object r6 = r0.L$1
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.lang.Object r7 = r0.L$0
            java.util.List r7 = (java.util.List) r7
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r7
            goto L7f
        L43:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L4a:
            kotlin.ResultKt.throwOnFailure(r13)
            r13 = r12
            java.lang.Iterable r13 = (java.lang.Iterable) r13
            java.util.List r2 = r11.$trackIfNotAddedSpecs
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r13 = r13.iterator()
        L5b:
            boolean r6 = r13.hasNext()
            if (r6 == 0) goto L72
            java.lang.Object r6 = r13.next()
            r7 = r6
            com.android.systemui.qs.pipeline.shared.TileSpec r7 = (com.android.systemui.qs.pipeline.shared.TileSpec) r7
            boolean r7 = r2.contains(r7)
            if (r7 == 0) goto L5b
            r5.add(r6)
            goto L5b
        L72:
            com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor r13 = r11.this$0
            int r11 = r11.$userId
            java.util.Iterator r2 = r5.iterator()
            r6 = r5
            r5 = r13
            r13 = r12
            r12 = r11
            r11 = r3
        L7f:
            boolean r7 = r2.hasNext()
            if (r7 == 0) goto Lbb
            java.lang.Object r7 = r2.next()
            r8 = r7
            com.android.systemui.qs.pipeline.shared.TileSpec r8 = (com.android.systemui.qs.pipeline.shared.TileSpec) r8
            com.android.systemui.qs.pipeline.data.repository.AutoAddRepository r9 = com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor.access$getRepository$p(r5)
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r13)
            r0.L$0 = r10
            java.lang.Object r10 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r10
            r0.L$2 = r5
            r0.L$3 = r2
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$4 = r7
            java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r0.L$5 = r7
            r0.I$0 = r12
            r0.I$1 = r11
            r0.I$2 = r3
            r0.label = r4
            java.lang.Object r7 = r9.markTileAdded(r12, r8, r0)
            if (r7 != r1) goto L7f
            return r1
        Lbb:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.pipeline.domain.interactor.AutoAddInteractor$markTrackIfNotAddedTilesThatAreCurrent$3.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
