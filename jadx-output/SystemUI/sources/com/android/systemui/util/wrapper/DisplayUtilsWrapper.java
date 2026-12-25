package com.android.systemui.util.wrapper;

import android.util.DisplayUtils;
import android.view.Display;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DisplayUtilsWrapper {
    public final Display.Mode getMaximumResolutionDisplayMode(Display.Mode[] modeArr) {
        return DisplayUtils.getMaximumResolutionDisplayMode(modeArr);
    }
}
