package com.oplus.systemui.volume.utils;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class OplusVolumeExKt {
    public static final boolean setVisOrGone(View view, boolean z) {
        if ((view.getVisibility() == 0) == z) {
            return false;
        }
        view.setVisibility(z ? 0 : 8);
        return true;
    }
}
