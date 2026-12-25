package com.oplus.splitscreen.observer;

import android.app.AppGlobals;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.oplus.splitscreen.util.LogUtil;
import com.oplus.splitscreen.util.StackDividerStatisticUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenFingersObserver extends ContentObserver {
    public static final SplitScreenFingersObserver sInstance = new SplitScreenFingersObserver(new Handler(Looper.myLooper()));
    public boolean mIsSplitScreenFingersEnabled;

    public static void checkValidity(Context context) {
        int intForUser = Settings.Secure.getIntForUser(context.getContentResolver(), "double_finger_split_screen_enable", -1, -2);
        if (intForUser == 0 || intForUser == 1) {
            return;
        }
        Settings.Secure.putIntForUser(context.getContentResolver(), "double_finger_split_screen_enable", 1, -2);
        LogUtil.debugD("SplitScreenObserver", "split screen fingers observer checkValidity");
    }

    public static SplitScreenFingersObserver getInstance() {
        return sInstance;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        updateSplitScreenFingersValue();
        LogUtil.debugD("SplitScreenObserver", "split screen fingers observer changed, value = " + this.mIsSplitScreenFingersEnabled);
    }

    public final void updateSplitScreenFingersValue() {
        this.mIsSplitScreenFingersEnabled = Settings.Secure.getIntForUser(AppGlobals.getInitialApplication().getContentResolver(), "double_finger_split_screen_enable", -1, -2) == 1;
        StackDividerStatisticUtils.updateSplitSwitchStatus();
    }
}
