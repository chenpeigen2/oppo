package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCategoryType;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperKt$$ExternalSyntheticLambda4 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MutableState f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.$r8$classId;
        MutableState mutableState = this.f$0;
        ShortcutCategoryType shortcutCategoryType = (ShortcutCategoryType) obj;
        switch (i) {
            case 0:
                mutableState.setValue(shortcutCategoryType);
                break;
            default:
                mutableState.setValue(shortcutCategoryType);
                break;
        }
        return Unit.INSTANCE;
    }
}
