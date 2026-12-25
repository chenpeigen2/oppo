package com.android.systemui.bouncer.ui.composable;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.common.ui.compose.IconKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda52 implements Function2 {
    public /* synthetic */ BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel = this.f$0;
        Composer composer = (Composer) obj;
        int iIntValue = ((Integer) obj2).intValue();
        if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1320431024, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.UserSwitcherDropdownMenu.<anonymous>.<anonymous>.<anonymous> (BouncerContent.kt:1003)");
            }
            IconKt.m5562IconFNF3uiM(userSwitcherDropdownItemViewModel.getIcon(), SizeKt.m504size3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(28.0f)), Color.Companion.m3028getUnspecified0d7_KjU(), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
