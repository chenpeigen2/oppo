package com.android.systemui.media.controls.domain.pipeline;

import android.media.session.MediaController;
import android.media.session.PlaybackState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaActionsKt$getCustomAction$1 implements Runnable {
    public /* synthetic */ MediaController $controller;
    public /* synthetic */ PlaybackState.CustomAction $customAction;

    @Override // java.lang.Runnable
    public final void run() {
        MediaController.TransportControls transportControls = this.$controller.getTransportControls();
        PlaybackState.CustomAction customAction = this.$customAction;
        transportControls.sendCustomAction(customAction, customAction.getExtras());
    }
}
