package com.android.systemui.statusbar.notification.row;

import com.android.systemui.statusbar.notification.row.ui.viewmodel.BundleHeaderGutsViewModel;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class BundleHeaderGutsContent$$ExternalSyntheticLambda1 implements Function0 {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;

    public /* synthetic */ BundleHeaderGutsContent$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int i = this.$r8$classId;
        Object obj = this.f$0;
        switch (i) {
            case 0:
                return BundleHeaderGutsContent.$r8$lambda$51tacRIhr_1O6YTpEjwVle2aKKs((BundleHeaderGutsContent) obj);
            default:
                ((BundleHeaderGutsViewModel) obj).onAllyLongClicked();
                return Boolean.TRUE;
        }
    }
}
