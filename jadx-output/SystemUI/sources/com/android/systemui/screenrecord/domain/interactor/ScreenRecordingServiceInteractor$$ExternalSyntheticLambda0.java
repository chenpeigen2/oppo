package com.android.systemui.screenrecord.domain.interactor;

import com.android.systemui.screenrecord.shared.model.ScreenRecordingParameters;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenRecordingServiceInteractor$$ExternalSyntheticLambda0 implements Function1 {
    public /* synthetic */ boolean f$0;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        ScreenRecordingParameters screenRecordingParameters = (ScreenRecordingParameters) obj;
        return screenRecordingParameters.copy(screenRecordingParameters.captureTarget, screenRecordingParameters.audioSource, screenRecordingParameters.displayId, this.f$0, screenRecordingParameters.shouldShowSeconds, screenRecordingParameters.notificationId);
    }
}
