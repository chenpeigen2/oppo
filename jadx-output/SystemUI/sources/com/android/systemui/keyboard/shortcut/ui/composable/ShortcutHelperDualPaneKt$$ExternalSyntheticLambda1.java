package com.android.systemui.keyboard.shortcut.ui.composable;

import com.android.systemui.keyboard.shortcut.ui.model.ShortcutsUiState;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShortcutHelperDualPaneKt$$ExternalSyntheticLambda1 implements Function0 {
    public /* synthetic */ Function1 f$0;
    public /* synthetic */ ShortcutsUiState.Active f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.invoke(Boolean.valueOf(!this.f$1.isCustomizationModeEnabled));
        return Unit.INSTANCE;
    }
}
