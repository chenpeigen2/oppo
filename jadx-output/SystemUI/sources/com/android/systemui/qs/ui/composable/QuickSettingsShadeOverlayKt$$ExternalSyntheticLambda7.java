package com.android.systemui.qs.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.compose.animation.scene.content.state.TransitionState;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlayKt$$ExternalSyntheticLambda7 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ContentScope f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean zIsIdle;
        int i = this.$r8$classId;
        ContentScope contentScope = this.f$0;
        switch (i) {
            case 0:
                zIsIdle = contentScope.getLayoutState().isIdle(contentScope.getContentKey());
                break;
            case 1:
                zIsIdle = contentScope.getLayoutState().getTransitionState() instanceof TransitionState.Idle;
                break;
            default:
                zIsIdle = contentScope.getLayoutState().getTransitionState() instanceof TransitionState.Idle;
                break;
        }
        return Boolean.valueOf(zIsIdle);
    }
}
