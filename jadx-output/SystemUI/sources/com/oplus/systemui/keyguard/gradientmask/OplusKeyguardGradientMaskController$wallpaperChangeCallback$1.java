package com.oplus.systemui.keyguard.gradientmask;

import android.graphics.Bitmap;
import android.graphics.Rect;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.keyguard.gradientmask.view.OplusKeyguardGradientMaskView;
import com.oplus.systemui.keyguard.wallpaper.OplusWallpaperColorManagerCallback;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import java.lang.invoke.VarHandle;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.Dispatchers;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusKeyguardGradientMaskController$wallpaperChangeCallback$1 implements OplusWallpaperColorManagerCallback {
    public /* synthetic */ OplusKeyguardGradientMaskController this$0;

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
        OplusKeyguardGradientMaskController oplusKeyguardGradientMaskController = this.this$0;
        OplusKeyguardGradientMaskView oplusKeyguardGradientMaskView = oplusKeyguardGradientMaskController.capsuleMaskView;
        OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$1 oplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$1 = new OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$1();
        oplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$1.this$0 = oplusKeyguardGradientMaskController;
        VarHandle.storeStoreFence();
        oplusKeyguardGradientMaskView.post(oplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$1);
        if (((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isAutoPlaySwitchOn()) {
            return;
        }
        BuildersKt.launch$default(oplusKeyguardGradientMaskController.getMainScope(), Dispatchers.getIO(), null, new OplusKeyguardGradientMaskController$wallpaperChangeCallback$1$onColorBitmapChanged$2(oplusKeyguardGradientMaskController, bitmap, null), 2);
    }
}
