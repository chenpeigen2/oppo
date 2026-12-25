package com.oplus.systemui.qs.customize;

import android.content.res.Resources;
import com.oplus.systemui.qs.base.customizer.OplusPagerGridLayoutManager;
import com.oplus.systemui.qs.customize.OplusQSCustomizer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSCustomizer$4$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusPagerGridLayoutManager.Callback f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                OplusQSCustomizer.AnonymousClass4 anonymousClass4 = (OplusQSCustomizer.AnonymousClass4) this.f$0;
                int i = this.f$1;
                OplusQSCustomizer oplusQSCustomizer = anonymousClass4.this$0;
                oplusQSCustomizer.mTopIndicator.setDotsCount(i);
                oplusQSCustomizer.mTopIndicator.requestLayout();
                break;
            default:
                OplusQSCustomizer.AnonymousClass6 anonymousClass6 = (OplusQSCustomizer.AnonymousClass6) this.f$0;
                int i2 = this.f$1;
                OplusQSCustomizer oplusQSCustomizer2 = anonymousClass6.this$0;
                oplusQSCustomizer2.mBottomIndicator.setDotsCount(i2);
                oplusQSCustomizer2.mBottomIndicator.requestLayout();
                break;
        }
    }
}
