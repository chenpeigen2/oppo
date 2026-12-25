package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceManager$Entry$onDeviceListUpdate$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager.Entry this$0;

    public /* synthetic */ MediaDeviceManager$Entry$onDeviceListUpdate$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager.Entry entry = this.this$0;
                int i = MediaDeviceManager.Entry.$r8$clinit;
                entry.updateCurrent(true);
                break;
            case 1:
                MediaDeviceManager.Entry entry2 = this.this$0;
                int i2 = MediaDeviceManager.Entry.$r8$clinit;
                entry2.updateCurrent(true);
                break;
            case 2:
                MediaDeviceManager.Entry entry3 = this.this$0;
                int i3 = MediaDeviceManager.Entry.$r8$clinit;
                entry3.updateCurrent(true);
                break;
            default:
                this.this$0.getSuggestedDeviceManager().requestDeviceSuggestion();
                break;
        }
    }
}
