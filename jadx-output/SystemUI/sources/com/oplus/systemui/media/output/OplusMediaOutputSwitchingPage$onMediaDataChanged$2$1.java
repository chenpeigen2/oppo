package com.oplus.systemui.media.output;

import com.android.systemui.media.controls.ui.viewmodel.SeekBarViewModel;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputSwitchingPage$onMediaDataChanged$2$1 implements Runnable {
    public /* synthetic */ SeekBarViewModel $it;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaOutputSwitchingPage this$0;

    public /* synthetic */ OplusMediaOutputSwitchingPage$onMediaDataChanged$2$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.$it.updateController(this.this$0.mediaController, null);
                break;
            default:
                this.$it.updateController(this.this$0.mediaController, null);
                break;
        }
    }
}
