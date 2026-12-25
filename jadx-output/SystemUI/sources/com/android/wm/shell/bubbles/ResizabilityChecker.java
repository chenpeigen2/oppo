package com.android.wm.shell.bubbles;

import android.content.Intent;
import android.content.pm.PackageManager;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface ResizabilityChecker {
    boolean isResizableActivity(Intent intent, PackageManager packageManager, String str);
}
