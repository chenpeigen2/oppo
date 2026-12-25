package com.android.systemui.theme;

import android.app.WallpaperColors;
import android.util.Log;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import com.android.systemui.theme.ThemeOverlayController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class ThemeOverlayController$2$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ ThemeOverlayController.AnonymousClass2 f$0;
    public /* synthetic */ int f$1;
    public /* synthetic */ WallpaperColors f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        ThemeOverlayController.AnonymousClass2 anonymousClass2 = this.f$0;
        int i = this.f$1;
        WallpaperColors wallpaperColors = this.f$2;
        int i2 = this.f$3;
        if (wallpaperColors.equals((WallpaperColors) anonymousClass2.this$0.mCurrentColors.get(i))) {
            return;
        }
        ThemeOverlayController themeOverlayController = anonymousClass2.this$0;
        boolean zUpdateCurrentColorsIfNeed = themeOverlayController.mThemeOverlayControllerEx.updateCurrentColorsIfNeed(themeOverlayController.mContext, i2, i, wallpaperColors, themeOverlayController.mCurrentColors, 1);
        ThemeOverlayController themeOverlayController2 = anonymousClass2.this$0;
        if (zUpdateCurrentColorsIfNeed) {
            if (themeOverlayController2.mThemeOverlayControllerEx.monoIcon(themeOverlayController2.mContext)) {
                ExifInterface$$ExternalSyntheticOutline1.m("onColorsChanged: calling notifyUxDesignMono which=", i2, i, " userId=", "ThemeOverlayController");
                ThemeOverlayController themeOverlayController3 = anonymousClass2.this$0;
                themeOverlayController3.mThemeOverlayControllerEx.notifyUxDesignMono(themeOverlayController3.mContext, wallpaperColors, i2, i);
                anonymousClass2.this$0.mAcceptColorEvents = false;
                return;
            }
            return;
        }
        boolean z = i == themeOverlayController2.mUserTracker.getUserId();
        boolean z2 = anonymousClass2.this$0.mWakefulnessLifecycle.getWakefulness() != 0;
        ChildHelper$$ExternalSyntheticOutline0.m("ThemeOverlayController", TextFieldImplKt$$ExternalSyntheticOutline0.m("onColorsChanged: currentUser =", " isAsleep=", "mAcceptColorEvents = ", z, z2), anonymousClass2.this$0.mAcceptColorEvents);
        if (z) {
            ThemeOverlayController themeOverlayController4 = anonymousClass2.this$0;
            if (!themeOverlayController4.mAcceptColorEvents && z2) {
                synchronized (themeOverlayController4.mLock) {
                    anonymousClass2.this$0.mDeferredWallpaperColors.put(i, wallpaperColors);
                    anonymousClass2.this$0.mDeferredWallpaperColorsFlags.put(i, i2);
                }
                Log.i("ThemeOverlayController", "colors received; processing deferred until screen off: " + wallpaperColors + " user: " + i);
                return;
            }
        }
        if (z) {
            ThemeOverlayController themeOverlayController5 = anonymousClass2.this$0;
            themeOverlayController5.mAcceptColorEvents = false;
            synchronized (themeOverlayController5.mLock) {
                anonymousClass2.this$0.mDeferredWallpaperColors.put(i, null);
                anonymousClass2.this$0.mDeferredWallpaperColorsFlags.put(i, 0);
            }
        }
        anonymousClass2.this$0.handleWallpaperColors(wallpaperColors, i2, i);
    }
}
