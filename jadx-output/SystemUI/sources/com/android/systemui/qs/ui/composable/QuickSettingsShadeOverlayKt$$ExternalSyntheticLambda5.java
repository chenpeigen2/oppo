package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.MutableState;
import com.android.systemui.development.ui.viewmodel.BuildNumberViewModel;
import com.android.systemui.qs.panels.ui.viewmodel.toolbar.ToolbarViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda5 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return Integer.valueOf(((Number) ((MutableState) obj).getValue()).intValue());
            case 1:
                ((AudioStreamSliderViewModel) obj).onValueChangeFinished();
                return Unit.INSTANCE;
            case 2:
                return ((BuildNumberViewModel.Factory) obj).create();
            default:
                return ((ToolbarViewModel.Factory) obj).create();
        }
    }
}
