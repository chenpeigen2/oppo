package com.oplus.systemui.qs.base.seek;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusQsVolumeSliderController$updateVolumeIconContentDescription$1 implements Runnable {
    public /* synthetic */ String $contentDescription;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQsVolumeSliderController this$0;

    public /* synthetic */ OplusQsVolumeSliderController$updateVolumeIconContentDescription$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                OplusQsVolumeIconView oplusQsVolumeIconView = this.this$0.volumeIconView;
                if (oplusQsVolumeIconView != null) {
                    oplusQsVolumeIconView.setContentDescription(this.$contentDescription);
                    break;
                }
                break;
            default:
                ((OplusQsBaseToggleSliderLayout) this.this$0.mView).setSliderContentDescription(this.$contentDescription);
                break;
        }
    }
}
