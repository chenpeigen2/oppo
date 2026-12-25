package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.text.style.TextOverflow;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCommand;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Object obj3 = this.f$0;
        switch (i) {
            case 0:
                ShortcutCommand shortcutCommand = (ShortcutCommand) obj3;
                Composer composer = (Composer) obj;
                int iIntValue = ((Integer) obj2).intValue();
                if (composer.shouldExecute((iIntValue & 3) != 2, iIntValue & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1168063315, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations.<anonymous>.<anonymous>.<anonymous> (ShortcutHelperSharedComponents.kt:533)");
                    }
                    ShortcutHelperSharedComponentsKt.ShortcutCommand(shortcutCommand, composer, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer.skipToGroupEnd();
                }
                break;
            case 1:
                String str = (String) obj3;
                Composer composer2 = (Composer) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                if (composer2.shouldExecute((iIntValue2 & 3) != 2, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-750276616, iIntValue2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.TitleBar.<anonymous> (ShortcutHelperSharedComponents.kt:411)");
                    }
                    MaterialTheme materialTheme = MaterialTheme.INSTANCE;
                    TextKt.m1734TextNvy7gAk(str, null, materialTheme.getColorScheme(composer2, 0).m1172getOnSurface0d7_KjU(), null, 0L, null, null, null, 0L, null, TextAlign.m4450boximpl(TextAlign.Companion.m4452getCentere0LSkKk()), 0L, TextOverflow.Companion.m4485getEllipsisgIe3tQ8(), false, 2, 0, null, materialTheme.getTypography(composer2, 0).getHeadlineSmall(), composer2, 0, 24960, 109562);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                ShortcutHelperSharedComponentsKt.ShortcutKeyContainer((Function3) obj3, (Composer) obj, RecomposeScopeImplKt.updateChangedFlags(7));
                break;
        }
        return Unit.INSTANCE;
    }
}
