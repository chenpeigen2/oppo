package com.android.systemui.qs.ui.composable;

import com.android.systemui.scene.shared.model.Overlays;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class QuickSettingsShadeOverlay$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QuickSettingsShadeOverlay f$0;

    public /* synthetic */ QuickSettingsShadeOverlay$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        QuickSettingsShadeOverlay quickSettingsShadeOverlay = this.f$0;
        switch (i) {
            case 0:
                return quickSettingsShadeOverlay.notificationsPlaceholderViewModelFactory.create(Overlays.QuickSettingsShade);
            default:
                return quickSettingsShadeOverlay.actionsViewModelFactory.create();
        }
    }
}
