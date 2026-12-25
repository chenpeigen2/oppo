package com.oplus.systemui.keyguard.clockstyle;

import android.graphics.Bitmap;
import android.graphics.Rect;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PreviewBitmapManager {
    public static final PreviewBitmapManager INSTANCE = new PreviewBitmapManager();
    private static final String TAG = "PreviewBitmapManager";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ColorMetrics {
        public final int brightness;
        public final int dominantColor;

        public ColorMetrics(int i, int i2) {
            this.brightness = i;
            this.dominantColor = i2;
        }

        public final ColorMetrics copy(int i, int i2) {
            return new ColorMetrics(i, i2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ColorMetrics)) {
                return false;
            }
            ColorMetrics colorMetrics = (ColorMetrics) obj;
            return this.brightness == colorMetrics.brightness && this.dominantColor == colorMetrics.dominantColor;
        }

        public final int getBrightness() {
            return this.brightness;
        }

        public final int getDominantColor() {
            return this.dominantColor;
        }

        public final int hashCode() {
            return Integer.hashCode(this.dominantColor) + (Integer.hashCode(this.brightness) * 31);
        }

        public String toString() {
            return MutableVectorKt$$ExternalSyntheticOutline0.m("ColorMetrics(brightness=", this.brightness, this.dominantColor, ", dominantColor=", ")");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SamplingBounds {
        public final int bottom;
        public final int left;
        public final int right;
        public final int top;

        public SamplingBounds(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        public final SamplingBounds copy(int i, int i2, int i3, int i4) {
            return new SamplingBounds(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof SamplingBounds)) {
                return false;
            }
            SamplingBounds samplingBounds = (SamplingBounds) obj;
            return this.left == samplingBounds.left && this.top == samplingBounds.top && this.right == samplingBounds.right && this.bottom == samplingBounds.bottom;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final int hashCode() {
            return Integer.hashCode(this.bottom) + MonoSpline$$ExternalSyntheticOutline0.m(this.right, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
        }

        public String toString() {
            return TimerSpan$$ExternalSyntheticOutline0.m(this.right, this.bottom, ", bottom=", ")", FloatList$$ExternalSyntheticOutline0.m("SamplingBounds(left=", this.left, this.top, ", top=", ", right="));
        }
    }

    public static SamplingBounds computeSamplingBounds(Bitmap bitmap, Rect rect) {
        int i;
        int width = bitmap.getWidth();
        int height = bitmap.getHeight();
        int i2 = 0;
        if (rect == null) {
            i = 0;
        } else {
            int i3 = rect.left;
            if (i3 < 0) {
                i3 = 0;
            } else if (i3 > width) {
                i3 = width;
            }
            i = rect.top;
            if (i < 0) {
                i = 0;
            } else if (i > height) {
                i = height;
            }
            int i4 = rect.right;
            if (i4 < 0) {
                width = 0;
            } else if (i4 <= width) {
                width = i4;
            }
            int i5 = rect.bottom;
            if (i5 < 0) {
                height = 0;
            } else if (i5 <= height) {
                height = i5;
            }
            i2 = i3;
        }
        if (i2 >= width || i >= height) {
            return null;
        }
        return new SamplingBounds(i2, i, width, height);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x022d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.keyguard.clockstyle.PreviewBitmapManager.ColorMetrics calculateBrightnessAndDominantColor(android.graphics.Bitmap r22, android.graphics.Rect r23, kotlin.jvm.functions.Function0 r24) {
        /*
            Method dump skipped, instructions count: 565
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clockstyle.PreviewBitmapManager.calculateBrightnessAndDominantColor(android.graphics.Bitmap, android.graphics.Rect, kotlin.jvm.functions.Function0):com.oplus.systemui.keyguard.clockstyle.PreviewBitmapManager$ColorMetrics");
    }
}
