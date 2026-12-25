package com.android.systemui.screencapture.domain.interactor;

import com.android.systemui.screencapture.record.domain.interactor.ScreenCaptureRecordParametersInteractor;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureOverlayStateInteractor$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ ScreenCaptureRecordParametersInteractor f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return Boolean.valueOf(this.f$0.getShouldShowFrontCamera());
    }
}
