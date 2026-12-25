package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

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
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class LHPictorialLoader$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ LHPictorialLoader f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Context f$2;
    public /* synthetic */ Drawable f$3;
    public /* synthetic */ String f$4;
    public /* synthetic */ PictorialMediator f$5;

    @Override // java.lang.Runnable
    public final void run() {
        LHPictorialLoader lHPictorialLoader = this.f$0;
        boolean z = this.f$1;
        Context context = this.f$2;
        Drawable drawable = this.f$3;
        String str = this.f$4;
        PictorialMediator pictorialMediator = this.f$5;
        String str2 = lHPictorialLoader.TAG;
        if (z && RmPictorialUtil.getSwitchStatusFromSettings(context) != 10) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d(str2, "showWallpaperAddRotaDialog return because !isInLauncherEditMode");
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
        if (bitmapCreateBitmap.isRecycled()) {
            if (LogUtil.getNormalDebug()) {
                KgdLogUtil.d(str2, "showWallpaperAddRotaDialog bitmap is recycled");
                return;
            }
            return;
        }
        File file = new File(context.getCacheDir(), "pictorial");
        file.mkdir();
        File file2 = new File(file, "wallpaper.jpeg");
        Uri uriForFile = FileProvider.getUriForFile(context, context.getPackageName() + ".fileprovider", file2);
        if (file2.exists()) {
            context.revokeUriPermission(str, uriForFile, 1);
            file2.delete();
        }
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        File parentFile = file2.getParentFile();
        if (parentFile == null || parentFile.exists() || parentFile.mkdirs()) {
            try {
                lHPictorialLoader.saveImageToStream$1(bitmapCreateBitmap, new FileOutputStream(file2));
            } catch (FileNotFoundException e) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d(str2, "Fail to save image, " + e.getMessage());
                }
            }
        } else if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(str2, "Fail to create directory for target file");
        }
        context.grantUriPermission(str, uriForFile, 1);
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(str2, "showWallpaperAddRotaDialog set Wallpaper  wallpaperUri: " + uriForFile);
        }
        LHPictorialLoader$$ExternalSyntheticLambda1 lHPictorialLoader$$ExternalSyntheticLambda1 = new LHPictorialLoader$$ExternalSyntheticLambda1();
        lHPictorialLoader$$ExternalSyntheticLambda1.f$0 = lHPictorialLoader;
        lHPictorialLoader$$ExternalSyntheticLambda1.f$1 = uriForFile;
        lHPictorialLoader$$ExternalSyntheticLambda1.f$2 = str;
        lHPictorialLoader$$ExternalSyntheticLambda1.f$3 = context;
        lHPictorialLoader$$ExternalSyntheticLambda1.f$4 = pictorialMediator;
        VarHandle.storeStoreFence();
        SystemUIThreadUtil.runOnUiThreadDelay(lHPictorialLoader$$ExternalSyntheticLambda1, 500L);
    }
}
