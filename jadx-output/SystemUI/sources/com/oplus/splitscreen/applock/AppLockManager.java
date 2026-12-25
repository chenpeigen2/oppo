package com.oplus.splitscreen.applock;

import android.content.Intent;
import android.os.Bundle;
import com.oplus.app.OPlusAccessControlManager;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppLockManager {
    public static volatile AppLockManager sInstance;
    public PendingStartInfo mCurrentStartInfo;
    public boolean mStartFromSafeControl;

    public static Bundle createExtraBundle(PendingStartInfo pendingStartInfo, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        if (bundle == null) {
            bundle = bundle2;
        }
        if (SplitToggleHelper.getInstance().mIsTabletDevice) {
            LogUtil.d("AppLockManager", "createExtraBundle is table device!");
            return bundle;
        }
        Intent intent = pendingStartInfo.mainIntent;
        Intent intent2 = pendingStartInfo.sideIntent;
        boolean zIsEncryptedPackage = intent != null ? OPlusAccessControlManager.getInstance().isEncryptedPackage(getAppPackageName(intent), pendingStartInfo.mainUser) : false;
        boolean zIsEncryptedPackage2 = intent2 != null ? OPlusAccessControlManager.getInstance().isEncryptedPackage(getAppPackageName(intent2), pendingStartInfo.sideUser) : false;
        if (!zIsEncryptedPackage && !zIsEncryptedPackage2) {
            return bundle;
        }
        Intent intent3 = pendingStartInfo.mainIntent;
        Intent intent4 = pendingStartInfo.sideIntent;
        boolean z = intent3 != null ? !OPlusAccessControlManager.getInstance().isEncryptPass(getAppPackageName(intent3), pendingStartInfo.mainUser) : false;
        boolean z2 = intent4 != null ? !OPlusAccessControlManager.getInstance().isEncryptPass(getAppPackageName(intent4), pendingStartInfo.sideUser) : false;
        if (!z && !z2) {
            LogUtil.d("AppLockManager", "createExtraBundle isEncryptAndNoPassApp has return false!");
            return bundle;
        }
        LogUtil.d("AppLockManager", "createExtraBundle info=\n" + pendingStartInfo);
        bundle.putInt("enterSplitType", pendingStartInfo.enterSplitType);
        bundle.putInt("toSplitType", pendingStartInfo.toType);
        bundle.putParcelable("mainIntent", pendingStartInfo.mainIntent);
        bundle.putParcelable("sideIntent", pendingStartInfo.sideIntent);
        bundle.putInt("sidePosition", pendingStartInfo.sidePosition);
        bundle.putFloat("splitRatio", pendingStartInfo.splitRatio);
        bundle.putInt("mainUser", pendingStartInfo.mainUser);
        bundle.putInt("sideUser", pendingStartInfo.sideUser);
        bundle.putInt("mainTaskId", pendingStartInfo.mainTaskId);
        bundle.putInt("sideTaskId", pendingStartInfo.sideTaskId);
        return bundle;
    }

    public static String getAppPackageName(Intent intent) {
        return intent.getComponent() != null ? intent.getComponent().getPackageName() : intent.getPackage();
    }

    public static AppLockManager getInstance() {
        if (sInstance == null) {
            synchronized (AppLockManager.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new AppLockManager();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public PendingStartInfo getCurrentStartInfo() {
        return this.mCurrentStartInfo;
    }

    public int getSplitRatio() {
        PendingStartInfo pendingStartInfo = this.mCurrentStartInfo;
        if (pendingStartInfo == null) {
            return 0;
        }
        return pendingStartInfo.splitRatio;
    }

    public boolean getStartFromSafeControl() {
        return this.mStartFromSafeControl;
    }

    public void setSafeAppFinishIfneed(boolean z) {
    }

    public void setStartFromSafeControl(boolean z) {
        this.mStartFromSafeControl = z;
        LogUtil.d("AppLockManager", "setStartFromSafeControl mStartFromSafeControl=" + this.mStartFromSafeControl);
        if (this.mStartFromSafeControl) {
            return;
        }
        this.mCurrentStartInfo = new PendingStartInfo();
    }

    public final void updateStartFromSafeControl(Bundle bundle) {
        if (bundle == null) {
            return;
        }
        setSafeAppFinishIfneed(false);
        setStartFromSafeControl(false);
        Bundle bundle2 = bundle.getBundle("androidx.activity.extra");
        if (bundle2 == null || bundle2.getInt("enterSplitType", -1) == -1) {
            setStartFromSafeControl(false);
            return;
        }
        setStartFromSafeControl(true);
        PendingStartInfo pendingStartInfo = new PendingStartInfo();
        pendingStartInfo.enterSplitType = bundle2.getInt("enterSplitType");
        pendingStartInfo.toType = bundle2.getInt("toSplitType", -1);
        pendingStartInfo.mainIntent = (Intent) bundle2.getParcelable("mainIntent");
        pendingStartInfo.sideIntent = (Intent) bundle2.getParcelable("sideIntent");
        pendingStartInfo.sidePosition = bundle2.getInt("sidePosition");
        pendingStartInfo.mainUser = bundle2.getInt("mainUser");
        pendingStartInfo.sideUser = bundle2.getInt("sideUser");
        pendingStartInfo.mainTaskId = bundle2.getInt("mainTaskId", -1);
        pendingStartInfo.sideTaskId = bundle2.getInt("sideTaskId", -1);
        pendingStartInfo.splitRatio = bundle2.getInt("splitRatio", 0);
        this.mCurrentStartInfo = pendingStartInfo;
        LogUtil.d("AppLockManager", "updateStartFromSafeControl mCurrentStartInfo=" + this.mCurrentStartInfo);
    }
}
