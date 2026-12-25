package com.android.systemui.screencapture.record.smallscreen.ui.viewmodel;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SmallScreenCaptureRecordViewModel f$0;

    public /* synthetic */ SmallScreenCaptureRecordViewModel$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SmallScreenCaptureRecordViewModel smallScreenCaptureRecordViewModel = this.f$0;
        switch (i) {
            case 0:
                return Boolean.valueOf(SmallScreenCaptureRecordViewModel.m6621$r8$lambda$d5r4MlYqu6XRKXF12YYOAIkNjI(smallScreenCaptureRecordViewModel));
            case 1:
                smallScreenCaptureRecordViewModel.screenCaptureRecordFeaturesInteractor.getClass();
                return Boolean.FALSE;
            case 2:
                return Boolean.valueOf(smallScreenCaptureRecordViewModel.isRecording());
            default:
                return Boolean.valueOf(SmallScreenCaptureRecordViewModel.m6620$r8$lambda$TwTOWywHmXGs__l9k9UTMzfg_s(smallScreenCaptureRecordViewModel));
        }
    }
}
