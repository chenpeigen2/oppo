package com.android.systemui.screenshot.appclips;

import com.android.internal.infra.ServiceConnector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsCrossProcessHelper$$ExternalSyntheticLambda1 implements ServiceConnector.Job {
    public /* synthetic */ int f$0;

    public final Object run(Object obj) {
        return ((IAppClipsScreenshotHelperService) obj).takeScreenshot(this.f$0);
    }
}
