package com.android.systemui.bouncer.ui.composable;

import android.content.Context;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.common.shared.model.Text;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda50 implements Function2 {
    public /* synthetic */ BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel f$0;
    public /* synthetic */ Context f$1;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel = this.f$0;
        Context context = this.f$1;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1092915341, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.UserSwitcherDropdownMenu.<anonymous>.<anonymous>.<anonymous> (BouncerContent.kt:1010)");
            }
            String strLoadText = Text.Companion.loadText(userSwitcherDropdownItemViewModel.getText(), context);
            if (strLoadText == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                return null;
            }
            MaterialTheme materialTheme = MaterialTheme.INSTANCE;
            TextKt.m1734TextNvy7gAk(strLoadText, null, materialTheme.getColorScheme(composer, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, materialTheme.getTypography(composer, 0).getBodyLarge(), composer, 0, 0, 131066);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
