package com.oplus.systemui.qs.media;

import com.oplus.systemui.qs.media.OplusQsBaseMediaPanelView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusQsBaseMediaPanelView$updateMultiLightForCurrentTrack$1$1 implements Runnable {
    public /* synthetic */ boolean $isFirstSong;
    public /* synthetic */ boolean $isSameSong;
    public /* synthetic */ OplusQsBaseMediaPanelView this$0;

    @Override // java.lang.Runnable
    public final void run() {
        OplusQsBaseMediaPanelView oplusQsBaseMediaPanelView = this.this$0;
        boolean z = (this.$isSameSong || this.$isFirstSong) ? false : true;
        OplusQsBaseMediaPanelView.Companion companion = OplusQsBaseMediaPanelView.Companion;
        oplusQsBaseMediaPanelView.refreshMultiLightEffect("normal", z);
    }
}
