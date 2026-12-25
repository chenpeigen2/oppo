package com.android.settingslib.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.hardware.hdmi.HdmiControlManager;
import android.hardware.hdmi.HdmiDeviceInfo;
import android.hardware.hdmi.HdmiPortInfo;
import android.os.Build;
import android.os.SystemProperties;
import android.util.Log;
import com.android.systemui.R;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PhoneMediaDevice extends MediaDevice {
    public DeviceIconUtil mDeviceIconUtil;
    public String mSummary;

    public static String getHdmiOutDeviceName(Context context) {
        HdmiPortInfo hdmiPortInfo;
        String displayName;
        if (context.checkCallingOrSelfPermission("android.permission.HDMI_CEC") != 0) {
            Log.w("PhoneMediaDevice", "Could not get HDMI device name, android.permission.HDMI_CEC denied");
            return null;
        }
        HdmiControlManager hdmiControlManager = (HdmiControlManager) context.getSystemService(HdmiControlManager.class);
        Iterator it = hdmiControlManager.getPortInfo().iterator();
        while (true) {
            if (!it.hasNext()) {
                hdmiPortInfo = null;
                break;
            }
            hdmiPortInfo = (HdmiPortInfo) it.next();
            if (hdmiPortInfo.getType() == 1) {
                break;
            }
        }
        if (hdmiPortInfo == null) {
            return null;
        }
        for (HdmiDeviceInfo hdmiDeviceInfo : hdmiControlManager.getConnectedDevices()) {
            if (hdmiDeviceInfo.getPortId() == hdmiPortInfo.getId() && (displayName = hdmiDeviceInfo.getDisplayName()) != null && !displayName.isEmpty()) {
                return displayName;
            }
        }
        return null;
    }

    public static String getMediaTransferThisDeviceName(Context context) {
        return context.getPackageManager().hasSystemFeature("android.software.leanback") ? Build.MODEL : Arrays.asList(SystemProperties.get("ro.build.characteristics").split(",")).contains("tablet") ? context.getString(R.string.media_transfer_this_device_name_tablet) : context.getPackageManager().hasSystemFeature("android.hardware.type.pc") ? context.getString(R.string.media_transfer_this_device_name_desktop) : context.getString(R.string.media_transfer_this_device_name);
    }

    public int getDrawableResId() {
        return this.mDeviceIconUtil.getIconResIdFromMediaRouteType(this.mRouteInfo.getType());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public Drawable getIcon() {
        return getIconWithoutBackground();
    }

    @Override // com.android.settingslib.media.MediaDevice
    public Drawable getIconWithoutBackground() {
        return this.mContext.getDrawable(getDrawableResId());
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getId() {
        return this.mRouteInfo.getId();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    @Override // com.android.settingslib.media.MediaDevice
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getName() {
        /*
            r7 = this;
            android.content.Context r0 = r7.mContext
            android.media.MediaRoute2Info r7 = r7.mRouteInfo
            android.content.pm.PackageManager r1 = r0.getPackageManager()
            java.lang.String r2 = "android.software.leanback"
            boolean r1 = r1.hasSystemFeature(r2)
            int r2 = r7.getType()
            r3 = 2
            if (r2 == r3) goto Lad
            r3 = 3
            r4 = 2131954602(0x7f130baa, float:1.9545708E38)
            java.lang.String r5 = "android.hardware.type.pc"
            if (r2 == r3) goto L96
            r3 = 4
            if (r2 == r3) goto L96
            r3 = 5
            if (r2 == r3) goto L8e
            r3 = 6
            if (r2 == r3) goto L86
            r3 = 19
            if (r2 == r3) goto L7e
            r3 = 22
            if (r2 == r3) goto L6a
            r3 = 29
            r6 = 2131954584(0x7f130b98, float:1.9545671E38)
            if (r2 == r3) goto L54
            switch(r2) {
                case 9: goto L4a;
                case 10: goto L54;
                case 11: goto L6a;
                case 12: goto L6a;
                case 13: goto L41;
                default: goto L38;
            }
        L38:
            r7 = 2131954581(0x7f130b95, float:1.9545665E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        L41:
            r7 = 2131954583(0x7f130b97, float:1.954567E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        L4a:
            if (r1 == 0) goto L4f
            r6 = 2131957021(0x7f13151d, float:1.9550614E38)
        L4f:
            java.lang.String r7 = r0.getString(r6)
            goto Lb1
        L54:
            if (r1 == 0) goto L65
            java.lang.String r7 = getHdmiOutDeviceName(r0)
            if (r7 == 0) goto L5d
            goto Lb1
        L5d:
            r7 = 2131957016(0x7f131518, float:1.9550604E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        L65:
            java.lang.String r7 = r0.getString(r6)
            goto Lb1
        L6a:
            android.content.pm.PackageManager r1 = r0.getPackageManager()
            boolean r1 = r1.hasSystemFeature(r5)
            if (r1 == 0) goto L79
            java.lang.CharSequence r7 = r7.getName()
            goto Lb1
        L79:
            java.lang.String r7 = r0.getString(r4)
            goto Lb1
        L7e:
            r7 = 2131954579(0x7f130b93, float:1.9545661E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        L86:
            r7 = 2131954582(0x7f130b96, float:1.9545667E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        L8e:
            r7 = 2131954578(0x7f130b92, float:1.954566E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        L96:
            android.content.pm.PackageManager r7 = r0.getPackageManager()
            boolean r7 = r7.hasSystemFeature(r5)
            if (r7 == 0) goto La8
            r7 = 2131954586(0x7f130b9a, float:1.9545675E38)
            java.lang.String r7 = r0.getString(r7)
            goto Lb1
        La8:
            java.lang.String r7 = r0.getString(r4)
            goto Lb1
        Lad:
            java.lang.String r7 = getMediaTransferThisDeviceName(r0)
        Lb1:
            java.lang.String r7 = r7.toString()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.media.PhoneMediaDevice.getName():java.lang.String");
    }

    @Override // com.android.settingslib.media.MediaDevice
    public int getSelectionBehavior() {
        return 1;
    }

    @Override // com.android.settingslib.media.MediaDevice
    public String getSummary() {
        if (!this.mContext.getPackageManager().hasSystemFeature("android.software.leanback")) {
            return this.mSummary;
        }
        int type = this.mRouteInfo.getType();
        if (type == 2) {
            return this.mContext.getString(R.string.tv_media_transfer_internal_speakers);
        }
        if (type == 10) {
            String hdmiOutDeviceName = getHdmiOutDeviceName(this.mContext);
            Context context = this.mContext;
            return hdmiOutDeviceName == null ? context.getString(R.string.tv_media_transfer_connected) : context.getString(R.string.tv_media_transfer_arc_subtitle);
        }
        if (type != 29) {
            return null;
        }
        String hdmiOutDeviceName2 = getHdmiOutDeviceName(this.mContext);
        Context context2 = this.mContext;
        return hdmiOutDeviceName2 == null ? context2.getString(R.string.tv_media_transfer_connected) : context2.getString(R.string.tv_media_transfer_earc_subtitle);
    }

    @Override // com.android.settingslib.media.MediaDevice
    public final boolean isConnected() {
        return true;
    }
}
