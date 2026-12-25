package com.android.systemui.shade.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeScene$$ExternalSyntheticLambda3 implements Function0 {
    public /* synthetic */ ShadeSceneContentViewModel f$0;
    public /* synthetic */ ContentScope f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Float.valueOf(this.f$0.calculateBlur(this.f$1.getLayoutState().getTransitionState()));
    }
}
