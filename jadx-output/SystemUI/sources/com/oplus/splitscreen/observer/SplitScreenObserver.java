package com.oplus.splitscreen.observer;

import android.app.AppGlobals;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.oplus.splitscreen.SplitToggleHelper;
import com.oplus.splitscreen.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitScreenObserver extends ContentObserver {
    public static final SplitScreenObserver sInstance = new SplitScreenObserver(new Handler(Looper.myLooper()));
    public boolean mIsSplitScreenEnabled;

    public static void checkValidity(Context context) {
        int intForUser = Settings.Secure.getIntForUser(context.getContentResolver(), "allow_resizeable_screen", -1, -2);
        if (intForUser == 0 || intForUser == 1) {
            return;
        }
        Settings.Secure.putIntForUser(context.getContentResolver(), "allow_resizeable_screen", 1, -2);
        LogUtil.debugD("SplitScreenObserver", "split screen observer checkValidity");
    }

    public static SplitScreenObserver getInstance() {
        return sInstance;
    }

    @Override // android.database.ContentObserver
    public final void onChange(boolean z) {
        super.onChange(z);
        updateSplitScreenValue();
        LogUtil.debugD("SplitScreenObserver", "split screen observer changed, value = " + this.mIsSplitScreenEnabled);
        if (this.mIsSplitScreenEnabled) {
            return;
        }
        SplitToggleHelper.getInstance().exitSplitScreenMode$1(9);
    }

    public final void updateSplitScreenValue() {
        this.mIsSplitScreenEnabled = Settings.Secure.getIntForUser(AppGlobals.getInitialApplication().getContentResolver(), "allow_resizeable_screen", -1, -2) == 1;
    }
}
