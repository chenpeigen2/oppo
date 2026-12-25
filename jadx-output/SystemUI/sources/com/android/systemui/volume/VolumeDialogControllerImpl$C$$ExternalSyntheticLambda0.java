package com.android.systemui.volume;

import com.android.systemui.plugins.VolumeDialogController;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class VolumeDialogControllerImpl$C$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Map.Entry f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Boolean f$2;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Map.Entry entry = this.f$0;
                boolean z = this.f$1;
                ((VolumeDialogController.Callbacks) entry.getKey()).onCaptionEnabledStateChanged(Boolean.valueOf(z), this.f$2);
                break;
            default:
                Map.Entry entry2 = this.f$0;
                boolean z2 = this.f$1;
                ((VolumeDialogController.Callbacks) entry2.getKey()).onCaptionComponentStateChanged(Boolean.valueOf(z2), this.f$2);
                break;
        }
    }
}
