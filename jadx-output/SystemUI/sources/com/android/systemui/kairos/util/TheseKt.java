package com.android.systemui.kairos.util;

import com.android.systemui.kairos.util.Maybe;
import com.android.systemui.kairos.util.These;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class TheseKt {
    public static final <A> A firstOrNull(These these) {
        if (these instanceof These.Both) {
            return (A) ((These.Both) these).getFirst();
        }
        if (these instanceof These.Second) {
            return null;
        }
        if (these instanceof These.First) {
            return (A) ((These.First) these).getValue();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A, B> Object maybeBoth(These these) {
        if (!(these instanceof These.Both)) {
            return MaybeKt.maybeOf();
        }
        These.Both both = (These.Both) these;
        return MaybeKt.maybeOf(TuplesKt.to(both.getFirst(), both.getSecond()));
    }

    public static final <A> Object maybeFirst(These these) {
        if (these instanceof These.Both) {
            return MaybeKt.maybeOf(((These.Both) these).getFirst());
        }
        if (these instanceof These.Second) {
            return MaybeKt.maybeOf();
        }
        if (these instanceof These.First) {
            return MaybeKt.maybeOf(((These.First) these).getValue());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A> Object maybeSecond(These these) {
        if (these instanceof These.Both) {
            return MaybeKt.maybeOf(((These.Both) these).getSecond());
        }
        if (these instanceof These.Second) {
            return MaybeKt.maybeOf(((These.Second) these).getValue());
        }
        if (these instanceof These.First) {
            return MaybeKt.maybeOf();
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <A> A merge(These these, Function2 function2) {
        if (these instanceof These.First) {
            return (A) ((These.First) these).getValue();
        }
        if (these instanceof These.Second) {
            return (A) ((These.Second) these).getValue();
        }
        if (these instanceof These.Both) {
            These.Both both = (These.Both) these;
            return (A) function2.invoke(both.getFirst(), both.getSecond());
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    public static final <K, A, B> Pair<Map<K, A>, Map<K, B>> partitionThese(Map<K, ? extends These> map) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry<K, ? extends These> entry : map.entrySet()) {
            K key = entry.getKey();
            These value = entry.getValue();
            if (value instanceof These.Both) {
                These.Both both = (These.Both) value;
                linkedHashMap.put(key, both.getFirst());
                linkedHashMap2.put(key, both.getSecond());
            } else if (value instanceof These.Second) {
                linkedHashMap2.put(key, ((These.Second) value).getValue());
            } else {
                if (!(value instanceof These.First)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
                linkedHashMap.put(key, ((These.First) value).getValue());
            }
        }
        return TuplesKt.to(linkedHashMap, linkedHashMap2);
    }

    public static final <A> A secondOrNull(These these) {
        if (these instanceof These.Both) {
            return (A) ((These.Both) these).getSecond();
        }
        if (these instanceof These.Second) {
            return (A) ((These.Second) these).getValue();
        }
        if (these instanceof These.First) {
            return null;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return null;
    }

    /* renamed from: these-v1fCik8, reason: not valid java name */
    public static final <A, B> Object m5895thesev1fCik8(Object obj, Object obj2) {
        Object objM5873presentae06X6M;
        Maybe.MissingValue missingValue = Maybe.MissingValue.INSTANCE;
        if (obj == missingValue) {
            objM5873presentae06X6M = Maybe.Companion.m5872getAbsentf9iE5qs();
        } else {
            Maybe.Companion companion = Maybe.Companion;
            Object objM5872getAbsentf9iE5qs = obj2 == missingValue ? companion.m5872getAbsentf9iE5qs() : companion.m5873presentae06X6M(These.Companion.both(obj, obj2));
            if (objM5872getAbsentf9iE5qs == missingValue) {
                objM5872getAbsentf9iE5qs = These.Companion.first(obj);
            }
            objM5873presentae06X6M = companion.m5873presentae06X6M((These) objM5872getAbsentf9iE5qs);
        }
        return objM5873presentae06X6M == missingValue ? obj2 == missingValue ? Maybe.Companion.m5872getAbsentf9iE5qs() : Maybe.Companion.m5873presentae06X6M(These.Companion.second(obj2)) : objM5873presentae06X6M;
    }

    public static final <A, B> These theseNotNull(A a, B b) {
        These theseFirst;
        if (a != null) {
            if (b == null || (theseFirst = These.Companion.both(a, b)) == null) {
                theseFirst = These.Companion.first(a);
            }
            if (theseFirst != null) {
                return theseFirst;
            }
        }
        if (b != null) {
            return These.Companion.second(b);
        }
        return null;
    }
}
