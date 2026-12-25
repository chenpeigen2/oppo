package com.oplus.systemui.keyguard.data.personalise.observer;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LockScreenWallpaperColorObserver extends AbstractObserver {
    public static final Companion Companion = new Companion();
    public static final String KEY_REFRESH_LOCK_SCREEN_WALLPAPER_COLOR = "key_refresh_lock_screen_wallpaper_color";
    private static final String TAG = "LockScreenWallpaperColorObserver";
    private final Context context;
    public int data;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final int getRefreshState(Context context) {
            return MultiUserContentHelper.Companion.getSystemIntValue(context, LockScreenWallpaperColorObserver.KEY_REFRESH_LOCK_SCREEN_WALLPAPER_COLOR, 0, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final void resetRefreshState(Context context) {
            MultiUserContentHelper.Companion.setSystemIntValue(context, LockScreenWallpaperColorObserver.KEY_REFRESH_LOCK_SCREEN_WALLPAPER_COLOR, 0, KeyguardUpdateMonitor.getCurrentUser());
        }

        public final void saveRefreshState(Context context) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                KeyguardService$$ExternalSyntheticOutline0.m(KeyguardUpdateMonitor.getCurrentUser(), "saveRefreshState: userid=", "LockScreenWallpaperColorObserver-->", "SystemUi--Keyguard");
            }
            MultiUserContentHelper.Companion.setSystemIntValue(context, LockScreenWallpaperColorObserver.KEY_REFRESH_LOCK_SCREEN_WALLPAPER_COLOR, 1, KeyguardUpdateMonitor.getCurrentUser());
        }
    }

    public LockScreenWallpaperColorObserver(Context context) {
        this.context = context;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Context getContext() {
        return this.context;
    }

    public final int getData() {
        return this.data;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return KEY_REFRESH_LOCK_SCREEN_WALLPAPER_COLOR;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.Companion.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        int refreshState;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("onChange: selfChange=", KeyguardUpdateMonitor.getCurrentUser(), " userid=", "LockScreenWallpaperColorObserver-->", z));
        }
        Context context = getContext();
        if (context != null) {
            refreshState = Companion.getRefreshState(context);
        } else {
            KgdLogUtil.w(TAG, "onChange: Context is null!");
            refreshState = 0;
        }
        this.data = refreshState;
        super.onChange(z);
    }
}
