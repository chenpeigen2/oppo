package com.oplus.systemui.media.qsdetail;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusExpMediaOutputAdapter$initView$3 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusExpMediaOutputAdapter this$0;

    public /* synthetic */ OplusExpMediaOutputAdapter$initView$3(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.mMediaOutputController.tryToLaunchMediaApplication(view);
                break;
            case 1:
                this.this$0.mMediaOutputController.tryToLaunchMediaApplication(view);
                break;
            case 2:
                OplusExpMediaOutputAdapter.access$onStopButtonClick(this.this$0);
                break;
            default:
                OplusExpMediaOutputAdapter.access$onStopButtonClick(this.this$0);
                break;
        }
    }
}
