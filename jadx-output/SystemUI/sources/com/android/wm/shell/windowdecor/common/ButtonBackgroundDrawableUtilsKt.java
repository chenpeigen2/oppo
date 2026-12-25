package com.android.wm.shell.windowdecor.common;

import android.R;
import android.content.res.ColorStateList;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.RoundRectShape;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ButtonBackgroundDrawableUtilsKt {
    public static final Drawable createBackgroundDrawable(int i, float[] fArr, DrawableInsets drawableInsets) {
        ShapeDrawable shapeDrawable = new ShapeDrawable();
        shapeDrawable.setShape(new RoundRectShape(fArr, null, null));
        shapeDrawable.setTintList(new ColorStateList(new int[][]{new int[]{R.attr.state_hovered}, new int[]{R.attr.state_pressed}}, new int[]{replaceColorAlpha(i, 28), replaceColorAlpha(i, 38)}));
        LayerDrawable layerDrawable = new LayerDrawable(new ShapeDrawable[]{shapeDrawable});
        if (layerDrawable.getNumberOfLayers() == 1) {
            layerDrawable.setLayerInset(0, drawableInsets.getL(), drawableInsets.getT(), drawableInsets.getR(), drawableInsets.getB());
            return layerDrawable;
        }
        Path$$ExternalSyntheticBUOutline0.m("Must only contain one layer");
        return null;
    }

    public static final int replaceColorAlpha(int i, int i2) {
        return Color.argb(i2, Color.red(i), Color.green(i), Color.blue(i));
    }

    public static final Drawable createBackgroundDrawable(int i, int i2, DrawableInsets drawableInsets) {
        float[] fArr = new float[8];
        for (int i3 = 0; i3 < 8; i3++) {
            fArr[i3] = i2;
        }
        return createBackgroundDrawable(i, fArr, drawableInsets);
    }
}
