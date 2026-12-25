package androidx.compose.material3;

import androidx.compose.animation.core.EasingKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DefaultSingleRowTopAppBarOverride$SingleRowTopAppBar$targetColor$2$1 implements Function0 {
    public /* synthetic */ SingleRowTopAppBarOverrideScope $this_SingleRowTopAppBar;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        TopAppBarState state;
        SingleRowTopAppBarOverrideScope singleRowTopAppBarOverrideScope = this.$this_SingleRowTopAppBar;
        TopAppBarScrollBehavior scrollBehavior = singleRowTopAppBarOverrideScope.getScrollBehavior();
        float overlappedFraction = (scrollBehavior == null || (state = scrollBehavior.getState()) == null) ? 0.0f : state.getOverlappedFraction();
        TopAppBarColors colors = singleRowTopAppBarOverrideScope.getColors();
        return Color.m2994boximpl(ColorKt.m3038lerpjxsXWHM(colors.containerColor, colors.scrolledContainerColor, EasingKt.getFastOutLinearInEasing().transform(overlappedFraction > 0.01f ? 1.0f : 0.0f)));
    }
}
