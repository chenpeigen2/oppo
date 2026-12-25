package com.oplus.systemui.plugins.qs.seamless;

import android.view.ViewGroup;
import com.oplus.systemui.plugins.qs.seamless.SeparateQSFakeStatusController;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class SeparateQSFakeStatusController$$ExternalSyntheticLambda4 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ViewGroup f$0;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        float transitionAlpha;
        int i = this.$r8$classId;
        ViewGroup viewGroup = this.f$0;
        switch (i) {
            case 0:
                SeparateQSFakeStatusController.Companion companion = SeparateQSFakeStatusController.Companion;
                transitionAlpha = viewGroup.getTransitionAlpha();
                break;
            default:
                SeparateQSFakeStatusController.Companion companion2 = SeparateQSFakeStatusController.Companion;
                transitionAlpha = viewGroup.getTransitionAlpha();
                break;
        }
        return Float.valueOf(transitionAlpha);
    }
}
