package com.android.systemui.volume.panel.component.volume.ui.composable;

import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderState;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class GridVolumeSlidersKt$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ SliderViewModel f$0;
    public /* synthetic */ SliderState f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        this.f$0.toggleMuted(this.f$1);
        return Unit.INSTANCE;
    }
}
