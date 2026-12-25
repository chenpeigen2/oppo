package kotlin.sequences;

import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.compose.runtime.saveable.SaverKt$$ExternalSyntheticLambda1;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt$$ExternalSyntheticOutline0;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.Grouping;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.collections.SlidingWindowKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlin.text.StringsKt__AppendableKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class SequencesKt___SequencesKt extends SequencesKt___SequencesJvmKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$flatMap$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        public AnonymousClass1() {
            super(1, Iterable.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Iterable) obj).iterator();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$flatMap$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    final /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2();

        public AnonymousClass2() {
            super(1, Sequence.class, "iterator", "iterator()Ljava/util/Iterator;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Object obj) {
            return ((Sequence) obj).iterator();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$groupingBy$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C23391 implements Grouping {
        public /* synthetic */ Function1 $keySelector;
        public /* synthetic */ Sequence $this_groupingBy;

        @Override // kotlin.collections.Grouping
        public final Object keyOf(Object obj) {
            return this.$keySelector.invoke(obj);
        }

        @Override // kotlin.collections.Grouping
        public final Iterator sourceIterator() {
            return this.$this_groupingBy.iterator();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$minus$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C23401 implements Sequence {
        public /* synthetic */ Object $element;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Sequence $this_minus;

        public /* synthetic */ C23401(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.sequences.Sequence
        public final Iterator iterator() {
            switch (this.$r8$classId) {
                case 0:
                    Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
                    Sequence sequence = this.$this_minus;
                    Object obj = this.$element;
                    SequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0 sequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0 = new SequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0();
                    sequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0.f$0 = ref$BooleanRef;
                    sequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0.f$1 = obj;
                    VarHandle.storeStoreFence();
                    return SequencesKt___SequencesKt.filter(sequence, sequencesKt___SequencesKt$minus$1$$ExternalSyntheticLambda0).iterator();
                case 1:
                    Sequence sequence2 = this.$this_minus;
                    Object[] objArr = (Object[]) this.$element;
                    SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1(3);
                    sequencesKt___SequencesKt$$ExternalSyntheticLambda1.f$0 = objArr;
                    VarHandle.storeStoreFence();
                    return SequencesKt___SequencesKt.filterNot(sequence2, sequencesKt___SequencesKt$$ExternalSyntheticLambda1).iterator();
                case 2:
                    Collection collectionConvertToListIfNotCollection = CollectionsKt__MutableCollectionsKt.convertToListIfNotCollection((Iterable) this.$element);
                    boolean zIsEmpty = collectionConvertToListIfNotCollection.isEmpty();
                    Sequence sequence3 = this.$this_minus;
                    if (zIsEmpty) {
                        return sequence3.iterator();
                    }
                    SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda12 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1(4);
                    sequencesKt___SequencesKt$$ExternalSyntheticLambda12.f$0 = collectionConvertToListIfNotCollection;
                    VarHandle.storeStoreFence();
                    return SequencesKt___SequencesKt.filterNot(sequence3, sequencesKt___SequencesKt$$ExternalSyntheticLambda12).iterator();
                case 3:
                    List list = SequencesKt___SequencesKt.toList(this.$this_minus);
                    boolean zIsEmpty2 = list.isEmpty();
                    Sequence sequence4 = (Sequence) this.$element;
                    if (zIsEmpty2) {
                        return sequence4.iterator();
                    }
                    SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda13 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1(5);
                    sequencesKt___SequencesKt$$ExternalSyntheticLambda13.f$0 = list;
                    VarHandle.storeStoreFence();
                    return SequencesKt___SequencesKt.filterNot(sequence4, sequencesKt___SequencesKt$$ExternalSyntheticLambda13).iterator();
                default:
                    List mutableList = SequencesKt___SequencesKt.toMutableList(this.$this_minus);
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, (Comparator) this.$element);
                    return mutableList.iterator();
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningFold$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23411 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Object $initial;
        final /* synthetic */ Function2 $operation;
        final /* synthetic */ Sequence $this_runningFold;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23411(Object obj, Sequence sequence, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$initial = obj;
            this.$this_runningFold = sequence;
            this.$operation = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23411 c23411 = new C23411(this.$initial, this.$this_runningFold, this.$operation, continuation);
            c23411.L$0 = obj;
            return c23411;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23411) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0035, code lost:
        
            if (r0.yield(r7, r6) == r1) goto L18;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r6.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L28
                if (r2 == r4) goto L24
                if (r2 != r3) goto L1d
                java.lang.Object r2 = r6.L$2
                java.util.Iterator r2 = (java.util.Iterator) r2
                java.lang.Object r4 = r6.L$1
                kotlin.ResultKt.throwOnFailure(r7)
                r7 = r4
                goto L40
            L1d:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r6)
                r6 = 0
                return r6
            L24:
                kotlin.ResultKt.throwOnFailure(r7)
                goto L38
            L28:
                kotlin.ResultKt.throwOnFailure(r7)
                java.lang.Object r7 = r6.$initial
                r6.L$0 = r0
                r6.label = r4
                java.lang.Object r7 = r0.yield(r7, r6)
                if (r7 != r1) goto L38
                goto L64
            L38:
                java.lang.Object r7 = r6.$initial
                kotlin.sequences.Sequence r2 = r6.$this_runningFold
                java.util.Iterator r2 = r2.iterator()
            L40:
                boolean r4 = r2.hasNext()
                if (r4 == 0) goto L65
                java.lang.Object r4 = r2.next()
                kotlin.jvm.functions.Function2 r5 = r6.$operation
                java.lang.Object r7 = r5.invoke(r7, r4)
                r6.L$0 = r0
                r6.L$1 = r7
                r6.L$2 = r2
                java.lang.Object r4 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r4)
                r6.L$3 = r4
                r6.label = r3
                java.lang.Object r4 = r0.yield(r7, r6)
                if (r4 != r1) goto L40
            L64:
                return r1
            L65:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt.C23411.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningFoldIndexed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23421 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Object $initial;
        final /* synthetic */ Function3 $operation;
        final /* synthetic */ Sequence $this_runningFoldIndexed;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23421(Object obj, Sequence sequence, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$initial = obj;
            this.$this_runningFoldIndexed = sequence;
            this.$operation = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23421 c23421 = new C23421(this.$initial, this.$this_runningFoldIndexed, this.$operation, continuation);
            c23421.L$0 = obj;
            return c23421;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23421) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:11:0x0037, code lost:
        
            if (r0.yield(r11, r10) == r1) goto L20;
         */
        /* JADX WARN: Removed duplicated region for block: B:16:0x004c  */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r11) {
            /*
                r10 = this;
                java.lang.Object r0 = r10.L$0
                kotlin.sequences.SequenceScope r0 = (kotlin.sequences.SequenceScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r10.label
                r3 = 0
                r4 = 2
                r5 = 1
                if (r2 == 0) goto L2a
                if (r2 == r5) goto L26
                if (r2 != r4) goto L20
                int r2 = r10.I$0
                java.lang.Object r5 = r10.L$2
                java.util.Iterator r5 = (java.util.Iterator) r5
                java.lang.Object r6 = r10.L$1
                kotlin.ResultKt.throwOnFailure(r11)
                r11 = r6
                goto L46
            L20:
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r10)
                return r3
            L26:
                kotlin.ResultKt.throwOnFailure(r11)
                goto L3a
            L2a:
                kotlin.ResultKt.throwOnFailure(r11)
                java.lang.Object r11 = r10.$initial
                r10.L$0 = r0
                r10.label = r5
                java.lang.Object r11 = r0.yield(r11, r10)
                if (r11 != r1) goto L3a
                goto L74
            L3a:
                java.lang.Object r11 = r10.$initial
                kotlin.sequences.Sequence r2 = r10.$this_runningFoldIndexed
                java.util.Iterator r2 = r2.iterator()
                r5 = 0
                r9 = r5
                r5 = r2
                r2 = r9
            L46:
                boolean r6 = r5.hasNext()
                if (r6 == 0) goto L7b
                java.lang.Object r6 = r5.next()
                kotlin.jvm.functions.Function3 r7 = r10.$operation
                int r8 = r2 + 1
                if (r2 < 0) goto L77
                java.lang.Integer r2 = kotlin.coroutines.jvm.internal.Boxing.boxInt(r2)
                java.lang.Object r11 = r7.invoke(r2, r11, r6)
                r10.L$0 = r0
                r10.L$1 = r11
                r10.L$2 = r5
                java.lang.Object r2 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
                r10.L$3 = r2
                r10.I$0 = r8
                r10.label = r4
                java.lang.Object r2 = r0.yield(r11, r10)
                if (r2 != r1) goto L75
            L74:
                return r1
            L75:
                r2 = r8
                goto L46
            L77:
                kotlin.collections.CollectionsKt__CollectionsKt.throwIndexOverflow()
                throw r3
            L7b:
                kotlin.Unit r10 = kotlin.Unit.INSTANCE
                return r10
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.sequences.SequencesKt___SequencesKt.C23421.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningReduce$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23431 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function2 $operation;
        final /* synthetic */ Sequence $this_runningReduce;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23431(Sequence sequence, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_runningReduce = sequence;
            this.$operation = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23431 c23431 = new C23431(this.$this_runningReduce, this.$operation, continuation);
            c23431.L$0 = obj;
            return c23431;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23431) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Iterator<Object> it;
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<Object> it2 = this.$this_runningReduce.iterator();
                if (it2.hasNext()) {
                    next = it2.next();
                    this.L$0 = sequenceScope;
                    this.L$1 = it2;
                    this.L$2 = next;
                    this.label = 1;
                    if (sequenceScope.yield(next, this) != coroutine_suspended) {
                        it = it2;
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i != 1 && i != 2) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            next = this.L$2;
            it = (Iterator) this.L$1;
            ResultKt.throwOnFailure(obj);
            while (it.hasNext()) {
                next = this.$operation.invoke(next, it.next());
                this.L$0 = sequenceScope;
                this.L$1 = it;
                this.L$2 = next;
                this.label = 2;
                if (sequenceScope.yield(next, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$runningReduceIndexed$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23441 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Function3 $operation;
        final /* synthetic */ Sequence $this_runningReduceIndexed;
        int I$0;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23441(Sequence sequence, Function3 function3, Continuation continuation) {
            super(2, continuation);
            this.$this_runningReduceIndexed = sequence;
            this.$operation = function3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23441 c23441 = new C23441(this.$this_runningReduceIndexed, this.$operation, continuation);
            c23441.L$0 = obj;
            return c23441;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23441) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Iterator<Object> it;
            Object next;
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            int i2 = 1;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                it = this.$this_runningReduceIndexed.iterator();
                if (it.hasNext()) {
                    next = it.next();
                    this.L$0 = sequenceScope;
                    this.L$1 = it;
                    this.L$2 = next;
                    this.label = 1;
                    if (sequenceScope.yield(next, this) != coroutine_suspended) {
                    }
                    return coroutine_suspended;
                }
                return Unit.INSTANCE;
            }
            if (i == 1) {
                next = this.L$2;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            } else {
                if (i != 2) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                int i3 = this.I$0;
                Object obj2 = this.L$2;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
                i2 = i3;
                next = obj2;
            }
            while (it.hasNext()) {
                Function3 function3 = this.$operation;
                int i4 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                Object objInvoke = function3.invoke(Boxing.boxInt(i2), next, it.next());
                this.L$0 = sequenceScope;
                this.L$1 = it;
                this.L$2 = objInvoke;
                this.I$0 = i4;
                this.label = 2;
                if (sequenceScope.yield(objInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                next = objInvoke;
                i2 = i4;
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$sorted$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    public final class C23451 implements Sequence {
        public /* synthetic */ Sequence $this_sorted;

        @Override // kotlin.sequences.Sequence
        public final Iterator iterator() {
            List mutableList = SequencesKt___SequencesKt.toMutableList(this.$this_sorted);
            CollectionsKt__MutableCollectionsJVMKt.sort(mutableList);
            return mutableList.iterator();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$zipWithNext$2, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes8.dex */
    final class C23462 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ Sequence $this_zipWithNext;
        final /* synthetic */ Function2 $transform;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C23462(Sequence sequence, Function2 function2, Continuation continuation) {
            super(2, continuation);
            this.$this_zipWithNext = sequence;
            this.$transform = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            C23462 c23462 = new C23462(this.$this_zipWithNext, this.$transform, continuation);
            c23462.L$0 = obj;
            return c23462;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C23462) create((SequenceScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Iterator<Object> it;
            SequenceScope sequenceScope = (SequenceScope) this.L$0;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Iterator<Object> it2 = this.$this_zipWithNext.iterator();
                if (!it2.hasNext()) {
                    return Unit.INSTANCE;
                }
                next = it2.next();
                it = it2;
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                next = this.L$3;
                it = (Iterator) this.L$1;
                ResultKt.throwOnFailure(obj);
            }
            while (it.hasNext()) {
                Object next2 = it.next();
                Object objInvoke = this.$transform.invoke(next, next2);
                this.L$0 = sequenceScope;
                this.L$1 = it;
                this.L$2 = SpillingKt.nullOutSpilledVariable(next);
                this.L$3 = next2;
                this.label = 1;
                if (sequenceScope.yield(objInvoke, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
                next = next2;
            }
            return Unit.INSTANCE;
        }
    }

    public static final <T> boolean all(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            if (!((Boolean) function1.invoke(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> boolean any(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public static <T> Iterable<T> asIterable(Sequence sequence) {
        SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1 = new SequencesKt___SequencesKt$asIterable$$inlined$Iterable$1();
        sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1.$this_asIterable$inlined = sequence;
        VarHandle.storeStoreFence();
        return sequencesKt___SequencesKt$asIterable$$inlined$Iterable$1;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V> Map<K, V> associate(Sequence sequence, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) function1.invoke(it.next());
            linkedHashMap.put(pair.getFirst(), pair.getSecond());
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V> Map<K, V> associateBy(Sequence sequence, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence) {
            linkedHashMap.put(function1.invoke(obj), function12.invoke(obj));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateByTo(Sequence sequence, M m, Function1 function1, Function1 function12) {
        for (Object obj : sequence) {
            m.put(function1.invoke(obj), function12.invoke(obj));
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, V, M extends Map<? super K, ? super V>> M associateTo(Sequence sequence, M m, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            Pair pair = (Pair) function1.invoke(it.next());
            m.put(pair.getFirst(), pair.getSecond());
        }
        return m;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V> Map<K, V> associateWith(Sequence sequence, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence) {
            linkedHashMap.put(obj, function1.invoke(obj));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <K, V, M extends Map<? super K, ? super V>> M associateWithTo(Sequence sequence, M m, Function1 function1) {
        for (Object obj : sequence) {
            m.put(obj, function1.invoke(obj));
        }
        return m;
    }

    public static final double averageOfByte(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dByteValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dByteValue += ((Number) it.next()).byteValue();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dByteValue / i;
    }

    public static final double averageOfDouble(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dDoubleValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dDoubleValue / i;
    }

    public static double averageOfFloat(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dFloatValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dFloatValue += ((Number) it.next()).floatValue();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dFloatValue / i;
    }

    public static final double averageOfInt(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dIntValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dIntValue += ((Number) it.next()).intValue();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dIntValue / i;
    }

    public static final double averageOfLong(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dLongValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dLongValue += ((Number) it.next()).longValue();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dLongValue / i;
    }

    public static final double averageOfShort(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dShortValue = 0.0d;
        int i = 0;
        while (it.hasNext()) {
            dShortValue += ((Number) it.next()).shortValue();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        if (i == 0) {
            return Double.NaN;
        }
        return dShortValue / i;
    }

    public static final <T> Sequence chunked(Sequence sequence, int i) {
        return windowed(sequence, i, i, true);
    }

    public static <T> boolean contains(Sequence sequence, T t) {
        return indexOf(sequence, t) >= 0;
    }

    public static final <T> int count(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        int i = 0;
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue() && (i = i + 1) < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    public static <T> Sequence distinct(Sequence sequence) {
        return distinctBy(sequence, new SaverKt$$ExternalSyntheticLambda1());
    }

    public static <T, K> Sequence distinctBy(Sequence sequence, Function1 function1) {
        return new DistinctSequence(sequence, function1);
    }

    public static final <T> Sequence drop(Sequence sequence, int i) {
        if (i >= 0) {
            return i == 0 ? sequence : sequence instanceof DropTakeSequence ? ((DropTakeSequence) sequence).drop(i) : new DropSequence(sequence, i);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static final <T> Sequence dropWhile(Sequence sequence, Function1 function1) {
        return new DropWhileSequence(sequence, function1);
    }

    public static final <T> T elementAt(Sequence sequence, int i) {
        SequencesKt___SequencesKt$$ExternalSyntheticLambda5 sequencesKt___SequencesKt$$ExternalSyntheticLambda5 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda5();
        sequencesKt___SequencesKt$$ExternalSyntheticLambda5.f$0 = i;
        VarHandle.storeStoreFence();
        return (T) elementAtOrElse(sequence, i, sequencesKt___SequencesKt$$ExternalSyntheticLambda5);
    }

    public static <T> T elementAtOrElse(Sequence sequence, int i, Function1 function1) {
        if (i < 0) {
            return (T) function1.invoke(Integer.valueOf(i));
        }
        Iterator<Object> it = sequence.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            T t = (T) it.next();
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return (T) function1.invoke(Integer.valueOf(i));
    }

    public static final <T> T elementAtOrNull(Sequence sequence, int i) {
        if (i < 0) {
            return null;
        }
        Iterator<Object> it = sequence.iterator();
        int i2 = 0;
        while (it.hasNext()) {
            T t = (T) it.next();
            int i3 = i2 + 1;
            if (i == i2) {
                return t;
            }
            i2 = i3;
        }
        return null;
    }

    public static <T> Sequence filter(Sequence sequence, Function1 function1) {
        return new FilteringSequence(sequence, true, function1);
    }

    public static final <T> Sequence filterIndexed(Sequence sequence, Function2 function2) {
        IndexingSequence indexingSequence = new IndexingSequence(sequence);
        SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1(1);
        sequencesKt___SequencesKt$$ExternalSyntheticLambda1.f$0 = function2;
        VarHandle.storeStoreFence();
        return new TransformingSequence(new FilteringSequence(indexingSequence, true, sequencesKt___SequencesKt$$ExternalSyntheticLambda1), new SequencesKt___SequencesKt$$ExternalSyntheticLambda3(0));
    }

    public static final <T, C extends Collection<? super T>> C filterIndexedTo(Sequence sequence, C c, Function2 function2) {
        int i = 0;
        for (Object obj : sequence) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (((Boolean) function2.invoke(Integer.valueOf(i), obj)).booleanValue()) {
                c.add(obj);
            }
            i = i2;
        }
        return c;
    }

    public static <T> Sequence filterNot(Sequence sequence, Function1 function1) {
        return new FilteringSequence(sequence, false, function1);
    }

    public static <T> Sequence filterNotNull(Sequence sequence) {
        return filterNot(sequence, new SequencesKt___SequencesKt$$ExternalSyntheticLambda3(1));
    }

    public static final <C extends Collection<? super T>, T> C filterNotNullTo(Sequence sequence, C c) {
        for (Object obj : sequence) {
            if (obj != null) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final <T, C extends Collection<? super T>> C filterNotTo(Sequence sequence, C c, Function1 function1) {
        for (Object obj : sequence) {
            if (!((Boolean) function1.invoke(obj)).booleanValue()) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final <T, C extends Collection<? super T>> C filterTo(Sequence sequence, C c, Function1 function1) {
        for (Object obj : sequence) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                c.add(obj);
            }
        }
        return c;
    }

    public static final <T> T first(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return t;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence contains no element matching the predicate.");
        return null;
    }

    public static final <T> T firstOrNull(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            T t = (T) it.next();
            if (((Boolean) function1.invoke(t)).booleanValue()) {
                return t;
            }
        }
        return null;
    }

    public static <T, R> Sequence flatMap(Sequence sequence, Function1 function1) {
        return new FlatteningSequence(sequence, function1, AnonymousClass2.INSTANCE);
    }

    public static <T, R> Sequence flatMapIndexedIterable(Sequence sequence, Function2 function2) {
        return SequencesKt__SequencesKt.flatMapIndexed(sequence, function2, SequencesKt___SequencesKt$flatMapIndexed$1.INSTANCE);
    }

    public static final <T, R> Sequence flatMapIndexedSequence(Sequence sequence, Function2 function2) {
        return SequencesKt__SequencesKt.flatMapIndexed(sequence, function2, SequencesKt___SequencesKt$flatMapIndexed$2.INSTANCE);
    }

    public static <T, R> Sequence flatMapIterable(Sequence sequence, Function1 function1) {
        return new FlatteningSequence(sequence, function1, AnonymousClass1.INSTANCE);
    }

    public static final <T, R, C extends Collection<? super R>> C flatMapIterableTo(Sequence sequence, C c, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Iterable) function1.invoke(it.next()));
        }
        return c;
    }

    public static final <T, R, C extends Collection<? super R>> C flatMapTo(Sequence sequence, C c, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(c, (Sequence) function1.invoke(it.next()));
        }
        return c;
    }

    public static final <T, R> R fold(Sequence sequence, R r, Function2 function2) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            r = (R) function2.invoke(r, it.next());
        }
        return r;
    }

    public static final <T, R> R foldIndexed(Sequence sequence, R r, Function3 function3) {
        int i = 0;
        for (Object obj : sequence) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            r = (R) function3.invoke(Integer.valueOf(i), r, obj);
            i = i2;
        }
        return r;
    }

    public static final <T> void forEach(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public static final <T> void forEachIndexed(Sequence sequence, Function2 function2) {
        int i = 0;
        for (Object obj : sequence) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            function2.invoke(Integer.valueOf(i), obj);
            i = i2;
        }
    }

    public static final <T, K, V> Map<K, List<V>> groupBy(Sequence sequence, Function1 function1, Function1 function12) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence) {
            Object objInvoke = function1.invoke(obj);
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(function12.invoke(obj));
        }
        return linkedHashMap;
    }

    public static final <T, K, V, M extends Map<? super K, List<V>>> M groupByTo(Sequence sequence, M m, Function1 function1, Function1 function12) {
        for (Object obj : sequence) {
            Object objInvoke = function1.invoke(obj);
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(function12.invoke(obj));
        }
        return m;
    }

    public static final <T, K> Grouping groupingBy(Sequence sequence, Function1 function1) {
        C23391 c23391 = new C23391();
        c23391.$this_groupingBy = sequence;
        c23391.$keySelector = function1;
        VarHandle.storeStoreFence();
        return c23391;
    }

    public static final <T> int indexOf(Sequence sequence, T t) {
        int i = 0;
        for (Object obj : sequence) {
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (Intrinsics.areEqual(t, obj)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int indexOfFirst(Sequence sequence, Function1 function1) {
        int i = 0;
        for (Object obj : sequence) {
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public static final <T> int indexOfLast(Sequence sequence, Function1 function1) {
        int i = -1;
        int i2 = 0;
        for (Object obj : sequence) {
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    public static final <T, A extends Appendable> A joinTo(Sequence sequence, A a, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) throws IOException {
        a.append(charSequence2);
        int i2 = 0;
        for (Object obj : sequence) {
            i2++;
            if (i2 > 1) {
                a.append(charSequence);
            }
            if (i >= 0 && i2 > i) {
                break;
            }
            StringsKt__AppendableKt.appendElement(a, obj, function1);
        }
        if (i >= 0 && i2 > i) {
            a.append(charSequence4);
        }
        a.append(charSequence3);
        return a;
    }

    public static final <T> String joinToString(Sequence sequence, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        return ((StringBuilder) joinTo(sequence, new StringBuilder(), charSequence, charSequence2, charSequence3, i, charSequence4, function1)).toString();
    }

    public static final <T> T last(Sequence sequence, Function1 function1) {
        boolean z = false;
        T t = null;
        for (Object obj : sequence) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                z = true;
                t = (T) obj;
            }
        }
        if (z) {
            return t;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence contains no element matching the predicate.");
        return null;
    }

    public static final <T> int lastIndexOf(Sequence sequence, T t) {
        int i = -1;
        int i2 = 0;
        for (Object obj : sequence) {
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            if (Intrinsics.areEqual(t, obj)) {
                i = i2;
            }
            i2++;
        }
        return i;
    }

    public static final <T> T lastOrNull(Sequence sequence, Function1 function1) {
        T t = null;
        for (Object obj : sequence) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                t = (T) obj;
            }
        }
        return t;
    }

    public static <T, R> Sequence map(Sequence sequence, Function1 function1) {
        return new TransformingSequence(sequence, function1);
    }

    public static <T, R> Sequence mapIndexed(Sequence sequence, Function2 function2) {
        return new TransformingIndexedSequence(sequence, function2);
    }

    public static final <T, R> Sequence mapIndexedNotNull(Sequence sequence, Function2 function2) {
        return filterNotNull(new TransformingIndexedSequence(sequence, function2));
    }

    public static final <T, R, C extends Collection<? super R>> C mapIndexedNotNullTo(Sequence sequence, C c, Function2 function2) {
        int i = 0;
        for (Object obj : sequence) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            Object objInvoke = function2.invoke(Integer.valueOf(i), obj);
            if (objInvoke != null) {
                c.add(objInvoke);
            }
            i = i2;
        }
        return c;
    }

    public static final <T, R, C extends Collection<? super R>> C mapIndexedTo(Sequence sequence, C c, Function2 function2) {
        int i = 0;
        for (Object obj : sequence) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            c.add(function2.invoke(Integer.valueOf(i), obj));
            i = i2;
        }
        return c;
    }

    public static <T, R> Sequence mapNotNull(Sequence sequence, Function1 function1) {
        return filterNotNull(new TransformingSequence(sequence, function1));
    }

    public static final <T, R, C extends Collection<? super R>> C mapNotNullTo(Sequence sequence, C c, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            Object objInvoke = function1.invoke(it.next());
            if (objInvoke != null) {
                c.add(objInvoke);
            }
        }
        return c;
    }

    public static final <T, R, C extends Collection<? super R>> C mapTo(Sequence sequence, C c, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            c.add(function1.invoke(it.next()));
        }
        return c;
    }

    public static final <T, R extends Comparable<? super R>> T maxByOrNull(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        if (!it.hasNext()) {
            return t;
        }
        Comparable comparable = (Comparable) function1.invoke(t);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) function1.invoke(next);
            if (comparable.compareTo(comparable2) < 0) {
                t = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t;
    }

    public static final <T, R extends Comparable<? super R>> T maxByOrThrow(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        T t = (T) it.next();
        if (!it.hasNext()) {
            return t;
        }
        Comparable comparable = (Comparable) function1.invoke(t);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) function1.invoke(next);
            if (comparable.compareTo(comparable2) < 0) {
                t = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t;
    }

    /* renamed from: maxOrNull, reason: collision with other method in class */
    public static final Double m11059maxOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final double maxOrThrow(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0.0d;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.max(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    public static final <T> T maxWithOrNull(Sequence sequence, Comparator<? super T> comparator) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t, next) < 0) {
                t = (T) next;
            }
        }
        return t;
    }

    public static final <T> T maxWithOrThrow(Sequence sequence, Comparator<? super T> comparator) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t, next) < 0) {
                t = (T) next;
            }
        }
        return t;
    }

    public static final <T, R extends Comparable<? super R>> T minByOrNull(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        if (!it.hasNext()) {
            return t;
        }
        Comparable comparable = (Comparable) function1.invoke(t);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) function1.invoke(next);
            if (comparable.compareTo(comparable2) > 0) {
                t = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t;
    }

    public static final <T, R extends Comparable<? super R>> T minByOrThrow(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        T t = (T) it.next();
        if (!it.hasNext()) {
            return t;
        }
        Comparable comparable = (Comparable) function1.invoke(t);
        do {
            Object next = it.next();
            Comparable comparable2 = (Comparable) function1.invoke(next);
            if (comparable.compareTo(comparable2) > 0) {
                t = (T) next;
                comparable = comparable2;
            }
        } while (it.hasNext());
        return t;
    }

    /* renamed from: minOrNull, reason: collision with other method in class */
    public static final Double m11063minOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return Double.valueOf(dDoubleValue);
    }

    public static final double minOrThrow(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return 0.0d;
        }
        double dDoubleValue = ((Number) it.next()).doubleValue();
        while (it.hasNext()) {
            dDoubleValue = Math.min(dDoubleValue, ((Number) it.next()).doubleValue());
        }
        return dDoubleValue;
    }

    public static <T> T minWithOrNull(Sequence sequence, Comparator<? super T> comparator) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t, next) > 0) {
                t = (T) next;
            }
        }
        return t;
    }

    public static final <T> T minWithOrThrow(Sequence sequence, Comparator<? super T> comparator) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            Object next = it.next();
            if (comparator.compare(t, next) > 0) {
                t = (T) next;
            }
        }
        return t;
    }

    public static final <T> Sequence minus(Sequence sequence, T[] tArr) {
        if (tArr.length == 0) {
            return sequence;
        }
        C23401 c23401 = new C23401(1);
        c23401.$this_minus = sequence;
        c23401.$element = tArr;
        VarHandle.storeStoreFence();
        return c23401;
    }

    public static final <T> boolean none(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            if (((Boolean) function1.invoke(it.next())).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> Sequence onEach(Sequence sequence, Function1 function1) {
        SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1(2);
        sequencesKt___SequencesKt$$ExternalSyntheticLambda1.f$0 = function1;
        VarHandle.storeStoreFence();
        return map(sequence, sequencesKt___SequencesKt$$ExternalSyntheticLambda1);
    }

    public static final <T> Sequence onEachIndexed(Sequence sequence, Function2 function2) {
        SequencesKt___SequencesKt$$ExternalSyntheticLambda8 sequencesKt___SequencesKt$$ExternalSyntheticLambda8 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda8();
        sequencesKt___SequencesKt$$ExternalSyntheticLambda8.f$0 = function2;
        VarHandle.storeStoreFence();
        return mapIndexed(sequence, sequencesKt___SequencesKt$$ExternalSyntheticLambda8);
    }

    public static final <T> Pair<List<T>, List<T>> partition(Sequence sequence, Function1 function1) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : sequence) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                arrayList.add(obj);
            } else {
                arrayList2.add(obj);
            }
        }
        return new Pair<>(arrayList, arrayList2);
    }

    public static final <T> Sequence plus(Sequence sequence, T t) {
        return SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.sequenceOf((Object[]) new Sequence[]{sequence, SequencesKt__SequencesKt.sequenceOf(t)}));
    }

    public static final <S, T extends S> S reduce(Sequence sequence, Function2 function2) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty sequence can't be reduced.");
            return null;
        }
        S s = (S) it.next();
        while (it.hasNext()) {
            s = (S) function2.invoke(s, it.next());
        }
        return s;
    }

    public static final <S, T extends S> S reduceIndexed(Sequence sequence, Function3 function3) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Empty sequence can't be reduced.");
            return null;
        }
        S s = (S) it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            s = (S) function3.invoke(Integer.valueOf(i), s, it.next());
            i = i2;
        }
        return s;
    }

    public static final <S, T extends S> S reduceIndexedOrNull(Sequence sequence, Function3 function3) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S s = (S) it.next();
        int i = 1;
        while (it.hasNext()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            s = (S) function3.invoke(Integer.valueOf(i), s, it.next());
            i = i2;
        }
        return s;
    }

    public static final <S, T extends S> S reduceOrNull(Sequence sequence, Function2 function2) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        S s = (S) it.next();
        while (it.hasNext()) {
            s = (S) function2.invoke(s, it.next());
        }
        return s;
    }

    public static final <T> Sequence requireNoNulls(Sequence sequence) {
        SequencesKt___SequencesKt$$ExternalSyntheticLambda1 sequencesKt___SequencesKt$$ExternalSyntheticLambda1 = new SequencesKt___SequencesKt$$ExternalSyntheticLambda1(0);
        sequencesKt___SequencesKt$$ExternalSyntheticLambda1.f$0 = sequence;
        VarHandle.storeStoreFence();
        return map(sequence, sequencesKt___SequencesKt$$ExternalSyntheticLambda1);
    }

    public static final <T, R> Sequence runningFold(Sequence sequence, R r, Function2 function2) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23411(r, sequence, function2, null));
    }

    public static final <T, R> Sequence runningFoldIndexed(Sequence sequence, R r, Function3 function3) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23421(r, sequence, function3, null));
    }

    public static final <S, T extends S> Sequence runningReduce(Sequence sequence, Function2 function2) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23431(sequence, function2, null));
    }

    public static final <S, T extends S> Sequence runningReduceIndexed(Sequence sequence, Function3 function3) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23441(sequence, function3, null));
    }

    public static final <T, R> Sequence scan(Sequence sequence, R r, Function2 function2) {
        return runningFold(sequence, r, function2);
    }

    public static final <T, R> Sequence scanIndexed(Sequence sequence, R r, Function3 function3) {
        return runningFoldIndexed(sequence, r, function3);
    }

    public static final <T> T single(Sequence sequence, Function1 function1) {
        boolean z = false;
        T t = null;
        for (Object obj : sequence) {
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                if (z) {
                    Path$$ExternalSyntheticBUOutline0.m("Sequence contains more than one matching element.");
                    return null;
                }
                z = true;
                t = (T) obj;
            }
        }
        if (z) {
            return t;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence contains no element matching the predicate.");
        return null;
    }

    public static final <T> T singleOrNull(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        boolean z = false;
        T t = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z) {
                    break;
                }
                return t;
            }
            Object next = it.next();
            if (((Boolean) function1.invoke(next)).booleanValue()) {
                if (z) {
                    break;
                }
                z = true;
                t = (T) next;
            }
        }
        return null;
    }

    public static final <T extends Comparable<? super T>> Sequence sorted(Sequence sequence) {
        C23451 c23451 = new C23451();
        c23451.$this_sorted = sequence;
        VarHandle.storeStoreFence();
        return c23451;
    }

    public static final <T, R extends Comparable<? super R>> Sequence sortedBy(Sequence sequence, Function1 function1) {
        return sortedWith(sequence, new ComparisonsKt__ComparisonsKt.AnonymousClass2(0, function1));
    }

    public static final <T, R extends Comparable<? super R>> Sequence sortedByDescending(Sequence sequence, Function1 function1) {
        return sortedWith(sequence, new ComparisonsKt__ComparisonsKt.AnonymousClass2(1, function1));
    }

    public static final <T extends Comparable<? super T>> Sequence sortedDescending(Sequence sequence) {
        return sortedWith(sequence, ComparisonsKt__ComparisonsKt.reverseOrder());
    }

    public static <T> Sequence sortedWith(Sequence sequence, Comparator<? super T> comparator) {
        C23401 c23401 = new C23401(4);
        c23401.$this_minus = sequence;
        c23401.$element = comparator;
        VarHandle.storeStoreFence();
        return c23401;
    }

    @Deprecated
    public static final <T> int sumBy(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) function1.invoke(it.next())).intValue();
        }
        return iIntValue;
    }

    @Deprecated
    public static final <T> double sumByDouble(Sequence sequence, Function1 function1) {
        Iterator<Object> it = sequence.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Number) function1.invoke(it.next())).doubleValue();
        }
        return dDoubleValue;
    }

    public static final int sumOfByte(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        int iByteValue = 0;
        while (it.hasNext()) {
            iByteValue += ((Number) it.next()).byteValue();
        }
        return iByteValue;
    }

    public static final double sumOfDouble(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        double dDoubleValue = 0.0d;
        while (it.hasNext()) {
            dDoubleValue += ((Number) it.next()).doubleValue();
        }
        return dDoubleValue;
    }

    public static final float sumOfFloat(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        float fFloatValue = 0.0f;
        while (it.hasNext()) {
            fFloatValue += ((Number) it.next()).floatValue();
        }
        return fFloatValue;
    }

    public static final int sumOfInt(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += ((Number) it.next()).intValue();
        }
        return iIntValue;
    }

    public static final long sumOfLong(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        return jLongValue;
    }

    public static final int sumOfShort(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        int iShortValue = 0;
        while (it.hasNext()) {
            iShortValue += ((Number) it.next()).shortValue();
        }
        return iShortValue;
    }

    public static <T> Sequence take(Sequence sequence, int i) {
        if (i >= 0) {
            return i == 0 ? SequencesKt__SequencesKt.emptySequence() : sequence instanceof DropTakeSequence ? ((DropTakeSequence) sequence).take(i) : new TakeSequence(sequence, i);
        }
        Path$$ExternalSyntheticBUOutline0.m$1((Object) ActionsConstraints$$ExternalSyntheticOutline0.m(i, "Requested element count ", " is less than zero."));
        return null;
    }

    public static <T> Sequence takeWhile(Sequence sequence, Function1 function1) {
        return new TakeWhileSequence(sequence, function1);
    }

    public static final <T, C extends Collection<? super T>> C toCollection(Sequence sequence, C c) {
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            c.add(it.next());
        }
        return c;
    }

    public static final <T> HashSet<T> toHashSet(Sequence sequence) {
        return (HashSet) toCollection(sequence, new HashSet());
    }

    public static <T> List<T> toList(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return CollectionsKt__CollectionsJVMKt.listOf(next);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(next);
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        return arrayList;
    }

    public static <T> List<T> toMutableList(Sequence sequence) {
        return (List) toCollection(sequence, new ArrayList());
    }

    public static final <T> Set<T> toMutableSet(Sequence sequence) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    public static <T> Set<T> toSet(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return SetsKt__SetsKt.emptySet();
        }
        Object next = it.next();
        if (!it.hasNext()) {
            return SetsKt__SetsJVMKt.setOf(next);
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(next);
        while (it.hasNext()) {
            linkedHashSet.add(it.next());
        }
        return linkedHashSet;
    }

    public static final <T, R> Sequence windowed(Sequence sequence, int i, int i2, boolean z, Function1 function1) {
        return map(SlidingWindowKt.windowedSequence(sequence, i, i2, z, true), function1);
    }

    public static final <T> Sequence withIndex(Sequence sequence) {
        return new IndexingSequence(sequence);
    }

    public static <T, R> Sequence zip(Sequence sequence, Sequence sequence2) {
        return new MergingSequence(sequence, sequence2, new SequencesKt___SequencesKt$$ExternalSyntheticLambda0(0));
    }

    public static final <T> Sequence zipWithNext(Sequence sequence) {
        return zipWithNext(sequence, new SequencesKt___SequencesKt$$ExternalSyntheticLambda0(1));
    }

    public static final <T, R> Sequence chunked(Sequence sequence, int i, Function1 function1) {
        return windowed(sequence, i, i, true, function1);
    }

    public static final <T> Sequence windowed(Sequence sequence, int i, int i2, boolean z) {
        return SlidingWindowKt.windowedSequence(sequence, i, i2, z, false);
    }

    public static final <T, R> Sequence zipWithNext(Sequence sequence, Function2 function2) {
        return SequencesKt__SequenceBuilderKt.sequence(new C23462(sequence, function2, null));
    }

    public static final <T, R, V> Sequence zip(Sequence sequence, Sequence sequence2, Function2 function2) {
        return new MergingSequence(sequence, sequence2, function2);
    }

    public static final <T> Sequence plus(Sequence sequence, T[] tArr) {
        return plus(sequence, (Iterable) ArraysKt___ArraysJvmKt.asList(tArr));
    }

    public static final <T> Sequence minus(Sequence sequence, T t) {
        C23401 c23401 = new C23401(0);
        c23401.$this_minus = sequence;
        c23401.$element = t;
        VarHandle.storeStoreFence();
        return c23401;
    }

    public static <T> Sequence plus(Sequence sequence, Iterable<? extends T> iterable) {
        return SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.sequenceOf((Object[]) new Sequence[]{sequence, CollectionsKt___CollectionsKt.asSequence(iterable)}));
    }

    public static <T> Sequence plus(Sequence sequence, Sequence sequence2) {
        return SequencesKt__SequencesKt.flatten(SequencesKt__SequencesKt.sequenceOf((Object[]) new Sequence[]{sequence, sequence2}));
    }

    public static final <T> Sequence minus(Sequence sequence, Iterable<? extends T> iterable) {
        C23401 c23401 = new C23401(2);
        c23401.$element = iterable;
        c23401.$this_minus = sequence;
        VarHandle.storeStoreFence();
        return c23401;
    }

    public static final <T> Sequence minus(Sequence sequence, Sequence sequence2) {
        C23401 c23401 = new C23401(3);
        c23401.$this_minus = sequence2;
        c23401.$element = sequence;
        VarHandle.storeStoreFence();
        return c23401;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K, M extends Map<? super K, ? super T>> M associateByTo(Sequence sequence, M m, Function1 function1) {
        for (Object obj : sequence) {
            m.put(function1.invoke(obj), obj);
        }
        return m;
    }

    public static <T> T firstOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        return null;
    }

    public static final <T> boolean any(Sequence sequence) {
        return sequence.iterator().hasNext();
    }

    public static final <T> T lastOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            t = (T) it.next();
        }
        return t;
    }

    public static final <T> boolean none(Sequence sequence) {
        return !sequence.iterator().hasNext();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <T, K> Map<K, T> associateBy(Sequence sequence, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence) {
            linkedHashMap.put(function1.invoke(obj), obj);
        }
        return linkedHashMap;
    }

    public static <T> T first(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            return (T) it.next();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence is empty.");
        return null;
    }

    public static <T> int count(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        int i = 0;
        while (it.hasNext()) {
            it.next();
            i++;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwCountOverflow();
                throw null;
            }
        }
        return i;
    }

    public static final <T, K, M extends Map<? super K, List<T>>> M groupByTo(Sequence sequence, M m, Function1 function1) {
        for (Object obj : sequence) {
            Object objInvoke = function1.invoke(obj);
            Object objM = m.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(objInvoke, m);
            }
            ((List) objM).add(obj);
        }
        return m;
    }

    public static final <T> T singleOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        if (it.hasNext()) {
            return null;
        }
        return t;
    }

    public static <T> T last(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            T t = (T) it.next();
            while (it.hasNext()) {
                t = (T) it.next();
            }
            return t;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence is empty.");
        return null;
    }

    public static final <T, K> Map<K, List<T>> groupBy(Sequence sequence, Function1 function1) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : sequence) {
            Object objInvoke = function1.invoke(obj);
            Object objM = linkedHashMap.get(objInvoke);
            if (objM == null) {
                objM = ArraysKt___ArraysKt$$ExternalSyntheticOutline0.m(linkedHashMap, objInvoke);
            }
            ((List) objM).add(obj);
        }
        return linkedHashMap;
    }

    /* renamed from: maxOrNull, reason: collision with other method in class */
    public static final Float m11060maxOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: maxOrThrow, reason: collision with other method in class */
    public static final float m11061maxOrThrow(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.max(fFloatValue, ((Number) it.next()).floatValue());
            }
            return fFloatValue;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    /* renamed from: minOrNull, reason: collision with other method in class */
    public static final Float m11064minOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        float fFloatValue = ((Number) it.next()).floatValue();
        while (it.hasNext()) {
            fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
        }
        return Float.valueOf(fFloatValue);
    }

    /* renamed from: minOrThrow, reason: collision with other method in class */
    public static final float m11065minOrThrow(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            float fFloatValue = ((Number) it.next()).floatValue();
            while (it.hasNext()) {
                fFloatValue = Math.min(fFloatValue, ((Number) it.next()).floatValue());
            }
            return fFloatValue;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return 0.0f;
    }

    public static final <T> T single(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            T t = (T) it.next();
            if (!it.hasNext()) {
                return t;
            }
            Path$$ExternalSyntheticBUOutline0.m("Sequence has more than one element.");
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("Sequence is empty.");
        return null;
    }

    public static final <T extends Comparable<? super T>> T maxOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            Comparable comparable = (Comparable) it.next();
            if (t.compareTo(comparable) < 0) {
                t = (T) comparable;
            }
        }
        return t;
    }

    /* renamed from: maxOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m11062maxOrThrow(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            T t = (T) it.next();
            while (it.hasNext()) {
                Comparable comparable = (Comparable) it.next();
                if (t.compareTo(comparable) < 0) {
                    t = (T) comparable;
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <T extends Comparable<? super T>> T minOrNull(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (!it.hasNext()) {
            return null;
        }
        T t = (T) it.next();
        while (it.hasNext()) {
            Comparable comparable = (Comparable) it.next();
            if (t.compareTo(comparable) > 0) {
                t = (T) comparable;
            }
        }
        return t;
    }

    /* renamed from: minOrThrow, reason: collision with other method in class */
    public static final <T extends Comparable<? super T>> T m11066minOrThrow(Sequence sequence) {
        Iterator<Object> it = sequence.iterator();
        if (it.hasNext()) {
            T t = (T) it.next();
            while (it.hasNext()) {
                Comparable comparable = (Comparable) it.next();
                if (t.compareTo(comparable) > 0) {
                    t = (T) comparable;
                }
            }
            return t;
        }
        Regex$$ExternalSyntheticBUOutline0.m();
        return null;
    }
}
