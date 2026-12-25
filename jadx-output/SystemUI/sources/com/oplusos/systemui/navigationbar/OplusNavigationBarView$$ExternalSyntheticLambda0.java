package com.oplusos.systemui.navigationbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusNavigationBarView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusNavigationBarView f$0;

    public /* synthetic */ OplusNavigationBarView$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws NumberFormatException {
        int i = this.$r8$classId;
        OplusNavigationBarView oplusNavigationBarView = this.f$0;
        switch (i) {
            case 0:
                int i2 = OplusNavigationBarView.$r8$clinit;
                oplusNavigationBarView.setNavBarVirtualKeyHapticFeedbackEnabled(true);
                break;
            default:
                int i3 = OplusNavigationBarView.$r8$clinit;
                oplusNavigationBarView.getInflaterView().resizeLayout();
                break;
        }
    }
}
