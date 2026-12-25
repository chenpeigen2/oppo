package androidx.compose.foundation.layout;

import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class WindowInsetsSizeKt$$ExternalSyntheticLambda0 implements WindowInsetsWidthCalculator, WindowInsetsHeightCalculator {
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.compose.foundation.layout.WindowInsetsWidthCalculator
    public int calculate(WindowInsets windowInsets, LayoutDirection layoutDirection, Density density) {
        switch (this.$r8$classId) {
            case 0:
                if (layoutDirection != LayoutDirection.Ltr) {
                    break;
                } else {
                    break;
                }
            default:
                if (layoutDirection != LayoutDirection.Rtl) {
                    break;
                } else {
                    break;
                }
        }
        return windowInsets.getRight(density, layoutDirection);
    }

    @Override // androidx.compose.foundation.layout.WindowInsetsHeightCalculator
    public int calculate(WindowInsets windowInsets, Density density) {
        switch (this.$r8$classId) {
            case 2:
                return windowInsets.getTop(density);
            default:
                return windowInsets.getBottom(density);
        }
    }
}
