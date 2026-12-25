package com.coui.appcompat.passworddial;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.coui.appcompat.passworddial.COUIPasswordDial;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class MediumFoldHorizontalAlignOffsets {
    public static final Companion Companion = new Companion();
    public final int centerOffsetPx;
    public final int leftOffsetPx;
    public final int rightOffsetPx;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final MediumFoldHorizontalAlignOffsets fromHostWidth(int i) {
            float f = i;
            float f2 = f / 2.0f;
            return new MediumFoldHorizontalAlignOffsets((int) ((f / 3.0f) - f2), 0, (int) (((f * 2.0f) / 3.0f) - f2));
        }
    }

    public MediumFoldHorizontalAlignOffsets(int i, int i2, int i3) {
        this.leftOffsetPx = i;
        this.centerOffsetPx = i2;
        this.rightOffsetPx = i3;
    }

    public static final MediumFoldHorizontalAlignOffsets fromHostWidth(int i) {
        return Companion.fromHostWidth(i);
    }

    public final MediumFoldHorizontalAlignOffsets copy(int i, int i2, int i3) {
        return new MediumFoldHorizontalAlignOffsets(i, i2, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MediumFoldHorizontalAlignOffsets)) {
            return false;
        }
        MediumFoldHorizontalAlignOffsets mediumFoldHorizontalAlignOffsets = (MediumFoldHorizontalAlignOffsets) obj;
        return this.leftOffsetPx == mediumFoldHorizontalAlignOffsets.leftOffsetPx && this.centerOffsetPx == mediumFoldHorizontalAlignOffsets.centerOffsetPx && this.rightOffsetPx == mediumFoldHorizontalAlignOffsets.rightOffsetPx;
    }

    public final int getCenterOffsetPx() {
        return this.centerOffsetPx;
    }

    public final int getLeftOffsetPx() {
        return this.leftOffsetPx;
    }

    public final int getRightOffsetPx() {
        return this.rightOffsetPx;
    }

    public final int hashCode() {
        return Integer.hashCode(this.rightOffsetPx) + MonoSpline$$ExternalSyntheticOutline0.m(this.centerOffsetPx, Integer.hashCode(this.leftOffsetPx) * 31, 31);
    }

    public final int resolveOffsetPx(COUIPasswordDial.MediumFoldHorizontalAlign mediumFoldHorizontalAlign) {
        int iOrdinal = mediumFoldHorizontalAlign.ordinal();
        if (iOrdinal == 0) {
            return this.leftOffsetPx;
        }
        if (iOrdinal == 1) {
            return this.centerOffsetPx;
        }
        if (iOrdinal == 2) {
            return this.rightOffsetPx;
        }
        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
        return 0;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("MediumFoldHorizontalAlignOffsets(leftOffsetPx=");
        sb.append(this.leftOffsetPx);
        sb.append(", centerOffsetPx=");
        sb.append(this.centerOffsetPx);
        sb.append(", rightOffsetPx=");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.rightOffsetPx, ')');
    }
}
