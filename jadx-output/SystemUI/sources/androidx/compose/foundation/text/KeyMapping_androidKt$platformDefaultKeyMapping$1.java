package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.KeyModifiers;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyMapping_androidKt$platformDefaultKeyMapping$1 implements KeyMapping {
    @Override // androidx.compose.foundation.text.KeyMapping
    /* renamed from: map-ZmokQxo */
    public final KeyCommand mo697mapZmokQxo(KeyEvent keyEvent) {
        int iM732getModifiersZmokQxo = KeyModifiersKt.m732getModifiersZmokQxo(keyEvent);
        KeyModifiers.Companion companion = KeyModifiers.Companion;
        KeyCommand keyCommand = null;
        if (iM732getModifiersZmokQxo == companion.m723getAltShiftAuQ4EfA()) {
            long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
            Key.Companion companion2 = Key.Companion;
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3477getDirectionLeftEK5gGoQ())) {
                keyCommand = KeyCommand.SELECT_LINE_LEFT;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3478getDirectionRightEK5gGoQ())) {
                keyCommand = KeyCommand.SELECT_LINE_RIGHT;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3479getDirectionUpEK5gGoQ())) {
                keyCommand = KeyCommand.SELECT_HOME;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3474getDirectionDownEK5gGoQ())) {
                keyCommand = KeyCommand.SELECT_END;
            }
        } else if (iM732getModifiersZmokQxo == companion.m721getAltAuQ4EfA()) {
            long jM3709getKeyZmokQxo2 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
            Key.Companion companion3 = Key.Companion;
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3477getDirectionLeftEK5gGoQ())) {
                keyCommand = KeyCommand.LINE_LEFT;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3478getDirectionRightEK5gGoQ())) {
                keyCommand = KeyCommand.LINE_RIGHT;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3479getDirectionUpEK5gGoQ())) {
                keyCommand = KeyCommand.HOME;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3474getDirectionDownEK5gGoQ())) {
                keyCommand = KeyCommand.END;
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3418getBackspaceEK5gGoQ())) {
                keyCommand = KeyCommand.DELETE_FROM_LINE_START;
            }
        }
        return keyCommand == null ? KeyMappingKt.getDefaultKeyMapping().mo697mapZmokQxo(keyEvent) : keyCommand;
    }
}
