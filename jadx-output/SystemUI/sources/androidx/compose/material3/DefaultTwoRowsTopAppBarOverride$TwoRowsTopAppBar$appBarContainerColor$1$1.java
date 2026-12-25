package androidx.compose.material3;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultTwoRowsTopAppBarOverride$TwoRowsTopAppBar$appBarContainerColor$1$1 implements Function0 {
    public /* synthetic */ Function0 $colorTransitionFraction;
    public /* synthetic */ TwoRowsTopAppBarOverrideScope $this_TwoRowsTopAppBar;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TopAppBarColors colors = this.$this_TwoRowsTopAppBar.getColors();
        return Color.m2994boximpl(ColorKt.m3038lerpjxsXWHM(colors.containerColor, colors.scrolledContainerColor, EasingKt.getFastOutLinearInEasing().transform(((Number) this.$colorTransitionFraction.invoke()).floatValue())));
    }
}
