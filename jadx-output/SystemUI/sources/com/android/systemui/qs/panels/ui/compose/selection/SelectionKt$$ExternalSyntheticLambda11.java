package com.android.systemui.qs.panels.ui.compose.selection;

import androidx.compose.runtime.State;
import androidx.compose.ui.draw.CacheDrawScope;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.AndroidPath_androidKt;
import androidx.compose.ui.graphics.Path;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SelectionKt$$ExternalSyntheticLambda11 implements Function1 {
    public /* synthetic */ State f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        State state = this.f$0;
        State state2 = this.f$1;
        long jFloatToRawIntBits = (Float.floatToRawIntBits(r1) & 4294967295L) | (Float.floatToRawIntBits(Math.min(Float.intBitsToFloat((int) (((Size) state.getValue()).packedValue >> 32)), Float.intBitsToFloat((int) (((Size) state.getValue()).packedValue & 4294967295L))) / 2.0f) << 32);
        Path Path = AndroidPath_androidKt.Path();
        SelectionKt$$ExternalSyntheticLambda21 selectionKt$$ExternalSyntheticLambda21 = new SelectionKt$$ExternalSyntheticLambda21();
        selectionKt$$ExternalSyntheticLambda21.f$0 = jFloatToRawIntBits;
        selectionKt$$ExternalSyntheticLambda21.f$1 = Path;
        selectionKt$$ExternalSyntheticLambda21.f$2 = state;
        selectionKt$$ExternalSyntheticLambda21.f$3 = state2;
        VarHandle.storeStoreFence();
        return ((CacheDrawScope) obj).onDrawWithContent(selectionKt$$ExternalSyntheticLambda21);
    }
}
