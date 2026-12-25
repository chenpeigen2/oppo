package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.unit.Dp;
import com.android.compose.PlatformSliderColors;
import com.android.compose.grid.GridsKt;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import com.heytap.accessory.constant.AFConstants;
import java.lang.invoke.VarHandle;
import java.util.List;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class GridVolumeSlidersKt {
    public static final void GridVolumeSliders(List<? extends SliderViewModel> list, PlatformSliderColors platformSliderColors, Modifier modifier, Composer composer, int i, int i2) {
        int i3;
        Composer composerStartRestartGroup = composer.startRestartGroup(1558765346);
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changedInstance(list) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= (i & 64) == 0 ? composerStartRestartGroup.changed(platformSliderColors) : composerStartRestartGroup.changedInstance(platformSliderColors) ? 32 : 16;
        }
        int i4 = i2 & 4;
        if (i4 != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 256 : 128;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 147) != 146, i3 & 1)) {
            if (i4 != 0) {
                modifier = Modifier.Companion;
            }
            Modifier modifier2 = modifier;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1558765346, i3, -1, "com.android.systemui.volume.panel.component.volume.ui.composable.GridVolumeSliders (GridVolumeSliders.kt:32)");
            }
            if (list.isEmpty()) {
                Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
                return;
            }
            float fM4514constructorimpl = Dp.m4514constructorimpl(16.0f);
            float fM4514constructorimpl2 = Dp.m4514constructorimpl(24.0f);
            GridVolumeSlidersKt$$ExternalSyntheticLambda0 gridVolumeSlidersKt$$ExternalSyntheticLambda0 = new GridVolumeSlidersKt$$ExternalSyntheticLambda0();
            gridVolumeSlidersKt$$ExternalSyntheticLambda0.f$0 = list;
            gridVolumeSlidersKt$$ExternalSyntheticLambda0.f$1 = platformSliderColors;
            VarHandle.storeStoreFence();
            GridsKt.m4961VerticalGrid1yyLQnY(2, modifier2, fM4514constructorimpl, fM4514constructorimpl2, false, ComposableLambdaKt.rememberComposableLambda(-523607116, true, gridVolumeSlidersKt$$ExternalSyntheticLambda0, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & AFConstants.ACTION_DEVICE_CONNECTION_TIMEOUT) | 200070, 16);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            modifier = modifier2;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            GridVolumeSlidersKt$$ExternalSyntheticLambda1 gridVolumeSlidersKt$$ExternalSyntheticLambda1 = new GridVolumeSlidersKt$$ExternalSyntheticLambda1();
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$0 = list;
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$1 = platformSliderColors;
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$2 = modifier;
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$3 = i;
            gridVolumeSlidersKt$$ExternalSyntheticLambda1.f$4 = i2;
            VarHandle.storeStoreFence();
            scopeUpdateScopeEndRestartGroup.updateScope(gridVolumeSlidersKt$$ExternalSyntheticLambda1);
        }
    }
}
