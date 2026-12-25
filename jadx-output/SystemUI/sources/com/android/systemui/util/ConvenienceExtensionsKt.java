package com.android.systemui.util;

import android.graphics.Rect;
import android.util.IndentingPrintWriter;
import android.view.View;
import android.view.ViewGroup;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.Collection;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.GroupingKt__GroupingJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequenceScope;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ConvenienceExtensionsKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.util.ConvenienceExtensionsKt$takeUntil$1, reason: invalid class name */
    /* loaded from: classes7.dex */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function1 $pred;
        final /* synthetic */ Sequence $this_takeUntil;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Sequence sequence, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$this_takeUntil = sequence;
            this.$pred = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$this_takeUntil, this.$pred, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x0030  */
        /* JADX WARN: Removed duplicated region for block: B:9:0x002a A[PHI: r4
  0x002a: PHI (r4v1 java.util.Iterator<java.lang.Object>) = (r4v0 java.util.Iterator<java.lang.Object>), (r4v2 java.util.Iterator<java.lang.Object>) binds: [B:8:0x0020, B:15:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0040 -> B:14:0x0043). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = r5.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r5.label
                r3 = 1
                if (r2 == 0) goto L20
                if (r2 != r3) goto L19
                java.lang.Object r2 = r5.L$2
                java.lang.Object r4 = r5.L$1
                java.util.Iterator r4 = (java.util.Iterator) r4
                kotlin.ResultKt.throwOnFailure(r6)
                goto L43
            L19:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L20:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.sequences.Sequence r6 = r5.$this_takeUntil
                java.util.Iterator r6 = r6.iterator()
                r4 = r6
            L2a:
                boolean r6 = r4.hasNext()
                if (r6 == 0) goto L51
                java.lang.Object r2 = r4.next()
                r5.L$0 = r0
                r5.L$1 = r4
                r5.L$2 = r2
                r5.label = r3
                java.lang.Object r6 = r0.yield(r2, r5)
                if (r6 != r1) goto L43
                return r1
            L43:
                kotlin.jvm.functions.Function1 r6 = r5.$pred
                java.lang.Object r6 = r6.invoke(r2)
                java.lang.Boolean r6 = (java.lang.Boolean) r6
                boolean r6 = r6.booleanValue()
                if (r6 == 0) goto L2a
            L51:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.util.ConvenienceExtensionsKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <T> boolean containsExactly(Collection<? extends T> collection, T... tArr) {
        return Intrinsics.areEqual(eachCountMap(collection), eachCountMap(ArraysKt___ArraysJvmKt.asList(tArr)));
    }

    public static final <T> Map<T, Integer> eachCountMap(Collection<? extends T> collection) {
        ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1 convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1 = new ConvenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1();
        convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1.$this_groupingBy = collection;
        VarHandle.storeStoreFence();
        return GroupingKt__GroupingJVMKt.eachCount(convenienceExtensionsKt$eachCountMap$$inlined$groupingBy$1);
    }

    public static final Rect getBoundsOnScreen(View view) {
        Rect rect = new Rect();
        view.getBoundsOnScreen(rect);
        return rect;
    }

    public static final Sequence getChildren(ViewGroup viewGroup) {
        return SequencesKt__SequenceBuilderKt.sequence(new ConvenienceExtensionsKt$children$1(viewGroup, null));
    }

    public static final void indentIfPossible(PrintWriter printWriter, Function1 function1) {
        boolean z = printWriter instanceof IndentingPrintWriter;
        if (z) {
            ((IndentingPrintWriter) printWriter).increaseIndent();
        }
        function1.invoke(printWriter);
        if (z) {
            ((IndentingPrintWriter) printWriter).decreaseIndent();
        }
    }

    public static final <T> Sequence takeUntil(Sequence sequence, Function1 function1) {
        return SequencesKt__SequenceBuilderKt.sequence(new AnonymousClass1(sequence, function1, null));
    }
}
