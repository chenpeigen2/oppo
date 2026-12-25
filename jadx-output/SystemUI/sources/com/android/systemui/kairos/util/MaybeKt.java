package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.These;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.coroutines.ContinuationKt;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class MaybeKt {
    /* renamed from: alignWith-gYYCza0, reason: not valid java name */
    public static final <A, B, C> Object m5874alignWithgYYCza0(Object obj, Object obj2, Function1 function1) {
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        return obj == missingValue ? obj2 == missingValue ? Maybe.Companion.m5872getAbsentf9iE5qs() : maybeOf(function1.invoke(These.Companion.second(obj2))) : obj2 == missingValue ? maybeOf(function1.invoke(These.Companion.first(obj))) : maybeOf(function1.invoke(These.Companion.both(obj, obj2)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: apply-v1fCik8, reason: not valid java name */
    public static final <A, B> Object m5875applyv1fCik8(Object obj, Object obj2) {
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        if (obj == missingValue) {
            return Maybe.Companion.m5872getAbsentf9iE5qs();
        }
        return obj2 == missingValue ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(((Function1) obj).invoke(obj2));
    }

    /* renamed from: filter-WBdwdQ0, reason: not valid java name */
    public static final <A> Object m5876filterWBdwdQ0(Object obj, Function1 function1) {
        return (obj == Maybe.MissingValue.INSTANCE || ((Boolean) function1.invoke(obj)).booleanValue()) ? obj : Maybe.Companion.m5872getAbsentf9iE5qs();
    }

    public static final <A> Sequence filterPresent(Sequence sequence) {
        return SequencesKt___SequencesKt.map(SequencesKt___SequencesKt.filter(sequence, new MaybeKt$$ExternalSyntheticLambda0(1)), new MaybeKt$$ExternalSyntheticLambda0(2));
    }

    public static final <K, A> Map<K, A> filterPresentValues(Map<K, ? extends Maybe> map) {
        return MapsKt__MapsKt.toMap(mapMaybe(MapsKt___MapsKt.asSequence(map), new MaybeKt$$ExternalSyntheticLambda0(0)));
    }

    /* renamed from: flatMap-WBdwdQ0, reason: not valid java name */
    public static final <A, B> Object m5877flatMapWBdwdQ0(Object obj, Function1 function1) {
        return obj == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : ((Maybe) function1.invoke(obj)).m5871unboximpl();
    }

    /* renamed from: flatten-WY2cHZ0, reason: not valid java name */
    public static final <A> Object m5878flattenWY2cHZ0(Object obj) {
        return obj == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : ((Maybe) obj).m5871unboximpl();
    }

    public static final <K, V> Object getMaybe(Map<K, ? extends V> map, K k) {
        V v = map.get(k);
        return (v != null || map.containsKey(k)) ? maybeOf(v) : maybeOf();
    }

    /* renamed from: isAbsent-WY2cHZ0, reason: not valid java name */
    public static final <A> boolean m5879isAbsentWY2cHZ0(Object obj) {
        return !(obj != Maybe.MissingValue.INSTANCE);
    }

    /* renamed from: isPresent-WY2cHZ0, reason: not valid java name */
    public static final <A> boolean m5880isPresentWY2cHZ0(Object obj) {
        return obj != Maybe.MissingValue.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: map-WBdwdQ0, reason: not valid java name */
    public static final <A, B> Object m5881mapWBdwdQ0(Object obj, Function1 function1) {
        return obj == Maybe.MissingValue.INSTANCE ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(function1.invoke(obj));
    }

    public static final <A, B> List<B> mapMaybe(Iterable<? extends A> iterable, Function1 function1) {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        Iterator<? extends A> it = iterable.iterator();
        while (it.hasNext()) {
            Object objM5871unboximpl = ((Maybe) function1.invoke(it.next())).m5871unboximpl();
            if (objM5871unboximpl != Maybe.MissingValue.INSTANCE) {
                listCreateListBuilder.add(objM5871unboximpl);
            }
        }
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    public static final <K, A, B> Map<K, B> mapMaybeValues(Map<K, ? extends A> map, Function1 function1) {
        Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
        for (Map.Entry<K, ? extends A> entry : map.entrySet()) {
            Object objM5871unboximpl = ((Maybe) function1.invoke(entry)).m5871unboximpl();
            if (objM5871unboximpl != Maybe.MissingValue.INSTANCE) {
                mapCreateMapBuilder.put(entry.getKey(), objM5871unboximpl);
            }
        }
        return MapsKt__MapsJVMKt.build(mapCreateMapBuilder);
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object] */
    public static final <A> Object maybe(Function2 function2) {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        ref$ObjectRef.element = maybeOf();
        MaybeKt$maybe$k$1 maybeKt$maybe$k$1 = new MaybeKt$maybe$k$1();
        maybeKt$maybe$k$1.$maybeResult = ref$ObjectRef;
        maybeKt$maybe$k$1.context = EmptyCoroutineContext.INSTANCE;
        VarHandle.storeStoreFence();
        ContinuationKt.startCoroutine(function2, MaybeScope.INSTANCE, maybeKt$maybe$k$1);
        return ref$ObjectRef.element;
    }

    public static final Object maybeOf() {
        return Maybe.Companion.m5872getAbsentf9iE5qs();
    }

    /* renamed from: mergeWith-gYYCza0, reason: not valid java name */
    public static final <A> Object m5882mergeWithgYYCza0(Object obj, Object obj2, Function2 function2) {
        Object objInvoke;
        Object objInvoke2;
        Object objInvoke3;
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        if (obj == missingValue) {
            if (obj2 == missingValue) {
                return Maybe.Companion.m5872getAbsentf9iE5qs();
            }
            These theseSecond = These.Companion.second(obj2);
            if (theseSecond instanceof These.First) {
                objInvoke3 = ((These.First) theseSecond).getValue();
            } else if (theseSecond instanceof These.Second) {
                objInvoke3 = ((These.Second) theseSecond).getValue();
            } else {
                if (!(theseSecond instanceof These.Both)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                These.Both both = (These.Both) theseSecond;
                objInvoke3 = function2.invoke(both.getFirst(), both.getSecond());
            }
            return maybeOf(objInvoke3);
        }
        if (obj2 == missingValue) {
            These theseFirst = These.Companion.first(obj);
            if (theseFirst instanceof These.First) {
                objInvoke2 = ((These.First) theseFirst).getValue();
            } else if (theseFirst instanceof These.Second) {
                objInvoke2 = ((These.Second) theseFirst).getValue();
            } else {
                if (!(theseFirst instanceof These.Both)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                These.Both both2 = (These.Both) theseFirst;
                objInvoke2 = function2.invoke(both2.getFirst(), both2.getSecond());
            }
            return maybeOf(objInvoke2);
        }
        These theseBoth = These.Companion.both(obj, obj2);
        if (theseBoth instanceof These.First) {
            objInvoke = ((These.First) theseBoth).getValue();
        } else if (theseBoth instanceof These.Second) {
            objInvoke = ((These.Second) theseBoth).getValue();
        } else {
            if (!(theseBoth instanceof These.Both)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
            These.Both both3 = (These.Both) theseBoth;
            objInvoke = function2.invoke(both3.getFirst(), both3.getSecond());
        }
        return maybeOf(objInvoke);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: orElse-WBdwdQ0, reason: not valid java name */
    public static final <A> A m5883orElseWBdwdQ0(Object obj, A a) {
        return obj == Maybe.MissingValue.INSTANCE ? a : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: orElseGet-WBdwdQ0, reason: not valid java name */
    public static final <A> A m5884orElseGetWBdwdQ0(Object obj, Function0 function0) {
        return obj == Maybe.MissingValue.INSTANCE ? (A) function0.invoke() : obj;
    }

    /* renamed from: orElseGetMaybe-WBdwdQ0, reason: not valid java name */
    public static final <A> Object m5885orElseGetMaybeWBdwdQ0(Object obj, Function0 function0) {
        return obj == Maybe.MissingValue.INSTANCE ? ((Maybe) function0.invoke()).m5871unboximpl() : obj;
    }

    /* renamed from: orElseMaybe-v1fCik8, reason: not valid java name */
    public static final <A> Object m5886orElseMaybev1fCik8(Object obj, Object obj2) {
        return obj == Maybe.MissingValue.INSTANCE ? obj2 : obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: orError-WBdwdQ0, reason: not valid java name */
    public static final <A> A m5887orErrorWBdwdQ0(Object obj, Function0 function0) {
        if (obj != Maybe.MissingValue.INSTANCE) {
            return obj;
        }
        throw new IllegalStateException(function0.invoke().toString());
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: orNull-WY2cHZ0, reason: not valid java name */
    public static final <A> A m5888orNullWY2cHZ0(Object obj) {
        if (obj == Maybe.MissingValue.INSTANCE) {
            return null;
        }
        return obj;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: splitPair-WY2cHZ0, reason: not valid java name */
    public static final <A, B> Pair<Maybe, Maybe> m5889splitPairWY2cHZ0(Object obj) {
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        return TuplesKt.to(new Maybe(obj == missingValue ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(((Pair) obj).getFirst())), new Maybe(obj == missingValue ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(((Pair) obj).getSecond())));
    }

    public static final <A> Object toMaybe(A a) {
        return a != null ? maybeOf(a) : maybeOf();
    }

    /* renamed from: whenPresent-WBdwdQ0, reason: not valid java name */
    public static final <A> void m5890whenPresentWBdwdQ0(Object obj, Function1 function1) {
        if (obj != Maybe.MissingValue.INSTANCE) {
            function1.invoke(obj);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zipWith-gYYCza0, reason: not valid java name */
    public static final <A, B, C> Object m5891zipWithgYYCza0(Object obj, Object obj2, Function2 function2) {
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        if (obj != missingValue && obj2 != missingValue) {
            return Maybe.Companion.m5873presentae06X6M(function2.invoke(obj, obj2));
        }
        return Maybe.Companion.m5872getAbsentf9iE5qs();
    }

    public static final <A> Object maybeOf(A a) {
        return Maybe.Companion.m5873presentae06X6M(a);
    }

    public static final <A> List<A> filterPresent(Iterable<? extends Maybe> iterable) {
        return SequencesKt___SequencesKt.toList(filterPresent(CollectionsKt___CollectionsKt.asSequence(iterable)));
    }

    public static final <A> Object maybe(A a) {
        return a != null ? maybeOf(a) : maybeOf();
    }

    public static final <A, B> Sequence mapMaybe(Sequence sequence, Function1 function1) {
        return filterPresent(SequencesKt___SequencesKt.map(sequence, function1));
    }
}
