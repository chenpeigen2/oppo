package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda26 implements Function2 {
    public final /* synthetic */ int $r8$classId;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                ShortcutCustomizerKt.PlusIconContainer(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 1:
                ShortcutCustomizerKt.ShortcutKeySeparator(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            case 2:
                ShortcutCustomizerKt.PressKeyPrompt(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
            default:
                ShortcutCustomizerKt.ActionKeyText(composer, RecomposeScopeImplKt.updateChangedFlags(1));
                break;
        }
        return Unit.INSTANCE;
    }
}
