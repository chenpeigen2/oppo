package androidx.compose.foundation.contextmenu;

import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntRectKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContextMenuPopupPositionProvider implements PopupPositionProvider {
    private final Function0 anchorPositionBlock;
    private final Function2 onPositionCalculated;

    public ContextMenuPopupPositionProvider(Function0 function0, Function2 function2) {
        this.anchorPositionBlock = function0;
        this.onPositionCalculated = function2;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4, reason: not valid java name */
    public long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        long j3 = ((IntOffset) this.anchorPositionBlock.invoke()).packedValue;
        long jAlignPopupAxis = (ContextMenuPopupPositionProviderKt.alignPopupAxis(intRect.getLeft() + ((int) (j3 >> 32)), (int) (j2 >> 32), (int) (j >> 32), layoutDirection == LayoutDirection.Ltr) << 32) | (4294967295L & ContextMenuPopupPositionProviderKt.alignPopupAxis(intRect.getTop() + ((int) (j3 & 4294967295L)), (int) (j2 & 4294967295L), (int) (j & 4294967295L), true));
        Function2 function2 = this.onPositionCalculated;
        if (function2 != null) {
            function2.invoke(IntOffset.m4547boximpl(j3), IntRectKt.m4571IntRectVbeCjmY(jAlignPopupAxis, j2));
        }
        return jAlignPopupAxis;
    }
}
