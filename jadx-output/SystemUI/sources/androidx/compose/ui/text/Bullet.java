package androidx.compose.ui.text;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.graphics.drawscope.Fill;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.unit.TextUnit;
import androidx.compose.ui.unit.TextUnitKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Bullet implements AnnotatedString.Annotation {
    private static final Bullet Default;
    public static final long DefaultPadding;
    public static final long DefaultSize;
    public final float alpha;
    private final Brush brush;
    private final DrawStyle drawStyle;
    public final long height;
    public final long padding;
    private final Shape shape;
    public final long width;
    public static final Companion Companion = new Companion();
    public static final long DefaultIndentation = TextUnitKt.pack(1.0f, 8589934592L);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final Bullet getDefault() {
            return Bullet.Default;
        }

        /* renamed from: getDefaultIndentation-XSAIIZE, reason: not valid java name */
        public final long m4127getDefaultIndentationXSAIIZE() {
            return Bullet.DefaultIndentation;
        }

        /* renamed from: getDefaultPadding-XSAIIZE, reason: not valid java name */
        public final long m4128getDefaultPaddingXSAIIZE() {
            return Bullet.DefaultPadding;
        }

        /* renamed from: getDefaultSize-XSAIIZE, reason: not valid java name */
        public final long m4129getDefaultSizeXSAIIZE() {
            return Bullet.DefaultSize;
        }
    }

    static {
        long jPack = TextUnitKt.pack(0.25f, 8589934592L);
        DefaultSize = jPack;
        long jPack2 = TextUnitKt.pack(0.25f, 8589934592L);
        DefaultPadding = jPack2;
        Default = new Bullet(CircleShape.INSTANCE, jPack, jPack, jPack2, null, Float.NaN, Fill.INSTANCE);
    }

    public Bullet(Shape shape, long j, long j2, long j3, Brush brush, float f, DrawStyle drawStyle) {
        this.shape = shape;
        this.width = j;
        this.height = j2;
        this.padding = j3;
        this.brush = brush;
        this.alpha = f;
        this.drawStyle = drawStyle;
    }

    /* renamed from: copy-w_4Rhrw, reason: not valid java name */
    public final Bullet m4123copyw_4Rhrw(Shape shape, long j, long j2, long j3, Brush brush, float f, DrawStyle drawStyle) {
        return new Bullet(shape, j, j2, j3, brush, f, drawStyle);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && (obj instanceof Bullet)) {
            Bullet bullet = (Bullet) obj;
            return Intrinsics.areEqual(this.shape, bullet.shape) && TextUnit.m4583equalsimpl0(this.width, bullet.width) && TextUnit.m4583equalsimpl0(this.height, bullet.height) && TextUnit.m4583equalsimpl0(this.padding, bullet.padding) && Intrinsics.areEqual(this.brush, bullet.brush) && this.alpha == bullet.alpha && Intrinsics.areEqual(this.drawStyle, bullet.drawStyle);
        }
        return false;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final Brush getBrush() {
        return this.brush;
    }

    public final DrawStyle getDrawStyle() {
        return this.drawStyle;
    }

    /* renamed from: getHeight-XSAIIZE, reason: not valid java name */
    public final long m4124getHeightXSAIIZE() {
        return this.height;
    }

    /* renamed from: getPadding-XSAIIZE, reason: not valid java name */
    public final long m4125getPaddingXSAIIZE() {
        return this.padding;
    }

    public final Shape getShape() {
        return this.shape;
    }

    /* renamed from: getWidth-XSAIIZE, reason: not valid java name */
    public final long m4126getWidthXSAIIZE() {
        return this.width;
    }

    public final int hashCode() {
        int iHashCode = this.shape.hashCode() * 31;
        TextUnit.Companion companion = TextUnit.Companion;
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(iHashCode, 31, this.width), 31, this.height), 31, this.padding);
        Brush brush = this.brush;
        return this.drawStyle.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m(this.alpha, (iM + (brush != null ? brush.hashCode() : 0)) * 31, 31);
    }

    public String toString() {
        return "Bullet(shape=" + this.shape + ", size=(" + ((Object) TextUnit.m4587toStringimpl(this.width)) + ", " + ((Object) TextUnit.m4587toStringimpl(this.height)) + "), padding=" + ((Object) TextUnit.m4587toStringimpl(this.padding)) + ", brush=" + this.brush + ", alpha=" + this.alpha + ", drawStyle=" + this.drawStyle + ')';
    }
}
