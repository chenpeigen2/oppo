package com.android.systemui.dump;

import com.android.systemui.dump.DumpsysEntry;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.SequenceScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class DumpHandler$findAllMatchesInCollection$1 extends RestrictedSuspendLambda implements Function2 {
    final /* synthetic */ Collection<DumpsysEntry.DumpableEntry> $dumpables;
    final /* synthetic */ Collection<DumpsysEntry.LogBufferEntry> $logBuffers;
    final /* synthetic */ Collection<DumpsysEntry.TableLogBufferEntry> $tableBuffers;
    final /* synthetic */ List<String> $targets;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DumpHandler$findAllMatchesInCollection$1(Collection collection, Collection collection2, Collection collection3, List list, Continuation continuation) {
        super(2, continuation);
        this.$dumpables = collection;
        this.$logBuffers = collection2;
        this.$tableBuffers = collection3;
        this.$targets = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        DumpHandler$findAllMatchesInCollection$1 dumpHandler$findAllMatchesInCollection$1 = new DumpHandler$findAllMatchesInCollection$1(this.$dumpables, this.$logBuffers, this.$tableBuffers, this.$targets, continuation);
        dumpHandler$findAllMatchesInCollection$1.L$0 = obj;
        return dumpHandler$findAllMatchesInCollection$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((DumpHandler$findAllMatchesInCollection$1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00d0, code lost:
    
        if (r0.yieldAll(r4, r11) != r1) goto L39;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ae  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r12) {
        /*
            r11 = this;
            java.lang.Object r0 = r11.L$0
            kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r11.label
            r3 = 3
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L2a
            if (r2 == r5) goto L26
            if (r2 == r4) goto L21
            if (r2 != r3) goto L1a
            kotlin.ResultKt.throwOnFailure(r12)
            goto Ld3
        L1a:
            java.lang.String r11 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r11)
            r11 = 0
            return r11
        L21:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L99
        L26:
            kotlin.ResultKt.throwOnFailure(r12)
            goto L63
        L2a:
            kotlin.ResultKt.throwOnFailure(r12)
            java.util.Collection<com.android.systemui.dump.DumpsysEntry$DumpableEntry> r12 = r11.$dumpables
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List<java.lang.String> r2 = r11.$targets
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            java.util.Iterator r12 = r12.iterator()
        L3c:
            boolean r7 = r12.hasNext()
            if (r7 == 0) goto L58
            java.lang.Object r7 = r12.next()
            r8 = r7
            com.android.systemui.dump.DumpsysEntry$DumpableEntry r8 = (com.android.systemui.dump.DumpsysEntry.DumpableEntry) r8
            com.android.systemui.dump.DumpHandler$Companion r9 = com.android.systemui.dump.DumpHandler.Companion
            r10 = r2
            java.util.Collection r10 = (java.util.Collection) r10
            boolean r8 = com.android.systemui.dump.DumpHandler.Companion.access$matchesAny(r9, r8, r10)
            if (r8 == 0) goto L3c
            r6.add(r7)
            goto L3c
        L58:
            r11.L$0 = r0
            r11.label = r5
            java.lang.Object r12 = r0.yieldAll(r6, r11)
            if (r12 != r1) goto L63
            goto Ld2
        L63:
            java.util.Collection<com.android.systemui.dump.DumpsysEntry$LogBufferEntry> r12 = r11.$logBuffers
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List<java.lang.String> r2 = r11.$targets
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r12 = r12.iterator()
        L72:
            boolean r6 = r12.hasNext()
            if (r6 == 0) goto L8e
            java.lang.Object r6 = r12.next()
            r7 = r6
            com.android.systemui.dump.DumpsysEntry$LogBufferEntry r7 = (com.android.systemui.dump.DumpsysEntry.LogBufferEntry) r7
            com.android.systemui.dump.DumpHandler$Companion r8 = com.android.systemui.dump.DumpHandler.Companion
            r9 = r2
            java.util.Collection r9 = (java.util.Collection) r9
            boolean r7 = com.android.systemui.dump.DumpHandler.Companion.access$matchesAny(r8, r7, r9)
            if (r7 == 0) goto L72
            r5.add(r6)
            goto L72
        L8e:
            r11.L$0 = r0
            r11.label = r4
            java.lang.Object r12 = r0.yieldAll(r5, r11)
            if (r12 != r1) goto L99
            goto Ld2
        L99:
            java.util.Collection<com.android.systemui.dump.DumpsysEntry$TableLogBufferEntry> r12 = r11.$tableBuffers
            java.lang.Iterable r12 = (java.lang.Iterable) r12
            java.util.List<java.lang.String> r2 = r11.$targets
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r12 = r12.iterator()
        La8:
            boolean r5 = r12.hasNext()
            if (r5 == 0) goto Lc4
            java.lang.Object r5 = r12.next()
            r6 = r5
            com.android.systemui.dump.DumpsysEntry$TableLogBufferEntry r6 = (com.android.systemui.dump.DumpsysEntry.TableLogBufferEntry) r6
            com.android.systemui.dump.DumpHandler$Companion r7 = com.android.systemui.dump.DumpHandler.Companion
            r8 = r2
            java.util.Collection r8 = (java.util.Collection) r8
            boolean r6 = com.android.systemui.dump.DumpHandler.Companion.access$matchesAny(r7, r6, r8)
            if (r6 == 0) goto La8
            r4.add(r5)
            goto La8
        Lc4:
            java.lang.Object r12 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
            r11.L$0 = r12
            r11.label = r3
            java.lang.Object r11 = r0.yieldAll(r4, r11)
            if (r11 != r1) goto Ld3
        Ld2:
            return r1
        Ld3:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.dump.DumpHandler$findAllMatchesInCollection$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
