package com.android.systemui.screencapture.record.largescreen.ui.compose;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class RegionBoxKt$RegionBox$4$1 implements Function1 {
    public /* synthetic */ Function0 $onCaptureClick;
    public /* synthetic */ RegionBoxState $state;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z;
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
        Key.Companion companion = Key.Companion;
        if ((Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3487getEnterEK5gGoQ()) || Key.m3402equalsimpl0(KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl), companion.m3635getSpacebarEK5gGoQ())) && KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3706getKeyDownCS__XNY() && this.$state.getRect() != null) {
            this.$onCaptureClick.invoke();
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
