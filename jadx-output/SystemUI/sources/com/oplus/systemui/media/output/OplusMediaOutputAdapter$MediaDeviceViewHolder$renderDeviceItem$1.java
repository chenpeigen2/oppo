package com.oplus.systemui.media.output;

import android.media.MediaRoute2Info;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.inputmethod.ui.viewmodel.ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0;
import com.android.systemui.media.dialog.MediaOutputAdapterBase;
import com.oplus.systemui.media.output.OplusMediaOutputAdapter;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputAdapter$MediaDeviceViewHolder$renderDeviceItem$1 implements LogUtil.IDebug {
    public /* synthetic */ MediaOutputAdapterBase.ConnectionState $connectionState;
    public /* synthetic */ MediaDevice $device;
    public /* synthetic */ MediaOutputAdapterBase.GroupStatus $groupStatus;
    public /* synthetic */ boolean $inAudioSharing;
    public /* synthetic */ boolean $inAudioSharingTemporary;
    public /* synthetic */ boolean $isWired;
    public /* synthetic */ int $role;
    public /* synthetic */ String $subtitle;
    public /* synthetic */ OplusMediaOutputAdapter this$0;

    @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
    public final String debugInfo() {
        OplusMediaOutputAdapter oplusMediaOutputAdapter = this.this$0;
        MediaDevice mediaDevice = this.$device;
        MediaRoute2Info routeInfo = mediaDevice.getRouteInfo();
        String address = routeInfo != null ? routeInfo.getAddress() : null;
        OplusMediaOutputAdapter.Companion companion = OplusMediaOutputAdapter.Companion;
        oplusMediaOutputAdapter.getClass();
        String strReplaceFullNameWithSecureChar = OplusMediaOutputAdapter.replaceFullNameWithSecureChar(address);
        String strReplaceFullNameWithSecureChar2 = OplusMediaOutputAdapter.replaceFullNameWithSecureChar(mediaDevice.getName());
        int deviceType = mediaDevice.getDeviceType();
        boolean z = this.$isWired;
        boolean z2 = this.$inAudioSharingTemporary;
        int i = oplusMediaOutputAdapter.deviceCount;
        int currentVolume = mediaDevice.getCurrentVolume();
        MediaOutputAdapterBase.ConnectionState connectionState = this.$connectionState;
        boolean z3 = this.$inAudioSharing;
        int i2 = this.$role;
        boolean zIsVolumeFixed = mediaDevice.isVolumeFixed();
        MediaOutputAdapterBase.GroupStatus groupStatus = this.$groupStatus;
        String str = this.$subtitle;
        boolean z4 = oplusMediaOutputAdapter.isVolumeFixed;
        StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("device.address: ", strReplaceFullNameWithSecureChar, "  device.name: ", strReplaceFullNameWithSecureChar2, " device.deviceType: ");
        ImeSwitcherMenuViewModel$MenuItem$$ExternalSyntheticOutline0.m(deviceType, " isWired: ", " inAudioSharingTemporary: ", sbM, z);
        PromptIconState$$ExternalSyntheticOutline0.m(i, " deviceCount:", " Volume: ", sbM, z2);
        sbM.append(currentVolume);
        sbM.append(" connectionState: ");
        sbM.append(connectionState);
        sbM.append(" sharing :");
        PromptIconState$$ExternalSyntheticOutline0.m(i2, " role:", " isVolumeFixed: ", sbM, z3);
        sbM.append(zIsVolumeFixed);
        sbM.append(" groupStatus: ");
        sbM.append(groupStatus);
        sbM.append(" subtitle: ");
        sbM.append(str);
        sbM.append(" isVolumeFixed:");
        sbM.append(z4);
        return sbM.toString();
    }
}
