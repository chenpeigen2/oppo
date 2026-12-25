package com.android.systemui.statusbar.notification.row.icon;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.util.UserIconInfo;
import com.android.settingslib.Utils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppIconHelperImpl implements AppIconHelper {
    private final Context sysuiContext;

    public AppIconHelperImpl(Context context) {
        this.sysuiContext = context;
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.AppIconHelper
    public Drawable getUnbadgedIcon(String str, UserHandle userHandle) {
        PackageManager packageManager = this.sysuiContext.getPackageManager();
        return packageManager.getApplicationInfoAsUser(str, 8192, userHandle.getIdentifier()).loadUnbadgedIcon(packageManager);
    }

    @Override // com.android.systemui.statusbar.notification.row.icon.AppIconHelper
    public UserIconInfo getUserIconInfo(UserHandle userHandle) {
        return Utils.fetchUserIconInfo(this.sysuiContext, userHandle);
    }
}
