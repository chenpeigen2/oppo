package com.google.common.base;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.media3.common.Timeline$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.seedlingservice.utils.SeedlingMediaDataHandleUtils;
import kotlin.collections.EmptyList$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class Preconditions {
    public static String badPositionIndex(int i, int i2, String str) {
        if (i < 0) {
            return Strings.lenientFormat("%s (%s) must not be negative", str, Integer.valueOf(i));
        }
        if (i2 >= 0) {
            return Strings.lenientFormat("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i), Integer.valueOf(i2));
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "negative size: "));
        return null;
    }

    public static void checkArgument(int i, String str, boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat(str, Integer.valueOf(i)));
    }

    public static void checkElementIndex(int i, int i2) {
        String strLenientFormat;
        if (i < 0 || i >= i2) {
            if (i < 0) {
                strLenientFormat = Strings.lenientFormat("%s (%s) must not be negative", SeedlingMediaDataHandleUtils.PARAM_INDEX, Integer.valueOf(i));
            } else {
                if (i2 < 0) {
                    Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i2, "negative size: "));
                    return;
                }
                strLenientFormat = Strings.lenientFormat("%s (%s) must be less than size (%s)", SeedlingMediaDataHandleUtils.PARAM_INDEX, Integer.valueOf(i), Integer.valueOf(i2));
            }
            throw new IndexOutOfBoundsException(strLenientFormat);
        }
    }

    public static void checkPositionIndex(int i, int i2) {
        if (i < 0 || i > i2) {
            EmptyList$$ExternalSyntheticBUOutline0.m(badPositionIndex(i, i2, SeedlingMediaDataHandleUtils.PARAM_INDEX));
        }
    }

    public static void checkPositionIndexes(int i, int i2, int i3) {
        if (i < 0 || i2 < i || i2 > i3) {
            throw new IndexOutOfBoundsException((i < 0 || i > i3) ? badPositionIndex(i, i3, "start index") : (i2 < 0 || i2 > i3) ? badPositionIndex(i2, i3, "end index") : Strings.lenientFormat("end index (%s) must not be less than start index (%s)", Integer.valueOf(i2), Integer.valueOf(i)));
        }
    }

    public static void checkState(String str, long j, boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(Strings.lenientFormat(str, Long.valueOf(j)));
    }

    public static void checkArgument(boolean z, Object obj) {
        if (!z) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    public static void checkState(boolean z, Object obj) {
        if (!z) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    public static void checkArgument(boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1();
    }

    public static void checkState(boolean z) {
        if (z) {
            return;
        }
        Timeline$$ExternalSyntheticBUOutline0.m();
    }

    public static void checkArgument(String str, long j, boolean z) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat(str, Long.valueOf(j)));
    }

    public static void checkState(Object obj, boolean z, String str) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m$1(Strings.lenientFormat(str, obj));
    }

    public static void checkArgument(Object obj, boolean z, String str) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat(str, obj));
    }

    public static void checkArgument(boolean z, String str, Object obj, Object obj2) {
        if (z) {
            return;
        }
        Path$$ExternalSyntheticBUOutline0.m(Strings.lenientFormat(str, obj, obj2));
    }
}
