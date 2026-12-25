package com.android.systemui.media.dialog;

import android.view.View;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1 implements View.OnClickListener {
    public /* synthetic */ MediaDevice $device;
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object this$0;

    public /* synthetic */ MediaOutputAdapterBase$MediaDeviceViewHolderBase$renderItem$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                ((MediaOutputAdapterBase.MediaDeviceViewHolderBase) this.this$0).transferOutput(this.$device);
                break;
            case 1:
                ((MediaOutputAdapterBase.MediaDeviceViewHolderBase) this.this$0).transferOutput(this.$device);
                break;
            case 2:
                ((MediaOutputAdapterBase.MediaDeviceViewHolderBase) this.this$0).transferOutput(this.$device);
                break;
            case 3:
                ((MediaOutputAdapterBase.MediaDeviceViewHolderBase) this.this$0).transferOutput(this.$device);
                break;
            default:
                ((MediaSwitchingController) this.this$0).tryToLaunchInAppRoutingIntent(this.$device.getId(), view);
                break;
        }
    }
}
