package com.android.systemui.volume.domain.interactor;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.android.settingslib.media.DeviceIconUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DeviceIconInteractor {
    private final Context context;
    private final DeviceIconUtil iconUtil;

    public DeviceIconInteractor(Context context) {
        this.context = context;
        this.iconUtil = new DeviceIconUtil(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable loadIcon(com.android.settingslib.bluetooth.CachedBluetoothDevice r6) {
        /*
            r5 = this;
            android.bluetooth.BluetoothDevice r0 = r6.getDevice()
            java.util.List r1 = com.android.settingslib.bluetooth.BluetoothUtils.BLUETOOTH_DEVICE_CLASS_HEADSET
            java.lang.String r1 = "settings_ui"
            java.lang.String r2 = "bt_advanced_header_enabled"
            r3 = 1
            boolean r1 = android.provider.DeviceConfig.getBoolean(r1, r2, r3)
            java.lang.String r2 = "BluetoothUtils"
            r4 = 0
            if (r1 != 0) goto L1b
            java.lang.String r0 = "isAdvancedDetailsHeader: advancedEnabled is false"
            android.util.Log.d(r2, r0)
        L19:
            r3 = r4
            goto L26
        L1b:
            boolean r0 = com.android.settingslib.bluetooth.BluetoothUtils.getBooleanMetaData(r0)
            if (r0 == 0) goto L19
            java.lang.String r0 = "isAdvancedDetailsHeader: untetheredHeadset is true"
            android.util.Log.d(r2, r0)
        L26:
            android.content.Context r5 = r5.context
            if (r3 == 0) goto L32
            r6 = 2131233981(0x7f080cbd, float:1.8084115E38)
            android.graphics.drawable.Drawable r5 = r5.getDrawable(r6)
            return r5
        L32:
            android.util.Pair r5 = com.android.settingslib.bluetooth.BluetoothUtils.getBtClassDrawableWithDescription(r5, r6)
            java.lang.Object r5 = r5.first
            android.graphics.drawable.Drawable r5 = (android.graphics.drawable.Drawable) r5
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.volume.domain.interactor.DeviceIconInteractor.loadIcon(com.android.settingslib.bluetooth.CachedBluetoothDevice):android.graphics.drawable.Drawable");
    }

    public final Drawable loadIcon(int i) {
        Context context = this.context;
        DeviceIconUtil deviceIconUtil = this.iconUtil;
        deviceIconUtil.getClass();
        return context.getDrawable(deviceIconUtil.getIconResIdFromMediaRouteType(DeviceIconUtil.AUDIO_DEVICE_TO_MEDIA_ROUTE_TYPE.get(i, -1)));
    }
}
