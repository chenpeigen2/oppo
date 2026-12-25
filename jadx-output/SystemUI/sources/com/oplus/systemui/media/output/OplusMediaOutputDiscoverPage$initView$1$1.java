package com.oplus.systemui.media.output;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputDiscoverPage$initView$1$1 implements View.OnClickListener {
    public /* synthetic */ OplusMediaOutputDiscoverPage this$0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        this.this$0.getPageManager().removePage(this.this$0);
        this.this$0.getAudioSharingInteractor().stopScan();
    }
}
