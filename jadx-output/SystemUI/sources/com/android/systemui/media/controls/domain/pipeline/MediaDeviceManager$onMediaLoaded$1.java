package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.shared.model.MediaData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class MediaDeviceManager$onMediaLoaded$1 implements Runnable {
    public /* synthetic */ MediaData $data;
    public /* synthetic */ String $key;
    public /* synthetic */ String $oldKey;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager this$0;

    public /* synthetic */ MediaDeviceManager$onMediaLoaded$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager.access$processDevice(this.this$0, this.$key, this.$oldKey, this.$data.getDevice());
                break;
            default:
                MediaDeviceManager.access$onMediaLoaded(this.this$0, this.$key, this.$oldKey, this.$data);
                break;
        }
    }
}
