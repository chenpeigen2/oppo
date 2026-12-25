package com.android.systemui.display.shared.model;

import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DisplayRotationKt {
    public static final boolean isDefaultOrientation(DisplayRotation displayRotation) {
        return displayRotation == DisplayRotation.ROTATION_0 || displayRotation == DisplayRotation.ROTATION_180;
    }

    public static final DisplayRotation toDisplayRotation(int i) {
        if (i == 0) {
            return DisplayRotation.ROTATION_0;
        }
        if (i == 1) {
            return DisplayRotation.ROTATION_90;
        }
        if (i == 2) {
            return DisplayRotation.ROTATION_180;
        }
        if (i == 3) {
            return DisplayRotation.ROTATION_270;
        }
        Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "Invalid DisplayRotation value: "));
        return null;
    }

    public static final int toRotation(DisplayRotation displayRotation) {
        int iOrdinal = displayRotation.ordinal();
        if (iOrdinal == 0) {
            return 0;
        }
        int i = 1;
        if (iOrdinal != 1) {
            i = 2;
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    return 3;
                }
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return 0;
            }
        }
        return i;
    }
}
