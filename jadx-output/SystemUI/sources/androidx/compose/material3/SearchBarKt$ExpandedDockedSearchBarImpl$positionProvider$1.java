package androidx.compose.material3;

import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SearchBarKt$ExpandedDockedSearchBarImpl$positionProvider$1 implements PopupPositionProvider {
    public /* synthetic */ boolean $hasScrim;
    public /* synthetic */ SearchBarState $state;

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public final long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        return this.$hasScrim ? IntOffset.Companion.m4554getZeronOccac() : SearchBarKt.getCollapsedBounds(this.$state).m4567getTopLeftnOccac();
    }
}
