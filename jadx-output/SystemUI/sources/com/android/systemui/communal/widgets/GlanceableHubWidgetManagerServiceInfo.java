package com.android.systemui.communal.widgets;

import android.content.ComponentName;
import android.content.Context;
import android.os.UserHandle;
import com.android.server.servicewatcher.ServiceWatcher;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class GlanceableHubWidgetManagerServiceInfo extends ServiceWatcher.BoundServiceInfo {
    public GlanceableHubWidgetManagerServiceInfo(Context context, UserHandle userHandle) {
        super((String) null, UserHandle.getUid(userHandle.getIdentifier(), UserHandle.getCallingAppId()), new ComponentName(context.getPackageName(), GlanceableHubWidgetManagerService.class.getName()), 1);
    }
}
