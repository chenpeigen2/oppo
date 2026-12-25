package androidx.compose.material3;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.Density;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ListItemDefaults$$ExternalSyntheticLambda0 implements Alignment.Vertical {
    public /* synthetic */ Density f$0;

    @Override // androidx.compose.ui.Alignment.Vertical
    public final int align(int i, int i2) {
        return (i2 < this.f$0.mo233roundToPx0680j_4(ListItemKt.getInteractiveListVerticalAlignmentBreakpoint()) ? Alignment.Companion.getCenterVertically() : Alignment.Companion.getTop()).align(i, i2);
    }
}
