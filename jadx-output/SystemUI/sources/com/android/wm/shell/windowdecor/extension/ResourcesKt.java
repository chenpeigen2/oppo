package com.android.wm.shell.windowdecor.extension;

import android.content.res.Resources;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ResourcesKt {
    public static final float getDimension(Resources resources, int i, float f) {
        return i == 0 ? f : resources.getDimension(i);
    }

    public static final int getDimensionPixelSize(Resources resources, int i, int i2) {
        return i == 0 ? i2 : resources.getDimensionPixelSize(i);
    }
}
