package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Either;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public abstract class EitherKt {
    /* JADX WARN: Multi-variable type inference failed */
    public static final <A, B> These asThese(Either either) {
        if (either instanceof Either.Second) {
            return These.Companion.second(((Either.Second) either).value);
        }
        if (either instanceof Either.First) {
            return These.Companion.first(((Either.First) either).value);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A> Object firstMaybe(Either either) {
        return either instanceof Either.First ? MaybeKt.maybeOf(((Either.First) either).value) : MaybeKt.maybeOf();
    }

    public static final <A> A firstOrNull(Either either) {
        if (either instanceof Either.First) {
            return (A) ((Either.First) either).value;
        }
        return null;
    }

    public static final <A> A getEitherValue(Either either) {
        if (either instanceof Either.First) {
            return (A) ((Either.First) either).value;
        }
        if (either instanceof Either.Second) {
            return (A) ((Either.Second) either).value;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A, B, C> Either mapFirst(Either either, Function1 function1) {
        if (either instanceof Either.First) {
            return Either.First.m5868boximpl(Either.First.m5869constructorimpl(function1.invoke(((Either.First) either).value)));
        }
        if (either instanceof Either.Second) {
            return either;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A, B, C> Either mapSecond(Either either, Function1 function1) {
        if (either instanceof Either.First) {
            return either;
        }
        if (!(either instanceof Either.Second)) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object objM5870constructorimpl = Either.Second.m5870constructorimpl(function1.invoke(((Either.Second) either).value));
        Either.Second second = new Either.Second();
        second.value = objM5870constructorimpl;
        VarHandle.storeStoreFence();
        return second;
    }

    public static final <A, B> B mergeFirst(Either either, Function1 function1) {
        if (either instanceof Either.First) {
            return (B) function1.invoke(((Either.First) either).value);
        }
        if (either instanceof Either.Second) {
            return (B) ((Either.Second) either).value;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A, B> A mergeSecond(Either either, Function1 function1) {
        if (either instanceof Either.First) {
            return (A) ((Either.First) either).value;
        }
        if (either instanceof Either.Second) {
            return (A) function1.invoke(((Either.Second) either).value);
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <K, A, B> Pair<Map<K, A>, Map<K, B>> partitionEithers(Map<K, ? extends Either> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<K, ? extends Either> entry : map.entrySet()) {
            K key = entry.getKey();
            Either value = entry.getValue();
            if (value instanceof Either.First) {
                linkedHashMap.put(key, ((Either.First) value).value);
            } else {
                if (!(value instanceof Either.Second)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                linkedHashMap2.put(key, ((Either.Second) value).value);
            }
        }
        return TuplesKt.to(linkedHashMap, linkedHashMap2);
    }

    public static final <B> Object secondMaybe(Either either) {
        return either instanceof Either.Second ? MaybeKt.maybeOf(((Either.Second) either).value) : MaybeKt.maybeOf();
    }

    public static final <B> B secondOrNull(Either either) {
        if (either instanceof Either.Second) {
            return (B) ((Either.Second) either).value;
        }
        return null;
    }

    public static final <A, B> Pair<List<A>, List<B>> partitionEithers(Sequence sequence) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        Iterator<Object> it = sequence.iterator();
        while (it.hasNext()) {
            Either either = (Either) it.next();
            if (either instanceof Either.First) {
                arrayList.add(((Either.First) either).value);
            } else if (either instanceof Either.Second) {
                arrayList2.add(((Either.Second) either).value);
            } else {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return null;
            }
        }
        return TuplesKt.to(arrayList, arrayList2);
    }
}
