package com.android.systemui.media.controls.ui.controller;

import android.util.Log;
import androidx.constraintlayout.widget.ConstraintSet$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaDataManager;
import com.android.systemui.media.controls.shared.model.MediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda19 implements Runnable {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ MediaData f$1;

    @Override // java.lang.Runnable
    public final void run() {
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaData mediaData = this.f$1;
        if (mediaControlPanel.mKey == null) {
            Log.w("MediaControlPanel", "Dismiss media with null notification. Token uid=" + mediaData.getToken().getUid());
        } else {
            mediaControlPanel.closeGuts(false);
            if (((MediaDataManager) mediaControlPanel.mMediaDataManagerLazy.get()).dismissMediaData(mediaControlPanel.mKey, 334L, true)) {
                return;
            }
            ConstraintSet$$ExternalSyntheticOutline0.m(new StringBuilder("Manager failed to dismiss media "), mediaControlPanel.mKey, "MediaControlPanel");
            mediaControlPanel.mMediaCarouselController.removePlayer(mediaControlPanel.mKey, false, true);
        }
    }
}
