package com.oplus.systemui.qs.media;

import com.android.systemui.media.controls.shared.model.MediaData;
import com.oplusos.systemui.common.observer.IObserverListener;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQsMediaPanelViewController$mObserverListener$1 implements IObserverListener {
    public /* synthetic */ OplusQsMediaPanelViewController this$0;

    @Override // com.oplusos.systemui.common.observer.IObserverListener
    public final void onChange(boolean z) {
        MediaData mediaDataSelectPlayingOnes = OplusQsMediaUtil.selectPlayingOnes();
        if (mediaDataSelectPlayingOnes != null ? Intrinsics.areEqual(mediaDataSelectPlayingOnes.isPlaying(), Boolean.TRUE) : false) {
            return;
        }
        ((OplusQsBaseMediaPanelView) this.this$0.mView).unBindMediaData();
    }
}
