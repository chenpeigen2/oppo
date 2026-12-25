package com.android.systemui.volume.panel.component.volume.ui.composable;

import androidx.compose.animation.AnimatedVisibilityScope;
import com.android.systemui.volume.panel.component.volume.slider.ui.viewmodel.SliderViewModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class ColumnVolumeSlidersKt$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((SliderViewModel) obj).onValueChangeFinished();
                return Unit.INSTANCE;
            case 1:
                ((SliderViewModel) obj).onValueChangeFinished();
                return Unit.INSTANCE;
            default:
                AnimatedVisibilityScope animatedVisibilityScope = (AnimatedVisibilityScope) obj;
                return Boolean.valueOf(animatedVisibilityScope.getTransition().getCurrentState() == animatedVisibilityScope.getTransition().getTargetState() && !animatedVisibilityScope.getTransition().isRunning());
        }
    }
}
