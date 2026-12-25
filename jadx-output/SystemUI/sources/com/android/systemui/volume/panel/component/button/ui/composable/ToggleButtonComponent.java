package com.android.systemui.volume.panel.component.button.ui.composable;

import com.android.systemui.volume.panel.component.button.ui.viewmodel.ButtonViewModel;
import com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.flow.StateFlow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ToggleButtonComponent implements ComposeVolumePanelUiComponent {
    private final Function1 onCheckedChange;
    private final StateFlow viewModelFlow;

    public static Unit $r8$lambda$N4G2tWt3OiGVHAczPCNkEkqDoRA(ToggleButtonComponent toggleButtonComponent, ButtonViewModel buttonViewModel) {
        toggleButtonComponent.onCheckedChange.invoke(Boolean.valueOf(!buttonViewModel.isActive));
        return Unit.INSTANCE;
    }

    public ToggleButtonComponent(StateFlow stateFlow, Function1 function1) {
        this.viewModelFlow = stateFlow;
        this.onCheckedChange = function1;
    }

    /* JADX WARN: Removed duplicated region for block: B:47:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00e5  */
    @Override // com.android.systemui.volume.panel.ui.composable.ComposeVolumePanelUiComponent
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope r23, androidx.compose.ui.Modifier r24, androidx.compose.runtime.Composer r25, int r26) {
        /*
            Method dump skipped, instructions count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.panel.component.button.ui.composable.ToggleButtonComponent.Content(com.android.systemui.volume.panel.ui.composable.VolumePanelComposeScope, androidx.compose.ui.Modifier, androidx.compose.runtime.Composer, int):void");
    }
}
