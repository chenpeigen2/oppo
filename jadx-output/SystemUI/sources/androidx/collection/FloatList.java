package androidx.collection;

import androidx.collection.internal.RuntimeHelpersKt;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FloatList {
    public int _size;
    public float[] content;

    public static /* synthetic */ void getContent$annotations() {
    }

    public static /* synthetic */ void get_size$annotations() {
    }

    public static /* synthetic */ String joinToString$default(FloatList floatList, CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, int i2) {
        if ((i2 & 1) != 0) {
            charSequence = ", ";
        }
        CharSequence charSequence4 = charSequence;
        CharSequence charSequence5 = (i2 & 2) != 0 ? "" : charSequence2;
        CharSequence charSequence6 = (i2 & 4) != 0 ? "" : charSequence3;
        if ((i2 & 8) != 0) {
            i = -1;
        }
        return floatList.joinToString(charSequence4, charSequence5, charSequence6, i, "...");
    }

    public final boolean any(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) function1.invoke(Float.valueOf(fArr[i2]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean containsAll(FloatList floatList) {
        IntRange intRangeUntil = RangesKt___RangesKt.until(0, floatList._size);
        int first = intRangeUntil.getFirst();
        int last = intRangeUntil.getLast();
        if (first > last) {
            return true;
        }
        while (true) {
            float f = floatList.get(first);
            float[] fArr = this.content;
            int i = this._size;
            for (int i2 = 0; i2 < i; i2++) {
                if (fArr[i2] == f) {
                    if (first == last) {
                        return true;
                    }
                    first++;
                }
            }
            return false;
        }
    }

    public final int count(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            if (((Boolean) function1.invoke(Float.valueOf(fArr[i3]))).booleanValue()) {
                i2++;
            }
        }
        return i2;
    }

    public final float elementAtOrElse(int i, Function1 function1) {
        return (i < 0 || i >= this._size) ? ((Number) function1.invoke(Integer.valueOf(i))).floatValue() : this.content[i];
    }

    public boolean equals(Object obj) {
        if (obj instanceof FloatList) {
            FloatList floatList = (FloatList) obj;
            int i = floatList._size;
            int i2 = this._size;
            if (i == i2) {
                float[] fArr = this.content;
                float[] fArr2 = floatList.content;
                IntRange intRangeUntil = RangesKt___RangesKt.until(0, i2);
                int first = intRangeUntil.getFirst();
                int last = intRangeUntil.getLast();
                if (first > last) {
                    return true;
                }
                while (fArr[first] == fArr2[first]) {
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

    public final float first(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            float f = fArr[i2];
            if (((Boolean) function1.invoke(Float.valueOf(f))).booleanValue()) {
                return f;
            }
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("FloatList contains no element matching the predicate.");
        return 0.0f;
    }

    public final <R> R fold(R r, Function2 function2) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            r = (R) function2.invoke(r, Float.valueOf(fArr[i2]));
        }
        return r;
    }

    public final <R> R foldIndexed(R r, Function3 function3) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            R r2 = r;
            r = (R) function3.invoke(Integer.valueOf(i2), r2, Float.valueOf(fArr[i2]));
        }
        return r;
    }

    public final <R> R foldRight(R r, Function2 function2) {
        float[] fArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = (R) function2.invoke(Float.valueOf(fArr[i]), r);
        }
    }

    public final <R> R foldRightIndexed(R r, Function3 function3) {
        float[] fArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return r;
            }
            r = (R) function3.invoke(Integer.valueOf(i), Float.valueOf(fArr[i]), r);
        }
    }

    public final void forEach(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            function1.invoke(Float.valueOf(fArr[i2]));
        }
    }

    public final void forEachIndexed(Function2 function2) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            function2.invoke(Integer.valueOf(i2), Float.valueOf(fArr[i2]));
        }
    }

    public final void forEachReversed(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                function1.invoke(Float.valueOf(fArr[i]));
            }
        }
    }

    public final void forEachReversedIndexed(Function2 function2) {
        float[] fArr = this.content;
        int i = this._size;
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            } else {
                function2.invoke(Integer.valueOf(i), Float.valueOf(fArr[i]));
            }
        }
    }

    public final float get(int i) {
        if (i < 0 || i >= this._size) {
            RuntimeHelpersKt.throwIndexOutOfBoundsException("Index must be between 0 and size");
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
        float[] fArr = this.content;
        int i = this._size;
        int iHashCode = 0;
        for (int i2 = 0; i2 < i; i2++) {
            iHashCode += Float.hashCode(fArr[i2]) * 31;
        }
        return iHashCode;
    }

    public final int indexOfFirst(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (((Boolean) function1.invoke(Float.valueOf(fArr[i2]))).booleanValue()) {
                return i2;
            }
        }
        return -1;
    }

    public final int indexOfLast(Function1 function1) {
        float[] fArr = this.content;
        int i = this._size;
        do {
            i--;
            if (-1 >= i) {
                return -1;
            }
        } while (!((Boolean) function1.invoke(Float.valueOf(fArr[i]))).booleanValue());
        return i;
    }

    public final String joinToString(Function1 function1) {
        StringBuilder sb = new StringBuilder("");
        float[] fArr = this.content;
        int i = this._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            float f = fArr[i2];
            if (i2 != 0) {
                sb.append((CharSequence) ", ");
            }
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            sb.append((CharSequence) function1.invoke(Float.valueOf(f)));
            i2++;
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public final float last(Function1 function1) {
        float f;
        float[] fArr = this.content;
        int i = this._size;
        do {
            i--;
            if (-1 >= i) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m("FloatList contains no element matching the predicate.");
                return 0.0f;
            }
            f = fArr[i];
        } while (!((Boolean) function1.invoke(Float.valueOf(f))).booleanValue());
        return f;
    }

    public final boolean reversedAny(Function1 function1) {
        float[] fArr = this.content;
        for (int i = this._size - 1; -1 < i; i--) {
            if (((Boolean) function1.invoke(Float.valueOf(fArr[i]))).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return joinToString$default(this, null, "[", "]", 0, 25);
    }

    public final String joinToString(CharSequence charSequence) {
        return joinToString$default(this, charSequence, null, null, 0, 30);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2) {
        return joinToString$default(this, charSequence, charSequence2, null, 0, 28);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3) {
        return joinToString$default(this, charSequence, charSequence2, charSequence3, 0, 24);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i) {
        return joinToString$default(this, charSequence, charSequence2, charSequence3, i, 16);
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(charSequence2);
        float[] fArr = this.content;
        int i2 = this._size;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            float f = fArr[i3];
            if (i3 != 0) {
                sbM.append(charSequence);
            }
            if (i3 == i) {
                sbM.append(charSequence4);
                break;
            }
            sbM.append(f);
            i3++;
        }
        sbM.append(charSequence3);
        return sbM.toString();
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, CharSequence charSequence4, Function1 function1) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(charSequence2);
        float[] fArr = this.content;
        int i2 = this._size;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            float f = fArr[i3];
            if (i3 != 0) {
                sbM.append(charSequence);
            }
            if (i3 == i) {
                sbM.append(charSequence4);
                break;
            }
            sbM.append((CharSequence) function1.invoke(Float.valueOf(f)));
            i3++;
        }
        sbM.append(charSequence3);
        return sbM.toString();
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, int i, Function1 function1) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(charSequence2);
        float[] fArr = this.content;
        int i2 = this._size;
        int i3 = 0;
        while (true) {
            if (i3 >= i2) {
                break;
            }
            float f = fArr[i3];
            if (i3 != 0) {
                sbM.append(charSequence);
            }
            if (i3 == i) {
                sbM.append((CharSequence) "...");
                break;
            }
            sbM.append((CharSequence) function1.invoke(Float.valueOf(f)));
            i3++;
        }
        sbM.append(charSequence3);
        return sbM.toString();
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, CharSequence charSequence3, Function1 function1) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(charSequence2);
        float[] fArr = this.content;
        int i = this._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            float f = fArr[i2];
            if (i2 != 0) {
                sbM.append(charSequence);
            }
            if (i2 == -1) {
                sbM.append((CharSequence) "...");
                break;
            }
            sbM.append((CharSequence) function1.invoke(Float.valueOf(f)));
            i2++;
        }
        sbM.append(charSequence3);
        return sbM.toString();
    }

    public final String joinToString(CharSequence charSequence, CharSequence charSequence2, Function1 function1) {
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m(charSequence2);
        float[] fArr = this.content;
        int i = this._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            float f = fArr[i2];
            if (i2 != 0) {
                sbM.append(charSequence);
            }
            if (i2 == -1) {
                sbM.append((CharSequence) "...");
                break;
            }
            sbM.append((CharSequence) function1.invoke(Float.valueOf(f)));
            i2++;
        }
        sbM.append((CharSequence) "");
        return sbM.toString();
    }

    public final String joinToString(CharSequence charSequence, Function1 function1) {
        StringBuilder sb = new StringBuilder("");
        float[] fArr = this.content;
        int i = this._size;
        int i2 = 0;
        while (true) {
            if (i2 >= i) {
                break;
            }
            float f = fArr[i2];
            if (i2 != 0) {
                sb.append(charSequence);
            }
            if (i2 == -1) {
                sb.append((CharSequence) "...");
                break;
            }
            sb.append((CharSequence) function1.invoke(Float.valueOf(f)));
            i2++;
        }
        sb.append((CharSequence) "");
        return sb.toString();
    }

    public final String joinToString() {
        return joinToString$default(this, null, null, null, 0, 31);
    }
}
