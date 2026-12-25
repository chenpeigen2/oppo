package com.oplus.systemui.keyguard.wallpaper.pictorial;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Log;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.wallpaper.KeyguardWallpaperInfo;
import com.android.systemui.DependencyEx;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.wm.shell.splitscreen.StageCoordinatorExt;
import com.oplusos.keyguard.statistic.KeyguardStatistic;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.util.HashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class PictorialWallpaperStatistic {
    private static final String ACTION_SHOW = "show";
    private static final String ACTION_SHOW_END = "show_end";
    private static final String BUTTON_TEXT = "button_text";
    private static final String CASE = "case";
    private static final String CATEGORY = "category";
    private static final String DURATION = "duration";
    private static final String EVENT_NAME = "eventname";
    private static final String GROUP_ID = "groupId";
    private static final String GROUP_TYPE = "groupType";
    private static final String IF_COVER = "if_cover";
    private static final String IMAGE_ID = "imageId";
    private static final String IS_FIRST_UPDATE_SCREEN_STATE = "is_first_update_screen_state";
    private static final String LAST_STATISTIC_PICTORIAL_SWITCH_TIME = "last_statistic_pictorial_switch_time";
    private static final String MODE = "mode";
    private static final String MODE_PANORAMIC_AOD = "p_aod";
    private static final String OBSTRUCTIONS_HEIGHT = "obstructions_height_px";
    private static final String PICTORIAL_SP_FILE_NAME = "pictorial_sp";
    private static final String SLIDE_TYPE = "slidetype";
    public static final String TAG = "PictorialWallpaperStatistic";
    private static final String TYPE = "type";
    public static long mExposeStartTime;
    public static boolean mExposureStart;
    public static boolean mHasStatisticExposeStart;
    public static long mLastSendTime;
    public static final PictorialWallpaperStatistic INSTANCE = new PictorialWallpaperStatistic();
    private static final ExposedWallpapersQueue exposedWallpapersQueue = new ExposedWallpapersQueue();
    private static final PictorialWallpaperStatistic$mExposureStartRunnable$1 mExposureStartRunnable = new PictorialWallpaperStatistic$mExposureStartRunnable$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface StartRunnable extends Runnable {
        KeyguardWallpaperInfo getKeyguardWallpaperInfo();

        void setKeyguardWallpaperInfo(KeyguardWallpaperInfo keyguardWallpaperInfo);
    }

    public static final boolean isCurrentWallpaperExposedWhenPanoramicAod(KeyguardWallpaperInfo keyguardWallpaperInfo) {
        if (keyguardWallpaperInfo != null && keyguardWallpaperInfo.isPictorialType()) {
            PictorialWallpaperInfo pictorialWallpaperInfo = keyguardWallpaperInfo instanceof PictorialWallpaperInfo ? (PictorialWallpaperInfo) keyguardWallpaperInfo : null;
            if (pictorialWallpaperInfo != null && !exposedWallpapersQueue.contains(pictorialWallpaperInfo.getImageId())) {
                return false;
            }
        }
        return true;
    }

    public static final void statisticExposeEnd(int i, KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        PictorialWallpaperStatistic$mExposureStartRunnable$1 pictorialWallpaperStatistic$mExposureStartRunnable$1 = mExposureStartRunnable;
        mainHandler.removeCallbacks(pictorialWallpaperStatistic$mExposureStartRunnable$1);
        pictorialWallpaperStatistic$mExposureStartRunnable$1.setKeyguardWallpaperInfo(null);
        if (mHasStatisticExposeStart) {
            if (keyguardWallpaperInfo == null || !keyguardWallpaperInfo.isPictorialType()) {
                mHasStatisticExposeStart = false;
                return;
            }
            PictorialWallpaperInfo pictorialWallpaperInfo = (PictorialWallpaperInfo) keyguardWallpaperInfo;
            long jElapsedRealtime = SystemClock.elapsedRealtime() - mExposeStartTime;
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->".concat("statisticExposeEnd time = " + jElapsedRealtime + ", type = " + i + ", isPanoramicAod = " + z));
            }
            INSTANCE.getClass();
            if (mExposureStart) {
                mExposureStart = false;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("exposureEnd : imageInfo = ", pictorialWallpaperInfo.getTextTitle(), ", id = ", pictorialWallpaperInfo.getImageId(), ", duration = ");
                    sbM.append(jElapsedRealtime);
                    sbM.append(", type = ");
                    sbM.append(i);
                    sbM.append(", isPanoramicAod = ");
                    sbM.append(z);
                    Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->".concat(sbM.toString()));
                }
                Bundle bundle = new Bundle();
                bundle.putInt(CATEGORY, StageCoordinatorExt.MIRAGE_ID_BASE);
                bundle.putString(EVENT_NAME, ACTION_SHOW_END);
                bundle.putString(IMAGE_ID, pictorialWallpaperInfo.getImageId());
                if (pictorialWallpaperInfo.getGroupId() != null) {
                    bundle.putString(GROUP_ID, pictorialWallpaperInfo.getGroupId());
                }
                bundle.putInt(GROUP_TYPE, pictorialWallpaperInfo.getGroupType());
                bundle.putInt(CASE, 1);
                bundle.putInt("type", i);
                bundle.putInt(SLIDE_TYPE, 1);
                bundle.putLong(DURATION, jElapsedRealtime);
                if (z) {
                    bundle.putString("mode", MODE_PANORAMIC_AOD);
                }
                ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).reportStatisticData(bundle);
            }
            mHasStatisticExposeStart = false;
            if (z) {
                exposedWallpapersQueue.add(pictorialWallpaperInfo.getImageId());
            }
        }
    }

    public static final void statisticExposeStart(KeyguardWallpaperInfo keyguardWallpaperInfo, boolean z) {
        if (keyguardWallpaperInfo == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->keyguardWallpaperInfo is null, return");
                return;
            }
            return;
        }
        if (mHasStatisticExposeStart) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->mHasStatisticExposeStart started, return");
                return;
            }
            return;
        }
        if (!keyguardWallpaperInfo.isPictorialType()) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->is not PictorialType, return");
                return;
            }
            return;
        }
        mExposeStartTime = SystemClock.elapsedRealtime();
        PictorialWallpaperStatistic$mExposureStartRunnable$1 pictorialWallpaperStatistic$mExposureStartRunnable$1 = mExposureStartRunnable;
        pictorialWallpaperStatistic$mExposureStartRunnable$1.setKeyguardWallpaperInfo(keyguardWallpaperInfo);
        pictorialWallpaperStatistic$mExposureStartRunnable$1.setPanoramicAod(z);
        SystemUIThreadUtil.getMainHandler().postDelayed(pictorialWallpaperStatistic$mExposureStartRunnable$1, 200L);
    }

    public static final void statisticPictorialSwitchState(Context context, KeyguardWallpaperInfo keyguardWallpaperInfo) {
        if (keyguardWallpaperInfo == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->statisticPictorialSwitchState--keyguardWallpaperInfo is null, return");
                return;
            }
            return;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "PictorialWallpaperStatistic-->".concat("statisticPictorialSwitchState--keyguardWallpaperInfo " + keyguardWallpaperInfo));
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        INSTANCE.getClass();
        long j = mLastSendTime;
        if (j <= 0) {
            StringBuilder sb = PictorialUtils.sStringBuilder;
            j = context.getSharedPreferences(PICTORIAL_SP_FILE_NAME, 0).getLong(LAST_STATISTIC_PICTORIAL_SWITCH_TIME, -1L);
            mLastSendTime = j;
        }
        if (jCurrentTimeMillis - j >= 86400000) {
            HashMap map = new HashMap();
            String str = ((PictorialMediator) DependencyEx.sDependency.getDependency(PictorialMediator.class)).isMainSwitchOn() ? "1" : "0";
            String str2 = keyguardWallpaperInfo.mType != 0 ? "1" : "0";
            map.put("switch_magazine", str);
            map.put("lock_wallpaper", str2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("statisticPictorialSwitchState switchState = ", str, ", ", str2, "PictorialWallpaperStatistic-->"));
            }
            KeyguardStatistic.sendEventData(context, "static_switch_os", map);
            long jCurrentTimeMillis2 = System.currentTimeMillis();
            StringBuilder sb2 = PictorialUtils.sStringBuilder;
            context.getSharedPreferences(PICTORIAL_SP_FILE_NAME, 0).edit().putLong(LAST_STATISTIC_PICTORIAL_SWITCH_TIME, jCurrentTimeMillis2).apply();
            mLastSendTime = jCurrentTimeMillis2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0061  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void statisticScreenState(android.content.Context r6, com.android.keyguard.wallpaper.KeyguardWallpaperInfo r7) {
        /*
            java.lang.String r0 = "SystemUi--Keyguard"
            java.lang.String r1 = "Keyguard"
            if (r7 != 0) goto L18
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r6 == 0) goto Lae
            boolean r6 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r6 == 0) goto Lae
            java.lang.String r6 = "PictorialWallpaperStatistic-->statisticScreenState--keyguardWallpaperInfo is null, return"
            android.util.Log.d(r0, r6)
            return
        L18:
            boolean r2 = com.oplusos.systemui.common.util.LogUtil.getNormalDebug()
            if (r2 == 0) goto L3c
            boolean r1 = com.oplusos.systemui.common.util.LogUtil.isTagValid(r1)
            if (r1 == 0) goto L3c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "statisticScreenState--keyguardWallpaperInfo "
            r1.<init>(r2)
            r1.append(r7)
            java.lang.String r1 = r1.toString()
            java.lang.String r2 = "PictorialWallpaperStatistic-->"
            java.lang.String r1 = r2.concat(r1)
            android.util.Log.d(r0, r1)
        L3c:
            java.util.HashMap r0 = new java.util.HashMap
            r0.<init>()
            java.lang.Class<com.android.systemui.statusbar.policy.KeyguardStateController> r1 = com.android.systemui.statusbar.policy.KeyguardStateController.class
            com.android.systemui.Dependency r2 = com.android.systemui.Dependency.sDependency
            java.lang.Object r1 = r2.getDependencyInner(r1)
            com.android.systemui.statusbar.policy.KeyguardStateController r1 = (com.android.systemui.statusbar.policy.KeyguardStateController) r1
            com.android.systemui.statusbar.policy.KeyguardStateControllerImpl r1 = (com.android.systemui.statusbar.policy.KeyguardStateControllerImpl) r1
            boolean r1 = r1.mOccluded
            r2 = 1
            java.lang.String r3 = "type"
            if (r1 != 0) goto L61
            com.oplus.systemui.keyguard.lockdead.LockDeadUtil r1 = com.oplus.systemui.keyguard.lockdead.LockDeadUtil.INSTANCE
            r1.getClass()
            boolean r1 = com.oplus.systemui.keyguard.lockdead.LockDeadUtil.isLockDeadState
            if (r1 == 0) goto L5f
            goto L61
        L5f:
            r1 = 0
            goto L67
        L61:
            java.lang.String r1 = "3"
            r0.put(r3, r1)
            r1 = r2
        L67:
            boolean r4 = r7.isPictorialType()
            java.lang.String r5 = "pictype"
            if (r4 != r2) goto L93
            if (r1 == 0) goto L73
            r3 = r5
        L73:
            java.lang.String r1 = "0"
            r0.put(r3, r1)
            com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo r7 = (com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperInfo) r7
            java.lang.String r1 = r7.getImageId()
            java.lang.String r2 = "id"
            r0.put(r2, r1)
            java.lang.String r1 = r7.getGroupId()
            if (r1 == 0) goto La8
            java.lang.String r1 = "group_id"
            java.lang.String r7 = r7.getGroupId()
            r0.put(r1, r7)
            goto La8
        L93:
            int r7 = r7.mType
            if (r7 != 0) goto La0
            if (r1 == 0) goto L9a
            r3 = r5
        L9a:
            java.lang.String r7 = "1"
            r0.put(r3, r7)
            goto La8
        La0:
            if (r1 == 0) goto La3
            r3 = r5
        La3:
            java.lang.String r7 = "2"
            r0.put(r3, r7)
        La8:
            boolean r7 = r0.isEmpty()
            if (r7 == 0) goto Laf
        Lae:
            return
        Laf:
            java.lang.String r7 = "screen_show"
            com.oplusos.keyguard.statistic.KeyguardStatistic.sendEventData(r6, r7, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.wallpaper.pictorial.PictorialWallpaperStatistic.statisticScreenState(android.content.Context, com.android.keyguard.wallpaper.KeyguardWallpaperInfo):void");
    }

    public static final void updateFirstUploadScreenState(Context context, KeyguardWallpaperInfo keyguardWallpaperInfo) {
        INSTANCE.getClass();
        StringBuilder sb = PictorialUtils.sStringBuilder;
        if (context.getSharedPreferences(PICTORIAL_SP_FILE_NAME, 0).getBoolean(IS_FIRST_UPDATE_SCREEN_STATE, true)) {
            context.getSharedPreferences(PICTORIAL_SP_FILE_NAME, 0).edit().putBoolean(IS_FIRST_UPDATE_SCREEN_STATE, false).apply();
            statisticScreenState(context, keyguardWallpaperInfo);
        }
    }
}
