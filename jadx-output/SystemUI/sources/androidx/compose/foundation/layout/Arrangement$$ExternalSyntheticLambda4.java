package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Arrangement$$ExternalSyntheticLambda4 implements Arrangement.SpacingAlignmentCalculator {
    @Override // androidx.compose.foundation.layout.Arrangement.SpacingAlignmentCalculator
    public final int align(int i, LayoutDirection layoutDirection) {
        Arrangement arrangement = Arrangement.INSTANCE;
        return Alignment.Companion.getStart().align(0, i, layoutDirection);
    }
}
