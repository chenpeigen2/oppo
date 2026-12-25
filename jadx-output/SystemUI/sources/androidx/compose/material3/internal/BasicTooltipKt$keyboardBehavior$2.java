package androidx.compose.material3.internal;

import android.view.KeyEvent;
import androidx.compose.material3.TooltipState;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BasicTooltipKt$keyboardBehavior$2 implements Function1 {
    public /* synthetic */ MutableState $forceKeyboardFocusable;
    public /* synthetic */ boolean $hasAction;
    public /* synthetic */ MutableState $receivedKeyboardFocus;
    public /* synthetic */ TooltipState $state;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        MutableState mutableState = this.$forceKeyboardFocusable;
        TooltipState tooltipState = this.$state;
        if (!tooltipState.isVisible()) {
            mutableState.setValue(Boolean.FALSE);
        } else {
            if (this.$hasAction && KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3706getKeyDownCS__XNY() && Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), Key.Companion.m3648getTabEK5gGoQ())) {
                Boolean bool = Boolean.TRUE;
                mutableState.setValue(bool);
                return bool;
            }
            if (KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3706getKeyDownCS__XNY() && Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), Key.Companion.m3490getEscapeEK5gGoQ())) {
                this.$receivedKeyboardFocus.setValue(Boolean.FALSE);
                tooltipState.dismiss();
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }
}
