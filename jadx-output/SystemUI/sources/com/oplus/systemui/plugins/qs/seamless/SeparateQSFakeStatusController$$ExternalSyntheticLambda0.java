package com.oplus.systemui.plugins.qs.seamless;

import android.widget.FrameLayout;
import com.oplus.systemui.plugins.qs.seamless.SeparateQSFakeStatusController;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class SeparateQSFakeStatusController$$ExternalSyntheticLambda0 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SeparateQSFakeStatusController f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        SeparateQSFakeStatusController separateQSFakeStatusController = this.f$0;
        switch (i) {
            case 0:
                SeparateQSFakeStatusController.Companion companion = SeparateQSFakeStatusController.Companion;
                separateQSFakeStatusController.updateElementTranslation$1();
                return Unit.INSTANCE;
            case 1:
                FrameLayout frameLayout = separateQSFakeStatusController.fakeCarrierContainer;
                return Float.valueOf((frameLayout != null ? frameLayout : null).getTransitionAlpha());
            case 2:
                FrameLayout frameLayout2 = separateQSFakeStatusController.fakeKeyguardStatusIconContainer;
                return Float.valueOf((frameLayout2 != null ? frameLayout2 : null).getTransitionAlpha());
            default:
                FrameLayout frameLayout3 = separateQSFakeStatusController.fakeCarrierContainer;
                return Float.valueOf((frameLayout3 != null ? frameLayout3 : null).getTransitionAlpha());
        }
    }
}
