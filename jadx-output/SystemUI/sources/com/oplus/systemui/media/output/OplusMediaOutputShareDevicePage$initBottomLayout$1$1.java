package com.oplus.systemui.media.output;

import android.view.View;
import com.oplus.systemui.media.output.data.BluetoothWrapper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputShareDevicePage$initBottomLayout$1$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusMediaOutputShareDevicePage this$0;

    public /* synthetic */ OplusMediaOutputShareDevicePage$initBottomLayout$1$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                BluetoothWrapper bluetoothWrapper = this.this$0.bluetoothWrapper;
                if (bluetoothWrapper != null) {
                    OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage = this.this$0;
                    oplusMediaOutputShareDevicePage.getPageManager().switchPage(new OplusMediaOutputConnectPage(oplusMediaOutputShareDevicePage.getContext(), oplusMediaOutputShareDevicePage.getPageManager(), oplusMediaOutputShareDevicePage.getAudioSharingInteractor(), bluetoothWrapper));
                    break;
                }
                break;
            default:
                this.this$0.getPageManager().removePage(this.this$0);
                break;
        }
    }
}
