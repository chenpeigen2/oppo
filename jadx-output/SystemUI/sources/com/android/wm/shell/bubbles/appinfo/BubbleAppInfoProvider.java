package com.android.wm.shell.bubbles.appinfo;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.graphics.drawable.Icon;
import com.android.wm.shell.bubbles.Bubble;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface BubbleAppInfoProvider {
    Icon getActivityInfoIcon(ActivityInfo activityInfo, String str);

    Icon getActivityInfoIcon(PackageManager packageManager, Intent intent);

    BubbleAppInfo resolveAppInfo(Context context, Bubble bubble);
}
