package com.android.systemui.shade.ui.composable;

import androidx.compose.ui.unit.IntRect;
import com.android.systemui.scene.shared.model.DualShadeEducationElement;
import com.android.systemui.shade.ui.viewmodel.ShadeHeaderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeHeaderKt$$ExternalSyntheticLambda18 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ShadeHeaderViewModel f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        ShadeHeaderViewModel shadeHeaderViewModel = this.f$0;
        IntRect intRect = (IntRect) obj;
        switch (i) {
            case 0:
                shadeHeaderViewModel.onDualShadeEducationElementBoundsChange(DualShadeEducationElement.Notifications, intRect);
                break;
            default:
                shadeHeaderViewModel.onDualShadeEducationElementBoundsChange(DualShadeEducationElement.QuickSettings, intRect);
                break;
        }
        return Unit.INSTANCE;
    }
}
