package com.android.wm.shell.pip2.phone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class PipMenuView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ PipMenuView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                ((PipMenuView) obj).hideMenu();
                break;
            case 1:
                ((PipMenuView) obj).lambda$showMenu$3();
                break;
            case 2:
                ((PipMenuView) obj).lambda$onActionViewClicked$7();
                break;
            default:
                ((PhonePipMenuController) obj).onPipExpand();
                break;
        }
    }
}
