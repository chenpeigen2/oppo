package androidx.compose.runtime.collection;

import androidx.collection.MutableObjectList;
import androidx.collection.ObjectList;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ExtensionsKt {
    public static final <T> boolean all(ObjectList objectList, Function1 function1) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (!((Boolean) function1.invoke(objArr[i2])).booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static final <T> ObjectList fastFilter(ObjectList objectList, Function1 function1) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (!((Boolean) function1.invoke(objArr[i2])).booleanValue()) {
                MutableObjectList mutableObjectList = new MutableObjectList();
                Object[] objArr2 = objectList.content;
                int i3 = objectList._size;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object obj = objArr2[i4];
                    if (((Boolean) function1.invoke(obj)).booleanValue()) {
                        mutableObjectList.add(obj);
                    }
                }
                return mutableObjectList;
            }
        }
        return objectList;
    }

    public static final <T, R> ObjectList fastMap(ObjectList objectList, Function1 function1) {
        MutableObjectList mutableObjectList = new MutableObjectList(objectList.getSize());
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            mutableObjectList.add(function1.invoke(objArr[i2]));
        }
        return mutableObjectList;
    }

    public static final <T, K extends Comparable<? super K>> boolean isSorted(ObjectList objectList, Function1 function1) {
        if (objectList.getSize() <= 1) {
            return true;
        }
        Comparable comparable = (Comparable) function1.invoke(objectList.get(0));
        if (comparable == null) {
            return false;
        }
        int size = objectList.getSize();
        int i = 1;
        while (i < size) {
            Comparable comparable2 = (Comparable) function1.invoke(objectList.get(i));
            if (comparable2 == null || comparable.compareTo(comparable2) > 0) {
                return false;
            }
            i++;
            comparable = comparable2;
        }
        return true;
    }

    public static final <T> T removeLast(MutableObjectList mutableObjectList) {
        if (mutableObjectList.isEmpty()) {
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("List is empty.");
            return null;
        }
        int size = mutableObjectList.getSize() - 1;
        T t = (T) mutableObjectList.get(size);
        mutableObjectList.removeAt(size);
        return t;
    }

    public static final <T, K extends Comparable<? super K>> void sortBy(MutableObjectList mutableObjectList, Function1 function1) {
        List<Object> listAsMutableList = mutableObjectList.asMutableList();
        if (listAsMutableList.size() > 1) {
            ExtensionsKt$sortBy$$inlined$sortBy$1 extensionsKt$sortBy$$inlined$sortBy$1 = new ExtensionsKt$sortBy$$inlined$sortBy$1();
            extensionsKt$sortBy$$inlined$sortBy$1.$selector = function1;
            VarHandle.storeStoreFence();
            CollectionsKt__MutableCollectionsJVMKt.sortWith(listAsMutableList, extensionsKt$sortBy$$inlined$sortBy$1);
        }
    }

    public static final <T, K extends Comparable<? super K>> ObjectList sortedBy(ObjectList objectList, Function1 function1) {
        if (isSorted(objectList, function1)) {
            return objectList;
        }
        MutableObjectList mutableObjectList = toMutableObjectList(objectList);
        sortBy(mutableObjectList, function1);
        return mutableObjectList;
    }

    public static final <T> MutableObjectList toMutableObjectList(ObjectList objectList) {
        MutableObjectList mutableObjectList = new MutableObjectList(objectList.getSize());
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            mutableObjectList.add(objArr[i2]);
        }
        return mutableObjectList;
    }
}
