package com.android.systemui.bouncer.ui.composable;

import android.content.Context;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.filled.KeyboardArrowDownKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.unit.Dp;
import com.android.systemui.bouncer.ui.viewmodel.BouncerOverlayContentViewModel;
import com.android.systemui.common.shared.model.Text;
import com.android.systemui.compose.modifiers.SysuiTestTagKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BouncerContentKt$$ExternalSyntheticLambda9 implements Function3 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BouncerContentKt$$ExternalSyntheticLambda9(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        int i = this.$r8$classId;
        Object obj4 = this.f$0;
        switch (i) {
            case 0:
                String str = (String) obj4;
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (composer.shouldExecute((iIntValue & 17) != 16, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1721849979, iIntValue, -1, "com.android.systemui.bouncer.ui.composable.TextButton.<anonymous> (BouncerContent.kt:1039)");
                    }
                    TextKt.m1734TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 0).getTitleMedium(), composer, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                String str2 = (String) obj4;
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1615563714, iIntValue2, -1, "com.android.systemui.bouncer.ui.composable.FilledTextButton.<anonymous> (BouncerContent.kt:1051)");
                    }
                    TextKt.m1734TextNvy7gAk(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 0).getTitleMedium(), composer2, 0, 0, 131070);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel userSwitcherDropdownItemViewModel = (BouncerOverlayContentViewModel.UserSwitcherDropdownItemViewModel) obj4;
                RowScope rowScope = (RowScope) obj;
                Composer composer3 = (Composer) obj2;
                int iIntValue3 = ((Integer) obj3).intValue();
                if ((iIntValue3 & 6) == 0) {
                    iIntValue3 |= composer3.changed(rowScope) ? 4 : 2;
                }
                if (composer3.shouldExecute((iIntValue3 & 19) != 18, iIntValue3 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-968552822, iIntValue3, -1, "com.android.systemui.bouncer.ui.composable.UserSwitcherDropdown.<anonymous>.<anonymous>.<anonymous> (BouncerContent.kt:949)");
                    }
                    String strLoadText = Text.Companion.loadText(userSwitcherDropdownItemViewModel.getText(), (Context) composer3.consume(AndroidCompositionLocals_androidKt.getLocalContext()));
                    if (strLoadText == null) {
                        Path$$ExternalSyntheticBUOutline0.m$1("Required value was null.");
                        break;
                    } else {
                        TextKt.m1734TextNvy7gAk(strLoadText, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 0).getHeadlineSmall(), composer3, 0, 24960, 110590);
                        Modifier.Companion companion = Modifier.Companion;
                        SpacerKt.Spacer(RowScope.weight$default(rowScope, companion, 1.0f, false, 2, null), composer3, 0);
                        IconKt.m1372Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.INSTANCE.getDefault()), (String) null, SysuiTestTagKt.sysuiResTag(SizeKt.m504size3ABfNKs(companion, Dp.m4514constructorimpl(32.0f)), "user_switcher_anchor"), 0L, composer3, 432, 8);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                } else {
                    composer3.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
