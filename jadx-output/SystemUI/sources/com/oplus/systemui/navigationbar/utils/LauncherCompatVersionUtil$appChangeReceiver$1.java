package com.oplus.systemui.navigationbar.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LauncherCompatVersionUtil$appChangeReceiver$1 extends BroadcastReceiver {
    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                Log.d("SystemUi--NavBar", "LauncherCompatVersionUtil-->appChangeReceiver fail");
                return;
            }
            return;
        }
        String action = intent.getAction();
        if (action == null) {
            return;
        }
        Uri data = intent.getData();
        String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
            Log.d("SystemUi--NavBar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("pkg broadcast: action=", action, ", pkgName=", schemeSpecificPart, "LauncherCompatVersionUtil-->"));
        }
        if ("android.intent.action.PACKAGE_ADDED".equals(action) && "com.android.launcher".equals(schemeSpecificPart)) {
            LauncherCompatVersionUtil.INSTANCE.getClass();
            Integer launcherCompatVersion = LauncherCompatVersionUtil.readLauncherCompatVersion(context);
            if (launcherCompatVersion == null) {
                LauncherCompatVersionUtil.launcherCompatVersion = -1;
                return;
            }
            LauncherCompatVersionUtil.launcherCompatVersion = launcherCompatVersion.intValue();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NAVBAR)) {
                KeyguardService$$ExternalSyntheticOutline0.m(LauncherCompatVersionUtil.launcherCompatVersion, "launcher updated launcherCompatVersion: ", "LauncherCompatVersionUtil-->", "SystemUi--NavBar");
            }
        }
    }
}
