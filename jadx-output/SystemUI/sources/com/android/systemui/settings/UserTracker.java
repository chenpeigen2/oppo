package com.android.systemui.settings;

import android.content.ContentResolver;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import java.util.List;
import java.util.concurrent.Executor;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface UserTracker extends UserContentResolverProvider, UserContextProvider {
    void addCallback(Callback callback, Executor executor);

    @Override // com.android.systemui.settings.UserContextProvider
    /* synthetic */ Context createCurrentUserContext(Context context);

    @Override // com.android.systemui.settings.UserContentResolverProvider
    /* synthetic */ ContentResolver getUserContentResolver();

    @Override // com.android.systemui.settings.UserContextProvider
    /* synthetic */ Context getUserContext();

    UserHandle getUserHandle();

    int getUserId();

    UserInfo getUserInfo();

    List<UserInfo> getUserProfiles();

    void removeCallback(Callback callback);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Callback {
        default void onBeforeUserSwitching(int i, Runnable runnable) {
            onBeforeUserSwitching(i);
            runnable.run();
        }

        default void onProfilesChanged(List<UserInfo> list) {
        }

        default void onUserChanged(int i, Context context) {
        }

        default void onUserChanging(int i, Context context, Runnable runnable) {
            onUserChanging(i, context);
            runnable.run();
        }

        default void onBeforeUserSwitching(int i) {
        }

        default void onUserChanging(int i, Context context) {
        }
    }
}
