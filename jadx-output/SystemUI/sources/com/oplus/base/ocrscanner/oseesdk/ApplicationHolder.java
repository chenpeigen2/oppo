package com.oplus.base.ocrscanner.oseesdk;

import android.app.Application;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ApplicationHolder {
    public static final ApplicationHolder INSTANCE = new ApplicationHolder();
    private static Application app;

    private ApplicationHolder() {
    }

    public final Application getApp() {
        return app;
    }

    public final void setApp(Application application) {
        app = application;
    }
}
