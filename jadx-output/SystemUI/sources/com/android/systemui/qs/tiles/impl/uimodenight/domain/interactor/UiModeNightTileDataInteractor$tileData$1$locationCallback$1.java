package com.android.systemui.qs.tiles.impl.uimodenight.domain.interactor;

import com.android.systemui.statusbar.policy.LocationController;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UiModeNightTileDataInteractor$tileData$1$locationCallback$1 implements LocationController.LocationChangeCallback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ UiModeNightTileDataInteractor this$0;

    @Override // com.android.systemui.statusbar.policy.LocationController.LocationChangeCallback
    public final void onLocationSettingsChanged(boolean z) {
        this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(UiModeNightTileDataInteractor.access$createModel(this.this$0));
    }
}
