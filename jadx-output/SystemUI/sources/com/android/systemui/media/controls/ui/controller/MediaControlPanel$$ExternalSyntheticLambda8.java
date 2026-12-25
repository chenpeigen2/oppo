package com.android.systemui.media.controls.ui.controller;

import android.content.Intent;
import com.android.systemui.media.controls.shared.model.MediaButton;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class MediaControlPanel$$ExternalSyntheticLambda8 implements Consumer {
    public /* synthetic */ MediaControlPanel f$0;
    public /* synthetic */ MediaButton f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        MediaControlPanel mediaControlPanel = this.f$0;
        MediaButton mediaButton = this.f$1;
        Integer num = (Integer) obj;
        Intent intent = MediaControlPanel.SETTINGS_INTENT;
        mediaControlPanel.setSemanticButtonVisibleAndAlpha(num.intValue(), mediaButton.getActionById(num.intValue()), mediaButton);
    }
}
