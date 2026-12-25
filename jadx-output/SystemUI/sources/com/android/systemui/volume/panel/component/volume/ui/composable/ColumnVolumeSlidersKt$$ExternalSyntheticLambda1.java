package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SliderViewModel f$0;
    public /* synthetic */ State f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                this.f$0.toggleMuted((SliderState) this.f$1.getValue());
                break;
            default:
                this.f$0.toggleMuted((SliderState) this.f$1.getValue());
                break;
        }
        return Unit.INSTANCE;
    }
}
