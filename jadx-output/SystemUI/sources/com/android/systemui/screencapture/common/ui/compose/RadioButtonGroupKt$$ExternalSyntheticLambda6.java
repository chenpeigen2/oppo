package com.android.systemui.screencapture.common.ui.compose;

import androidx.compose.material3.ToggleButtonColors;
import androidx.compose.material3.ToggleButtonShapes;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.Modifier;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class RadioButtonGroupKt$$ExternalSyntheticLambda6 implements Function2 {
    public /* synthetic */ RadioButtonGroupItem f$0;
    public /* synthetic */ ToggleButtonColors f$1;
    public /* synthetic */ ToggleButtonShapes f$2;
    public /* synthetic */ Modifier f$3;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        ((Integer) obj2).getClass();
        RadioButtonGroupKt.SelectableRadioButton(this.f$0, this.f$1, this.f$2, this.f$3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
        return Unit.INSTANCE;
    }
}
