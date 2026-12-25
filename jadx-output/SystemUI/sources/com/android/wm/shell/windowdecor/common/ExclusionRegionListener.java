package com.android.wm.shell.windowdecor.common;

import android.graphics.Region;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface ExclusionRegionListener {
    void onExclusionRegionChanged(int i, Region region);

    void onExclusionRegionDismissed(int i);
}
