package androidx.compose.foundation.text.selection;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntOffsetKt;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.window.PopupPositionProvider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HandlePositionProvider implements PopupPositionProvider {
    private final Alignment handleReferencePoint;
    private final OffsetProvider positionProvider;
    public long prevPosition = Offset.Companion.m2843getZeroF1C5BW0();

    public HandlePositionProvider(Alignment alignment, OffsetProvider offsetProvider) {
        this.handleReferencePoint = alignment;
        this.positionProvider = offsetProvider;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        long jMo677provideF1C5BW0 = this.positionProvider.mo677provideF1C5BW0();
        if ((9223372034707292159L & jMo677provideF1C5BW0) == 9205357640488583168L) {
            jMo677provideF1C5BW0 = this.prevPosition;
        }
        this.prevPosition = jMo677provideF1C5BW0;
        return IntOffset.m4551plusqkQi6aY(IntOffset.m4551plusqkQi6aY(intRect.m4567getTopLeftnOccac(), IntOffsetKt.m4556roundk4lQ0M(jMo677provideF1C5BW0)), this.handleReferencePoint.mo2714alignKFBX0sM(j2, IntSize.Companion.m4577getZeroYbymL2g(), layoutDirection));
    }
}
