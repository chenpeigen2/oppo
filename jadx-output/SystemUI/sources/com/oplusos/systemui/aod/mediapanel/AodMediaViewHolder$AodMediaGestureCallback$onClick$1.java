package com.oplusos.systemui.aod.mediapanel;

import com.oplusos.systemui.aod.mediapanel.AodMediaViewHolder;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class AodMediaViewHolder$AodMediaGestureCallback$onClick$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ AodMediaViewHolder this$0;
    public /* synthetic */ AodMediaViewHolder.AodMediaGestureCallback this$1;

    public /* synthetic */ AodMediaViewHolder$AodMediaGestureCallback$onClick$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                IBackSreenCallBack iBackSreenCallBack = this.this$0.blackScreenCallBack;
                if (iBackSreenCallBack != null) {
                    ((AodMediaControlPanel) iBackSreenCallBack).onElementClick(this.this$1.resId);
                    break;
                }
                break;
            default:
                IBackSreenCallBack iBackSreenCallBack2 = this.this$0.blackScreenCallBack;
                if (iBackSreenCallBack2 != null) {
                    ((AodMediaControlPanel) iBackSreenCallBack2).onElementClick(this.this$1.resId);
                    break;
                }
                break;
        }
    }
}
