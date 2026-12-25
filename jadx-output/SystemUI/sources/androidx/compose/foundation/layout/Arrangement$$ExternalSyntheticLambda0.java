package androidx.compose.foundation.layout;

import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class Arrangement$$ExternalSyntheticLambda0 implements Arrangement.SpacingAlignmentCalculator {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Alignment.Horizontal f$0;

    @Override // androidx.compose.foundation.layout.Arrangement.SpacingAlignmentCalculator
    public final int align(int i, LayoutDirection layoutDirection) {
        int i2 = this.$r8$classId;
        Alignment.Horizontal horizontal = this.f$0;
        switch (i2) {
            case 0:
                Arrangement arrangement = Arrangement.INSTANCE;
                break;
            case 1:
                Arrangement arrangement2 = Arrangement.INSTANCE;
                break;
        }
        return horizontal.align(0, i, layoutDirection);
    }
}
