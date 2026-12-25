package com.oplus.systemui.statusbar;

import android.content.Context;
import android.content.pm.PackageManager;
import android.graphics.drawable.Drawable;
import android.util.Log;
import com.android.internal.statusbar.StatusBarIcon;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.OplusStatusBarIconViewEx;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusStatusBarIconViewExImpl implements OplusStatusBarIconViewEx {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusStatusBarIconView";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    @Override // com.android.systemui.statusbar.OplusStatusBarIconViewEx
    public Drawable reloadIconFromContext(int i, Context context, StatusBarIcon statusBarIcon) throws PackageManager.NameNotFoundException {
        try {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusStatusBarIconView-->".concat("load Icon failed, try to reload from app context, icon = " + statusBarIcon.icon));
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            Drawable drawableLoadDrawableAsUser = statusBarIcon.icon.loadDrawableAsUser(context.createPackageContext(statusBarIcon.pkg, 0), i);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "OplusStatusBarIconView-->".concat("reload from app context - time = " + (System.currentTimeMillis() - jCurrentTimeMillis)));
            }
            return drawableLoadDrawableAsUser;
        } catch (Exception e) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                return null;
            }
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("reload Icon failed!!! error = ", e.getMessage(), "OplusStatusBarIconView-->", "SystemUi--Notification");
            return null;
        }
    }
}
