package com.oplus.systemui.statusbar.notification.usb;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ResolveInfo;
import android.os.UserHandle;
import android.util.Log;
import com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx;
import com.oplus.systemui.usb.OplusUsbAOASkipPackages;
import com.oplus.systemui.usb.OplusUsbBackend;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class UsbResolverActivityExImpl extends UsbResolverActivityEx {
    @Override // com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx
    public ResolveInfo getInfo() {
        return getMInfo();
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx
    public Intent getIntentInInfo() {
        return getMIntentInInfo();
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx
    public void setOcarComponent(ResolveInfo resolveInfo, Intent intent) {
        if (OplusUsbAOASkipPackages.INSTANCE.shouldSkipAOADialog(resolveInfo.getComponentInfo().packageName)) {
            setMInfo(resolveInfo);
            Log.d("UsbResolverActivity", "action of target: " + intent.getAction());
            setMIntentInInfo(new Intent(intent));
            Intent mIntentInInfo = getMIntentInInfo();
            if (mIntentInInfo != null) {
                mIntentInInfo.addFlags(50331648);
            }
            ActivityInfo activityInfo = resolveInfo.activityInfo;
            Intent mIntentInInfo2 = getMIntentInInfo();
            if (mIntentInInfo2 != null) {
                mIntentInInfo2.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
            }
        }
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx
    public boolean shouldBlockDialog(Context context) {
        return OplusUsbBackend.getInstance(context).shouldBlockService();
    }

    @Override // com.android.systemui.statusbar.notification.usb.UsbResolverActivityEx
    public boolean startOcarActivity(Activity activity, int i) {
        String str;
        ActivityInfo activityInfo;
        Intent mIntentInInfo = getMIntentInInfo();
        if (mIntentInInfo == null) {
            return false;
        }
        try {
            ResolveInfo mInfo = getMInfo();
            if (mInfo == null || (activityInfo = mInfo.activityInfo) == null || (str = activityInfo.packageName) == null) {
                str = "unknown";
            }
            Log.d("UsbResolverActivity", "startActivity for skip AOA package: ".concat(str));
            activity.startActivityAsUser(mIntentInInfo, null, UserHandle.of(i));
            return true;
        } catch (ActivityNotFoundException e) {
            Log.e("UsbResolverActivity", "startActivity failed for skip AOA package", e);
            return true;
        }
    }
}
