package com.android.systemui.bouncer.ui.composable;

import androidx.compose.ui.semantics.SemanticsPropertiesKt;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda2 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ BouncerOverlayContentViewModel f$0;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        BouncerOverlayContentViewModel bouncerOverlayContentViewModel = this.f$0;
        switch (i) {
            case 0:
                SemanticsPropertiesKt.setCustomActions((SemanticsPropertyReceiver) obj, bouncerOverlayContentViewModel.getAccessibilityActions());
                break;
            case 1:
                bouncerOverlayContentViewModel.backgroundTap();
                break;
            default:
                bouncerOverlayContentViewModel.backgroundTap();
                break;
        }
        return Unit.INSTANCE;
    }
}
