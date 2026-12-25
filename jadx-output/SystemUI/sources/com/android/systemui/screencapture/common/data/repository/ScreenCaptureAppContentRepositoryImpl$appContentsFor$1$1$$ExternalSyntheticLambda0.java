package com.android.systemui.screencapture.common.data.repository;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureAppContentRepositoryImpl$appContentsFor$1$1$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScreenCaptureAppContentRepositoryImpl f$0;
    public /* synthetic */ ScreenCaptureAppContentRepositoryImpl$makeServiceConnection$1 f$1;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        ScreenCaptureAppContentRepositoryImpl screenCaptureAppContentRepositoryImpl = this.f$0;
        screenCaptureAppContentRepositoryImpl.context.unbindService(this.f$1);
        return Unit.INSTANCE;
    }
}
