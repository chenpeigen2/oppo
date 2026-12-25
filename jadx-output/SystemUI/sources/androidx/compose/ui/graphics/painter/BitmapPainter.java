package androidx.compose.ui.graphics.painter;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.FilterQuality;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.IntSizeKt;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BitmapPainter extends Painter {
    public float alpha;
    private ColorFilter colorFilter;
    public int filterQuality;
    private final ImageBitmap image;
    public final long size;
    public final long srcOffset;
    public final long srcSize;

    public BitmapPainter(ImageBitmap imageBitmap, long j, long j2) {
        int i;
        int i2;
        this.image = imageBitmap;
        this.srcOffset = j;
        this.srcSize = j2;
        this.filterQuality = FilterQuality.Companion.m3056getLowfv9h1I();
        if (((int) (j >> 32)) < 0 || ((int) (j & 4294967295L)) < 0 || (i = (int) (j2 >> 32)) < 0 || (i2 = (int) (j2 & 4294967295L)) < 0 || i > imageBitmap.getWidth() || i2 > imageBitmap.getHeight()) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            throw null;
        }
        this.size = j2;
        this.alpha = 1.0f;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public final boolean applyAlpha(float f) {
        this.alpha = f;
        return true;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public boolean applyColorFilter(ColorFilter colorFilter) {
        this.colorFilter = colorFilter;
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BitmapPainter)) {
            return false;
        }
        BitmapPainter bitmapPainter = (BitmapPainter) obj;
        return Intrinsics.areEqual(this.image, bitmapPainter.image) && IntOffset.m4549equalsimpl0(this.srcOffset, bitmapPainter.srcOffset) && IntSize.m4575equalsimpl0(this.srcSize, bitmapPainter.srcSize) && this.filterQuality == bitmapPainter.filterQuality;
    }

    /* renamed from: getFilterQuality-f-v9h1I$ui_graphics, reason: not valid java name */
    public final int m3296getFilterQualityfv9h1I$ui_graphics() {
        return this.filterQuality;
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    /* renamed from: getIntrinsicSize-NH-jbRc, reason: not valid java name */
    public long mo3297getIntrinsicSizeNHjbRc() {
        return IntSizeKt.m4581toSizeozmzZPI(this.size);
    }

    public final int hashCode() {
        return Integer.hashCode(this.filterQuality) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(this.image.hashCode() * 31, 31, this.srcOffset), 31, this.srcSize);
    }

    @Override // androidx.compose.ui.graphics.painter.Painter
    public void onDraw(DrawScope drawScope) {
        DrawScope.m3246drawImageAZ2fEMs$default(drawScope, this.image, this.srcOffset, this.srcSize, 0L, (Math.round(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() >> 32))) << 32) | (Math.round(Float.intBitsToFloat((int) (drawScope.mo3230getSizeNHjbRc() & 4294967295L))) & 4294967295L), this.alpha, null, this.colorFilter, 0, this.filterQuality, 328);
    }

    /* renamed from: setFilterQuality-vDHp3xo$ui_graphics, reason: not valid java name */
    public final void m3298setFilterQualityvDHp3xo$ui_graphics(int i) {
        this.filterQuality = i;
    }

    public String toString() {
        return "BitmapPainter(image=" + this.image + ", srcOffset=" + ((Object) IntOffset.m4552toStringimpl(this.srcOffset)) + ", srcSize=" + ((Object) IntSize.m4576toStringimpl(this.srcSize)) + ", filterQuality=" + ((Object) FilterQuality.m3054toStringimpl(this.filterQuality)) + ')';
    }

    public BitmapPainter(ImageBitmap imageBitmap) {
        this(imageBitmap, IntOffset.Companion.m4554getZeronOccac(), (imageBitmap.getWidth() << 32) | (imageBitmap.getHeight() & 4294967295L));
    }
}
