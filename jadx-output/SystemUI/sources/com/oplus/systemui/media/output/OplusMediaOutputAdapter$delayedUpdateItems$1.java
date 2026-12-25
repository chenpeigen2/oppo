package com.oplus.systemui.media.output;

import com.oplus.systemui.media.output.OplusMediaOutputAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$delayedUpdateItems$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((OplusMediaOutputAdapter) this.this$0).updateItems();
                break;
            default:
                ((OplusMediaOutputAdapter.MediaDeviceViewHolder) this.this$0).latestUpdateVolume = -1;
                break;
        }
    }
}
