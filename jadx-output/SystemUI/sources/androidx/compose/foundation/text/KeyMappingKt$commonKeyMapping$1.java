package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.foundation.text.KeyModifiers;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEvent_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class KeyMappingKt$commonKeyMapping$1 implements KeyMapping {
    public /* synthetic */ int $systemShortcutModifiers;

    @Override // androidx.compose.foundation.text.KeyMapping
    /* renamed from: map-ZmokQxo */
    public final KeyCommand mo697mapZmokQxo(KeyEvent keyEvent) {
        int iM732getModifiersZmokQxo = KeyModifiersKt.m732getModifiersZmokQxo(keyEvent);
        int i = this.$systemShortcutModifiers;
        KeyModifiers.Companion companion = KeyModifiers.Companion;
        if (iM732getModifiersZmokQxo == (companion.m730getShiftAuQ4EfA() | i)) {
            if (Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent), Key.Companion.m3698getZEK5gGoQ())) {
                return KeyCommand.REDO;
            }
            return null;
        }
        if (iM732getModifiersZmokQxo == i) {
            long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
            Key.Companion companion2 = Key.Companion;
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3455getCEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3519getInsertEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3586getNumPadInsertEK5gGoQ())) {
                return KeyCommand.COPY;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3687getVEK5gGoQ())) {
                return KeyCommand.PASTE;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3695getXEK5gGoQ())) {
                return KeyCommand.CUT;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3405getAEK5gGoQ())) {
                return KeyCommand.SELECT_ALL;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3696getYEK5gGoQ())) {
                return KeyCommand.REDO;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion2.m3698getZEK5gGoQ())) {
                return KeyCommand.UNDO;
            }
            return null;
        }
        if (iM732getModifiersZmokQxo == companion.m730getShiftAuQ4EfA()) {
            long jM3709getKeyZmokQxo2 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
            Key.Companion companion3 = Key.Companion;
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3477getDirectionLeftEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3579getNumPadDirectionLeftEK5gGoQ())) {
                return KeyCommand.SELECT_LEFT_CHAR;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3478getDirectionRightEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3580getNumPadDirectionRightEK5gGoQ())) {
                return KeyCommand.SELECT_RIGHT_CHAR;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3479getDirectionUpEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3581getNumPadDirectionUpEK5gGoQ())) {
                return KeyCommand.SELECT_UP;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3474getDirectionDownEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3578getNumPadDirectionDownEK5gGoQ())) {
                return KeyCommand.SELECT_DOWN;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3600getPageUpEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3592getNumPadPageUpEK5gGoQ())) {
                return KeyCommand.SELECT_PAGE_UP;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3599getPageDownEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3591getNumPadPageDownEK5gGoQ())) {
                return KeyCommand.SELECT_PAGE_DOWN;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3553getMoveHomeEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3589getNumPadMoveHomeEK5gGoQ())) {
                return KeyCommand.SELECT_LINE_START;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3552getMoveEndEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3588getNumPadMoveEndEK5gGoQ())) {
                return KeyCommand.SELECT_LINE_END;
            }
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3519getInsertEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo2, companion3.m3586getNumPadInsertEK5gGoQ())) {
                return KeyCommand.PASTE;
            }
            return null;
        }
        if (iM732getModifiersZmokQxo != companion.m729getNoneAuQ4EfA()) {
            return null;
        }
        long jM3709getKeyZmokQxo3 = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEvent);
        Key.Companion companion4 = Key.Companion;
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3477getDirectionLeftEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3579getNumPadDirectionLeftEK5gGoQ())) {
            return KeyCommand.LEFT_CHAR;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3478getDirectionRightEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3580getNumPadDirectionRightEK5gGoQ())) {
            return KeyCommand.RIGHT_CHAR;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3479getDirectionUpEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3581getNumPadDirectionUpEK5gGoQ())) {
            return KeyCommand.UP;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3474getDirectionDownEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3578getNumPadDirectionDownEK5gGoQ())) {
            return KeyCommand.DOWN;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3473getDirectionCenterEK5gGoQ())) {
            return KeyCommand.CENTER;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3600getPageUpEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3592getNumPadPageUpEK5gGoQ())) {
            return KeyCommand.PAGE_UP;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3599getPageDownEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3591getNumPadPageDownEK5gGoQ())) {
            return KeyCommand.PAGE_DOWN;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3553getMoveHomeEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3589getNumPadMoveHomeEK5gGoQ())) {
            return KeyCommand.LINE_START;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3552getMoveEndEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3588getNumPadMoveEndEK5gGoQ())) {
            return KeyCommand.LINE_END;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3487getEnterEK5gGoQ()) || Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3584getNumPadEnterEK5gGoQ())) {
            return KeyCommand.NEW_LINE;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3418getBackspaceEK5gGoQ())) {
            return KeyCommand.DELETE_PREV_CHAR;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3472getDeleteEK5gGoQ())) {
            return KeyCommand.DELETE_NEXT_CHAR;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3602getPasteEK5gGoQ())) {
            return KeyCommand.PASTE;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3470getCutEK5gGoQ())) {
            return KeyCommand.CUT;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3467getCopyEK5gGoQ())) {
            return KeyCommand.COPY;
        }
        if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo3, companion4.m3648getTabEK5gGoQ())) {
            return KeyCommand.TAB;
        }
        return null;
    }
}
