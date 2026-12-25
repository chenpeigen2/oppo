package com.android.systemui.screencapture.record.smallscreen.player.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class VideoPlayerViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ VideoPlayerViewModel f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        if (this.f$0.getPlayer() == null) {
            return null;
        }
        float videoWidth = r2.getVideoWidth() / r2.getVideoHeight();
        Float fValueOf = Float.valueOf(videoWidth);
        if (videoWidth > 0.0f) {
            return fValueOf;
        }
        return null;
    }
}
