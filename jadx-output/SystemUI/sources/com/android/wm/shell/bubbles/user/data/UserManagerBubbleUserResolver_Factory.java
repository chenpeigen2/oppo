package com.android.wm.shell.bubbles.user.data;

import android.os.UserManager;
import dagger.internal.Factory;
import dagger.internal.Provider;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserManagerBubbleUserResolver_Factory implements Factory {
    private final Provider userManagerProvider;

    private UserManagerBubbleUserResolver_Factory(Provider provider) {
        this.userManagerProvider = provider;
    }

    public static UserManagerBubbleUserResolver_Factory create(Provider provider) {
        return new UserManagerBubbleUserResolver_Factory(provider);
    }

    public static UserManagerBubbleUserResolver newInstance(UserManager userManager) {
        return new UserManagerBubbleUserResolver(userManager);
    }

    @Override // dagger.internal.Factory, dagger.internal.Provider, javax.inject.Provider, jakarta.inject.Provider
    public UserManagerBubbleUserResolver get() {
        return newInstance((UserManager) this.userManagerProvider.get());
    }
}
