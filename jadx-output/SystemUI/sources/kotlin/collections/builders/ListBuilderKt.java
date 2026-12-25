package kotlin.collections.builders;

import java.util.Arrays;
import kotlin.collections.AbstractMutableList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ListBuilderKt {
    public static final String access$subarrayContentToString(Object[] objArr, int i, int i2, AbstractMutableList abstractMutableList) {
        StringBuilder sb = new StringBuilder((i2 * 3) + 2);
        sb.append("[");
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            Object obj = objArr[i + i3];
            if (obj == abstractMutableList) {
                sb.append("(this Collection)");
            } else {
                sb.append(obj);
            }
        }
        sb.append("]");
        return sb.toString();
    }

    public static final <E> E[] arrayOfUninitializedElements(int i) {
        if (i >= 0) {
            return (E[]) new Object[i];
        }
        Path$$ExternalSyntheticBUOutline0.m("capacity must be non-negative.");
        return null;
    }

    public static final <T> T[] copyOfUninitializedElements(T[] tArr, int i) {
        return (T[]) Arrays.copyOf(tArr, i);
    }

    public static final <E> void resetAt(E[] eArr, int i) {
        eArr[i] = null;
    }

    public static final <E> void resetRange(E[] eArr, int i, int i2) {
        while (i < i2) {
            resetAt(eArr, i);
            i++;
        }
    }
}
