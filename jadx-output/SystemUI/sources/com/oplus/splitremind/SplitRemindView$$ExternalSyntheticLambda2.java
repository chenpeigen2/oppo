package com.oplus.splitremind;

import com.oplus.splitremind.SplitRemindView;
import com.oplus.splitscreen.observer.CloseSystemDialogObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitRemindView$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ CloseSystemDialogObserver.OnCloseSystemDialogListener f$0;

    public /* synthetic */ SplitRemindView$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        CloseSystemDialogObserver.OnCloseSystemDialogListener onCloseSystemDialogListener = this.f$0;
        switch (i) {
            case 0:
                ((SplitRemindView) onCloseSystemDialogListener).showInner();
                break;
            case 1:
                ((SplitRemindView.SplitRemindTipsManager) onCloseSystemDialogListener).lambda$showTipsImpl$0();
                break;
            default:
                ((SplitRemindView.SplitRemindTipsManager) onCloseSystemDialogListener).showTipsImpl();
                break;
        }
    }
}
