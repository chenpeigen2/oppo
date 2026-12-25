package com.android.systemui.shared.shadow;

import android.graphics.Canvas;
import android.graphics.Color;
import android.widget.TextView;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.mechanics.haptics.SegmentHaptics$SpringTension$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DoubleShadowTextHelper {
    public static final DoubleShadowTextHelper INSTANCE = new DoubleShadowTextHelper();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ShadowInfo {
        public final float alpha;
        public final float blur;
        public final float offsetX;
        public final float offsetY;

        public ShadowInfo(float f, float f2, float f3, float f4) {
            this.blur = f;
            this.offsetX = f2;
            this.offsetY = f3;
            this.alpha = f4;
        }

        public final ShadowInfo copy(float f, float f2, float f3, float f4) {
            return new ShadowInfo(f, f2, f3, f4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShadowInfo)) {
                return false;
            }
            ShadowInfo shadowInfo = (ShadowInfo) obj;
            return Float.compare(this.blur, shadowInfo.blur) == 0 && Float.compare(this.offsetX, shadowInfo.offsetX) == 0 && Float.compare(this.offsetY, shadowInfo.offsetY) == 0 && Float.compare(this.alpha, shadowInfo.alpha) == 0;
        }

        public final float getAlpha() {
            return this.alpha;
        }

        public final float getBlur() {
            return this.blur;
        }

        public final float getOffsetX() {
            return this.offsetX;
        }

        public final float getOffsetY() {
            return this.offsetY;
        }

        public final int hashCode() {
            return Float.hashCode(this.alpha) + ChangeSize$$ExternalSyntheticOutline0.m(this.offsetY, ChangeSize$$ExternalSyntheticOutline0.m(this.offsetX, Float.hashCode(this.blur) * 31, 31), 31);
        }

        public String toString() {
            return SegmentHaptics$SpringTension$$ExternalSyntheticOutline0.m(MonoSpline$$ExternalSyntheticOutline0.m("ShadowInfo(blur=", this.blur, ", offsetX=", this.offsetX, ", offsetY="), this.offsetY, ", alpha=", this.alpha, ")");
        }
    }

    public final void applyShadows(ShadowInfo shadowInfo, ShadowInfo shadowInfo2, TextView textView, Canvas canvas, Function0 function0) {
        textView.getPaint().setShadowLayer(shadowInfo2.getBlur(), shadowInfo2.getOffsetX(), shadowInfo2.getOffsetY(), Color.argb(shadowInfo2.getAlpha(), 0.0f, 0.0f, 0.0f));
        function0.invoke();
        canvas.save();
        canvas.clipRect(textView.getScrollX(), textView.getExtendedPaddingTop() + textView.getScrollY(), textView.getWidth() + textView.getScrollX(), textView.getHeight() + textView.getScrollY());
        textView.getPaint().setShadowLayer(shadowInfo.getBlur(), shadowInfo.getOffsetX(), shadowInfo.getOffsetY(), Color.argb(shadowInfo.getAlpha(), 0.0f, 0.0f, 0.0f));
        function0.invoke();
        canvas.restore();
    }
}
