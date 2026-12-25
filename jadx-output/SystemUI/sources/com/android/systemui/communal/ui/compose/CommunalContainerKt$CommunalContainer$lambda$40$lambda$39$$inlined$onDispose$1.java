package com.android.systemui.communal.ui.compose;

import androidx.compose.runtime.DisposableEffectResult;
import com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator;
import com.android.systemui.communal.ui.viewmodel.CommunalViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CommunalContainerKt$CommunalContainer$lambda$40$lambda$39$$inlined$onDispose$1 implements DisposableEffectResult {
    public /* synthetic */ Object $dataSourceDelegator$inlined;
    public final /* synthetic */ int $r8$classId;

    @Override // androidx.compose.runtime.DisposableEffectResult
    public final void dispose() {
        switch (this.$r8$classId) {
            case 0:
                ((CommunalSceneDataSourceDelegator) this.$dataSourceDelegator$inlined).setDelegate(null);
                break;
            default:
                ((CommunalViewModel) this.$dataSourceDelegator$inlined).setTransitionState(null);
                break;
        }
    }
}
