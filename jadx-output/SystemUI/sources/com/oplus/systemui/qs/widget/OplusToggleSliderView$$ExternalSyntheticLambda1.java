package com.oplus.systemui.qs.widget;

import com.android.systemui.DependencyEx;
import com.android.systemui.qs.OplusQuickSettingsEx;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusToggleSliderView$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusToggleSliderView f$0;

    public /* synthetic */ OplusToggleSliderView$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        OplusToggleSliderView oplusToggleSliderView = this.f$0;
        switch (i) {
            case 0:
                oplusToggleSliderView.setupSliderProgressDrawable(((OplusQuickSettingsEx) DependencyEx.sDependency.getDependency(OplusQuickSettingsEx.class)).getPersonalityManagerEx().getLastShapeType());
                break;
            default:
                OplusToggleSliderView.$r8$lambda$igX4Djz0iLI9Pk8Tkm3WJ9GYG9M(oplusToggleSliderView);
                break;
        }
    }
}
