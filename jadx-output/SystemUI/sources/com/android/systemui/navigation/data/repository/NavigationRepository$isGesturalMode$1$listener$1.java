package com.android.systemui.navigation.data.repository;

import com.android.systemui.navigationbar.NavigationModeController;
import com.android.systemui.shared.system.QuickStepContract;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class NavigationRepository$isGesturalMode$1$listener$1 implements NavigationModeController.ModeChangedListener {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;

    @Override // com.android.systemui.navigationbar.NavigationModeController.ModeChangedListener
    public final void onNavigationModeChanged(int i) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(QuickStepContract.isGesturalMode(i)));
    }
}
