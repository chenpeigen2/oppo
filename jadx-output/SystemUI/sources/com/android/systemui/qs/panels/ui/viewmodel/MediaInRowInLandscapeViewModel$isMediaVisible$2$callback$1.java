package com.android.systemui.qs.panels.ui.viewmodel;

import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;
import kotlinx.coroutines.channels.ProducerScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaInRowInLandscapeViewModel$isMediaVisible$2$callback$1 implements MediaHostStatesManager.Callback {
    public /* synthetic */ ProducerScope $$this$conflatedCallbackFlow;
    public /* synthetic */ MediaInRowInLandscapeViewModel this$0;

    @Override // com.android.systemui.media.controls.ui.controller.MediaHostStatesManager.Callback
    public final void onHostStateChanged(int i, MediaHostState mediaHostState) {
        if (i == this.this$0.inLocation) {
            this.$$this$conflatedCallbackFlow.mo11133trySendJP2dKIU(Boolean.valueOf(mediaHostState.getVisible()));
        }
    }
}
