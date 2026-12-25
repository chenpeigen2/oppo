package com.oplus.systemui.media.qsdetail;

import android.widget.CompoundButton;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;
import com.oplus.systemui.media.qsdetail.OplusExpMediaOutputAdapterLegacy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusExpMediaOutputAdapterLegacy$MediaDeviceViewHolderLegacy$$ExternalSyntheticLambda1 implements CompoundButton.OnCheckedChangeListener {
    public /* synthetic */ OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy f$0;
    public /* synthetic */ MediaOutputAdapterBase.GroupStatus f$1;
    public /* synthetic */ MediaDevice f$2;

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        OplusExpMediaOutputAdapterLegacy.MediaDeviceViewHolderLegacy mediaDeviceViewHolderLegacy = this.f$0;
        MediaOutputAdapterBase.GroupStatus groupStatus = this.f$1;
        mediaDeviceViewHolderLegacy.onGroupActionTriggered(!groupStatus.getSelected(), this.f$2);
    }
}
