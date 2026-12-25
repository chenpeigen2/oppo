package com.android.systemui.inputmethod.ui.binder;

import android.util.IndentingPrintWriter;
import com.android.systemui.inputmethod.ui.binder.ImeSwitcherMenuBinder;
import java.util.function.BiConsumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ImeSwitcherMenuBinder$dump$1$1 implements BiConsumer {
    public /* synthetic */ IndentingPrintWriter $writer;

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        ImeSwitcherMenuBinder.DisplayUiInstance displayUiInstance = (ImeSwitcherMenuBinder.DisplayUiInstance) obj2;
        displayUiInstance.getUi().dump(this.$writer, "(userId: " + ((Integer) obj) + " displayId: " + displayUiInstance.getDisplayId() + ")");
    }
}
