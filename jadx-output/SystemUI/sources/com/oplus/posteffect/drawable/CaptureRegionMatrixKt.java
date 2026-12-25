package com.oplus.posteffect.drawable;

import android.graphics.Matrix;
import android.graphics.Rect;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class CaptureRegionMatrixKt {
    public static final void postTranslateCaptureOrigin(Matrix matrix, Rect rect) {
        if (rect.isEmpty()) {
            return;
        }
        matrix.postTranslate(rect.left, rect.top);
    }

    public static final void postTranslateToDrawable(Matrix matrix, Rect rect, int i, int i2) {
        matrix.postTranslate(-(rect.left + i), -(rect.top + i2));
    }
}
