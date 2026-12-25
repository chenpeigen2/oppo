package com.android.systemui.user;

import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.android.internal.util.UserIcons;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserCreator$createUser$1$1$1 implements Runnable {
    public /* synthetic */ UserInfo $user;
    public /* synthetic */ Drawable $userIcon;
    public /* synthetic */ UserCreator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        Drawable defaultUserIcon = this.$userIcon;
        Resources resources = this.this$0.context.getResources();
        if (defaultUserIcon == null) {
            defaultUserIcon = UserIcons.getDefaultUserIcon(resources, this.$user.id, false);
        }
        this.this$0.userManager.setUserIcon(this.$user.id, UserIcons.convertToBitmapAtUserIconSize(resources, defaultUserIcon));
    }
}
