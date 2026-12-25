package com.android.systemui.util.animation;

import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class WidgetState {
    public float alpha;
    public boolean gone;
    public int height;
    public int measureHeight;
    public int measureWidth;
    public float scale;
    public int width;
    public float x;
    public float y;

    public /* synthetic */ WidgetState(int i) {
        this(0.0f, 0.0f, 0, 0, 0, 0, (i & 64) != 0 ? 1.0f : 0.0f, 1.0f, false);
    }

    public final WidgetState copy(float f, float f2, int i, int i2, int i3, int i4, float f3, float f4, boolean z) {
        return new WidgetState(f, f2, i, i2, i3, i4, f3, f4, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof WidgetState)) {
            return false;
        }
        WidgetState widgetState = (WidgetState) obj;
        return Float.compare(this.x, widgetState.x) == 0 && Float.compare(this.y, widgetState.y) == 0 && this.width == widgetState.width && this.height == widgetState.height && this.measureWidth == widgetState.measureWidth && this.measureHeight == widgetState.measureHeight && Float.compare(this.alpha, widgetState.alpha) == 0 && Float.compare(this.scale, widgetState.scale) == 0 && this.gone == widgetState.gone;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final boolean getGone() {
        return this.gone;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMeasureHeight() {
        return this.measureHeight;
    }

    public final int getMeasureWidth() {
        return this.measureWidth;
    }

    public final float getScale() {
        return this.scale;
    }

    public final int getWidth() {
        return this.width;
    }

    public final float getX() {
        return this.x;
    }

    public final float getY() {
        return this.y;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.gone) + ChangeSize$$ExternalSyntheticOutline0.m(this.scale, ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, MonoSpline$$ExternalSyntheticOutline0.m(this.measureHeight, MonoSpline$$ExternalSyntheticOutline0.m(this.measureWidth, MonoSpline$$ExternalSyntheticOutline0.m(this.height, MonoSpline$$ExternalSyntheticOutline0.m(this.width, ChangeSize$$ExternalSyntheticOutline0.m(this.y, Float.hashCode(this.x) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final void initFromLayout(View view) {
        boolean z = view.getVisibility() == 8;
        this.gone = z;
        if (z) {
            ConstraintLayout.LayoutParams layoutParams = (ConstraintLayout.LayoutParams) view.getLayoutParams();
            this.x = layoutParams.getConstraintWidget().getLeft();
            this.y = layoutParams.getConstraintWidget().getTop();
            this.width = layoutParams.getConstraintWidget().getWidth();
            int height = layoutParams.getConstraintWidget().getHeight();
            this.height = height;
            this.measureHeight = height;
            this.measureWidth = this.width;
            this.alpha = 0.0f;
            this.scale = 0.0f;
            return;
        }
        this.x = view.getLeft();
        this.y = view.getTop();
        this.width = view.getWidth();
        int height2 = view.getHeight();
        this.height = height2;
        this.measureWidth = this.width;
        this.measureHeight = height2;
        this.gone = view.getVisibility() == 8;
        this.alpha = view.getAlpha();
        this.scale = 1.0f;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setGone(boolean z) {
        this.gone = z;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMeasureHeight(int i) {
        this.measureHeight = i;
    }

    public final void setMeasureWidth(int i) {
        this.measureWidth = i;
    }

    public final void setScale(float f) {
        this.scale = f;
    }

    public final void setWidth(int i) {
        this.width = i;
    }

    public final void setX(float f) {
        this.x = f;
    }

    public final void setY(float f) {
        this.y = f;
    }

    public String toString() {
        float f = this.x;
        float f2 = this.y;
        int i = this.width;
        int i2 = this.height;
        int i3 = this.measureWidth;
        int i4 = this.measureHeight;
        float f3 = this.alpha;
        float f4 = this.scale;
        boolean z = this.gone;
        StringBuilder sbM = MonoSpline$$ExternalSyntheticOutline0.m("WidgetState(x=", f, ", y=", f2, ", width=");
        RectList$$ExternalSyntheticOutline0.m(i, i2, ", height=", ", measureWidth=", sbM);
        RectList$$ExternalSyntheticOutline0.m(i3, i4, ", measureHeight=", ", alpha=", sbM);
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sbM, f3, ", scale=", f4, ", gone=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sbM, z);
    }

    public WidgetState(float f, float f2, int i, int i2, int i3, int i4, float f3, float f4, boolean z) {
        this.x = f;
        this.y = f2;
        this.width = i;
        this.height = i2;
        this.measureWidth = i3;
        this.measureHeight = i4;
        this.alpha = f3;
        this.scale = f4;
        this.gone = z;
    }
}
