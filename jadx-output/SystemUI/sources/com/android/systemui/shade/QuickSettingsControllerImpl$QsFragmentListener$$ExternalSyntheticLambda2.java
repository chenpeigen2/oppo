package com.android.systemui.shade;

import com.android.systemui.plugins.qs.QS;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ QS f$0;

    public /* synthetic */ QuickSettingsControllerImpl$QsFragmentListener$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int headerLeft;
        int i = this.$r8$classId;
        QS qs = this.f$0;
        switch (i) {
            case 0:
                headerLeft = qs.getHeaderLeft();
                break;
            default:
                headerLeft = qs.getHeaderHeight();
                break;
        }
        return Integer.valueOf(headerLeft);
    }
}
