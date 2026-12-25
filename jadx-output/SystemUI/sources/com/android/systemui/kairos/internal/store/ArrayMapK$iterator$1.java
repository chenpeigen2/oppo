package com.android.systemui.kairos.internal.store;

import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class ArrayMapK$iterator$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Object[] $arg0;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArrayMapK$iterator$1(Object[] objArr, Continuation continuation) {
        super(2, continuation);
        this.$arg0 = objArr;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        ArrayMapK$iterator$1 arrayMapK$iterator$1 = new ArrayMapK$iterator$1(this.$arg0, continuation);
        arrayMapK$iterator$1.L$0 = obj;
        return arrayMapK$iterator$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((ArrayMapK$iterator$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x002e -> B:15:0x004e). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:13:0x004b -> B:15:0x004e). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            java.lang.Object r0 = r7.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r7.label
            r3 = 1
            if (r2 == 0) goto L1e
            if (r2 != r3) goto L17
            int r2 = r7.I$1
            int r4 = r7.I$0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L4e
        L17:
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r7)
            r7 = 0
            return r7
        L1e:
            kotlin.ResultKt.throwOnFailure(r8)
            java.lang.Object[] r8 = r7.$arg0
            int r8 = r8.length
            r2 = 0
            r4 = r8
        L26:
            if (r2 >= r4) goto L50
            java.lang.Object[] r8 = r7.$arg0
            r8 = r8[r2]
            com.android.systemui.kairos.internal.store.NoValue r5 = com.android.systemui.kairos.internal.store.NoValue.INSTANCE
            if (r8 == r5) goto L4e
            com.android.systemui.kairos.internal.store.StoreEntry r5 = new com.android.systemui.kairos.internal.store.StoreEntry
            java.lang.Integer r6 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
            r5.<init>(r6, r8)
            r7.L$0 = r0
            java.lang.Object r8 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r8)
            r7.L$1 = r8
            r7.I$0 = r4
            r7.I$1 = r2
            r7.label = r3
            java.lang.Object r8 = r0.yield(r5, r7)
            if (r8 != r1) goto L4e
            return r1
        L4e:
            int r2 = r2 + r3
            goto L26
        L50:
            kotlin.Unit r7 = kotlin.Unit.INSTANCE
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.kairos.internal.store.ArrayMapK$iterator$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
