package com.android.systemui.qs.composefragment;

import androidx.compose.animation.core.AnimationSpecKt;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.systemui.qs.composefragment.ui.ToEditModeKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QSFragmentCompose$$ExternalSyntheticLambda34 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        TransitionBuilder transitionBuilder = (TransitionBuilder) obj;
        int i = QSFragmentCompose.$r8$clinit;
        transitionBuilder.setSpec(AnimationSpecKt.tween$default(500, 0, null, 6));
        ToEditModeKt.toEditMode(transitionBuilder);
        return Unit.INSTANCE;
    }
}
