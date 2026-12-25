package com.android.systemui;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.view.ContextThemeWrapper;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.settingslib.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DualToneHandler {
    public Color darkColor;
    public Color lightColor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Color {
        public final int background;
        public final int fill;
        public final int single;

        public Color(int i, int i2, int i3) {
            this.single = i;
            this.background = i2;
            this.fill = i3;
        }

        public final Color copy(int i, int i2, int i3) {
            return new Color(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Color)) {
                return false;
            }
            Color color = (Color) obj;
            return this.single == color.single && this.background == color.background && this.fill == color.fill;
        }

        public final int getBackground() {
            return this.background;
        }

        public final int getFill() {
            return this.fill;
        }

        public final int getSingle() {
            return this.single;
        }

        public final int hashCode() {
            return Integer.hashCode(this.fill) + MonoSpline$$ExternalSyntheticOutline0.m(this.background, Integer.hashCode(this.single) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.fill, ")", FloatList$$ExternalSyntheticOutline0.m("Color(single=", this.single, this.background, ", background=", ", fill="));
        }
    }

    public DualToneHandler(Context context) {
        setColorsFromContext(context);
    }

    public static int getColorForDarkIntensity(float f, int i, int i2) {
        return ((Integer) ArgbEvaluator.getInstance().evaluate(f, Integer.valueOf(i), Integer.valueOf(i2))).intValue();
    }

    public final int getBackgroundColor(float f) {
        Color color = this.lightColor;
        if (color == null) {
            color = null;
        }
        int background = color.getBackground();
        Color color2 = this.darkColor;
        return getColorForDarkIntensity(f, background, (color2 != null ? color2 : null).getBackground());
    }

    public final int getFillColor(float f) {
        Color color = this.lightColor;
        if (color == null) {
            color = null;
        }
        int fill = color.getFill();
        Color color2 = this.darkColor;
        return getColorForDarkIntensity(f, fill, (color2 != null ? color2 : null).getFill());
    }

    public final int getSingleColor(float f) {
        Color color = this.lightColor;
        if (color == null) {
            color = null;
        }
        int single = color.getSingle();
        Color color2 = this.darkColor;
        return getColorForDarkIntensity(f, single, (color2 != null ? color2 : null).getSingle());
    }

    public final void setColorsFromContext(Context context) {
        ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.darkIconTheme, context));
        ContextThemeWrapper contextThemeWrapper2 = new ContextThemeWrapper(context, Utils.getThemeAttr(R.attr.lightIconTheme, context));
        this.darkColor = new Color(Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper), Utils.getColorAttrDefaultColor(R.attr.iconBackgroundColor, 0, contextThemeWrapper), Utils.getColorAttrDefaultColor(R.attr.fillColor, 0, contextThemeWrapper));
        this.lightColor = new Color(Utils.getColorAttrDefaultColor(R.attr.singleToneColor, 0, contextThemeWrapper2), Utils.getColorAttrDefaultColor(R.attr.iconBackgroundColor, 0, contextThemeWrapper2), Utils.getColorAttrDefaultColor(R.attr.fillColor, 0, contextThemeWrapper2));
    }
}
