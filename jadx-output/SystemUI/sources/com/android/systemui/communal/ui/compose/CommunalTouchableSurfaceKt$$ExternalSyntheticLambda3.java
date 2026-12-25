package com.android.systemui.communal.ui.compose;

import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.viewmodel.BaseCommunalViewModel;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class CommunalTouchableSurfaceKt$$ExternalSyntheticLambda3 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CommunalViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        CommunalViewModel communalViewModel = this.f$0;
        switch (i) {
            case 0:
                BaseCommunalViewModel.changeScene$default(communalViewModel, CommunalScenes.Blank, "closed by accessibility", null, 12);
                break;
            default:
                communalViewModel.onOpenWidgetEditor(false);
                break;
        }
        return Boolean.TRUE;
    }
}
