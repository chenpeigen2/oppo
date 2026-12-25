package com.oplus.systemui.keyguard.wallpaper.pictorial.factory;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import androidx.core.content.FileProvider;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.util.RmPictorialUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.io.File;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class RmPictorialLoader$$ExternalSyntheticLambda1 implements Runnable {
    public /* synthetic */ RmPictorialLoader f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ Drawable f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ PictorialMediator f$5;

    @Override // java.lang.Runnable
    public final void run() {
        RmPictorialLoader rmPictorialLoader = this.f$0;
        boolean z = this.f$1;
        Context context = this.f$2;
        Drawable drawable = this.f$3;
        String str = this.f$4;
        PictorialMediator pictorialMediator = this.f$5;
        rmPictorialLoader.getClass();
        if (z && RmPictorialUtil.getSwitchStatusFromSettings(context) != 10) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("RmPictorialLoader", "showWallpaperAddRotaDialog return because !isInLauncherEditMode");
                return;
            }
            return;
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(intrinsicWidth, intrinsicHeight, drawable.getOpacity() != -1 ? Bitmap.Config.ARGB_8888 : Bitmap.Config.RGB_565);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        drawable.setBounds(0, 0, intrinsicWidth, intrinsicHeight);
        drawable.draw(canvas);
        if (bitmapCreateBitmap == null || bitmapCreateBitmap.isRecycled()) {
            KgdLogUtil.i("RmPictorialLoader", "showWallpaperAddRotaDialog bitmap is recycled");
            return;
        }
        try {
            File file = new File(context.getCacheDir(), "pictorial");
            file.mkdir();
            File file2 = new File(file, "wallpaper.jpeg");
            Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file2);
            if (file2.exists()) {
                context.revokeUriPermission(str, uriForFile, 1);
                file2.delete();
            }
            RmPictorialLoader.saveImageToFileAsJPEG(bitmapCreateBitmap, file2);
            context.grantUriPermission(str, uriForFile, 1);
            RmPictorialLoader$$ExternalSyntheticLambda2 rmPictorialLoader$$ExternalSyntheticLambda2 = new RmPictorialLoader$$ExternalSyntheticLambda2();
            rmPictorialLoader$$ExternalSyntheticLambda2.f$0 = uriForFile;
            rmPictorialLoader$$ExternalSyntheticLambda2.f$1 = str;
            rmPictorialLoader$$ExternalSyntheticLambda2.f$2 = context;
            rmPictorialLoader$$ExternalSyntheticLambda2.f$3 = pictorialMediator;
            VarHandle.storeStoreFence();
            SystemUIThreadUtil.runOnUiThreadDelay(rmPictorialLoader$$ExternalSyntheticLambda2, 500L);
        } catch (Exception e) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d("RmPictorialLoader", "showWallpaperAddRotaDialog userWallPaperFile:" + e.getMessage());
            }
        }
    }
}
