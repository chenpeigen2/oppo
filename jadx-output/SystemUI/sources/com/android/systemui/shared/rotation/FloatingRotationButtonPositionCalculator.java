package com.android.systemui.shared.rotation;

import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class FloatingRotationButtonPositionCalculator {
    public int defaultMargin;
    public int taskbarMarginBottom;
    public int taskbarMarginLeft;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class Position {
        public final int gravity;
        public final int translationX;
        public final int translationY;

        public Position(int i, int i2, int i3) {
            this.gravity = i;
            this.translationX = i2;
            this.translationY = i3;
        }

        public final Position copy(int i, int i2, int i3) {
            return new Position(i, i2, i3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Position)) {
                return false;
            }
            Position position = (Position) obj;
            return this.gravity == position.gravity && this.translationX == position.translationX && this.translationY == position.translationY;
        }

        public final int getGravity() {
            return this.gravity;
        }

        public final int getTranslationX() {
            return this.translationX;
        }

        public final int getTranslationY() {
            return this.translationY;
        }

        public final int hashCode() {
            return Integer.hashCode(this.translationY) + MonoSpline$$ExternalSyntheticOutline0.m(this.translationX, Integer.hashCode(this.gravity) * 31, 31);
        }

        public String toString() {
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.translationY, ")", FloatList$$ExternalSyntheticOutline0.m("Position(gravity=", this.gravity, this.translationX, ", translationX=", ", translationY="));
        }
    }

    public final Position calculatePosition(int i, boolean z, boolean z2) {
        int i2 = this.defaultMargin;
        boolean z3 = (i == 0 || i == 1) && z && !z2;
        int i3 = z3 ? this.taskbarMarginLeft : i2;
        if (z3) {
            i2 = this.taskbarMarginBottom;
        }
        return new Position(83, i3, -i2);
    }
}
