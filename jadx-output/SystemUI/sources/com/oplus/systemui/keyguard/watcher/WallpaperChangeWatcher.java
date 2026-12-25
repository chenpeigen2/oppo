package com.oplus.systemui.keyguard.watcher;

import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.statusbar.policy.CallbackController;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WallpaperChangeWatcher implements CallbackController {
    public ConcurrentLinkedQueue mObserver;
    public int mPreWallpaperType;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class Inner {
        public static final WallpaperChangeWatcher INSTANCE;

        static {
            WallpaperChangeWatcher wallpaperChangeWatcher = new WallpaperChangeWatcher();
            wallpaperChangeWatcher.mObserver = new ConcurrentLinkedQueue();
            wallpaperChangeWatcher.mPreWallpaperType = -1;
            INSTANCE = wallpaperChangeWatcher;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Observer {
        default void onWallpaperChange(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        }

        default void onWallpaperTypeChange(int i) {
        }
    }

    public static WallpaperChangeWatcher getInstance() {
        return Inner.INSTANCE;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Observer observer) {
        if (observer == null || this.mObserver.contains(observer)) {
            return;
        }
        this.mObserver.add(observer);
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Observer observer) {
        if (observer == null || !this.mObserver.contains(observer)) {
            return;
        }
        this.mObserver.remove(observer);
    }
}
