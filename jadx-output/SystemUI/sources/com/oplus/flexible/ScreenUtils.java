package com.oplus.flexible;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class ScreenUtils {
    private static final String TAG = "ScreenUtils";
    private static volatile ScreenUtils sInstance;
    private volatile int mFoldingMode;

    public static ScreenUtils getInstance() {
        if (sInstance == null) {
            synchronized (ScreenUtils.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new ScreenUtils();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public void initAndRegisterFoldingModeChangeObserver(final Context context) {
        this.mFoldingMode = Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
        Log.d(TAG, "Initial folding state " + this.mFoldingMode);
        context.getContentResolver().registerContentObserver(Settings.Global.getUriFor("oplus_system_folding_mode"), false, new ContentObserver(Handler.getMain()) { // from class: com.oplus.flexible.ScreenUtils.1
            @Override // android.database.ContentObserver
            public void onChange(boolean z, Uri uri) {
                ScreenUtils.this.mFoldingMode = Settings.Global.getInt(context.getContentResolver(), "oplus_system_folding_mode", -1);
                Log.d(ScreenUtils.TAG, "Current folding state " + ScreenUtils.this.mFoldingMode);
                super.onChange(z, uri);
            }
        });
    }

    public boolean isFolded() {
        return this.mFoldingMode == 0;
    }
}
