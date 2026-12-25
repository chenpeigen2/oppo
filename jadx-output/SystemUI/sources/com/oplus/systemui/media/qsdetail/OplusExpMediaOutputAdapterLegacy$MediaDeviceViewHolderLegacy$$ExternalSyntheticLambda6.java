package com.oplus.systemui.media.qsdetail;

import android.view.View;
import com.android.systemui.media.dialog.MediaSwitchingController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda6(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                OplusExpMediaOutputAdapterLegacy oplusExpMediaOutputAdapterLegacy = OplusExpMediaOutputAdapterLegacy.this;
                oplusExpMediaOutputAdapterLegacy.getMController().setGroupListCollapsed(!oplusExpMediaOutputAdapterLegacy.getMController().isGroupListCollapsed());
                oplusExpMediaOutputAdapterLegacy.updateItems();
                break;
            default:
                ((MediaSwitchingController) obj).launchBluetoothPairing(view);
                break;
        }
    }
}
