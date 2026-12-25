package com.android.systemui.statusbar.notification.usb;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.android.systemui.usb.UsbDialogHelper;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UsbConfirmActivityEx {
    public boolean shouldBlockDialog(Context context) {
        return false;
    }

    public boolean shouldSkipAOADialog(String str) {
        return false;
    }

    public void startActivity(Context context, Intent intent, ResolveInfo resolveInfo, UsbDialogHelper usbDialogHelper) {
    }
}
