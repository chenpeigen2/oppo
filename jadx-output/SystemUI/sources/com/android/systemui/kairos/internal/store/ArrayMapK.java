package com.android.systemui.kairos.internal.store;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.systemui.kairos.internal.store.MutableMapK;
import java.util.Arrays;
import java.util.Iterator;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequenceBuilderKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ArrayMapK implements MutableMapK {
    private final Object[] storage;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Factory implements MutableMapK.Factory {
        public static final Factory INSTANCE = new Factory();

        @Override // com.android.systemui.kairos.internal.store.MutableMapK.Factory
        public final /* synthetic */ MutableMapK create(Integer num) {
            return new ArrayMapK(m5847createpcLLIDk(num));
        }

        /* renamed from: create-pcLLIDk, reason: not valid java name */
        public <V> Object[] m5847createpcLLIDk(Integer num) {
            if (num != null) {
                return ArrayMapK.m5836constructorimpl(num.intValue());
            }
            Path$$ExternalSyntheticBUOutline0.m$1("Cannot use ArrayMapK with null capacity.");
            return null;
        }
    }

    public /* synthetic */ ArrayMapK(Object[] objArr) {
        this.storage = objArr;
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static <V> Object[] m5836constructorimpl(int i) {
        Object[] objArr = new Object[i];
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = NoValue.INSTANCE;
        }
        return objArr;
    }

    /* renamed from: containsKey-impl, reason: not valid java name */
    public static boolean m5837containsKeyimpl(int i, Object[] objArr) {
        return objArr[i] != NoValue.INSTANCE;
    }

    /* renamed from: forEach-impl, reason: not valid java name */
    public static void m5838forEachimpl(Object[] objArr, Function2 function2) {
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != NoValue.INSTANCE) {
                function2.invoke(Integer.valueOf(i), obj);
            }
        }
    }

    /* renamed from: get-impl, reason: not valid java name */
    public static Object m5839getimpl(Object[] objArr, int i) {
        Object obj = objArr[i];
        if (obj == NoValue.INSTANCE) {
            return null;
        }
        return obj;
    }

    /* renamed from: getOrPut-impl, reason: not valid java name */
    public static Object m5840getOrPutimpl(Object[] objArr, int i, Function0 function0) {
        Object obj = objArr[i];
        if (obj != NoValue.INSTANCE) {
            return obj;
        }
        Object objInvoke = function0.invoke();
        objArr[i] = objInvoke;
        return objInvoke;
    }

    /* renamed from: getValue-impl, reason: not valid java name */
    public static Object m5841getValueimpl(int i, Object[] objArr) {
        Object obj = objArr[i];
        if (obj != NoValue.INSTANCE) {
            return obj;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "No element found for key "));
        return null;
    }

    /* renamed from: iterator-impl, reason: not valid java name */
    public static final Iterator<Map.Entry<Integer, Object>> m5842iteratorimpl(Object[] objArr) {
        return SequencesKt__SequenceBuilderKt.iterator(new ArrayMapK$iterator$1(objArr, null));
    }

    /* renamed from: remove-impl, reason: not valid java name */
    public static Object m5844removeimpl(Object[] objArr, int i) {
        Object objM5839getimpl = m5839getimpl(objArr, i);
        objArr[i] = NoValue.INSTANCE;
        return objM5839getimpl;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final void clear() {
        Object[] objArr = this.storage;
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            objArr[i] = NoValue.INSTANCE;
        }
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean containsKey(Object obj) {
        return m5837containsKeyimpl(((Number) obj).intValue(), this.storage);
    }

    public final boolean equals(Object obj) {
        return (obj instanceof ArrayMapK) && Intrinsics.areEqual(this.storage, ((ArrayMapK) obj).storage);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK, com.android.systemui.kairos.internal.store.MapK, com.android.systemui.kairos.internal.store.FastIterable
    public void forEach(Function2 function2) {
        Object[] objArr = this.storage;
        int length = objArr.length;
        for (int i = 0; i < length; i++) {
            Object obj = objArr[i];
            if (obj != NoValue.INSTANCE) {
                function2.invoke(Integer.valueOf(i), obj);
            }
        }
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK, com.android.systemui.kairos.internal.store.MapK
    public final /* bridge */ /* synthetic */ Object get(Object obj) {
        return get(((Number) obj).intValue());
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final /* bridge */ /* synthetic */ Object getOrPut(Object obj, Function0 function0) {
        return getOrPut(((Number) obj).intValue(), function0);
    }

    public final Object[] getStorage() {
        return this.storage;
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final Object getValue(Object obj) {
        return m5841getValueimpl(((Number) obj).intValue(), this.storage);
    }

    public final int hashCode() {
        return Arrays.hashCode(this.storage);
    }

    @Override // com.android.systemui.kairos.internal.store.MapK
    public final boolean isEmpty() {
        for (Object obj : this.storage) {
            if (obj != NoValue.INSTANCE) {
                return false;
            }
        }
        return true;
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final /* synthetic */ MapK readOnlyCopy() {
        return new ArrayMapK(m5845readOnlyCopy1mTtWPw());
    }

    /* renamed from: readOnlyCopy-1mTtWPw, reason: not valid java name */
    public Object[] m5845readOnlyCopy1mTtWPw() {
        return m5843readOnlyCopy1mTtWPw(this.storage);
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final /* bridge */ /* synthetic */ Object remove(Object obj) {
        return remove(((Number) obj).intValue());
    }

    @Override // com.android.systemui.kairos.internal.store.MutableMapK
    public final void set(Object obj, Object obj2) {
        this.storage[((Number) obj).intValue()] = obj2;
    }

    public final String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ArrayMapK(storage=", Arrays.toString(this.storage), ")");
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ Object[] m5846unboximpl() {
        return this.storage;
    }

    /* renamed from: readOnlyCopy-1mTtWPw, reason: not valid java name */
    public static Object[] m5843readOnlyCopy1mTtWPw(Object[] objArr) {
        return (Object[]) objArr.clone();
    }

    public Object get(int i) {
        return m5839getimpl(this.storage, i);
    }

    public Object getOrPut(int i, Function0 function0) {
        return m5840getOrPutimpl(this.storage, i, function0);
    }

    public Object remove(int i) {
        return m5844removeimpl(this.storage, i);
    }
}
