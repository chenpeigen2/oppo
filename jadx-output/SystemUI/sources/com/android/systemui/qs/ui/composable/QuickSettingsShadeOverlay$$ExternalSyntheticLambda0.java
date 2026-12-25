package com.android.systemui.qs.ui.composable;

import com.android.compose.animation.scene.ContentScope;
import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.qs.ui.viewmodel.QuickSettingsShadeOverlayContentViewModel;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlay$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Activatable f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ QuickSettingsShadeOverlay$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        switch (this.$r8$classId) {
            case 0:
                return ((QuickSettingsShadeOverlay) this.f$0).contentViewModelFactory.create((CoroutineScope) this.f$1);
            default:
                return Float.valueOf(((QuickSettingsShadeOverlayContentViewModel) this.f$0).calculateTargetBlurRadius(((ContentScope) this.f$1).getLayoutState().getTransitionState()));
        }
    }
}
