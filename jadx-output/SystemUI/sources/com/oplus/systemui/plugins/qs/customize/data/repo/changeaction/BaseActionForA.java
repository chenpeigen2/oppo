package com.oplus.systemui.plugins.qs.customize.data.repo.changeaction;

import com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity;
import com.oplus.systemui.plugins.qs.customize.data.model.TileConfig;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class BaseActionForA extends BaseAction {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA$apply$1, reason: invalid class name */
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
            return BaseActionForA.this.apply(null, null, null, this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseAction
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object apply(java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r6, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r7, java.util.List<com.oplus.systemui.plugins.qs.customize.data.model.TileConfig> r8, kotlin.coroutines.Continuation r9) {
        /*
            r5 = this;
            boolean r0 = r9 instanceof com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r9
            com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA$apply$1 r0 = (com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA$apply$1 r0 = new com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA$apply$1
            r0.<init>(r9)
        L18:
            java.lang.Object r9 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3d
            if (r2 != r4) goto L37
            java.lang.Object r5 = r0.L$2
            r8 = r5
            java.util.List r8 = (java.util.List) r8
            java.lang.Object r5 = r0.L$1
            com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity r5 = (com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity) r5
            java.lang.Object r5 = r0.L$0
            java.util.List r5 = (java.util.List) r5
            kotlin.ResultKt.throwOnFailure(r9)
            goto L61
        L37:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L3d:
            kotlin.ResultKt.throwOnFailure(r9)
            if (r7 == 0) goto L6f
            if (r6 != 0) goto L49
            java.util.List r9 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
            goto L4a
        L49:
            r9 = r6
        L4a:
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
            r0.L$1 = r6
            r0.L$2 = r8
            r0.label = r4
            java.lang.Object r9 = r5.apply(r9, r7, r0)
            if (r9 != r1) goto L61
            return r1
        L61:
            java.util.List r9 = (java.util.List) r9
            kotlin.Pair r5 = new kotlin.Pair
            if (r8 != 0) goto L6b
            java.util.List r8 = kotlin.collections.CollectionsKt__CollectionsKt.emptyList()
        L6b:
            r5.<init>(r9, r8)
            return r5
        L6f:
            com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty$Companion r6 = com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty.Companion
            java.lang.String r5 = r6.simpleNameAndHash(r5)
            java.lang.String r6 = "[apply] gridInfo is null for "
            java.lang.String r5 = android.support.v4.content.FileProvider$$ExternalSyntheticOutline0.m(r6, r5)
            okio.Path$$ExternalSyntheticBUOutline0.m(r5)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.plugins.qs.customize.data.repo.changeaction.BaseActionForA.apply(java.util.List, com.oplus.systemui.plugins.qs.customize.data.model.GridInfoEntity, java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract Object apply(List<TileConfig> list, GridInfoEntity gridInfoEntity, Continuation continuation);
}
