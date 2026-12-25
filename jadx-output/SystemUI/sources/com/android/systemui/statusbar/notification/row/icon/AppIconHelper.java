package com.android.systemui.statusbar.notification.row.icon;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import com.android.launcher3.util.UserIconInfo;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface AppIconHelper {
    Drawable getUnbadgedIcon(String str, UserHandle userHandle);

    UserIconInfo getUserIconInfo(UserHandle userHandle);
}
