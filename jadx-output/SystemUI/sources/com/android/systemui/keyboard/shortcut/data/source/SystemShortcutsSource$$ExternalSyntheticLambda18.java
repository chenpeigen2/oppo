package com.android.systemui.keyboard.shortcut.data.source;

import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SystemShortcutsSource$$ExternalSyntheticLambda18 implements Function1 {
    public /* synthetic */ int f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        int i = this.f$0;
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
        keyboardShortcutInfoBuilder.modifiers = 0;
        keyboardShortcutInfoBuilder.keyCode = i;
        return Unit.INSTANCE;
    }
}
