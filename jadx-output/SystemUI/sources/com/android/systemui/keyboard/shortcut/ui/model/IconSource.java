package com.android.systemui.keyboard.shortcut.ui.model;

import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import com.android.compose.ui.graphics.painter.DrawablePainter;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class IconSource {
    private final ImageVector imageVector;
    private final Painter painter;

    public /* synthetic */ IconSource(ImageVector imageVector, DrawablePainter drawablePainter, int i) {
        this((i & 1) != 0 ? null : imageVector, (i & 2) != 0 ? null : drawablePainter);
    }

    public final ImageVector component1() {
        return this.imageVector;
    }

    public final Painter component2() {
        return this.painter;
    }

    public final IconSource copy(ImageVector imageVector, Painter painter) {
        return new IconSource(imageVector, painter);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IconSource)) {
            return false;
        }
        IconSource iconSource = (IconSource) obj;
        return Intrinsics.areEqual(this.imageVector, iconSource.imageVector) && Intrinsics.areEqual(this.painter, iconSource.painter);
    }

    public final ImageVector getImageVector() {
        return this.imageVector;
    }

    public final Painter getPainter() {
        return this.painter;
    }

    public final int hashCode() {
        ImageVector imageVector = this.imageVector;
        int iHashCode = (imageVector == null ? 0 : imageVector.hashCode()) * 31;
        Painter painter = this.painter;
        return iHashCode + (painter != null ? painter.hashCode() : 0);
    }

    public String toString() {
        return "IconSource(imageVector=" + this.imageVector + ", painter=" + this.painter + ")";
    }

    public IconSource(ImageVector imageVector, Painter painter) {
        this.imageVector = imageVector;
        this.painter = painter;
    }
}
