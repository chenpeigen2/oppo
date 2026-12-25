package kotlin.sequences;

import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.random.Random;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class SequencesKt__SequencesKt extends SequencesKt__SequenceBuilderKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$flatMapIndexed$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function1 $iterator;
        final /* synthetic */ Sequence $source;
        final /* synthetic */ Function2 $transform;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Sequence sequence, Function2 function2, Function1 function1, Continuation continuation) {
            super(2, continuation);
            this.$source = sequence;
            this.$transform = function2;
            this.$iterator = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$source, this.$transform, this.$iterator, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            int i;
            Iterator<Object> it;
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i2 = this.label;
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                i = 0;
                it = this.$source.iterator();
            } else {
                if (i2 != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                i = this.I$0;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next = it.next();
                Function2 function2 = this.$transform;
                int i3 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                Object objInvoke = function2.invoke(Boxing.boxInt(i), next);
                Iterator<Object> it2 = (Iterator) this.$iterator.invoke(objInvoke);
                this.L$0 = sequenceScope;
                this.L$1 = it;
                this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                this.L$3 = SpillingKt.nullOutSpilledVariable(objInvoke);
                this.I$0 = i3;
                this.label = 1;
                if (sequenceScope.yieldAll(it2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                i = i3;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$ifEmpty$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23371 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function0 $defaultValue;
        final /* synthetic */ Sequence $this_ifEmpty;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23371(Sequence sequence, Function0 function0, Continuation continuation) {
            super(2, continuation);
            this.$this_ifEmpty = sequence;
            this.$defaultValue = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23371 c23371 = new C23371(this.$this_ifEmpty, this.$defaultValue, continuation);
            c23371.L$0 = obj;
            return c23371;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23371) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:13:0x0043, code lost:
        
            if (r0.yieldAll(r6, r5) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:16:0x0060, code lost:
        
            if (r0.yieldAll(r2, r5) == r1) goto L17;
         */
        /* JADX WARN: Code restructure failed: missing block: B:17:0x0062, code lost:
        
            return r1;
         */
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
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L22
                if (r2 == r4) goto L1a
                if (r2 != r3) goto L13
                goto L1a
            L13:
                java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
                r5 = 0
                return r5
            L1a:
                java.lang.Object r5 = r5.L$1
                java.util.Iterator r5 = (java.util.Iterator) r5
                kotlin.ResultKt.throwOnFailure(r6)
                goto L63
            L22:
                kotlin.ResultKt.throwOnFailure(r6)
                kotlin.sequences.Sequence r6 = r5.$this_ifEmpty
                java.util.Iterator r6 = r6.iterator()
                boolean r2 = r6.hasNext()
                if (r2 == 0) goto L46
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r2
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r5.L$1 = r2
                r5.label = r4
                java.lang.Object r5 = r0.yieldAll(r6, r5)
                if (r5 != r1) goto L63
                goto L62
            L46:
                kotlin.jvm.functions.Function0 r2 = r5.$defaultValue
                java.lang.Object r2 = r2.invoke()
                kotlin.sequences.Sequence r2 = (kotlin.sequences.Sequence) r2
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r0)
                r5.L$0 = r4
                java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r5.L$1 = r6
                r5.label = r3
                java.lang.Object r5 = r0.yieldAll(r2, r5)
                if (r5 != r1) goto L63
            L62:
                return r1
            L63:
                kotlin.Unit r5 = kotlin.Unit.INSTANCE
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt__SequencesKt.C23371.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt__SequencesKt$shuffled$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23381 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Random $random;
        final /* synthetic */ Sequence $this_shuffled;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23381(Sequence sequence, Random random, Continuation continuation) {
            super(2, continuation);
            this.$this_shuffled = sequence;
            this.$random = random;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23381 c23381 = new C23381(this.$this_shuffled, this.$random, continuation);
            c23381.L$0 = obj;
            return c23381;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23381) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            List mutableList;
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                mutableList = SequencesKt___SequencesKt.toMutableList(this.$this_shuffled);
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                mutableList = (List) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (!mutableList.isEmpty()) {
                int iNextInt = this.$random.nextInt(mutableList.size());
                Object objRemoveLast = CollectionsKt__MutableCollectionsKt.removeLast(mutableList);
                Object obj2 = iNextInt < mutableList.size() ? mutableList.set(iNextInt, objRemoveLast) : objRemoveLast;
                this.L$0 = sequenceScope;
                this.L$1 = mutableList;
                this.L$2 = SpillingKt.nullOutSpilledVariable(objRemoveLast);
                this.L$3 = SpillingKt.nullOutSpilledVariable(obj2);
                this.I$0 = iNextInt;
                this.label = 1;
                if (sequenceScope.yield(obj2, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    public static <T> Sequence asSequence(Iterator<? extends T> it) {
        SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 = new SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(0);
        sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = it;
        VarHandle.storeStoreFence();
        return constrainOnce(sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1);
    }

    public static <T> Sequence constrainOnce(Sequence sequence) {
        return sequence instanceof ConstrainedOnceSequence ? sequence : new ConstrainedOnceSequence(sequence);
    }

    public static <T> Sequence emptySequence() {
        return EmptySequence.INSTANCE;
    }

    public static final <T, C, R> Sequence flatMapIndexed(Sequence sequence, Function2 function2, Function1 function1) {
        return SequencesKt__SequenceBuilderKt.sequence(new AnonymousClass1(sequence, function2, function1, null));
    }

    public static final <T> Sequence flatten(Sequence sequence) {
        SequencesKt__SequencesKt$$ExternalSyntheticLambda2 sequencesKt__SequencesKt$$ExternalSyntheticLambda2 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda2(0);
        return sequence instanceof TransformingSequence ? ((TransformingSequence) sequence).flatten$kotlin_stdlib(sequencesKt__SequencesKt$$ExternalSyntheticLambda2) : new FlatteningSequence(sequence, new SaverKt$$ExternalSyntheticLambda1(), sequencesKt__SequencesKt$$ExternalSyntheticLambda2);
    }

    public static final <T> Sequence flattenSequenceOfIterable(Sequence sequence) {
        SequencesKt__SequencesKt$$ExternalSyntheticLambda2 sequencesKt__SequencesKt$$ExternalSyntheticLambda2 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda2(1);
        return sequence instanceof TransformingSequence ? ((TransformingSequence) sequence).flatten$kotlin_stdlib(sequencesKt__SequencesKt$$ExternalSyntheticLambda2) : new FlatteningSequence(sequence, new SaverKt$$ExternalSyntheticLambda1(), sequencesKt__SequencesKt$$ExternalSyntheticLambda2);
    }

    public static <T> Sequence generateSequence(T t, Function1 function1) {
        if (t == null) {
            return EmptySequence.INSTANCE;
        }
        SequencesKt__SequencesKt$$ExternalSyntheticLambda0 sequencesKt__SequencesKt$$ExternalSyntheticLambda0 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda0();
        sequencesKt__SequencesKt$$ExternalSyntheticLambda0.f$0 = t;
        VarHandle.storeStoreFence();
        return new GeneratorSequence(sequencesKt__SequencesKt$$ExternalSyntheticLambda0, function1);
    }

    public static final <T> Sequence ifEmpty(Sequence sequence, Function0 function0) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23371(sequence, function0, null));
    }

    public static <T> Sequence sequenceOf(T t) {
        SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1 = new SequencesKt__SequencesKt$asSequence$$inlined$Sequence$1(1);
        sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1.$this_asSequence$inlined = t;
        VarHandle.storeStoreFence();
        return sequencesKt__SequencesKt$asSequence$$inlined$Sequence$1;
    }

    public static final <T> Sequence shuffled(Sequence sequence, Random random) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23381(sequence, random, null));
    }

    public static final <T, R> Pair<List<T>, List<R>> unzip(Sequence sequence) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) it.next();
            arrayList.add(pair.getFirst());
            arrayList2.add(pair.getSecond());
        }
        return TuplesKt.to(arrayList, arrayList2);
    }

    public static final <T> Sequence shuffled(Sequence sequence) {
        return shuffled(sequence, Random.Default);
    }

    public static <T> Sequence sequenceOf(T... tArr) {
        return ArraysKt___ArraysKt.asSequence(tArr);
    }

    public static <T> Sequence generateSequence(Function0 function0) {
        SequencesKt__SequencesKt$$ExternalSyntheticLambda1 sequencesKt__SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt__SequencesKt$$ExternalSyntheticLambda1();
        sequencesKt__SequencesKt$$ExternalSyntheticLambda1.f$0 = function0;
        VarHandle.storeStoreFence();
        return constrainOnce(new GeneratorSequence(function0, sequencesKt__SequencesKt$$ExternalSyntheticLambda1));
    }

    public static <T> Sequence generateSequence(Function0 function0, Function1 function1) {
        return new GeneratorSequence(function0, function1);
    }
}
