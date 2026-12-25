package com.android.systemui.media.controls.ui.controller;

import android.view.View;
import android.widget.ImageButton;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda16 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ ImageButton f$1;

    public /* synthetic */ MediaControlPanel$$ExternalSyntheticLambda16(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                MediaControlPanel mediaControlPanel = this.f$0;
                ImageButton imageButton = this.f$1;
                mediaControlPanel.mMediaCarouselController.getMediaCarouselScrollHandler().scrollByStep(-1);
                mediaControlPanel.mMultiRippleController.play(mediaControlPanel.createTouchRippleAnimation(imageButton));
                break;
            default:
                MediaControlPanel mediaControlPanel2 = this.f$0;
                ImageButton imageButton2 = this.f$1;
                mediaControlPanel2.mMediaCarouselController.getMediaCarouselScrollHandler().scrollByStep(1);
                mediaControlPanel2.mMultiRippleController.play(mediaControlPanel2.createTouchRippleAnimation(imageButton2));
                break;
        }
    }
}
