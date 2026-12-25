package com.android.systemui.keyboard.shortcut.ui.composable;

import androidx.compose.ui.focus.FocusDirection;
import androidx.compose.ui.focus.FocusManager;
import androidx.compose.ui.focus.FocusOwnerImpl;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutHelperSharedComponentsKt$ShortcutsSearchBar$2$1 implements Function1 {
    public /* synthetic */ FocusManager $focusManager;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        if (!Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(((KeyEvent) obj).m3704unboximpl()), Key.Companion.m3474getDirectionDownEK5gGoQ())) {
            return Boolean.FALSE;
        }
        ((FocusOwnerImpl) this.$focusManager).m2776moveFocusaToIllA(FocusDirection.Companion.m2759getDowndhqQ8s(), true);
        return Boolean.TRUE;
    }
}
