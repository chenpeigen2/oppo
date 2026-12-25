package androidx.compose.foundation.text.input.internal;

import java.util.Arrays;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class OpArray {
    /* renamed from: constructor-impl, reason: not valid java name */
    public static int[] m849constructorimpl(int i) {
        return new int[i * 3];
    }

    /* renamed from: copyOf-pSmdads, reason: not valid java name */
    public static final int[] m850copyOfpSmdads(int[] iArr, int i) {
        return Arrays.copyOf(iArr, i * 3);
    }

    /* renamed from: forEach-impl, reason: not valid java name */
    public static final void m851forEachimpl(int[] iArr, int i, boolean z, Function3 function3) {
        if (i < 0) {
            return;
        }
        if (!z) {
            for (int i2 = 0; i2 < i; i2++) {
                int i3 = i2 * 3;
                function3.invoke(Integer.valueOf(iArr[i3]), Integer.valueOf(iArr[i3 + 1]), Integer.valueOf(iArr[i3 + 2]));
            }
            return;
        }
        while (true) {
            i--;
            if (-1 >= i) {
                return;
            }
            int i4 = i * 3;
            function3.invoke(Integer.valueOf(iArr[i4]), Integer.valueOf(iArr[i4 + 1]), Integer.valueOf(iArr[i4 + 2]));
        }
    }
}
