package com.oplus.systemui.keyguard.wallpaper;

import android.content.Context;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.wallpaper.OplusLockScreenWallpaper;
import com.android.systemui.DependencyEx;
import com.oplus.systemui.aod.display.SmoothTransitionController;
import com.oplus.systemui.biometrics.finger.udfps.fpquicklaunch.utils.DataStorageHelper;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.keyguard.utils.KeyguardThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.HashMap;
import kotlin.Result;
import kotlin.ResultKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class KeyguardWallpaperStatistic {
    public static final KeyguardWallpaperStatistic INSTANCE = new KeyguardWallpaperStatistic();
    private static final String KEYGUARD_WALLPAPER_LAST_STATISTIC_TIME = "keyguard_wallpaper_last_statistic_time";
    public static long lastSendTime;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.wallpaper.KeyguardWallpaperStatistic$onTimeChanged$1, reason: invalid class name */
    /* loaded from: classes.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ Context $context;

        @Override // java.lang.Runnable
        public final void run() {
            long jCurrentTimeMillis = System.currentTimeMillis();
            KeyguardWallpaperStatistic keyguardWallpaperStatistic = KeyguardWallpaperStatistic.INSTANCE;
            Context context = this.$context;
            keyguardWallpaperStatistic.getClass();
            long longData = KeyguardWallpaperStatistic.lastSendTime;
            if (longData <= 0) {
                longData = DataStorageHelper.Companion.getInstance(context).getLongData(KeyguardWallpaperStatistic.KEYGUARD_WALLPAPER_LAST_STATISTIC_TIME, -1L);
                KeyguardWallpaperStatistic.lastSendTime = longData;
            }
            if (jCurrentTimeMillis - longData > 86400000) {
                int wallpaperStyle = keyguardWallpaperStatistic.getWallpaperStyle();
                int wallpaperTemplate = keyguardWallpaperStatistic.getWallpaperTemplate();
                if (wallpaperStyle == -1 || wallpaperTemplate == -1) {
                    return;
                }
                HashMap map = new HashMap();
                map.put("wallpaper_style", String.valueOf(wallpaperStyle));
                if (wallpaperStyle == 3 || wallpaperStyle == 4) {
                    map.put("wallpaper_templet", String.valueOf(wallpaperTemplate));
                }
                KeyguardStatistic.sendEventData(this.$context, "wallpaper_set_style", map);
                Context context2 = this.$context;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                DataStorageHelper.Companion.getInstance(context2).saveLongData(KeyguardWallpaperStatistic.KEYGUARD_WALLPAPER_LAST_STATISTIC_TIME, jCurrentTimeMillis2);
                KeyguardWallpaperStatistic.lastSendTime = jCurrentTimeMillis2;
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getWallpaperStyle() {
        Object objM10817constructorimpl;
        try {
            OplusLockScreenWallpaper oplusLockScreenWallpaperController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getOplusLockScreenWallpaperController();
            OplusLockScreenWallpaperController oplusLockScreenWallpaperController2 = oplusLockScreenWallpaperController instanceof OplusLockScreenWallpaperController ? (OplusLockScreenWallpaperController) oplusLockScreenWallpaperController : null;
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(oplusLockScreenWallpaperController2 == null ? -1 : oplusLockScreenWallpaperController2.isPictorialType() ? 1 : oplusLockScreenWallpaperController2.isEngineType() ? 2 : oplusLockScreenWallpaperController2.isLiveWallpaper ? 4 : 3));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = -1;
        }
        return ((Number) objM10817constructorimpl).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int getWallpaperTemplate() {
        Object objM10817constructorimpl;
        int i;
        try {
            String pkgForCurrentClock = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController().getPkgForCurrentClock();
            switch (pkgForCurrentClock.hashCode()) {
                case -1135467652:
                    if (!pkgForCurrentClock.equals(SmoothTransitionController.KEYGUARD_GALLERY_CLOCK)) {
                        i = -1;
                        break;
                    } else {
                        i = 5;
                        break;
                    }
                case 95541991:
                    if (!pkgForCurrentClock.equals("com.oplus.keyguard.clock.base")) {
                        i = -1;
                        break;
                    } else {
                        i = 1;
                        break;
                    }
                case 96082243:
                    if (!pkgForCurrentClock.equals(SmoothTransitionController.KEYGUARD_TEXT_CLOCK)) {
                        i = -1;
                        break;
                    } else {
                        i = 7;
                        break;
                    }
                case 721328706:
                    if (!pkgForCurrentClock.equals("com.oplus.keyguard.clock.digital")) {
                        i = -1;
                        break;
                    } else {
                        i = 6;
                        break;
                    }
                case 874480810:
                    if (!pkgForCurrentClock.equals(SmoothTransitionController.KEYGUARD_MAGAZINE_CLOCK)) {
                        i = -1;
                        break;
                    } else {
                        i = 3;
                        break;
                    }
                case 1042461150:
                    if (!pkgForCurrentClock.equals(SmoothTransitionController.KEYGUARD_GRAFFITI_CLOCK)) {
                        i = -1;
                        break;
                    } else {
                        i = 4;
                        break;
                    }
                case 1665650218:
                    if (!pkgForCurrentClock.equals("com.oplus.keyguard.clock.big")) {
                        i = -1;
                        break;
                    } else {
                        i = 2;
                        break;
                    }
                default:
                    i = -1;
                    break;
            }
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(i));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (Result.m10818exceptionOrNullimpl(objM10817constructorimpl) != null) {
            objM10817constructorimpl = -1;
        }
        return ((Number) objM10817constructorimpl).intValue();
    }

    public final void onTimeChanged(Context context) {
        KeyguardThreadUtil.Companion companion = KeyguardThreadUtil.Companion;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$context = context;
        VarHandle.storeStoreFence();
        companion.runOnWorkThread(anonymousClass1);
    }
}
