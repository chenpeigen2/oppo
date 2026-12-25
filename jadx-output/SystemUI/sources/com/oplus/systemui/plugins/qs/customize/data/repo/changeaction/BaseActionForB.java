package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class BaseActionForB extends BaseAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB$apply$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return BaseActionForB.this.apply(null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object apply(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r5, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r6, java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r7, kotlin.coroutines.Continuation r8) {
        /*
            r4 = this;
            boolean r0 = r8 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r8
            com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB$apply$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB$apply$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB$apply$1
            r0.<init>(r8)
        L18:
            java.lang.Object r8 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L3d
            if (r2 != r3) goto L36
            java.lang.Object r4 = r0.L$2
            java.util.List r4 = (java.util.List) r4
            java.lang.Object r4 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r4 = (com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) r4
            java.lang.Object r4 = r0.L$0
            r5 = r4
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r8)
            goto L5f
        L36:
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r4)
            r4 = 0
            return r4
        L3d:
            kotlin.ResultKt.throwOnFailure(r8)
            if (r7 != 0) goto L47
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            goto L48
        L47:
            r8 = r7
        L48:
            r0.L$0 = r5
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$1 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$2 = r6
            r0.label = r3
            java.lang.Object r8 = r4.apply(r8, r0)
            if (r8 != r1) goto L5f
            return r1
        L5f:
            java.util.List r8 = (java.util.List) r8
            kotlin.Pair r4 = new kotlin.Pair
            if (r5 != 0) goto L69
            java.util.List r5 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L69:
            r4.<init>(r5, r8)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForB.apply(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object apply(List<TileConfig> list, Continuation continuation);
}
