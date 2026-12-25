package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.AudioStreamSliderViewModel;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda10 implements Function1 {
    public /* synthetic */ AudioStreamSliderViewModel f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AudioStreamSliderViewModel audioStreamSliderViewModel = this.f$0;
        State state = this.f$1;
        audioStreamSliderViewModel.onValueChanged((SliderState) state.getValue(), ((Float) obj).floatValue());
        return Unit.INSTANCE;
    }
}
