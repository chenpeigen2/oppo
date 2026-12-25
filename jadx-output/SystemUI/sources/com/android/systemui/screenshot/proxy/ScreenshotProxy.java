package com.android.systemui.screenshot.proxy;

import kotlin.coroutines.Continuation;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface ScreenshotProxy {
    Object dismissKeyguard(Continuation continuation);

    Object getFocusedDisplay(Continuation continuation);

    Object isNotificationShadeExpanded(Continuation continuation);
}
