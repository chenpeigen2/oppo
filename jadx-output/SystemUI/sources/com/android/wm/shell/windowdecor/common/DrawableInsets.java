package com.android.wm.shell.windowdecor.common;

import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DrawableInsets {
    private final int b;
    private final int l;
    private final int r;
    private final int t;

    public /* synthetic */ DrawableInsets(int i, int i2, int i3, int i4, DefaultConstructorMarker defaultConstructorMarker) {
        this((i4 & 1) != 0 ? 0 : i, (i4 & 2) != 0 ? 0 : i2, (i4 & 4) != 0 ? 0 : i3);
    }

    public static /* synthetic */ DrawableInsets copy$default(DrawableInsets drawableInsets, int i, int i2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            i = drawableInsets.l;
        }
        if ((i5 & 2) != 0) {
            i2 = drawableInsets.t;
        }
        if ((i5 & 4) != 0) {
            i3 = drawableInsets.r;
        }
        if ((i5 & 8) != 0) {
            i4 = drawableInsets.b;
        }
        return drawableInsets.copy(i, i2, i3, i4);
    }

    public final int component1() {
        return this.l;
    }

    public final int component2() {
        return this.t;
    }

    public final int component3() {
        return this.r;
    }

    public final int component4() {
        return this.b;
    }

    public final DrawableInsets copy(int i, int i2, int i3, int i4) {
        return new DrawableInsets(i, i2, i3, i4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DrawableInsets)) {
            return false;
        }
        DrawableInsets drawableInsets = (DrawableInsets) obj;
        return this.l == drawableInsets.l && this.t == drawableInsets.t && this.r == drawableInsets.r && this.b == drawableInsets.b;
    }

    public final int getB() {
        return this.b;
    }

    public final int getL() {
        return this.l;
    }

    public final int getR() {
        return this.r;
    }

    public final int getT() {
        return this.t;
    }

    public int hashCode() {
        return Integer.hashCode(this.b) + MonoSpline$$ExternalSyntheticOutline0.m(this.r, MonoSpline$$ExternalSyntheticOutline0.m(this.t, Integer.hashCode(this.l) * 31, 31), 31);
    }

    public String toString() {
        return TimerSpan$$ExternalSyntheticOutline0.m(this.r, this.b, ", b=", ")", FloatList$$ExternalSyntheticOutline0.m("DrawableInsets(l=", this.l, this.t, ", t=", ", r="));
    }

    public DrawableInsets(int i) {
        this(i, i, i, i);
    }

    public /* synthetic */ DrawableInsets(int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }

    public DrawableInsets(int i, int i2) {
        this(i2, i, i2, i);
    }

    public DrawableInsets(int i, int i2, int i3, int i4) {
        this.l = i;
        this.t = i2;
        this.r = i3;
        this.b = i4;
    }

    public DrawableInsets(int i, int i2, int i3) {
        this(i2, i, i3, i);
    }
}
