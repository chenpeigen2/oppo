package com.android.systemui.qs.panels.ui.compose.infinitegrid;

import android.view.KeyEvent;
import androidx.compose.ui.input.key.Key;
import androidx.compose.ui.input.key.KeyEventType;
import androidx.compose.ui.input.key.KeyEvent_androidKt;
import com.android.systemui.qs.panels.ui.compose.selection.MutableSelectionState;
import com.android.systemui.qs.pipeline.shared.TileSpec;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class EditTileKt$keyboardShortcuts$1 implements Function1 {
    public /* synthetic */ Function0 $onResize;
    public /* synthetic */ MutableSelectionState $selectionState;
    public /* synthetic */ TileSpec $tileSpec;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        KeyEvent keyEventM3704unboximpl = ((androidx.compose.ui.input.key.KeyEvent) obj).m3704unboximpl();
        TileSpec tileSpec = this.$tileSpec;
        MutableSelectionState mutableSelectionState = this.$selectionState;
        boolean z = false;
        if (KeyEvent_androidKt.m3710getTypeZmokQxo(keyEventM3704unboximpl) == KeyEventType.Companion.m3707getKeyUpCS__XNY()) {
            long jM3709getKeyZmokQxo = KeyEvent_androidKt.m3709getKeyZmokQxo(keyEventM3704unboximpl);
            Key.Companion companion = Key.Companion;
            if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3487getEnterEK5gGoQ())) {
                mutableSelectionState.onTap(tileSpec);
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3528getMEK5gGoQ())) {
                mutableSelectionState.enterPlacementMode(tileSpec);
            } else if (Key.m3402equalsimpl0(jM3709getKeyZmokQxo, companion.m3615getREK5gGoQ())) {
                this.$onResize.invoke();
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
