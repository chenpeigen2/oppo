package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import com.android.systemui.media.controls.ui.view.MediaViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda9 implements View.OnLongClickListener {
    public /* synthetic */ MediaControlPanel f$0;

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaViewController mediaViewController = mediaControlPanel.mMediaViewController;
        if (mediaControlPanel.mFalsingManager.isFalseLongTap(1)) {
            return true;
        }
        if (mediaViewController.isGutsVisible) {
            mediaControlPanel.closeGuts(false);
            return true;
        }
        MediaViewHolder mediaViewHolder = mediaControlPanel.mMediaViewHolder;
        if (mediaViewHolder != null) {
            mediaViewHolder.getGutsViewHolder().marquee(true, 234L, "MediaViewHolder");
        }
        if (!mediaViewController.isGutsVisible) {
            mediaViewController.isGutsVisible = true;
            mediaViewController.animateNextStateChange = true;
            mediaViewController.animationDuration = 234L;
            mediaViewController.animationDelay = 0L;
            mediaViewController.setCurrentState(mediaViewController.currentStartLocation, mediaViewController.currentEndLocation, mediaViewController.currentTransitionProgress, false, true);
        }
        if (mediaControlPanel.mMediaViewHolder != null) {
            mediaControlPanel.bindPlayerContentDescription(mediaControlPanel.mMediaData);
        }
        mediaControlPanel.mLogger.logLongPressOpen(mediaControlPanel.mUid, mediaControlPanel.mPackageName, mediaControlPanel.mInstanceId);
        return true;
    }
}
