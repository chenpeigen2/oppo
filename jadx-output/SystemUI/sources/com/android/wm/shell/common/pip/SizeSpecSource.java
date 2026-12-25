package com.android.wm.shell.common.pip;

import android.util.Size;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface SizeSpecSource {
    default void dump(PrintWriter printWriter, String str) {
    }

    Size getDefaultSize(float f);

    Size getMaxSize(float f);

    Size getMinSize(float f);

    default int getOverrideMinEdgeSize() {
        Size overrideMinSize = getOverrideMinSize();
        if (overrideMinSize == null) {
            return 0;
        }
        return Math.min(overrideMinSize.getWidth(), overrideMinSize.getHeight());
    }

    Size getOverrideMinSize();

    Size getSizeForAspectRatio(Size size, float f);

    default void onConfigurationChanged() {
    }

    void setOverrideMinSize(Size size);
}
