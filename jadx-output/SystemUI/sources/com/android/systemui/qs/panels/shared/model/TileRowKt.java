package com.android.systemui.qs.panels.shared.model;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TileRowKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.panels.shared.model.TileRowKt$splitInRowsSequence$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ int $columns;
        final /* synthetic */ List<SizedTile> $tiles;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(int i, List list, Continuation continuation) {
            super(2, continuation);
            this.$columns = i;
            this.$tiles = list;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$columns, this.$tiles, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x005f, code lost:
        
            r10 = r7.getTiles();
            r9.L$0 = r0;
            r9.L$1 = r7;
            r9.L$2 = r6;
            r9.L$3 = r2;
            r9.label = 1;
         */
        /* JADX WARN: Code restructure failed: missing block: B:18:0x0071, code lost:
        
            if (r0.yield(r10, r9) != r1) goto L20;
         */
        /* JADX WARN: Code restructure failed: missing block: B:26:0x00a7, code lost:
        
            if (r0.yield(r10, r9) == r1) goto L27;
         */
        /* JADX WARN: Code restructure failed: missing block: B:27:0x00a9, code lost:
        
            return r1;
         */
        /* JADX WARN: Removed duplicated region for block: B:13:0x004a  */
        /* JADX WARN: Removed duplicated region for block: B:31:0x0081 A[SYNTHETIC] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0071 -> B:20:0x0074). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L32
                if (r2 == r5) goto L22
                if (r2 != r4) goto L1c
                java.lang.Object r9 = r9.L$1
                com.android.systemui.qs.panels.shared.model.TileRow r9 = (com.android.systemui.qs.panels.shared.model.TileRow) r9
                kotlin.ResultKt.throwOnFailure(r10)
                goto Laa
            L1c:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L22:
                java.lang.Object r2 = r9.L$3
                com.android.systemui.qs.panels.shared.model.SizedTile r2 = (com.android.systemui.qs.panels.shared.model.SizedTile) r2
                java.lang.Object r6 = r9.L$2
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r9.L$1
                com.android.systemui.qs.panels.shared.model.TileRow r7 = (com.android.systemui.qs.panels.shared.model.TileRow) r7
                kotlin.ResultKt.throwOnFailure(r10)
                goto L74
            L32:
                kotlin.ResultKt.throwOnFailure(r10)
                com.android.systemui.qs.panels.shared.model.TileRow r10 = new com.android.systemui.qs.panels.shared.model.TileRow
                int r2 = r9.$columns
                r10.<init>(r2)
                java.util.List<com.android.systemui.qs.panels.shared.model.SizedTile> r2 = r9.$tiles
                java.util.Iterator r2 = r2.iterator()
                r7 = r10
                r6 = r2
            L44:
                boolean r10 = r6.hasNext()
                if (r10 == 0) goto L81
                java.lang.Object r10 = r6.next()
                r2 = r10
                com.android.systemui.qs.panels.shared.model.SizedTile r2 = (com.android.systemui.qs.panels.shared.model.SizedTile) r2
                int r10 = r2.getWidth()
                int r8 = r9.$columns
                if (r10 > r8) goto L7b
                boolean r10 = r7.maybeAddTile(r2)
                if (r10 != 0) goto L44
                java.util.List r10 = r7.getTiles()
                r9.L$0 = r0
                r9.L$1 = r7
                r9.L$2 = r6
                r9.L$3 = r2
                r9.label = r5
                java.lang.Object r10 = r0.yield(r10, r9)
                if (r10 != r1) goto L74
                goto La9
            L74:
                r7.clear()
                r7.maybeAddTile(r2)
                goto L44
            L7b:
                java.lang.String r9 = "Check failed."
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                return r3
            L81:
                java.util.List r10 = r7.getTiles()
                java.util.Collection r10 = (java.util.Collection) r10
                boolean r10 = r10.isEmpty()
                if (r10 != 0) goto Laa
                java.util.List r10 = r7.getTiles()
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r9.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)
                r9.L$1 = r2
                r9.L$2 = r3
                r9.L$3 = r3
                r9.label = r4
                java.lang.Object r9 = r0.yield(r10, r9)
                if (r9 != r1) goto Laa
            La9:
                return r1
            Laa:
                kotlin.Unit r9 = kotlin.Unit.INSTANCE
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.qs.panels.shared.model.TileRowKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T> Sequence splitInRowsSequence(List<? extends SizedTile> list, int i) {
        return SequencesKt__SequenceBuilderKt.sequence(new AnonymousClass1(i, list, null));
    }
}
