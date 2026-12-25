package com.android.systemui.media.controls.domain.pipeline;

import com.android.systemui.media.controls.domain.pipeline.MediaDeviceManager;
import com.android.systemui.media.controls.shared.model.MediaDeviceData;
import com.android.systemui.media.controls.shared.model.SuggestionData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MediaDeviceManager$Entry$updateCurrent$1 implements Runnable {
    public /* synthetic */ Object $newCurrent;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ MediaDeviceManager this$0;
    public /* synthetic */ MediaDeviceManager.Entry this$1;

    public /* synthetic */ MediaDeviceManager$Entry$updateCurrent$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                MediaDeviceManager.access$processDevice(this.this$0, this.this$1.getKey(), this.this$1.getOldKey(), (MediaDeviceData) this.$newCurrent);
                break;
            default:
                MediaDeviceManager.access$processSuggestionData(this.this$0, this.this$1.getKey(), this.this$1.getOldKey(), (SuggestionData) this.$newCurrent);
                break;
        }
    }
}
