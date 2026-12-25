package com.oplus.systemui.aod.bitmoji.triggers;

import com.oplus.systemui.aod.bitmoji.triggers.TGIFTrigger;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class TGIFTrigger$mCallback$1$onTimeChanged$1 implements Runnable {
    public /* synthetic */ boolean $inTGIFTime;
    public /* synthetic */ TGIFTrigger this$0;

    @Override // java.lang.Runnable
    public final void run() {
        TGIFTrigger tGIFTrigger = this.this$0;
        TGIFTrigger.Companion companion = TGIFTrigger.Companion;
        tGIFTrigger.mBitmojiManager.onTriggerChanged(TGIFTrigger.TRIGGER_ID, this.$inTGIFTime);
    }
}
