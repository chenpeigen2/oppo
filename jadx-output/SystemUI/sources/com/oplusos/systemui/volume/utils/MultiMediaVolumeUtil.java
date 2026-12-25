package com.oplusos.systemui.volume.utils;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.media.AudioManager;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import com.android.systemui.R;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.oplus.systemui.navigationbar.utils.OplusNavBarUtils;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.text.Regex;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class MultiMediaVolumeUtil {
    public static final MultiMediaVolumeUtil INSTANCE = new MultiMediaVolumeUtil();
    private static final String TAG = "MultiMediaVolumeUtils";

    public static final int getAppCloneUid(int i) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            KeyguardService$$ExternalSyntheticOutline0.m(i, "getAppCloneUid: ", "MultiMediaVolumeUtils-->", "SystemUi--Volume");
        }
        return UserHandle.getUserId(i) == 999 ? i % 100000 : i + 99900000;
    }

    public static final Drawable getMediaAppIcon(Context context, String str) {
        return str != null ? OplusNavBarUtils.getPackageIconBlock(str) : context.getDrawable(R.drawable.systemui_icon_volume_media);
    }

    public static final String getMediaAppName(Context context, String str) {
        if (str == null) {
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            return packageManager.getApplicationInfo(str, 0).loadLabel(packageManager).toString();
        } catch (PackageManager.NameNotFoundException e) {
            Log.w(TAG, "no right app name", e);
            return null;
        }
    }

    public static final String getPackageName(Context context, int i) {
        Object systemService = context.getSystemService("activity");
        String str = null;
        ActivityManager activityManager = systemService instanceof ActivityManager ? (ActivityManager) systemService : null;
        if (activityManager == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
                Log.d("SystemUi--Volume", "MultiMediaVolumeUtils-->getPackageName mActivityManager == null");
            }
            return null;
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : activityManager.getRunningAppProcesses()) {
            if (runningAppProcessInfo.pid == i) {
                str = runningAppProcessInfo.pkgList[0];
            }
        }
        return str;
    }

    public static final String[] getRunningMediaAppInfo(AudioManager audioManager) {
        String parameters = audioManager.getParameters("get_deepbuffer_music_pid");
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_VOLUME)) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("getRunningMediaAppInfo pidString:", parameters, "MultiMediaVolumeUtils-->", "SystemUi--Volume");
        }
        if (TextUtils.isEmpty(parameters)) {
            return null;
        }
        parameters.getClass();
        String[] strArr = (String[]) new Regex(UserA11yQsShortcutsRepository.SETTING_SEPARATOR).split(parameters, 0).toArray(new String[0]);
        if (strArr.length <= 0) {
            return null;
        }
        return strArr;
    }
}
