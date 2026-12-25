package com.android.settingslib.applications;

import android.content.Context;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.settingslib.applications.ApplicationsState;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ApplicationsState$AppEntry$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ApplicationsState.AppEntry f$0;
    public /* synthetic */ Context f$1;

    @Override // java.lang.Runnable
    public final void run() {
        ApplicationsState.AppEntry appEntry = this.f$0;
        Context context = this.f$1;
        boolean zIsManagedProfile = UserManager.get(context).isManagedProfile(UserHandle.getUserId(appEntry.info.uid));
        String str = appEntry.label;
        if (zIsManagedProfile) {
            appEntry.labelDescription = context.getString(R.string.accessibility_work_profile_app_description, str);
        } else {
            appEntry.labelDescription = str;
        }
    }
}
