package androidx.compose.foundation.text;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class KeyModifiersKt {
    /* renamed from: getModifiers-ZmokQxo, reason: not valid java name */
    public static final int m732getModifiersZmokQxo(KeyEvent keyEvent) {
        return (KeyEvent_androidKt.m3712isAltPressedZmokQxo(keyEvent) ? 1 : 0) | (KeyEvent_androidKt.m3713isCtrlPressedZmokQxo(keyEvent) ? 2 : 0) | (KeyEvent_androidKt.m3714isMetaPressedZmokQxo(keyEvent) ? 4 : 0) | (KeyEvent_androidKt.m3715isShiftPressedZmokQxo(keyEvent) ? 8 : 0);
    }
}
