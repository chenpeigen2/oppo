package com.android.systemui.occluded.ui.composable;

import com.android.systemui.scene.shared.model.Scenes;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class OccludedScene$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OccludedScene f$0;

    public /* synthetic */ OccludedScene$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        OccludedScene occludedScene = this.f$0;
        switch (i) {
            case 0:
                return occludedScene.notificationsPlaceholderViewModelFactory.create(Scenes.Occluded);
            default:
                return occludedScene.viewModelFactory.create();
        }
    }
}
