package com.oplus.systemui.keyguard.watcher;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplus.systemui.keyguard.watcher.OplusKgdImmersiveController;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKgdImmersiveController$wallpaperChangeCallback$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ OplusKgdImmersiveController this$0;

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ Rect getColorRect() {
        return super.getColorRect();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public /* bridge */ /* synthetic */ int getWallpaperColorScene() {
        return super.getWallpaperColorScene();
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback
    public final void onColorBitmapChanged(boolean z, Bitmap bitmap) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        OplusKgdImmersiveController oplusKgdImmersiveController = this.this$0;
        OplusKgdImmersiveController.RunnableC20872 runnableC20872 = new OplusKgdImmersiveController.RunnableC20872(3);
        runnableC20872.this$0 = oplusKgdImmersiveController;
        runnableC20872.$uiState = bitmap;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(runnableC20872);
    }
}
