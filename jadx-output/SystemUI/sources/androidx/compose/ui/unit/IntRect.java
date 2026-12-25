package androidx.compose.ui.unit;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class IntRect {
    public static final Companion Companion = new Companion();
    private static final IntRect Zero = new IntRect(0, 0, 0, 0);
    public final int bottom;
    public final int left;
    public final int right;
    public final int top;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getZero$annotations() {
        }

        public final IntRect getZero() {
            return IntRect.Zero;
        }
    }

    public IntRect(int i, int i2, int i3, int i4) {
        this.left = i;
        this.top = i2;
        this.right = i3;
        this.bottom = i4;
    }

    public static /* synthetic */ void getBottom$annotations() {
    }

    public static /* synthetic */ void getHeight$annotations() {
    }

    public static /* synthetic */ void getLeft$annotations() {
    }

    public static /* synthetic */ void getRight$annotations() {
    }

    /* renamed from: getSize-YbymL2g$annotations, reason: not valid java name */
    public static /* synthetic */ void m4557getSizeYbymL2g$annotations() {
    }

    public static /* synthetic */ void getTop$annotations() {
    }

    public static /* synthetic */ void getWidth$annotations() {
    }

    /* renamed from: contains--gyyYBs, reason: not valid java name */
    public final boolean m4558containsgyyYBs(long j) {
        int i;
        int i2 = (int) (j >> 32);
        return i2 >= this.left && i2 < this.right && (i = (int) (j & 4294967295L)) >= this.top && i < this.bottom;
    }

    public final IntRect copy(int i, int i2, int i3, int i4) {
        return new IntRect(i, i2, i3, i4);
    }

    public final IntRect deflate(int i) {
        return inflate(-i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IntRect)) {
            return false;
        }
        IntRect intRect = (IntRect) obj;
        return this.left == intRect.left && this.top == intRect.top && this.right == intRect.right && this.bottom == intRect.bottom;
    }

    public final int getBottom() {
        return this.bottom;
    }

    /* renamed from: getBottomCenter-nOcc-ac, reason: not valid java name */
    public final long m4559getBottomCenternOccac() {
        return (((getWidth() / 2) + this.left) << 32) | (this.bottom & 4294967295L);
    }

    /* renamed from: getBottomLeft-nOcc-ac, reason: not valid java name */
    public final long m4560getBottomLeftnOccac() {
        return (this.left << 32) | (this.bottom & 4294967295L);
    }

    /* renamed from: getBottomRight-nOcc-ac, reason: not valid java name */
    public final long m4561getBottomRightnOccac() {
        return (this.right << 32) | (this.bottom & 4294967295L);
    }

    /* renamed from: getCenter-nOcc-ac, reason: not valid java name */
    public final long m4562getCenternOccac() {
        return (((getHeight() / 2) + this.top) & 4294967295L) | (((getWidth() / 2) + this.left) << 32);
    }

    /* renamed from: getCenterLeft-nOcc-ac, reason: not valid java name */
    public final long m4563getCenterLeftnOccac() {
        return (this.left << 32) | (((getHeight() / 2) + this.top) & 4294967295L);
    }

    /* renamed from: getCenterRight-nOcc-ac, reason: not valid java name */
    public final long m4564getCenterRightnOccac() {
        return (this.right << 32) | (((getHeight() / 2) + this.top) & 4294967295L);
    }

    public final int getHeight() {
        return this.bottom - this.top;
    }

    public final int getLeft() {
        return this.left;
    }

    public final int getMaxDimension() {
        return Math.max(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getMinDimension() {
        return Math.min(Math.abs(getWidth()), Math.abs(getHeight()));
    }

    public final int getRight() {
        return this.right;
    }

    /* renamed from: getSize-YbymL2g, reason: not valid java name */
    public final long m4565getSizeYbymL2g() {
        return (getWidth() << 32) | (getHeight() & 4294967295L);
    }

    public final int getTop() {
        return this.top;
    }

    /* renamed from: getTopCenter-nOcc-ac, reason: not valid java name */
    public final long m4566getTopCenternOccac() {
        return (((getWidth() / 2) + this.left) << 32) | (this.top & 4294967295L);
    }

    /* renamed from: getTopLeft-nOcc-ac, reason: not valid java name */
    public final long m4567getTopLeftnOccac() {
        return (this.left << 32) | (this.top & 4294967295L);
    }

    /* renamed from: getTopRight-nOcc-ac, reason: not valid java name */
    public final long m4568getTopRightnOccac() {
        return (this.right << 32) | (this.top & 4294967295L);
    }

    public final int getWidth() {
        return this.right - this.left;
    }

    public final int hashCode() {
        return Integer.hashCode(this.bottom) + MonoSpline$$ExternalSyntheticOutline0.m(this.right, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
    }

    public final IntRect inflate(int i) {
        return new IntRect(this.left - i, this.top - i, this.right + i, this.bottom + i);
    }

    public final IntRect intersect(IntRect intRect) {
        return new IntRect(Math.max(this.left, intRect.left), Math.max(this.top, intRect.top), Math.min(this.right, intRect.right), Math.min(this.bottom, intRect.bottom));
    }

    public final boolean overlaps(IntRect intRect) {
        return this.right > intRect.left && intRect.right > this.left && this.bottom > intRect.top && intRect.bottom > this.top;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("IntRect.fromLTRB(");
        sb.append(this.left);
        sb.append(", ");
        sb.append(this.top);
        sb.append(", ");
        sb.append(this.right);
        sb.append(", ");
        return FloatList$$ExternalSyntheticOutline0.m(sb, this.bottom, ')');
    }

    public final IntRect translate(int i, int i2) {
        return new IntRect(this.left + i, this.top + i2, this.right + i, this.bottom + i2);
    }

    /* renamed from: translate--gyyYBs, reason: not valid java name */
    public final IntRect m4569translategyyYBs(long j) {
        int i = (int) (j >> 32);
        int i2 = (int) (j & 4294967295L);
        return new IntRect(this.left + i, this.top + i2, this.right + i, this.bottom + i2);
    }
}
