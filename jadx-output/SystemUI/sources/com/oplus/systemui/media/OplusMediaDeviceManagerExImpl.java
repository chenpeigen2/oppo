package com.oplus.systemui.media;

import android.content.Context;
import android.content.res.Resources;
import android.media.RoutingSessionInfo;
import android.media.session.MediaController;
import com.android.settingslib.media.BluetoothMediaDevice;
import com.android.settingslib.media.InfoMediaDevice;
import com.android.settingslib.media.MediaDevice;
import com.android.systemui.R;
import com.android.systemui.media.MediaDeviceDrawableResult;
import com.android.systemui.media.OplusMediaDeviceManagerEx;
import com.oplus.bluetooth.OplusA2dpSharingManager;
import com.oplus.systemui.qs.utils.BluetoothIconUtil;
import com.oplus.systemui.qs.utils.MediaDeviceIconHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class OplusMediaDeviceManagerExImpl extends OplusMediaDeviceManagerEx {
    private final Context context;

    public OplusMediaDeviceManagerExImpl(Context context) {
        this.context = context;
    }

    @Override // com.android.systemui.media.OplusMediaDeviceManagerEx
    public MediaDeviceDrawableResult getMediaDrawable(MediaDevice mediaDevice) {
        int bluetoothResIdIgnoreMic = mediaDevice instanceof BluetoothMediaDevice ? BluetoothIconUtil.getBluetoothResIdIgnoreMic(((BluetoothMediaDevice) mediaDevice).getCachedDevice(), true) : mediaDevice instanceof InfoMediaDevice ? R.drawable.status_bar_qs_cast_inactive : ((mediaDevice == null || mediaDevice.getDeviceType() != 3) && (mediaDevice == null || mediaDevice.getDeviceType() != 2)) ? R.drawable.status_bar_qs_bt_cellphone_ic : R.drawable.status_bar_qs_icon_music_wired;
        if (OplusA2dpSharingManager.getOplusA2dpSharingManager().inSharingMode()) {
            bluetoothResIdIgnoreMic = R.drawable.status_bar_qs_bt_device_switch_sharing;
        } else if (bluetoothResIdIgnoreMic == R.drawable.status_bar_qs_bt_cellphone_ic) {
            bluetoothResIdIgnoreMic = R.drawable.status_bar_qs_bt_device_switch;
        }
        if (bluetoothResIdIgnoreMic != 0) {
            return new MediaDeviceDrawableResult(this.context.getResources().getDrawable(bluetoothResIdIgnoreMic, this.context.getTheme()), this.context.getResources().getDrawable(MediaDeviceIconHelper.toNoThemeResId(bluetoothResIdIgnoreMic), this.context.getTheme()), bluetoothResIdIgnoreMic);
        }
        return super.getMediaDrawable(mediaDevice);
    }

    @Override // com.android.systemui.media.OplusMediaDeviceManagerEx
    public String getPhoneName(MediaDevice mediaDevice, MediaController mediaController, RoutingSessionInfo routingSessionInfo) {
        String string;
        CharSequence name;
        String string2;
        if (mediaController != null && routingSessionInfo == null) {
            return null;
        }
        if (routingSessionInfo != null && (name = routingSessionInfo.getName()) != null && (string2 = name.toString()) != null) {
            return string2;
        }
        if (mediaDevice instanceof BluetoothMediaDevice) {
            return ((BluetoothMediaDevice) mediaDevice).getName();
        }
        if (mediaDevice instanceof InfoMediaDevice) {
            return ((InfoMediaDevice) mediaDevice).getName();
        }
        if ((mediaDevice != null && mediaDevice.getDeviceType() == 3) || (mediaDevice != null && mediaDevice.getDeviceType() == 2)) {
            return mediaDevice.getName();
        }
        Resources resources = this.context.getResources();
        if (resources != null && (string = resources.getString(R.string.media_out_put_this_device_name)) != null) {
            return string;
        }
        if (mediaDevice != null) {
            return mediaDevice.getName();
        }
        return null;
    }
}
