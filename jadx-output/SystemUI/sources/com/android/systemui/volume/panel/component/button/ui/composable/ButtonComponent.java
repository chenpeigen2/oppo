package com.android.systemui.volume.panel.component.button.ui.composable;

import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.SnapshotMutableIntStateImpl;
import com.android.systemui.animation.Expandable;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ButtonComponent implements ComposeVolumePanelUiComponent {
    private final Function2 onClick;
    private final StateFlow viewModelFlow;

    public static Unit $r8$lambda$ui2WzcbO_PqILzvwsmtGgagFb2c(ButtonComponent buttonComponent, MutableIntState mutableIntState, Expandable expandable) {
        buttonComponent.onClick.invoke(expandable, Integer.valueOf(((SnapshotMutableIntStateImpl) mutableIntState).getIntValue()));
        return Unit.INSTANCE;
    }

    public ButtonComponent(StateFlow stateFlow, Function2 function2) {
        this.viewModelFlow = stateFlow;
        this.onClick = function2;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00f2  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0138  */
    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope r17, androidx.compose.ui.Modifier r18, androidx.compose.runtime.Composer r19, int r20) {
        /*
            Method dump skipped, instructions count: 379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.button.ui.composable.ButtonComponent.Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
