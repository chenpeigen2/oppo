package androidx.compose.foundation.text;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import androidx.compose.ui.input.key.KeyEvent_androidKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class DeadKeyCombiner {
    private Integer deadKeyCode;

    /* renamed from: consume-ZmokQxo, reason: not valid java name */
    public final Integer m694consumeZmokQxo(KeyEvent keyEvent) {
        int iM3711getUtf16CodePointZmokQxo = KeyEvent_androidKt.m3711getUtf16CodePointZmokQxo(keyEvent);
        if ((Integer.MIN_VALUE & iM3711getUtf16CodePointZmokQxo) != 0) {
            this.deadKeyCode = Integer.valueOf(iM3711getUtf16CodePointZmokQxo & Integer.MAX_VALUE);
            return null;
        }
        Integer num = this.deadKeyCode;
        if (num == null) {
            return Integer.valueOf(iM3711getUtf16CodePointZmokQxo);
        }
        this.deadKeyCode = null;
        Integer numValueOf = Integer.valueOf(KeyCharacterMap.getDeadChar(num.intValue(), iM3711getUtf16CodePointZmokQxo));
        Integer num2 = numValueOf.intValue() != 0 ? numValueOf : null;
        if (num2 != null) {
            iM3711getUtf16CodePointZmokQxo = num2.intValue();
        }
        return Integer.valueOf(iM3711getUtf16CodePointZmokQxo);
    }
}
