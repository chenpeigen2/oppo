package com.android.systemui.qs.ui.composable;

import androidx.compose.runtime.State;
import com.android.systemui.scene.shared.model.Scenes;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsScene$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ QuickSettingsScene$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return ((QuickSettingsScene) obj).actionsViewModelFactory.create();
            case 1:
                return ((QuickSettingsScene) obj).contentViewModelFactory.create();
            case 2:
                return ((QuickSettingsScene) obj).notificationsPlaceholderViewModelFactory.create(Scenes.QuickSettings);
            default:
                return Float.valueOf(((Number) ((State) obj).getValue()).floatValue());
        }
    }
}
