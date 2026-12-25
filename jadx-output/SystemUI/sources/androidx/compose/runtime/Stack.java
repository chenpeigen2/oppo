package androidx.compose.runtime;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Stack {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static <T> ArrayList<T> m2595constructorimpl(ArrayList<T> arrayList) {
        return arrayList;
    }

    /* renamed from: toArray-impl, reason: not valid java name */
    public static final Object[] m2597toArrayimpl(ArrayList<Object> arrayList) {
        int size = arrayList.size();
        Object[] objArr = new Object[size];
        for (int i = 0; i < size; i++) {
            objArr[i] = arrayList.get(i);
        }
        return objArr;
    }
}
