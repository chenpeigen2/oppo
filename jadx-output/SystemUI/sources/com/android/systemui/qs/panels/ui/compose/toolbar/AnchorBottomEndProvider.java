package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AnchorBottomEndProvider implements PopupPositionProvider {
    public static final AnchorBottomEndProvider INSTANCE = new AnchorBottomEndProvider();

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        return (intRect.getBottom() & 4294967295L) | ((intRect.getRight() - ((int) (j2 >> 32))) << 32);
    }
}
