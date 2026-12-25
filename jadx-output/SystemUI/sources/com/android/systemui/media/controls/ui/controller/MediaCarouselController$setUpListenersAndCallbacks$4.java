package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.ui.controller.MediaHostStatesManager;
import com.android.systemui.media.controls.ui.view.MediaHostState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaCarouselController$setUpListenersAndCallbacks$4 implements MediaHostStatesManager.Callback {
    public /* synthetic */ MediaCarouselController this$0;

    @Override // com.android.systemui.media.controls.ui.controller.MediaHostStatesManager.Callback
    public final void onHostStateChanged(int i, MediaHostState mediaHostState) throws Throwable {
        MediaCarouselController mediaCarouselController = this.this$0;
        if (mediaCarouselController.updateUserVisibility != null) {
            mediaCarouselController.getUpdateUserVisibility().invoke();
        }
        int i2 = mediaCarouselController.desiredLocation;
        if (i == i2) {
            mediaCarouselController.onDesiredLocationChanged(i2, mediaHostState, false, 200L, 0L);
        }
    }
}
