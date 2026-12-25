package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda0 implements Function1 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderViewModel f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$r8$classId) {
            case 0:
                SliderViewModel sliderViewModel = this.f$0;
                State state = this.f$1;
                sliderViewModel.onValueChanged((SliderState) state.getValue(), ((Float) obj).floatValue());
                break;
            default:
                SliderViewModel sliderViewModel2 = this.f$0;
                State state2 = this.f$1;
                sliderViewModel2.onValueChanged((SliderState) state2.getValue(), ((Float) obj).floatValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
