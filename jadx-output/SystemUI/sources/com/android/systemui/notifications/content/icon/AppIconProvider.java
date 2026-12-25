package com.android.systemui.notifications.content.icon;

import android.graphics.drawable.Drawable;
import android.os.UserHandle;
import java.util.Collection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AppIconProvider {
    Drawable getOrFetchAppIcon(String str, UserHandle userHandle, String str2);

    Drawable getOrFetchSkeletonAppIcon(String str, UserHandle userHandle);

    void purgeCache(Collection<String> collection);
}
