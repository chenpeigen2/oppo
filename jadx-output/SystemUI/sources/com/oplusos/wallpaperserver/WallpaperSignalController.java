package com.oplusos.wallpaperserver;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.ContentObserver;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.Dependency;
import com.android.systemui.keyguard.ScreenLifecycle;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperSignalController {
    public static final Companion Companion = new Companion();
    private static final String IS_CURRENT_KEYGUARD_STATIC = "is_current_keyguard_static";
    private static final String TAG = "WallpaperSignalController";

    @SuppressLint({"StaticFieldLeak"})
    private static WallpaperSignalController sWallpaperSignalController;
    public volatile boolean isRapidUnlock;
    private final Context mContext;
    public volatile boolean mIsDynamicWallpaper;
    private final ArrayList<WallpaperListener> mListeners = new ArrayList<>();
    private final ScreenLifecycle.Observer mScreenObserver;
    private final WakefulnessLifecycle.Observer mWakefulnessObserver;
    private final ContentObserver mWallpaperSettingsChangeObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final WallpaperSignalController getInstance(Context context) {
            WallpaperSignalController wallpaperSignalController;
            WallpaperSignalController wallpaperSignalController2 = WallpaperSignalController.sWallpaperSignalController;
            if (wallpaperSignalController2 != null) {
                return wallpaperSignalController2;
            }
            synchronized (this) {
                wallpaperSignalController = WallpaperSignalController.sWallpaperSignalController;
                if (wallpaperSignalController == null) {
                    wallpaperSignalController = new WallpaperSignalController(context);
                    WallpaperSignalController.sWallpaperSignalController = wallpaperSignalController;
                }
            }
            return wallpaperSignalController;
        }
    }

    public WallpaperSignalController(Context context) {
        this.mContext = context;
        WallpaperSignalController$mWakefulnessObserver$1 wallpaperSignalController$mWakefulnessObserver$1 = new WallpaperSignalController$mWakefulnessObserver$1();
        wallpaperSignalController$mWakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mWakefulnessObserver = wallpaperSignalController$mWakefulnessObserver$1;
        WallpaperSignalController$mScreenObserver$1 wallpaperSignalController$mScreenObserver$1 = new WallpaperSignalController$mScreenObserver$1();
        wallpaperSignalController$mScreenObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mScreenObserver = wallpaperSignalController$mScreenObserver$1;
        final Handler handler = new Handler(Looper.getMainLooper());
        ContentObserver contentObserver = new ContentObserver(handler) { // from class: com.oplusos.wallpaperserver.WallpaperSignalController$mWallpaperSettingsChangeObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                super.onChange(z);
                WallpaperSignalController wallpaperSignalController = this.this$0;
                wallpaperSignalController.mIsDynamicWallpaper = MultiUserContentHelper.Companion.getSecureIntValue(wallpaperSignalController.mContext, "is_current_keyguard_static", 0) == 1;
                WallpaperSignalController wallpaperSignalController2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    Log.d("SystemUi--Keyguard", KeyguardVFXController$$ExternalSyntheticOutline0.m("isDynamicWallpaper: ", KeyguardUpdateMonitor.getCurrentUser(), " ID: ", "WallpaperSignalController-->", wallpaperSignalController2.mIsDynamicWallpaper));
                }
            }
        };
        this.mWallpaperSettingsChangeObserver = contentObserver;
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).mObservers.add(wallpaperSignalController$mWakefulnessObserver$1);
        ((ScreenLifecycle) Dependency.sDependency.getDependencyInner(ScreenLifecycle.class)).mObservers.add(wallpaperSignalController$mScreenObserver$1);
        MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
        this.mIsDynamicWallpaper = companion.getSecureIntValue(context, IS_CURRENT_KEYGUARD_STATIC, 0) == 1;
        companion.registerForUserSwitch(context, companion.getSecureUri(IS_CURRENT_KEYGUARD_STATIC), false, contentObserver, -1);
    }

    public static final WallpaperSignalController getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final void addListener(WallpaperListener wallpaperListener) {
        synchronized (this.mListeners) {
            this.mListeners.add(wallpaperListener);
        }
    }

    public final void onKeyguardEvent(int i) {
        synchronized (this.mListeners) {
            ArrayList<WallpaperListener> arrayList = this.mListeners;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                WallpaperListener wallpaperListener = arrayList.get(i2);
                i2++;
                ((DyWallpaperService) wallpaperListener).onKeyguardEvent(i);
            }
        }
    }

    public final void onPowerDisplayEvent(int i) {
        synchronized (this.mListeners) {
            ArrayList<WallpaperListener> arrayList = this.mListeners;
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                WallpaperListener wallpaperListener = arrayList.get(i2);
                i2++;
                ((DyWallpaperService) wallpaperListener).onPowerDisplayEvent(i);
            }
        }
    }

    public final void removeListener(WallpaperListener wallpaperListener) {
        synchronized (this.mListeners) {
            this.mListeners.remove(wallpaperListener);
        }
    }

    public final void setRapidUnlock(boolean z) {
        this.isRapidUnlock = z;
        if (this.isRapidUnlock) {
            onKeyguardEvent(2);
        }
    }

    public final void setWallpaperValue(int i) {
        if (!this.mIsDynamicWallpaper && i == 1) {
            MultiUserContentHelper.Companion.setSecureIntValue(this.mContext, IS_CURRENT_KEYGUARD_STATIC, 1);
        } else if (this.mIsDynamicWallpaper && i == 0) {
            MultiUserContentHelper.Companion.setSecureIntValue(this.mContext, IS_CURRENT_KEYGUARD_STATIC, 0);
        }
    }
}
