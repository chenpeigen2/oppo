package com.android.wm.shell.common;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.UserHandle;
import android.os.UserManager;
import android.util.SparseArray;
import com.android.wm.shell.sysui.ShellController;
import com.android.wm.shell.sysui.ShellInit;
import com.android.wm.shell.sysui.UserChangeListener;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class UserProfileContexts {
    private final Context baseContext;
    private final SparseArray<Context> currentProfilesContext = new SparseArray<>();
    private final ShellController shellController;
    private final int shellUserId;
    private Context userContext;

    public UserProfileContexts(Context context, ShellController shellController, ShellInit shellInit) {
        this.baseContext = context;
        this.shellController = shellController;
        this.shellUserId = context.getUserId();
        shellInit.addInitCallback(new Runnable() { // from class: com.android.wm.shell.common.UserProfileContexts.1
            @Override // java.lang.Runnable
            public final void run() {
                UserProfileContexts.this.onInit();
            }
        }, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onInit() {
        this.shellController.addUserChangeListener(new UserChangeListener() { // from class: com.android.wm.shell.common.UserProfileContexts.onInit.1
            @Override // com.android.wm.shell.sysui.UserChangeListener
            public void onUserChanged(int i, Context context) {
                UserProfileContexts.this.currentProfilesContext.clear();
                UserProfileContexts.this.userContext = context;
                UserProfileContexts.this.currentProfilesContext.put(i, context);
                if (i != UserProfileContexts.this.shellUserId) {
                    UserProfileContexts.this.currentProfilesContext.put(UserProfileContexts.this.shellUserId, UserProfileContexts.this.baseContext);
                }
            }

            @Override // com.android.wm.shell.sysui.UserChangeListener
            public void onUserProfilesChanged(List<? extends UserInfo> list) {
                UserProfileContexts.this.updateProfilesContexts(list);
            }
        });
        int currentUser = ActivityManager.getCurrentUser();
        UserManager userManager = (UserManager) this.baseContext.getSystemService(UserManager.class);
        this.userContext = this.baseContext.createContextAsUser(UserHandle.of(currentUser), 0);
        updateProfilesContexts(userManager.getProfiles(currentUser));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateProfilesContexts(List<? extends UserInfo> list) {
        int i;
        Iterator<? extends UserInfo> it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UserInfo next = it.next();
            if (!this.currentProfilesContext.contains(next.id)) {
                this.currentProfilesContext.put(next.id, this.baseContext.createContextAsUser(next.getUserHandle(), 0));
            }
        }
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        int size = this.currentProfilesContext.size();
        for (i = 0; i < size; i++) {
            int iKeyAt = this.currentProfilesContext.keyAt(i);
            if (iKeyAt != this.shellUserId) {
                List<? extends UserInfo> list2 = list;
                if ((list2 instanceof Collection) && list2.isEmpty()) {
                    listCreateListBuilder.add(Integer.valueOf(iKeyAt));
                } else {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        if (((UserInfo) it2.next()).id == iKeyAt) {
                            break;
                        }
                    }
                    listCreateListBuilder.add(Integer.valueOf(iKeyAt));
                }
            }
        }
        Iterator it3 = CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder).iterator();
        while (it3.hasNext()) {
            this.currentProfilesContext.remove(((Number) it3.next()).intValue());
        }
    }

    public final Context get(int i) {
        return this.currentProfilesContext.get(i);
    }

    public final Context getOrCreate(int i) {
        Context context = this.currentProfilesContext.get(i);
        if (context != null) {
            return context;
        }
        Context contextCreateContextAsUser = this.baseContext.createContextAsUser(UserHandle.of(i), 0);
        this.currentProfilesContext.set(i, contextCreateContextAsUser);
        return contextCreateContextAsUser;
    }

    public final Context getUserContext() {
        Context context = this.userContext;
        if (context != null) {
            return context;
        }
        return null;
    }
}
