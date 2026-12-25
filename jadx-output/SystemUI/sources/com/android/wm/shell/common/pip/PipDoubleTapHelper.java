package com.android.wm.shell.common.pip;

import android.annotation.NonNull;
import android.graphics.Rect;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class PipDoubleTapHelper {
    public static final int SIZE_SPEC_CUSTOM = 2;
    public static final int SIZE_SPEC_DEFAULT = 0;
    public static final int SIZE_SPEC_MAX = 1;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @Retention(RetentionPolicy.SOURCE)
    @interface PipSizeSpec {
    }

    private PipDoubleTapHelper() {
    }

    private static int getMaxOrDefaultPipSizeSpec(@NonNull PipBoundsState pipBoundsState) {
        return pipBoundsState.getBounds().width() > (pipBoundsState.getMaxSize().x + pipBoundsState.getMinSize().x) / 2 ? 0 : 1;
    }

    public static int nextSizeSpec(@NonNull PipBoundsState pipBoundsState, @NonNull Rect rect) {
        boolean z = pipBoundsState.getBounds().width() == pipBoundsState.getMaxSize().x && pipBoundsState.getBounds().height() == pipBoundsState.getMaxSize().y;
        boolean z2 = pipBoundsState.getBounds().width() == pipBoundsState.getNormalBounds().width() && pipBoundsState.getBounds().height() == pipBoundsState.getNormalBounds().height();
        if (z2 && rect.width() == pipBoundsState.getNormalBounds().width() && rect.height() == pipBoundsState.getNormalBounds().height()) {
            return 1;
        }
        if (z && rect.width() == pipBoundsState.getMaxSize().x && rect.height() == pipBoundsState.getMaxSize().y) {
            return 0;
        }
        if (z2 || z) {
            return 2;
        }
        return getMaxOrDefaultPipSizeSpec(pipBoundsState);
    }
}
