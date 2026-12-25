package com.android.systemui.keyboard.shortcut.ui.composable;

import android.view.KeyEvent;
import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCustomizerKt$SelectedKeyCombinationContainer$3$1 implements Function1 {
    public /* synthetic */ FocusManager $focusManager;
    public /* synthetic */ Function0 $onClearSelectedKeyCombination;
    public /* synthetic */ Function0 $onConfirmSetShortcut;
    public /* synthetic */ Function1 $onShortcutKeyCombinationSelected;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        boolean z = true;
        if (!((Boolean) this.$onShortcutKeyCombinationSelected.invoke(new androidx.compose.ui.input.key.KeyEvent(keyEventM3704unboximpl))).booleanValue()) {
            if (KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3707getKeyUpCS__XNY()) {
                long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
                Key.Companion companion = Key.Companion;
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3487getEnterEK5gGoQ())) {
                    this.$onConfirmSetShortcut.invoke();
                    return Boolean.TRUE;
                }
                if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3418getBackspaceEK5gGoQ())) {
                    this.$onClearSelectedKeyCombination.invoke();
                    return Boolean.TRUE;
                }
                if (!Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3474getDirectionDownEK5gGoQ())) {
                    return Boolean.FALSE;
                }
                ((FocusOwnerImpl) this.$focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2759getDowndhqQ8s(), true);
                return Boolean.TRUE;
            }
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
