package com.oplus.systemui.keyguard.wallpaper.pictorial.lehua;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.DependencyEx;
import com.android.systemui.shared.system.ActivityManagerWrapper;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialMediator;
import com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialUtils;
import com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LHPictorialLoader extends OplusPictorialLoader {
    public static final List CAN_SHOW_DIALOG_AC = List.of("com.oplus.wallpapers", "com.coloros.gallery3d", "com.oplus.themestore", "com.android.launcher");
    public String TAG;

    public final void saveImageToStream$1(Bitmap bitmap, FileOutputStream fileOutputStream) {
        StringBuilder sb;
        Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        bitmap.compress(compressFormat, 100, byteArrayOutputStream);
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(byteArrayOutputStream.toByteArray());
        String str = this.TAG;
        try {
            try {
                byte[] bArr = new byte[8192];
                while (true) {
                    int i = byteArrayInputStream.read(bArr, 0, 8192);
                    if (i == -1) {
                        try {
                            fileOutputStream.close();
                            return;
                        } catch (IOException e) {
                            e = e;
                            if (LogUtil.getNormalDebug()) {
                                sb = new StringBuilder("saveByteArrayInputStream fos e ");
                                sb.append(e);
                                KgdLogUtil.d(str, sb.toString());
                            }
                            return;
                        }
                    }
                    fileOutputStream.write(bArr, 0, i);
                }
            } catch (IOException e2) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d(str, "saveByteArrayInputStream e " + e2);
                }
                try {
                    fileOutputStream.close();
                } catch (IOException e3) {
                    e = e3;
                    if (LogUtil.getNormalDebug()) {
                        sb = new StringBuilder("saveByteArrayInputStream fos e ");
                        sb.append(e);
                        KgdLogUtil.d(str, sb.toString());
                    }
                }
            }
        } catch (Throwable th) {
            try {
                fileOutputStream.close();
            } catch (IOException e4) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d(str, "saveByteArrayInputStream fos e " + e4);
                }
            }
            throw th;
        }
    }

    @Override // com.oplus.systemui.keyguard.wallpaper.pictorial.factory.oplus.OplusPictorialLoader, com.oplus.systemui.keyguard.wallpaper.pictorial.factory.PictorialLoader
    public final void showWallpaperAddRotaDialog(Context context, Drawable drawable) {
        String str = this.TAG;
        if (context == null || drawable == null || KeyguardUpdateMonitor.getCurrentUser() != 0 || !KeyguardUtils.isDefaultKeyguardInSettings(context) || CommonSettingsValueProxy.getSuperPowerSaveState(context) == 1) {
            return;
        }
        AodFeatureOption.INSTANCE.getClass();
        if (AodFeatureOption.isSupportAod() && AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable()) {
            KgdLogUtil.i(str, "showWallpaperAddRotaDialog return because isAod Enable");
            return;
        }
        if (LogUtil.getNormalDebug()) {
            KgdLogUtil.d(str, "showWallpaperAddRotaDialog wallpaper is change");
        }
        PictorialMediator pictorialMediator = (PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class);
        String pictorialAppPackage = pictorialMediator.getPictorialAppData().getPictorialAppPackage();
        if (pictorialMediator.mPictorialExist && pictorialMediator.isDeviceProvisioned()) {
            ActivityManager.RunningTaskInfo runningTask = ActivityManagerWrapper.getInstance().getRunningTask();
            ComponentName componentName = runningTask != null ? runningTask.topActivity : null;
            if (componentName == null) {
                return;
            }
            if (!CAN_SHOW_DIALOG_AC.contains(componentName.getPackageName())) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d(str, "showWallpaperAddRotaDialog return because not contains show dialog ac");
                    return;
                }
                return;
            }
            if (componentName.getPackageName().equals(pictorialAppPackage)) {
                return;
            }
            boolean zEquals = componentName.getPackageName().equals("com.android.launcher");
            try {
                LHPictorialLoader$$ExternalSyntheticLambda0 lHPictorialLoader$$ExternalSyntheticLambda0 = new LHPictorialLoader$$ExternalSyntheticLambda0();
                lHPictorialLoader$$ExternalSyntheticLambda0.f$0 = this;
                lHPictorialLoader$$ExternalSyntheticLambda0.f$1 = zEquals;
                lHPictorialLoader$$ExternalSyntheticLambda0.f$2 = context;
                lHPictorialLoader$$ExternalSyntheticLambda0.f$3 = drawable;
                lHPictorialLoader$$ExternalSyntheticLambda0.f$4 = pictorialAppPackage;
                lHPictorialLoader$$ExternalSyntheticLambda0.f$5 = pictorialMediator;
                VarHandle.storeStoreFence();
                PictorialUtils.runOnWorkThread(lHPictorialLoader$$ExternalSyntheticLambda0);
            } catch (Exception e) {
                if (LogUtil.getNormalDebug()) {
                    KgdLogUtil.d(str, "showWallpaperAddRotaDialog Exception:" + e.getMessage());
                }
            }
        }
    }
}
