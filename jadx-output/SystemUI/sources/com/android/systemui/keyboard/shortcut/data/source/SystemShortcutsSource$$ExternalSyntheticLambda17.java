package com.android.systemui.keyboard.shortcut.data.source;

import android.hardware.input.KeyGlyphMap;
import com.android.systemui.keyboard.shortcut.data.model.KeyboardShortcutInfoBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SystemShortcutsSource$$ExternalSyntheticLambda17 implements Function1 {
    public /* synthetic */ KeyGlyphMap.KeyCombination f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyGlyphMap.KeyCombination keyCombination = this.f$0;
        KeyboardShortcutInfoBuilder keyboardShortcutInfoBuilder = (KeyboardShortcutInfoBuilder) obj;
        int modifierState = keyCombination.getModifierState();
        int keycode = keyCombination.getKeycode();
        keyboardShortcutInfoBuilder.modifiers = modifierState;
        keyboardShortcutInfoBuilder.keyCode = keycode;
        return Unit.INSTANCE;
    }
}
