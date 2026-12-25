package androidx.collection;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.collection.internal.RuntimeHelpersKt;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ObjectList {
    public int _size;
    public Object[] content;

    public static /* synthetic */ void getContent$annotations() {
    }

    public static /* synthetic */ void get_size$annotations() {
    }

    public static /* synthetic */ String joinToString$default(ObjectList objectList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, ObjectList$$ExternalSyntheticLambda0 objectList$$ExternalSyntheticLambda0, int i2) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence5 = charSequence;
        CharSequence charSequence6 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence7 = (i2 & 4) != 0 ? "" : charSequence3;
        if ((i2 & 8) != 0) {
            i = -1;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            charSequence4 = "...";
        }
        CharSequence charSequence8 = charSequence4;
        if ((i2 & 32) != 0) {
            objectList$$ExternalSyntheticLambda0 = null;
        }
        return objectList.joinToString(charSequence5, charSequence6, charSequence7, i3, charSequence8, objectList$$ExternalSyntheticLambda0);
    }

    public final boolean any(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) function1.invoke(objArr[i2])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public abstract List<Object> asList();

    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    public final boolean containsAll(List<Object> list) {
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (!contains(list.get(i))) {
                return false;
            }
        }
        return true;
    }

    public final int count(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (((Boolean) function1.invoke(objArr[i3])).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    public final Object elementAtOrElse(int i, Function1 function1) {
        return (i < 0 || i >= this._size) ? function1.invoke(Integer.valueOf(i)) : this.content[i];
    }

    public boolean equals(Object obj) {
        if (obj instanceof ObjectList) {
            ObjectList objectList = (ObjectList) obj;
            int i = objectList._size;
            int i2 = this._size;
            if (i == i2) {
                Object[] objArr = this.content;
                Object[] objArr2 = objectList.content;
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, i2);
                int first = intRangeUntil.getFirst();
                int last = intRangeUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (Intrinsics.areEqual(objArr[first], objArr2[first])) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
                return false;
            }
        }
        return false;
    }

    public final Object first(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("ObjectList contains no element matching the predicate.");
        return null;
    }

    public final Object firstOrNull(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            if (((Boolean) function1.invoke(obj)).booleanValue()) {
                return obj;
            }
        }
        return null;
    }

    public final <R> R fold(R r, Function2 function2) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            r = (R) function2.invoke(r, objArr[i2]);
        }
        return r;
    }

    public final <R> R foldIndexed(R r, Function3 function3) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            r = (R) function3.invoke(Integer.valueOf(i2), r, objArr[i2]);
        }
        return r;
    }

    public final <R> R foldRight(R r, Function2 function2) {
        Object[] objArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = (R) function2.invoke(objArr[i], r);
        }
    }

    public final <R> R foldRightIndexed(R r, Function3 function3) {
        Object[] objArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = (R) function3.invoke(Integer.valueOf(i), objArr[i], r);
        }
    }

    public final void forEach(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            function1.invoke(objArr[i2]);
        }
    }

    public final void forEachIndexed(Function2 function2) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            function2.invoke(Integer.valueOf(i2), objArr[i2]);
        }
    }

    public final void forEachReversed(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                function1.invoke(objArr[i]);
            }
        }
    }

    public final void forEachReversedIndexed(Function2 function2) {
        Object[] objArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                function2.invoke(Integer.valueOf(i), objArr[i]);
            }
        }
    }

    public final Object get(int i) {
        if (i < 0 || i >= this._size) {
            throwIndexOutOfBoundsExclusiveException$collection(i);
        }
        return this.content[i];
    }

    public final IntRange getIndices() {
        return RangesKt___RangesKt.until(0, this._size);
    }

    public final int getLastIndex() {
        return this._size - 1;
    }

    public final int getSize() {
        return this._size;
    }

    public final int hashCode() {
        Object[] objArr = this.content;
        int i = this._size;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = objArr[i2];
            iHashCode += (obj != null ? obj.hashCode() : 0) * 31;
        }
        return iHashCode;
    }

    public final int indexOf(Object obj) {
        Object[] objArr = this.content;
        int i = 0;
        if (obj == null) {
            int i2 = this._size;
            while (i < i2) {
                if (objArr[i] == null) {
                    return i;
                }
                i++;
            }
            return -1;
        }
        int i3 = this._size;
        while (i < i3) {
            if (obj.equals(objArr[i])) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final int indexOfFirst(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) function1.invoke(objArr[i2])).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public final int indexOfLast(Function1 function1) {
        Object[] objArr = this.content;
        int i = this._size;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!((Boolean) function1.invoke(objArr[i])).booleanValue());
        return i;
    }

    public final boolean isEmpty() {
        return this._size == 0;
    }

    public final boolean isNotEmpty() {
        return this._size != 0;
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(charSequence2);
        Object[] objArr = this.content;
        int i2 = this._size;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            Object obj = objArr[i3];
            if (i3 != 0) {
                sbM.append(charSequence);
            }
            if (i3 == i) {
                sbM.append(charSequence4);
                break;
            }
            if (function1 == null) {
                sbM.append(obj);
            } else {
                sbM.append((CharSequence) function1.invoke(obj));
            }
            i3++;
        }
        sbM.append(charSequence3);
        return sbM.toString();
    }

    public final Object last(Function1 function1) {
        Object obj;
        Object[] objArr = this.content;
        int i = this._size;
        do {
            i--;
            if (-1 >= i) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("ObjectList contains no element matching the predicate.");
                return null;
            }
            obj = objArr[i];
        } while (!((Boolean) function1.invoke(obj)).booleanValue());
        return obj;
    }

    public final Object lastOrNull(Function1 function1) {
        Object obj;
        Object[] objArr = this.content;
        int i = this._size;
        do {
            i--;
            if (-1 >= i) {
                return null;
            }
            obj = objArr[i];
        } while (!((Boolean) function1.invoke(obj)).booleanValue());
        return obj;
    }

    public final boolean reversedAny(Function1 function1) {
        Object[] objArr = this.content;
        for (int i = this._size - 1; -1 < i; i--) {
            if (((Boolean) function1.invoke(objArr[i])).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final void throwIndexOutOfBoundsExclusiveException$collection(int i) {
        StringBuilder sbM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Index ", " must be in 0..");
        sbM.append(this._size - 1);
        RuntimeHelpersKt.throwIndexOutOfBoundsException(sbM.toString());
    }

    public String toString() {
        ObjectList$$ExternalSyntheticLambda0 objectList$$ExternalSyntheticLambda0 = new ObjectList$$ExternalSyntheticLambda0();
        objectList$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        return joinToString$default(this, null, "[", "]", 0, null, objectList$$ExternalSyntheticLambda0, 25);
    }

    public final boolean containsAll(Object[] objArr) {
        for (Object obj : objArr) {
            if (!contains(obj)) {
                return false;
            }
        }
        return true;
    }

    public final Object firstOrNull() {
        if (isEmpty()) {
            return null;
        }
        return get(0);
    }

    public final boolean containsAll(Iterable<Object> iterable) {
        Iterator<Object> it = iterable.iterator();
        while (it.hasNext()) {
            if (!contains(it.next())) {
                return false;
            }
        }
        return true;
    }

    public final Object lastOrNull() {
        if (isEmpty()) {
            return null;
        }
        return this.content[this._size - 1];
    }

    public final boolean containsAll(ObjectList objectList) {
        Object[] objArr = objectList.content;
        int i = objectList._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (!contains(objArr[i2])) {
                return false;
            }
        }
        return true;
    }

    public final Object first() {
        if (isEmpty()) {
            RuntimeHelpersKt.throwNoSuchElementException("ObjectList is empty.");
        }
        return this.content[0];
    }

    public final String joinToString(CharSequence charSequence) {
        return joinToString$default(this, charSequence, null, null, 0, null, null, 62);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2) {
        return joinToString$default(this, charSequence, charSequence2, null, 0, null, null, 60);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return joinToString$default(this, charSequence, charSequence2, charSequence3, 0, null, null, 56);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) {
        return joinToString$default(this, charSequence, charSequence2, charSequence3, i, null, null, 48);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4) {
        return joinToString$default(this, charSequence, charSequence2, charSequence3, i, charSequence4, null, 32);
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, null, null, 63);
    }
}
