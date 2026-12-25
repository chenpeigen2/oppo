package androidx.compose.ui.window;

import androidx.compose.ui.Alignment;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntRect;
import androidx.compose.ui.unit.IntSize;
import androidx.compose.ui.unit.LayoutDirection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AlignmentOffsetPositionProvider implements PopupPositionProvider {
    private final Alignment alignment;
    public final long offset;

    public AlignmentOffsetPositionProvider(Alignment alignment, long j) {
        this.alignment = alignment;
        this.offset = j;
    }

    @Override // androidx.compose.ui.window.PopupPositionProvider
    /* renamed from: calculatePosition-llwVHH4 */
    public long mo212calculatePositionllwVHH4(IntRect intRect, long j, LayoutDirection layoutDirection, long j2) {
        Alignment alignment = this.alignment;
        IntSize.Companion companion = IntSize.Companion;
        long jMo2714alignKFBX0sM = alignment.mo2714alignKFBX0sM(companion.m4577getZeroYbymL2g(), intRect.m4565getSizeYbymL2g(), layoutDirection);
        long jMo2714alignKFBX0sM2 = this.alignment.mo2714alignKFBX0sM(companion.m4577getZeroYbymL2g(), j2, layoutDirection);
        long j3 = ((-((int) (jMo2714alignKFBX0sM2 & 4294967295L))) & 4294967295L) | ((-((int) (jMo2714alignKFBX0sM2 >> 32))) << 32);
        long j4 = this.offset;
        return IntOffset.m4551plusqkQi6aY(IntOffset.m4551plusqkQi6aY(IntOffset.m4551plusqkQi6aY(intRect.m4567getTopLeftnOccac(), jMo2714alignKFBX0sM), j3), (((int) (j4 & 4294967295L)) & 4294967295L) | ((((int) (j4 >> 32)) * (layoutDirection == LayoutDirection.Ltr ? 1 : -1)) << 32));
    }

    public final Alignment getAlignment() {
        return this.alignment;
    }

    /* renamed from: getOffset-nOcc-ac, reason: not valid java name */
    public final long m4611getOffsetnOccac() {
        return this.offset;
    }
}
