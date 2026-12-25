package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.geometry.Offset;
import com.android.systemui.qs.panels.ui.compose.infinitegrid.EditAction;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class EditTileKt$$ExternalSyntheticLambda30 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Float.valueOf(((Number) ((State) obj).getValue()).floatValue());
            case 1:
                return Offset.m2828boximpl(((Offset) ((MutableState) obj).getValue()).packedValue);
            case 2:
                ((Function1) obj).invoke(EditAction.ResetGrid.INSTANCE);
                return Unit.INSTANCE;
            default:
                return ((LazyGridState) obj).getLayoutInfo();
        }
    }
}
