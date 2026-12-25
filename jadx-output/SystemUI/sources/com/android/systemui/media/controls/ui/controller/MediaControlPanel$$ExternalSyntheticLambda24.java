package com.android.systemui.media.controls.ui.controller;

import android.content.Intent;
import android.widget.ImageButton;
import com.android.systemui.media.controls.shared.model.MediaAction;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.ui.animation.AnimationBindHandler;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda24 implements Function0 {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ ImageButton f$1;
    public /* synthetic */ MediaAction f$2;
    public /* synthetic */ AnimationBindHandler f$3;
    public /* synthetic */ MediaButton f$4;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        MediaControlPanel mediaControlPanel = this.f$0;
        ImageButton imageButton = this.f$1;
        MediaAction mediaAction = this.f$2;
        AnimationBindHandler animationBindHandler = this.f$3;
        MediaButton mediaButton = this.f$4;
        Intent intent = MediaControlPanel.SETTINGS_INTENT;
        if (mediaAction == null) {
            animationBindHandler.unregisterAll();
            imageButton.setImageDrawable(null);
            imageButton.setContentDescription(null);
            imageButton.setEnabled(false);
            imageButton.setBackground(null);
        } else if (animationBindHandler.updateRebindId(mediaAction.getRebindId())) {
            animationBindHandler.unregisterAll();
            animationBindHandler.tryRegister(mediaAction.getIcon());
            animationBindHandler.tryRegister(mediaAction.getBackground());
            mediaControlPanel.bindButtonCommon(imageButton, mediaAction);
        }
        mediaControlPanel.setSemanticButtonVisibleAndAlpha(imageButton.getId(), mediaAction, mediaButton);
        return Unit.INSTANCE;
    }
}
