package com.oplus.flashback;

import android.app.Application;
import android.content.Context;
import android.view.WindowManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FlashBackDisplay {
    public static volatile FlashBackDisplay sInstance;
    public Application mApp;
    public Context mContext;
    public int mDefaultDensityDpi;
    public WindowManager mWindowManager;

    public static synchronized FlashBackDisplay getInstance() {
        try {
            if (sInstance == null) {
                sInstance = new FlashBackDisplay();
            }
        } catch (Throwable th) {
            throw th;
        }
        return sInstance;
    }

    public Context getApplicationContext() {
        Application application = this.mApp;
        if (application == null) {
            return null;
        }
        return application.getApplicationContext();
    }

    public Context getContext() {
        return this.mContext;
    }

    public WindowManager getWindowManager() {
        if (getApplicationContext() != null) {
            this.mWindowManager = (WindowManager) getApplicationContext().getSystemService("window");
        }
        return this.mWindowManager;
    }
}
