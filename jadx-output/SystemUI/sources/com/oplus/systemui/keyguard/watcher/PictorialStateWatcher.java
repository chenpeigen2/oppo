package com.oplus.systemui.keyguard.watcher;

import com.android.systemui.statusbar.policy.CallbackController;
import com.oplus.systemui.keyguard.wallpaper.BaseWallpaperHelper;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class PictorialStateWatcher implements CallbackController {
    public ConcurrentLinkedQueue mObserver;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public abstract class Inner {
        public static final PictorialStateWatcher INSTANCE;

        static {
            PictorialStateWatcher pictorialStateWatcher = new PictorialStateWatcher();
            pictorialStateWatcher.mObserver = new ConcurrentLinkedQueue();
            INSTANCE = pictorialStateWatcher;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Observer {
        default void onBackToKeyguard() {
        }

        default void onPictorialActivateChange() {
        }

        default void onPictorialAppEnableChanged() {
        }

        default void onPictorialAppReplace() {
        }

        default void onPictorialAutoSwitchChange(boolean z) {
        }

        default void onPictorialEnableSwitchChange(boolean z) {
        }

        default void onPictorialFestivalWallpaperChange(boolean z) {
        }

        default void onPictorialFestivalWallpaperUsageChange(boolean z) {
        }

        default void onPictorialMainSwitchChange(boolean z) {
        }

        default void onPictorialPreloadViewLoad(boolean z) {
        }

        default void onPictorialSwipeSwitchChange() {
        }

        default void onSuperPowerChanged() {
        }

        default void onWallpaperHelperChanged(BaseWallpaperHelper baseWallpaperHelper) {
        }

        default void startClearWallpaper() {
        }
    }

    public static PictorialStateWatcher getInstance() {
        return Inner.INSTANCE;
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void addCallback(Observer observer) {
        if (observer == null || this.mObserver.contains(observer)) {
            return;
        }
        this.mObserver.add(observer);
    }

    public final void dispatchPictorialAutoSwitchChange(boolean z) {
        Iterator it = this.mObserver.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onPictorialAutoSwitchChange(z);
        }
    }

    public final void dispatchPictorialFestivalWallpaperFlagChange(boolean z) {
        Iterator it = this.mObserver.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onPictorialFestivalWallpaperChange(z);
        }
    }

    public final void dispatchPictorialFestivalWallpaperUsageChange(boolean z) {
        Iterator it = this.mObserver.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onPictorialFestivalWallpaperUsageChange(z);
        }
    }

    public final void dispatchPictorialPreloadViewLoad(boolean z) {
        Iterator it = this.mObserver.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onPictorialPreloadViewLoad(z);
        }
    }

    public final void dispatchPictorialSwipeSwitchChange() {
        Iterator it = this.mObserver.iterator();
        while (it.hasNext()) {
            ((Observer) it.next()).onPictorialSwipeSwitchChange();
        }
    }

    @Override // com.android.systemui.statusbar.policy.CallbackController
    public final void removeCallback(Observer observer) {
        if (observer == null || !this.mObserver.contains(observer)) {
            return;
        }
        this.mObserver.remove(observer);
    }
}
