package com.android.keyguard.base;

import android.app.PendingIntent;
import android.content.Intent;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface HostCallback {
    void deliverIntent(Intent intent, PendingIntent pendingIntent);

    void keyguardDone(boolean z, int i);

    void userActivity();
}
