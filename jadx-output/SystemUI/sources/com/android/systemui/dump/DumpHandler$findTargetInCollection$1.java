package com.android.systemui.dump;

import com.android.systemui.dump.DumpsysEntry;
import java.util.Collection;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DumpHandler$findTargetInCollection$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Collection<DumpsysEntry.DumpableEntry> $dumpables;
    final /* synthetic */ Collection<DumpsysEntry.LogBufferEntry> $logBuffers;
    final /* synthetic */ Collection<DumpsysEntry.TableLogBufferEntry> $tableBuffers;
    final /* synthetic */ String $target;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DumpHandler$findTargetInCollection$1(Collection collection, String str, Collection collection2, Collection collection3, Continuation continuation) {
        super(2, continuation);
        this.$dumpables = collection;
        this.$target = str;
        this.$logBuffers = collection2;
        this.$tableBuffers = collection3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DumpHandler$findTargetInCollection$1 dumpHandler$findTargetInCollection$1 = new DumpHandler$findTargetInCollection$1(this.$dumpables, this.$target, this.$logBuffers, this.$tableBuffers, continuation);
        dumpHandler$findTargetInCollection$1.L$0 = obj;
        return dumpHandler$findTargetInCollection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DumpHandler$findTargetInCollection$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0097, code lost:
    
        if (r0.yield(r9, r8) == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0083  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r8.label
            r3 = 3
            r4 = 2
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L36
            if (r2 == r5) goto L2e
            if (r2 == r4) goto L26
            if (r2 != r3) goto L1f
            java.lang.Object r8 = r8.L$1
            com.android.systemui.dump.DumpsysEntry r8 = (com.android.systemui.dump.DumpsysEntry) r8
            kotlin.ResultKt.throwOnFailure(r9)
            goto L9a
        L1f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            r8 = 0
            return r8
        L26:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.dump.DumpsysEntry r2 = (com.android.systemui.dump.DumpsysEntry) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L77
        L2e:
            java.lang.Object r2 = r8.L$1
            com.android.systemui.dump.DumpsysEntry r2 = (com.android.systemui.dump.DumpsysEntry) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L58
        L36:
            kotlin.ResultKt.throwOnFailure(r9)
            com.android.systemui.dump.DumpHandler$Companion r9 = com.android.systemui.dump.DumpHandler.Companion
            java.util.Collection<com.android.systemui.dump.DumpsysEntry$DumpableEntry> r2 = r8.$dumpables
            java.lang.String r7 = r8.$target
            com.android.systemui.dump.DumpsysEntry r9 = com.android.systemui.dump.DumpHandler.Companion.access$findBestTargetMatch(r9, r2, r7)
            if (r9 == 0) goto L58
            r8.L$0 = r0
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r2
            r8.I$0 = r6
            r8.label = r5
            java.lang.Object r9 = r0.yield(r9, r8)
            if (r9 != r1) goto L58
            goto L99
        L58:
            com.android.systemui.dump.DumpHandler$Companion r9 = com.android.systemui.dump.DumpHandler.Companion
            java.util.Collection<com.android.systemui.dump.DumpsysEntry$LogBufferEntry> r2 = r8.$logBuffers
            java.lang.String r5 = r8.$target
            com.android.systemui.dump.DumpsysEntry r9 = com.android.systemui.dump.DumpHandler.Companion.access$findBestTargetMatch(r9, r2, r5)
            if (r9 == 0) goto L77
            r8.L$0 = r0
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r2
            r8.I$0 = r6
            r8.label = r4
            java.lang.Object r9 = r0.yield(r9, r8)
            if (r9 != r1) goto L77
            goto L99
        L77:
            com.android.systemui.dump.DumpHandler$Companion r9 = com.android.systemui.dump.DumpHandler.Companion
            java.util.Collection<com.android.systemui.dump.DumpsysEntry$TableLogBufferEntry> r2 = r8.$tableBuffers
            java.lang.String r4 = r8.$target
            com.android.systemui.dump.DumpsysEntry r9 = com.android.systemui.dump.DumpHandler.Companion.access$findBestTargetMatch(r9, r2, r4)
            if (r9 == 0) goto L9a
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r8.L$0 = r2
            java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r9)
            r8.L$1 = r2
            r8.I$0 = r6
            r8.label = r3
            java.lang.Object r8 = r0.yield(r9, r8)
            if (r8 != r1) goto L9a
        L99:
            return r1
        L9a:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler$findTargetInCollection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
