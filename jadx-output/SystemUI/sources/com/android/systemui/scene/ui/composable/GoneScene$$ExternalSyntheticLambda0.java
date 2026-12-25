package com.android.systemui.scene.ui.composable;

import com.android.systemui.scene.shared.model.Scenes;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class GoneScene$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ GoneScene f$0;

    public /* synthetic */ GoneScene$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        GoneScene goneScene = this.f$0;
        switch (i) {
            case 0:
                return goneScene.viewModelFactory.create();
            default:
                return goneScene.notificationsPlaceholderViewModelFactory.create(Scenes.Gone);
        }
    }
}
