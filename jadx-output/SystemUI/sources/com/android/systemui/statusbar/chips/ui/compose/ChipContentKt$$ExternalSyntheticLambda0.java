package com.android.systemui.statusbar.chips.ui.compose;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.statusbar.chips.ui.model.ColorsModel;
import com.android.systemui.statusbar.chips.ui.model.OngoingActivityChipModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ChipContentKt$$ExternalSyntheticLambda0 implements Function2 {
    public /* synthetic */ OngoingActivityChipModel.Content f$0;
    public /* synthetic */ OngoingActivityChipModel.ChipIcon f$1;
    public /* synthetic */ ColorsModel f$2;
    public /* synthetic */ Modifier f$3;
    public /* synthetic */ int f$4;
    public /* synthetic */ int f$5;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        OngoingActivityChipModel.Content content = this.f$0;
        OngoingActivityChipModel.ChipIcon chipIcon = this.f$1;
        ColorsModel colorsModel = this.f$2;
        Modifier modifier = this.f$3;
        int i = this.f$4;
        int i2 = this.f$5;
        ((Integer) obj2).intValue();
        ChipContentKt.ChipContent(content, chipIcon, colorsModel, modifier, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }
}
