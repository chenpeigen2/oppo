package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.RecomposeScopeImplKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutCustomizerKt$$ExternalSyntheticLambda6 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ String f$0;

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        String str = this.f$0;
        Composer composer = (Composer) obj;
        ((Integer) obj2).getClass();
        switch (i) {
            case 0:
                ShortcutCustomizerKt.ErrorMessageContainer(composer, RecomposeScopeImplKt.updateChangedFlags(1), str);
                break;
            case 1:
                ShortcutCustomizerKt.Title(composer, RecomposeScopeImplKt.updateChangedFlags(1), str);
                break;
            default:
                ShortcutCustomizerKt.Description(composer, RecomposeScopeImplKt.updateChangedFlags(1), str);
                break;
        }
        return Unit.INSTANCE;
    }
}
