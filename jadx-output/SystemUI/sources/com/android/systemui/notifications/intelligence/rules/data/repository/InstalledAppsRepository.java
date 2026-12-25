package com.android.systemui.notifications.intelligence.rules.data.repository;

import android.content.Context;
import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface InstalledAppsRepository {
    Object fetchInstalledApps(Context context, Continuation continuation);

    Object lookupApp(int i, Context context, Continuation continuation);
}
