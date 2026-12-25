package com.android.systemui.statusbar.notification.usb;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UsbResolverActivityEx {
    private ResolveInfo mInfo;
    private Intent mIntentInInfo;

    public ResolveInfo getInfo() {
        return null;
    }

    public Intent getIntentInInfo() {
        return null;
    }

    public final ResolveInfo getMInfo() {
        return this.mInfo;
    }

    public final Intent getMIntentInInfo() {
        return this.mIntentInInfo;
    }

    public final void setMInfo(ResolveInfo resolveInfo) {
        this.mInfo = resolveInfo;
    }

    public final void setMIntentInInfo(Intent intent) {
        this.mIntentInInfo = intent;
    }

    public void setOcarComponent(ResolveInfo resolveInfo, Intent intent) {
    }

    public boolean shouldBlockDialog(Context context) {
        return false;
    }

    public boolean startOcarActivity(Activity activity, int i) {
        return false;
    }
}
