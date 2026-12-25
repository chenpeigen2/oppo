package com.android.wm.shell.windowdecor.extension;

import android.view.InsetsSource;
import android.view.InsetsState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class InsetsStateKt {
    public static final boolean isVisible(InsetsState insetsState, int i) {
        int iSourceSize = insetsState.sourceSize();
        for (int i2 = 0; i2 < iSourceSize; i2++) {
            InsetsSource insetsSourceSourceAt = insetsState.sourceAt(i2);
            if (insetsSourceSourceAt.getType() == i) {
                return insetsSourceSourceAt.isVisible();
            }
        }
        return false;
    }
}
