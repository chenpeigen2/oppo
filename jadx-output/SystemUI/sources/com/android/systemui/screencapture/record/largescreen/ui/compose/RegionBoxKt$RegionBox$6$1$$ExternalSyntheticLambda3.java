package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputChange;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt___RangesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RegionBoxKt$RegionBox$6$1$$ExternalSyntheticLambda3 implements Function2 {
    public /* synthetic */ RegionBoxState f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        RegionBoxState regionBoxState = this.f$0;
        PointerInputChange pointerInputChange = (PointerInputChange) obj;
        pointerInputChange.consume();
        long jM3776getPositionF1C5BW0 = pointerInputChange.m3776getPositionF1C5BW0();
        long j = ((Offset) obj2).packedValue;
        Rect rect = regionBoxState.getRect();
        int iOrdinal = regionBoxState.getDragMode().ordinal();
        if (iOrdinal == 0) {
            float fCoerceIn = RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 >> 32)), 0.0f, regionBoxState.getScreenWidth());
            float fCoerceIn2 = RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (jM3776getPositionF1C5BW0 & 4294967295L)), 0.0f, regionBoxState.getScreenHeight());
            long jFloatToRawIntBits = (Float.floatToRawIntBits(fCoerceIn2) & 4294967295L) | (Float.floatToRawIntBits(fCoerceIn) << 32);
            int i = (int) (jFloatToRawIntBits >> 32);
            int i2 = (int) (jFloatToRawIntBits & 4294967295L);
            regionBoxState.setRect(new Rect(Math.min(Float.intBitsToFloat((int) (regionBoxState.m6596getNewBoxStartOffsetF1C5BW0() >> 32)), Float.intBitsToFloat(i)), Math.min(Float.intBitsToFloat((int) (regionBoxState.m6596getNewBoxStartOffsetF1C5BW0() & 4294967295L)), Float.intBitsToFloat(i2)), Math.max(Float.intBitsToFloat((int) (regionBoxState.m6596getNewBoxStartOffsetF1C5BW0() >> 32)), Float.intBitsToFloat(i)), Math.max(Float.intBitsToFloat((int) (regionBoxState.m6596getNewBoxStartOffsetF1C5BW0() & 4294967295L)), Float.intBitsToFloat(i2))));
        } else if (iOrdinal != 1) {
            if (iOrdinal != 2) {
                if (iOrdinal != 3) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return null;
                }
            } else if (rect != null && regionBoxState.getResizeZone() != null) {
                ResizeZone resizeZone = regionBoxState.getResizeZone();
                resizeZone.getClass();
                regionBoxState.setRect(resizeZone.mo6599processResizeDragYqVAtuI(rect, j, regionBoxState.minSizePx, regionBoxState.getScreenWidth(), regionBoxState.getScreenHeight()));
            }
        } else if (rect != null) {
            long jM2835plusMKHz9U = Offset.m2835plusMKHz9U(rect.m2856getTopLeftF1C5BW0(), j);
            regionBoxState.setRect(rect.translate(RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (jM2835plusMKHz9U >> 32)), 0.0f, regionBoxState.getScreenWidth() - (rect.getRight() - rect.getLeft())) - rect.getLeft(), RangesKt___RangesKt.coerceIn(Float.intBitsToFloat((int) (jM2835plusMKHz9U & 4294967295L)), 0.0f, regionBoxState.getScreenHeight() - (rect.getBottom() - rect.getTop())) - rect.getTop()));
        }
        return Unit.INSTANCE;
    }
}
