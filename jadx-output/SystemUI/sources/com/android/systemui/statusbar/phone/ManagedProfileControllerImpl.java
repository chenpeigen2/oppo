package com.android.systemui.statusbar.phone;

import android.app.StatusBarManager;
import android.content.Context;
import android.content.pm.UserInfo;
import android.os.RemoteException;
import android.os.UserHandle;
import android.os.UserManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.phone.ManagedProfileController;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ManagedProfileControllerImpl implements ManagedProfileController {
    public final List mCallbacks = new ArrayList();
    public final Context mContext;
    public int mCurrentUser;
    public final KeyguardUpdateMonitor mKeyguardUpdateMonitor;
    public boolean mListening;
    public final Executor mMainExecutor;
    public final LinkedList mProfiles;
    public final UserManager mUserManager;
    public final UserTracker mUserTracker;
    public final UserTrackerCallback mUserTrackerCallback;

    public ManagedProfileControllerImpl(Context context, Executor executor, UserTracker userTracker, UserManager userManager, KeyguardUpdateMonitor keyguardUpdateMonitor) {
        UserTrackerCallback userTrackerCallback = new UserTrackerCallback();
        userTrackerCallback.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserTrackerCallback = userTrackerCallback;
        this.mContext = context;
        this.mMainExecutor = executor;
        this.mUserManager = userManager;
        this.mUserTracker = userTracker;
        this.mKeyguardUpdateMonitor = keyguardUpdateMonitor;
        this.mProfiles = new LinkedList();
    }

    private void setListening(boolean z) {
        if (this.mListening == z) {
            return;
        }
        this.mListening = z;
        UserTracker userTracker = this.mUserTracker;
        if (!z) {
            userTracker.removeCallback(this.mUserTrackerCallback);
        } else {
            reloadManagedProfiles();
            userTracker.addCallback(this.mUserTrackerCallback, this.mMainExecutor);
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Object obj) {
        ManagedProfileController.Callback callback = (ManagedProfileController.Callback) obj;
        synchronized (this.mCallbacks) {
            try {
                this.mCallbacks.add(callback);
                if (((ArrayList) this.mCallbacks).size() == 1) {
                    setListening(true);
                }
                callback.onManagedProfileChanged();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean hasActiveProfile() {
        boolean z;
        if (!this.mListening || this.mUserTracker.getUserId() != this.mCurrentUser) {
            reloadManagedProfiles();
        }
        synchronized (this.mProfiles) {
            z = this.mProfiles.size() > 0;
        }
        return z;
    }

    public final boolean isWorkModeEnabled() {
        if (!this.mListening) {
            reloadManagedProfiles();
        }
        synchronized (this.mProfiles) {
            try {
                Iterator it = this.mProfiles.iterator();
                while (it.hasNext()) {
                    if (((UserInfo) it.next()).isQuietModeEnabled()) {
                        return false;
                    }
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void notifyCallbacks$1(Consumer consumer) {
        ArrayList arrayList;
        synchronized (this.mCallbacks) {
            arrayList = new ArrayList(this.mCallbacks);
        }
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            consumer.accept((ManagedProfileController.Callback) obj);
        }
    }

    public final void reloadManagedProfiles() {
        synchronized (this.mProfiles) {
            try {
                boolean z = this.mProfiles.size() > 0;
                int userId = this.mUserTracker.getUserId();
                this.mProfiles.clear();
                for (UserInfo userInfo : this.mUserManager.getEnabledProfiles(userId)) {
                    if (userInfo.isManagedProfile()) {
                        this.mProfiles.add(userInfo);
                    }
                }
                if (this.mProfiles.size() == 0 && z && userId == this.mCurrentUser) {
                    Executor executor = this.mMainExecutor;
                    ManagedProfileControllerImpl$$ExternalSyntheticLambda0 managedProfileControllerImpl$$ExternalSyntheticLambda0 = new ManagedProfileControllerImpl$$ExternalSyntheticLambda0();
                    managedProfileControllerImpl$$ExternalSyntheticLambda0.f$0 = this;
                    VarHandle.storeStoreFence();
                    executor.execute(managedProfileControllerImpl$$ExternalSyntheticLambda0);
                }
                this.mCurrentUser = userId;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Object obj) {
        ManagedProfileController.Callback callback = (ManagedProfileController.Callback) obj;
        synchronized (this.mCallbacks) {
            try {
                if (this.mCallbacks.remove(callback) && ((ArrayList) this.mCallbacks).size() == 0) {
                    setListening(false);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.android.systemui.statusbar.phone.ManagedProfileController
    public void setWorkModeEnabled(boolean z) {
        synchronized (this.mProfiles) {
            try {
                Iterator it = this.mProfiles.iterator();
                while (it.hasNext()) {
                    if (!this.mUserManager.requestQuietModeEnabled(!z, UserHandle.of(((UserInfo) it.next()).id))) {
                        ((StatusBarManager) this.mContext.getSystemService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR)).collapsePanels();
                        KeyguardUpdateMonitor keyguardUpdateMonitor = this.mKeyguardUpdateMonitor;
                        if (keyguardUpdateMonitor.mIsDreaming) {
                            try {
                                keyguardUpdateMonitor.mDreamManager.awaken();
                            } catch (RemoteException e) {
                                keyguardUpdateMonitor.mLogger.logException(e, "Unable to awaken from dream");
                            }
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class UserTrackerCallback implements UserTracker.Callback {
        public /* synthetic */ ManagedProfileControllerImpl this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onProfilesChanged(List list) {
            ManagedProfileControllerImpl managedProfileControllerImpl = this.this$0;
            managedProfileControllerImpl.reloadManagedProfiles();
            managedProfileControllerImpl.notifyCallbacks$1(new ManagedProfileControllerImpl$$ExternalSyntheticLambda1(1));
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            ManagedProfileControllerImpl managedProfileControllerImpl = this.this$0;
            managedProfileControllerImpl.reloadManagedProfiles();
            managedProfileControllerImpl.notifyCallbacks$1(new ManagedProfileControllerImpl$$ExternalSyntheticLambda1(1));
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
