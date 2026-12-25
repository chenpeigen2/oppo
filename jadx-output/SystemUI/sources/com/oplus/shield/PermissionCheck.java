package com.oplus.shield;

import android.app.Application;
import android.content.Context;
import android.os.SystemProperties;
import android.provider.Settings;
import android.text.TextUtils;
import com.oplus.shield.servicemaps.ServiceMap;
import com.oplus.shield.utils.DebugUtils;
import com.oplus.shield.utils.PLog;
import com.oplus.shield.verify.EponaVerifier;
import com.oplus.shield.verify.NaviVerifier;
import com.oplus.shield.verify.TingleVerifier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PermissionCheck {
    public static volatile PermissionCheck sInstance;
    public volatile boolean initialized;
    public Context mContext;
    public TingleVerifier mTingleVerifier;

    public static PermissionCheck getInstance() {
        if (sInstance == null) {
            synchronized (PermissionCheck.class) {
                try {
                    if (sInstance == null) {
                        PermissionCheck permissionCheck = new PermissionCheck();
                        permissionCheck.initialized = false;
                        sInstance = permissionCheck;
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    private String getMasterApplicationPackageName() {
        return "com.oplus.systemcore";
    }

    public final synchronized void init(Context context) {
        try {
            if (this.initialized) {
                return;
            }
            this.initialized = true;
            if (!(context instanceof Application)) {
                context = context.getApplicationContext();
            }
            this.mContext = context;
            if (context != null && TextUtils.equals(context.getPackageName(), getMasterApplicationPackageName())) {
                ServiceMap.initServiceMap();
                Context context2 = this.mContext;
                PLog.mIsDebug = SystemProperties.getBoolean("persist.sys.assert.panic", false);
                context2.getContentResolver().registerContentObserver(Settings.System.getUriFor("log_switch_type"), false, new PLog.LoggerObserver(null));
                DebugUtils.getInstance().init(this.mContext);
            }
            new EponaVerifier(this.mContext);
            this.mTingleVerifier = new TingleVerifier(this.mContext);
            new NaviVerifier(this.mContext);
        } catch (Throwable th) {
            throw th;
        }
    }
}
