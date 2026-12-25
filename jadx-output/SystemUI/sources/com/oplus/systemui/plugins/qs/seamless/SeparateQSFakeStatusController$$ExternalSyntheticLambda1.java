package com.oplus.systemui.plugins.qs.seamless;

import android.widget.FrameLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SeparateQSFakeStatusController$$ExternalSyntheticLambda1 implements Function2 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeparateQSFakeStatusController f$0;

    public /* synthetic */ SeparateQSFakeStatusController$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        int i = this.$r8$classId;
        SeparateQSFakeStatusController separateQSFakeStatusController = this.f$0;
        float fFloatValue = ((Float) obj).floatValue();
        ((Float) obj2).getClass();
        switch (i) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                FrameLayout frameLayout = separateQSFakeStatusController.fakeCarrierContainer;
                if (frameLayout == null) {
                    frameLayout = null;
                }
                SeparateQSFakeStatusController.setFakeTransitionAlpha(fFloatValue, frameLayout);
                FrameLayout frameLayout2 = separateQSFakeStatusController.fakeKeyguardCarrierContainer;
                SeparateQSFakeStatusController.setFakeTransitionAlpha(fFloatValue, frameLayout2 != null ? frameLayout2 : null);
                break;
            default:
                FrameLayout frameLayout3 = separateQSFakeStatusController.fakeCarrierContainer;
                if (frameLayout3 == null) {
                    frameLayout3 = null;
                }
                SeparateQSFakeStatusController.setFakeTransitionAlpha(fFloatValue, frameLayout3);
                if (!separateQSFakeStatusController.isSmallScreen) {
                    FrameLayout frameLayout4 = separateQSFakeStatusController.fakeClockContainer;
                    if (frameLayout4 == null) {
                        frameLayout4 = null;
                    }
                    SeparateQSFakeStatusController.setFakeTransitionAlpha(fFloatValue, frameLayout4);
                    FrameLayout frameLayout5 = separateQSFakeStatusController.fakeNotificationIconContainer;
                    SeparateQSFakeStatusController.setFakeTransitionAlpha(fFloatValue, frameLayout5 != null ? frameLayout5 : null);
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
