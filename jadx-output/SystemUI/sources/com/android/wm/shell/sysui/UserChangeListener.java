package com.android.wm.shell.sysui;

import android.content.Context;
import android.content.pm.UserInfo;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface UserChangeListener {
    default void onUserChanged(int i, Context context) {
    }

    default void onUserProfilesChanged(List<UserInfo> list) {
    }
}
