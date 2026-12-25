package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.pm.UserInfo;
import android.content.res.Resources;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.UserHandle;
import android.os.UserManager;
import android.provider.ContactsContract;
import android.util.Log;
import com.android.internal.util.UserIcons;
import com.android.settingslib.drawable.UserIconDrawable;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.UserInfoController;
import io.grpc.Status$$ExternalSyntheticBUOutline0;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class UserInfoControllerImpl implements UserInfoController {
    public final ArrayList mCallbacks = new ArrayList();
    public final Context mContext;
    public final AnonymousClass2 mProfileReceiver;
    public String mUserAccount;
    public final UserTracker.Callback mUserChangedCallback;
    public Drawable mUserDrawable;
    public AnonymousClass3 mUserInfoTask;
    public String mUserName;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserInfoQueryResult {
        public Drawable mAvatar;
        public String mName;
        public String mUserAccount;

        public Drawable getAvatar() {
            return this.mAvatar;
        }

        public String getName() {
            return this.mName;
        }

        public String getUserAccount() {
            return this.mUserAccount;
        }
    }

    public UserInfoControllerImpl(Context context, Executor executor, UserTracker userTracker, BroadcastDispatcher broadcastDispatcher) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.android.systemui.statusbar.policy.UserInfoControllerImpl.2
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                if ("android.provider.Contacts.PROFILE_CHANGED".equals(action) || "android.intent.action.USER_INFO_CHANGED".equals(action)) {
                    if (intent.getIntExtra("android.intent.extra.user_handle", getSendingUserId()) == UserInfoControllerImpl.this.mUserTracker.getUserId()) {
                        UserInfoControllerImpl.this.reloadUserInfo();
                    }
                }
            }
        };
        this.mContext = context;
        this.mUserTracker = userTracker;
        userTracker.addCallback(anonymousClass1, executor);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("android.provider.Contacts.PROFILE_CHANGED");
        intentFilter.addAction("android.intent.action.USER_INFO_CHANGED");
        broadcastDispatcher.registerReceiver(broadcastReceiver, intentFilter, null, UserHandle.ALL, 2);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        UserInfoController.OnUserInfoChangedListener onUserInfoChangedListener = (UserInfoController.OnUserInfoChangedListener) obj;
        if (!this.mCallbacks.contains(onUserInfoChangedListener)) {
            this.mCallbacks.add(onUserInfoChangedListener);
        }
        onUserInfoChangedListener.onUserInfoChanged(this.mUserName, this.mUserDrawable, this.mUserAccount);
    }

    /* JADX WARN: Type inference failed for: r6v0, types: [android.os.AsyncTask, com.android.systemui.statusbar.policy.UserInfoControllerImpl$3] */
    public final void reloadUserInfo() {
        AnonymousClass3 anonymousClass3 = this.mUserInfoTask;
        if (anonymousClass3 != null) {
            anonymousClass3.cancel(false);
            this.mUserInfoTask = null;
        }
        try {
            UserInfo userInfo = this.mUserTracker.getUserInfo();
            final Context contextCreatePackageContextAsUser = this.mContext.createPackageContextAsUser("android", 0, new UserHandle(userInfo.id));
            final int i = userInfo.id;
            final boolean zIsGuest = userInfo.isGuest();
            final String str = userInfo.name;
            final boolean z = this.mContext.getThemeResId() != 2132019269;
            Resources resources = this.mContext.getResources();
            final int iMax = Math.max(resources.getDimensionPixelSize(R.dimen.multi_user_avatar_expanded_size), resources.getDimensionPixelSize(R.dimen.multi_user_avatar_keyguard_size));
            ?? r6 = new AsyncTask() { // from class: com.android.systemui.statusbar.policy.UserInfoControllerImpl.3
                @Override // android.os.AsyncTask
                public final Object doInBackground(Object[] objArr) {
                    Drawable defaultUserIcon;
                    UserManager userManager = UserManager.get(UserInfoControllerImpl.this.mContext);
                    String string = str;
                    Bitmap userIcon = userManager.getUserIcon(i);
                    if (userIcon != null) {
                        UserIconDrawable badgeIfManagedUser = new UserIconDrawable(iMax).setIcon(userIcon).setBadgeIfManagedUser(i, UserInfoControllerImpl.this.mContext);
                        if (badgeIfManagedUser.mSize <= 0) {
                            Path$$ExternalSyntheticBUOutline0.m$1("Baking requires an explicit intrinsic size");
                            return null;
                        }
                        int i2 = badgeIfManagedUser.mSize;
                        badgeIfManagedUser.onBoundsChange(new Rect(0, 0, i2, i2));
                        badgeIfManagedUser.rebake();
                        badgeIfManagedUser.mFrameColor = null;
                        badgeIfManagedUser.mFramePaint = null;
                        badgeIfManagedUser.mClearPaint = null;
                        Drawable drawable = badgeIfManagedUser.mUserDrawable;
                        if (drawable != null) {
                            drawable.setCallback(null);
                            badgeIfManagedUser.mUserDrawable = null;
                            defaultUserIcon = badgeIfManagedUser;
                        } else {
                            Bitmap bitmap = badgeIfManagedUser.mUserIcon;
                            defaultUserIcon = badgeIfManagedUser;
                            if (bitmap != null) {
                                bitmap.recycle();
                                badgeIfManagedUser.mUserIcon = null;
                                badgeIfManagedUser.mIconPaint.setShader(null);
                                defaultUserIcon = badgeIfManagedUser;
                            }
                        }
                    } else {
                        defaultUserIcon = UserIcons.getDefaultUserIcon(contextCreatePackageContextAsUser.getResources(), zIsGuest ? -10000 : i, z);
                    }
                    Drawable drawable2 = defaultUserIcon;
                    if (userManager.getUsers().size() <= 1) {
                        try {
                            Cursor cursorQuery = contextCreatePackageContextAsUser.getContentResolver().query(ContactsContract.Profile.CONTENT_URI, new String[]{"_id", "display_name"}, null, null, null);
                            if (cursorQuery != null) {
                                try {
                                    if (cursorQuery.moveToFirst()) {
                                        string = cursorQuery.getString(cursorQuery.getColumnIndex("display_name"));
                                    }
                                    cursorQuery.close();
                                } catch (Throwable th) {
                                    cursorQuery.close();
                                    throw th;
                                }
                            }
                        } catch (SQLiteException e) {
                            Log.wtf("UserInfoController", "Failed to load local profile info.", e);
                        }
                    }
                    String userAccount = userManager.getUserAccount(i);
                    UserInfoQueryResult userInfoQueryResult = new UserInfoQueryResult();
                    userInfoQueryResult.mName = string;
                    userInfoQueryResult.mAvatar = drawable2;
                    userInfoQueryResult.mUserAccount = userAccount;
                    return userInfoQueryResult;
                }

                @Override // android.os.AsyncTask
                public final void onPostExecute(Object obj) {
                    UserInfoQueryResult userInfoQueryResult = (UserInfoQueryResult) obj;
                    UserInfoControllerImpl.this.mUserName = userInfoQueryResult.getName();
                    UserInfoControllerImpl.this.mUserDrawable = userInfoQueryResult.getAvatar();
                    UserInfoControllerImpl.this.mUserAccount = userInfoQueryResult.getUserAccount();
                    UserInfoControllerImpl userInfoControllerImpl = UserInfoControllerImpl.this;
                    userInfoControllerImpl.mUserInfoTask = null;
                    ArrayList arrayList = userInfoControllerImpl.mCallbacks;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj2 = arrayList.get(i2);
                        i2++;
                        ((UserInfoController.OnUserInfoChangedListener) obj2).onUserInfoChanged(userInfoControllerImpl.mUserName, userInfoControllerImpl.mUserDrawable, userInfoControllerImpl.mUserAccount);
                    }
                }
            };
            this.mUserInfoTask = r6;
            r6.execute(new Void[0]);
        } catch (PackageManager.NameNotFoundException e) {
            Log.e("UserInfoController", "Couldn't create user context", e);
            Status$$ExternalSyntheticBUOutline0.m(e);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        this.mCallbacks.remove((UserInfoController.OnUserInfoChangedListener) obj);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.UserInfoControllerImpl$1, reason: invalid class name */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ UserInfoControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            this.this$0.reloadUserInfo();
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }
}
