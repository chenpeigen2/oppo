package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ComposableSingletons$ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0 implements Function3 {
    public final /* synthetic */ int $r8$classId;

    public /* synthetic */ ComposableSingletons$ShortcutHelperEndSidePanelKt$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$r8$classId) {
            case 0:
                Composer composer = (Composer) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1368343797, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutHelperEndSidePanelKt.lambda$-1368343797.<anonymous> (ShortcutHelperEndSidePanel.kt:86)");
                }
                ShortcutHelperEndSidePanelKt.AppCustomShortcutLimitContainer(PaddingKt.m464padding3ABfNKs(Modifier.Companion, Dp.m4514constructorimpl(8.0f)), composer, 6);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                break;
            default:
                Composer composer2 = (Composer) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                if (composer2.shouldExecute((iIntValue2 & 17) != 16, iIntValue2 & 1)) {
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1892993966, iIntValue2, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ComposableSingletons$ShortcutHelperSharedComponentsKt.lambda$-1892993966.<anonymous> (ShortcutHelperSharedComponents.kt:339)");
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composer2.skipToGroupEnd();
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
