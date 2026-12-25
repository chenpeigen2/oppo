package com.android.systemui.inputdevice.tutorial.ui.composable;

import android.view.KeyEvent;
import androidx.compose.runtime.MutableState;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import com.android.systemui.R;
import com.android.systemui.inputdevice.tutorial.ui.composable.TutorialActionState;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ActionKeyTutorialScreenKt$ActionKeyTutorialScreen$1$1 implements Function1 {
    public /* synthetic */ MutableState $actionState$delegate;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        if (Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), Key.Companion.m3548getMetaLeftEK5gGoQ()) && KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3707getKeyUpCS__XNY()) {
            this.$actionState$delegate.setValue(new TutorialActionState.Finished(R.raw.action_key_success));
        }
        return Boolean.TRUE;
    }
}
