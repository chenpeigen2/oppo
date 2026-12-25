package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import com.android.systemui.keyboard.shortcut.shared.model.Shortcut;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperSharedComponentsKt$$ExternalSyntheticLambda1 implements Function3 {
    public /* synthetic */ Shortcut f$0;
    public /* synthetic */ Function0 f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ Function0 f$3;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        Shortcut shortcut = this.f$0;
        Function0 function0 = this.f$1;
        boolean z = this.f$2;
        Function0 function02 = this.f$3;
        Composer composer = (Composer) obj2;
        int iIntValue = ((Integer) obj3).intValue();
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-611639251, iIntValue, -1, "com.android.systemui.keyboard.shortcut.ui.composable.ShortcutKeyCombinations.<anonymous>.<anonymous> (ShortcutHelperSharedComponents.kt:539)");
        }
        if (shortcut.getContainsCustomShortcutCommands()) {
            composer.startReplaceGroup(-2093595930);
            ShortcutHelperSharedComponentsKt.DeleteShortcutButton(function0, composer, 0);
            composer.endReplaceGroup();
        } else {
            if (shortcut.getContainsDefaultShortcutCommands() || z) {
                composer.startReplaceGroup(-2093394740);
                ShortcutHelperSharedComponentsKt.AddShortcutButton(function02, composer, 0);
            } else {
                composer.startReplaceGroup(-2114031595);
            }
            composer.endReplaceGroup();
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        return Unit.INSTANCE;
    }
}
