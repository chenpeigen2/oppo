package com.oplus.systemui.keyguard.wallpaper;

import android.os.Handler;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class LocalWallpaperHelper$foldStateListener$1 implements DeviceStateController.StateChangedListener {
    public /* synthetic */ LocalWallpaperHelper this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.LocalWallpaperHelper$foldStateListener$1$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ int $state;
        public /* synthetic */ LocalWallpaperHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            LocalWallpaperHelper localWallpaperHelper = this.this$0;
            int i = this.$state;
            if (!localWallpaperHelper.mDisable) {
                FeatureOption.INSTANCE.getClass();
                if (FeatureOption.isFoldDevice() && !LocalWallpaperHelper.isNotNeedSeparateWallpaperDevice()) {
                    if (i == -1) {
                        return;
                    }
                    if (localWallpaperHelper.hasReceivedFoldState) {
                        localWallpaperHelper.unregisterFoldStateListener();
                        return;
                    }
                    localWallpaperHelper.hasReceivedFoldState = true;
                    boolean zIsFolding = DeviceStateController.getInstance().isFolding();
                    localWallpaperHelper.mIsDeviceStateFold = zIsFolding;
                    KgdLogUtil.i("LocalWallpaperHelper", "onFoldStateChanged first ready, state=" + i + ", folding=" + zIsFolding + ", refresh once");
                    localWallpaperHelper.unregisterFoldStateListener();
                    if (localWallpaperHelper.mDisable) {
                        return;
                    }
                    localWallpaperHelper.updateAndSetWallpaper();
                    return;
                }
            }
            localWallpaperHelper.unregisterFoldStateListener();
        }
    }

    @Override // com.oplusos.systemui.navigationbar.devicestate.DeviceStateController.StateChangedListener
    public final void onStateChanged(int i) {
        LocalWallpaperHelper localWallpaperHelper = this.this$0;
        Handler mHandler = localWallpaperHelper.getMHandler();
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = localWallpaperHelper;
        anonymousClass1.$state = i;
        VarHandle.storeStoreFence();
        mHandler.post(anonymousClass1);
    }
}
