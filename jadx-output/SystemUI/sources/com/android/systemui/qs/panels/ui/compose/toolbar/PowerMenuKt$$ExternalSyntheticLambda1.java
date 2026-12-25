package com.android.systemui.qs.panels.ui.compose.toolbar;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material3.CardKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import com.android.systemui.globalactions.ui.viewmodel.GlobalActionUiState;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.PowerMenuViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class PowerMenuKt$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Modifier f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ PowerMenuKt$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.$r8$classId) {
            case 0:
                Modifier modifier = this.f$0;
                PowerMenuViewModel powerMenuViewModel = (PowerMenuViewModel) this.f$1;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2145087944, iIntValue, -1, "com.android.systemui.qs.panels.ui.compose.toolbar.PowerMenu.<anonymous> (PowerMenu.kt:77)");
                    }
                    PowerMenuConstants powerMenuConstants = PowerMenuConstants.INSTANCE;
                    Modifier modifierM509width3ABfNKs = SizeKt.m509width3ABfNKs(PaddingKt.m468paddingqDBjuR0$default(modifier, 0.0f, powerMenuConstants.m6491getMenuTopPaddingD9Ej5fM(), 0.0f, 0.0f, 13, null), powerMenuConstants.m6492getMenuWidthD9Ej5fM());
                    RoundedCornerShape roundedCornerShapeM637RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m637RoundedCornerShape0680j_4(powerMenuConstants.m6490getMenuCornerRadiusD9Ej5fM());
                    PowerMenuKt$$ExternalSyntheticLambda3 powerMenuKt$$ExternalSyntheticLambda3 = new PowerMenuKt$$ExternalSyntheticLambda3();
                    powerMenuKt$$ExternalSyntheticLambda3.f$0 = powerMenuViewModel;
                    VarHandle.storeStoreFence();
                    CardKt.Card(modifierM509width3ABfNKs, roundedCornerShapeM637RoundedCornerShape0680j_4, null, null, null, ComposableLambdaKt.rememberComposableLambda(1882497302, true, powerMenuKt$$ExternalSyntheticLambda3, composer, 54), composer, 196608, 28);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                PowerMenuKt.ActionRow((GlobalActionUiState.Visible) this.f$1, this.f$0, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
