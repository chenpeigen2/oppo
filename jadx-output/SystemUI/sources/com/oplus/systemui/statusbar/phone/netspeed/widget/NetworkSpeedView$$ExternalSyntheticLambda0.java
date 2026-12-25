package com.oplus.systemui.statusbar.phone.netspeed.widget;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class NetworkSpeedView$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ NetworkSpeedView f$0;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        NetworkSpeedView networkSpeedView = this.f$0;
        switch (i) {
            case 0:
                int i2 = NetworkSpeedView.$r8$clinit;
                networkSpeedView.mSpeedNumber.setVisibility(0);
                networkSpeedView.mSpeedUnit.setVisibility(0);
                break;
            default:
                int i3 = NetworkSpeedView.$r8$clinit;
                networkSpeedView.mSpeedNumber.setVisibility(4);
                networkSpeedView.mSpeedUnit.setVisibility(4);
                break;
        }
    }
}
