package com.android.systemui.shade.ui.composable;

import com.android.systemui.lifecycle.Activatable;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.shade.ui.viewmodel.ShadeSceneContentViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ShadeScene$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Activatable f$0;

    public /* synthetic */ ShadeScene$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Activatable activatable = this.f$0;
        switch (i) {
            case 0:
                return ((ShadeScene) activatable).contentViewModelFactory.create();
            case 1:
                return ((ShadeScene) activatable).notificationsPlaceholderViewModelFactory.create(Scenes.Shade);
            case 2:
                return ((ShadeScene) activatable).actionsViewModelFactory.create();
            default:
                return ((ShadeSceneContentViewModel) activatable).getShadeHeaderViewModelFactory().create(false);
        }
    }
}
