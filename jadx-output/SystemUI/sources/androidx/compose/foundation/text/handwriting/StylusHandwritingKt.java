package androidx.compose.foundation.text.handwriting;

import androidx.compose.foundation.text.TextPointerIcon_androidKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerIconKt;
import androidx.compose.ui.node.DpTouchBoundsExpansion;
import androidx.compose.ui.node.TouchBoundsExpansionKt;
import androidx.compose.ui.unit.Dp;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class StylusHandwritingKt {
    private static final DpTouchBoundsExpansion HandwritingBoundsExpansion;
    public static final float HandwritingBoundsHorizontalOffset;
    public static final float HandwritingBoundsVerticalOffset;

    static {
        float fM4514constructorimpl = Dp.m4514constructorimpl(40.0f);
        HandwritingBoundsVerticalOffset = fM4514constructorimpl;
        float fM4514constructorimpl2 = Dp.m4514constructorimpl(10.0f);
        HandwritingBoundsHorizontalOffset = fM4514constructorimpl2;
        HandwritingBoundsExpansion = TouchBoundsExpansionKt.m4005DpTouchBoundsExpansiona9UjIt4(fM4514constructorimpl2, fM4514constructorimpl, fM4514constructorimpl2, fM4514constructorimpl);
    }

    public static final DpTouchBoundsExpansion getHandwritingBoundsExpansion() {
        return HandwritingBoundsExpansion;
    }

    public static final float getHandwritingBoundsHorizontalOffset() {
        return HandwritingBoundsHorizontalOffset;
    }

    public static final float getHandwritingBoundsVerticalOffset() {
        return HandwritingBoundsVerticalOffset;
    }

    public static final Modifier stylusHandwriting(Modifier modifier, boolean z, boolean z2, Function0 function0) {
        if (!z) {
            return modifier;
        }
        if (z2) {
            modifier = PointerIconKt.stylusHoverIcon(modifier, TextPointerIcon_androidKt.getHandwritingPointerIcon(), false, HandwritingBoundsExpansion);
        }
        return modifier.then(new StylusHandwritingElement(function0));
    }
}
