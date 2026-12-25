package com.coui.appcompat.button;

import android.graphics.Matrix;
import android.graphics.RadialGradient;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class PopupGradientBackgroundHelper {
    public static final int[] LIGHT_COLOR_STOPS = {-16777216, -16776183, -16774895, -16772573, -16767931, -16764577, -16761224, -16754518};
    public static final float[] LIGHT_RADIAL_STOPS = {0.040197f, 0.12349f, 0.20679f, 0.37339f, 0.70658f, 0.77993f, 0.85329f, 22698.0f};
    public static final float[] DARK_RADIAL_STOPS = {0.040197f, 1.0f};
    public static final int[] DARK_COLOR_STOPS = {-1511681, -2759681};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class GradientParams {
        public int[] colors;
        public boolean dark;
        public int[] disabledColors;
        public int[] enabledColors;
        public RadialGradient gradient;
        public int height;
        public Matrix localMatrix;
        public int width;
    }
}
