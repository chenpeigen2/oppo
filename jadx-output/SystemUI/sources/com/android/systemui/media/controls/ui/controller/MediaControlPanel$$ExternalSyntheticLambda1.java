package com.android.systemui.media.controls.ui.controller;

import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.surfaceeffects.view.loadingeffect.LoadingEffect;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                MediaControlPanel mediaControlPanel = (MediaControlPanel) obj;
                if (!mediaControlPanel.mMetadataAnimationHandler.isRunning()) {
                    mediaControlPanel.mMediaViewController.refreshState();
                    break;
                }
                break;
            case 1:
                MediaControlPanel mediaControlPanel2 = (MediaControlPanel) obj;
                MediaButton semanticActions = mediaControlPanel2.mMediaData.getSemanticActions();
                mediaControlPanel2.bindScrubbingTime(mediaControlPanel2.mMediaData);
                List list = MediaControlPanel.SEMANTIC_ACTIONS_HIDE_WHEN_SCRUBBING;
                MediaControlPanel$$ExternalSyntheticLambda8 mediaControlPanel$$ExternalSyntheticLambda8 = new MediaControlPanel$$ExternalSyntheticLambda8();
                mediaControlPanel$$ExternalSyntheticLambda8.f$0 = mediaControlPanel2;
                mediaControlPanel$$ExternalSyntheticLambda8.f$1 = semanticActions;
                VarHandle.storeStoreFence();
                list.forEach(mediaControlPanel$$ExternalSyntheticLambda8);
                if (!mediaControlPanel2.mMetadataAnimationHandler.isRunning()) {
                    mediaControlPanel2.mMediaViewController.refreshState();
                    break;
                }
                break;
            default:
                ((LoadingEffect) obj).finish();
                break;
        }
    }
}
