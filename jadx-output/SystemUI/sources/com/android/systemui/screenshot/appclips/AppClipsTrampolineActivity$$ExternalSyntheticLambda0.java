package com.android.systemui.screenshot.appclips;

import com.android.internal.infra.AndroidFuture;
import com.android.internal.infra.ServiceConnector;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AppClipsTrampolineActivity$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ AppClipsTrampolineActivity f$0;

    @Override // java.lang.Runnable
    public final void run() {
        AppClipsTrampolineActivity appClipsTrampolineActivity = this.f$0;
        ServiceConnector serviceConnector = appClipsTrampolineActivity.mAppClipsServiceConnector;
        AppClipsTrampolineActivity$$ExternalSyntheticLambda2 appClipsTrampolineActivity$$ExternalSyntheticLambda2 = new AppClipsTrampolineActivity$$ExternalSyntheticLambda2();
        appClipsTrampolineActivity$$ExternalSyntheticLambda2.f$0 = appClipsTrampolineActivity;
        VarHandle.storeStoreFence();
        AndroidFuture androidFuturePostForResult = serviceConnector.postForResult(appClipsTrampolineActivity$$ExternalSyntheticLambda2);
        AppClipsTrampolineActivity$$ExternalSyntheticLambda3 appClipsTrampolineActivity$$ExternalSyntheticLambda3 = new AppClipsTrampolineActivity$$ExternalSyntheticLambda3();
        appClipsTrampolineActivity$$ExternalSyntheticLambda3.f$0 = appClipsTrampolineActivity;
        VarHandle.storeStoreFence();
        androidFuturePostForResult.whenCompleteAsync(appClipsTrampolineActivity$$ExternalSyntheticLambda3, appClipsTrampolineActivity.mMainExecutor);
    }
}
