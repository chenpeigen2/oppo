package androidx.compose.foundation.text;

import androidx.compose.ui.graphics.AndroidPath;
import androidx.compose.ui.graphics.Outline;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class TextLinkScope$shapeForRange$1$1 implements Shape {
    public /* synthetic */ AndroidPath $it;

    @Override // androidx.compose.ui.graphics.Shape
    /* renamed from: createOutline-Pq9zytI */
    public final Outline mo170createOutlinePq9zytI(long j, LayoutDirection layoutDirection, Density density) {
        return new Outline.Generic(this.$it);
    }
}
