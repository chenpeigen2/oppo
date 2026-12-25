package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.ScrollState;
import com.android.systemui.qs.panels.ui.compose.EditTileListState;
import kotlin.jvm.functions.Function0;
import kotlin.math.MathKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda35 implements Function0 {
    public /* synthetic */ EditTileListState f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ ScrollState f$2;
    public /* synthetic */ int f$3;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        EditTileListState editTileListState = this.f$0;
        int i = this.f$1;
        ScrollState scrollState = this.f$2;
        int i2 = this.f$3;
        long jMo6437getDraggedPositionF1C5BW0 = editTileListState.mo6437getDraggedPositionF1C5BW0();
        if ((9223372034707292159L & jMo6437getDraggedPositionF1C5BW0) == 9205357640488583168L) {
            return null;
        }
        int iRoundToInt = MathKt.roundToInt(Float.intBitsToFloat((int) (jMo6437getDraggedPositionF1C5BW0 & 4294967295L)));
        if (iRoundToInt < i + 100) {
            return 0;
        }
        if (iRoundToInt > (scrollState.getViewportSize() - i2) - 100) {
            return Integer.valueOf(scrollState.getMaxValue());
        }
        return null;
    }
}
