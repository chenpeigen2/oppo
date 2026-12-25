package com.android.systemui.user;

import android.content.Context;
import android.content.pm.UserInfo;
import android.graphics.drawable.Drawable;
import android.os.UserManager;
import com.android.settingslib.users.UserCreatingDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class UserCreator {
    private final Executor bgExecutor;
    private final Context context;
    private final Executor mainExecutor;
    private final UserManager userManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.user.UserCreator$createUser$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Runnable $errorCallback;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Consumer $successCallback;
        public /* synthetic */ UserCreatingDialog $userCreationProgressDialog;
        public /* synthetic */ Drawable $userIcon;
        public /* synthetic */ Object $userName;
        public /* synthetic */ UserCreator this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    UserInfo userInfoCreateUser = this.this$0.userManager.createUser((String) this.$userName, "android.os.usertype.full.SECONDARY", 0);
                    Executor executor = this.this$0.mainExecutor;
                    UserCreatingDialog userCreatingDialog = this.$userCreationProgressDialog;
                    Runnable runnable = this.$errorCallback;
                    UserCreator userCreator = this.this$0;
                    Consumer consumer = this.$successCallback;
                    Drawable drawable = this.$userIcon;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(1);
                    anonymousClass1.$userName = userInfoCreateUser;
                    anonymousClass1.$userCreationProgressDialog = userCreatingDialog;
                    anonymousClass1.$errorCallback = runnable;
                    anonymousClass1.this$0 = userCreator;
                    anonymousClass1.$successCallback = consumer;
                    anonymousClass1.$userIcon = drawable;
                    VarHandle.storeStoreFence();
                    executor.execute(anonymousClass1);
                    break;
                default:
                    if (((UserInfo) this.$userName) != null) {
                        Executor executor2 = this.this$0.bgExecutor;
                        Drawable drawable2 = this.$userIcon;
                        UserCreator userCreator2 = this.this$0;
                        UserInfo userInfo = (UserInfo) this.$userName;
                        UserCreator$createUser$1$1$1 userCreator$createUser$1$1$1 = new UserCreator$createUser$1$1$1();
                        userCreator$createUser$1$1$1.$userIcon = drawable2;
                        userCreator$createUser$1$1$1.this$0 = userCreator2;
                        userCreator$createUser$1$1$1.$user = userInfo;
                        VarHandle.storeStoreFence();
                        executor2.execute(userCreator$createUser$1$1$1);
                        this.$userCreationProgressDialog.dismiss();
                        this.$successCallback.accept((UserInfo) this.$userName);
                        break;
                    } else {
                        this.$userCreationProgressDialog.dismiss();
                        this.$errorCallback.run();
                        break;
                    }
            }
        }
    }

    public UserCreator(Context context, UserManager userManager, Executor executor, Executor executor2) {
        this.context = context;
        this.userManager = userManager;
        this.mainExecutor = executor;
        this.bgExecutor = executor2;
    }

    public final boolean canCreateAdminUser() {
        return UserManager.isMultipleAdminEnabled() && !this.userManager.hasUserRestriction("no_grant_admin");
    }

    public final void createUser(String str, Drawable drawable, Consumer<UserInfo> consumer, Runnable runnable) {
        UserCreatingDialog userCreatingDialog = new UserCreatingDialog(this.context);
        userCreatingDialog.show();
        Executor executor = this.bgExecutor;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
        anonymousClass1.this$0 = this;
        anonymousClass1.$userName = str;
        anonymousClass1.$userCreationProgressDialog = userCreatingDialog;
        anonymousClass1.$errorCallback = runnable;
        anonymousClass1.$successCallback = consumer;
        anonymousClass1.$userIcon = drawable;
        VarHandle.storeStoreFence();
        executor.execute(anonymousClass1);
    }

    public final boolean isUserAdmin() {
        return this.userManager.isAdminUser();
    }

    public final void setUserAdmin(int i) {
        this.userManager.setUserAdmin(i);
    }
}
