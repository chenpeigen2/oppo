package com.android.systemui.screenshot.appclips;

import com.android.internal.infra.ServiceConnector;
import com.android.internal.statusbar.IAppClipsService;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsTrampolineActivity$$ExternalSyntheticLambda2 implements ServiceConnector.Job {
    public /* synthetic */ AppClipsTrampolineActivity f$0;

    public final Object run(Object obj) {
        AppClipsTrampolineActivity appClipsTrampolineActivity = this.f$0;
        String str = AppClipsTrampolineActivity.EXTRA_SCREENSHOT_URI;
        return Integer.valueOf(((IAppClipsService) obj).canLaunchCaptureContentActivityForNoteInternal(appClipsTrampolineActivity.getTaskId()));
    }
}
