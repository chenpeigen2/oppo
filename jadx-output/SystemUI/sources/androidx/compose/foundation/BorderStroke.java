package androidx.compose.foundation;

import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BorderStroke {
    private final Brush brush;
    public final float width;

    public BorderStroke(float f, Brush brush) {
        this.width = f;
        this.brush = brush;
    }

    /* renamed from: copy-D5KLDUw, reason: not valid java name */
    public final BorderStroke m154copyD5KLDUw(float f, Brush brush) {
        return new BorderStroke(f, brush);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BorderStroke)) {
            return false;
        }
        BorderStroke borderStroke = (BorderStroke) obj;
        return Dp.m4515equalsimpl0(this.width, borderStroke.width) && Intrinsics.areEqual(this.brush, borderStroke.brush);
    }

    public final Brush getBrush() {
        return this.brush;
    }

    /* renamed from: getWidth-D9Ej5fM, reason: not valid java name */
    public final float m155getWidthD9Ej5fM() {
        return this.width;
    }

    public final int hashCode() {
        Dp.Companion companion = Dp.Companion;
        return this.brush.hashCode() + (Float.hashCode(this.width) * 31);
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("BorderStroke(width=");
        ClickableElement$$ExternalSyntheticOutline0.m(this.width, ", brush=", sb);
        sb.append(this.brush);
        sb.append(')');
        return sb.toString();
    }
}
