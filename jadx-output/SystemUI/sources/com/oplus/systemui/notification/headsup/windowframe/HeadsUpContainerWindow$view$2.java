package com.oplus.systemui.notification.headsup.windowframe;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class HeadsUpContainerWindow$view$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ HeadsUpContainerWindow this$0;

    public /* synthetic */ HeadsUpContainerWindow$view$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                HeadsUpContainerWindow.access$initExcludeRegion(this.this$0);
                break;
            case 1:
                this.this$0.notifySizeOrLocationChanged(null);
                break;
            default:
                HeadsUpCOUItouchMotionAnimator touchMotion = this.this$0.getTouchMotion();
                if (touchMotion != null) {
                    touchMotion.onConfigChanged();
                }
                this.this$0.notifySizeOrLocationChanged(null);
                break;
        }
    }
}
