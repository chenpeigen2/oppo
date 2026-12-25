package com.oplus.systemui.biometrics.finger.udfps;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OnScreenBrightnessUtils$forceRefreshInBG$2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OnScreenBrightnessUtils this$0;

    public /* synthetic */ OnScreenBrightnessUtils$forceRefreshInBG$2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OnScreenBrightnessUtils.access$forceRefresh(this.this$0);
                break;
            default:
                OnScreenBrightnessUtils.access$updateDimAlpha(this.this$0);
                break;
        }
    }
}
