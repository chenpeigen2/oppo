package com.android.systemui.mediaprojection.devicepolicy;

import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ScreenCaptureDevicePolicyResolver f$0;

    public /* synthetic */ ScreenCaptureDevicePolicyResolver$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        boolean screenCaptureDisabled;
        int i = this.$r8$classId;
        ScreenCaptureDevicePolicyResolver screenCaptureDevicePolicyResolver = this.f$0;
        switch (i) {
            case 0:
                screenCaptureDisabled = screenCaptureDevicePolicyResolver.devicePolicyManager.getScreenCaptureDisabled(null, screenCaptureDevicePolicyResolver.personalProfileUserHandle.getIdentifier());
                break;
            case 1:
                screenCaptureDisabled = ScreenCaptureDevicePolicyResolver.$r8$lambda$pe2m3s4p3k9_FFoD43dfjxAbj38(screenCaptureDevicePolicyResolver);
                break;
            default:
                screenCaptureDisabled = ScreenCaptureDevicePolicyResolver.m6122$r8$lambda$A9Wp0Hn7otjzI7paQUpre1aVNI(screenCaptureDevicePolicyResolver);
                break;
        }
        return Boolean.valueOf(screenCaptureDisabled);
    }
}
