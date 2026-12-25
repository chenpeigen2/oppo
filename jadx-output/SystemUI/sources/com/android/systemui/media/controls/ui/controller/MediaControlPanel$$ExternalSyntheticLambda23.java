package com.android.systemui.media.controls.ui.controller;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageButton;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.ui.MediaControlPanelExt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda23 implements View.OnClickListener {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ ImageButton f$1;
    public /* synthetic */ MediaAction f$2;
    public /* synthetic */ Runnable f$3;
    public /* synthetic */ Drawable f$4;
    public /* synthetic */ Drawable f$5;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        MediaControlPanel mediaControlPanel = this.f$0;
        ImageButton imageButton = this.f$1;
        MediaAction mediaAction = this.f$2;
        Runnable runnable = this.f$3;
        Object obj = this.f$4;
        Object obj2 = this.f$5;
        MediaControlPanelExt mediaControlPanelExt = mediaControlPanel.mExt;
        if (mediaControlPanelExt.isValidTap(mediaControlPanel.mFalsingManager, mediaControlPanel.mController)) {
            mediaControlPanel.mLogger.logTapAction(imageButton.getId(), mediaControlPanel.mUid, mediaControlPanel.mPackageName, mediaControlPanel.mInstanceId);
            mediaControlPanel.mWasPlaying = mediaControlPanel.isPlaying();
            mediaControlPanel.mButtonClicked = true;
            if (mediaAction.getContentDescription() != null) {
                mediaControlPanelExt.recordClickPanelButton(mediaControlPanel.mPackageName, mediaAction.getContentDescription());
            }
            runnable.run();
            if (!mediaControlPanelExt.isOplusLogic()) {
                mediaControlPanel.mMultiRippleController.play(mediaControlPanel.createTouchRippleAnimation(imageButton));
            }
            if (obj instanceof Animatable) {
                ((Animatable) obj).start();
            }
            if (obj2 instanceof Animatable) {
                ((Animatable) obj2).start();
            }
        }
    }
}
