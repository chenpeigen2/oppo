package com.android.systemui.screenshot.proxy;

import com.android.internal.infra.ServiceConnector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ScreenshotProxyClient$getFocusedDisplay$2$1 implements ServiceConnector.Job {
    public static final ScreenshotProxyClient$getFocusedDisplay$2$1 INSTANCE = new ScreenshotProxyClient$getFocusedDisplay$2$1();

    public final Object run(Object obj) {
        return Integer.valueOf(((IScreenshotProxy) obj).getFocusedDisplay());
    }
}
