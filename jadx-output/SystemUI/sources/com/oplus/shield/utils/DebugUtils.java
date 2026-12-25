package com.oplus.shield.utils;

import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.SystemProperties;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DebugUtils {
    public static boolean isDebugMode = false;
    public static boolean mIsReleaseVersion = true;
    public static volatile DebugUtils sInstance;
    public boolean initialized;
    public Context mContext;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DebugObserver extends ContentObserver {
        public DebugObserver() {
            super(null);
        }

        @Override // android.database.ContentObserver
        public final void onChange(boolean z, Uri uri) {
            DebugUtils.isDebugMode = DebugUtils.this.getDebugMode();
            PLog.d("Change MODE to debug mode : " + DebugUtils.isDebugMode);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean getDebugMode() {
        return Settings.Secure.getInt(this.mContext.getContentResolver(), "oplus_appplatform_debug", 0) == 1;
    }

    public static DebugUtils getInstance() {
        if (sInstance == null) {
            synchronized (DebugUtils.class) {
                try {
                    if (sInstance == null) {
                        DebugUtils debugUtils = new DebugUtils();
                        debugUtils.initialized = false;
                        sInstance = debugUtils;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    public final void init(Context context) {
        if (this.initialized) {
            return;
        }
        this.initialized = true;
        boolean z = SystemProperties.getBoolean("ro.build.release_type", true);
        mIsReleaseVersion = z;
        if (z) {
            return;
        }
        this.mContext = context;
        isDebugMode = getDebugMode();
        context.getContentResolver().registerContentObserver(Settings.Secure.getUriFor("oplus_appplatform_debug"), false, new DebugObserver());
        PLog.e("Current MODE is debug mode : " + isDebugMode);
    }
}
