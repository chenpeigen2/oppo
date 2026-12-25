package com.oplus.systemui.qs;

import android.content.res.Resources;
import android.view.animation.Interpolator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterImpl$$ExternalSyntheticLambda1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSFooterImpl f$0;

    public /* synthetic */ OplusQSFooterImpl$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        int i = this.$r8$classId;
        OplusQSFooterImpl oplusQSFooterImpl = this.f$0;
        switch (i) {
            case 0:
                OplusQSFooterImpl.m10400$r8$lambda$14sFidUiKQIOZGF1QIEUEtDyiY(oplusQSFooterImpl);
                break;
            case 1:
                Interpolator interpolator = OplusQSFooterImpl.DATE_X_EXPAND;
                oplusQSFooterImpl.updateUi();
                break;
            default:
                OplusQSFooterImpl.$r8$lambda$53o7pt4YWERqfXGw70K9I4u6WbM(oplusQSFooterImpl);
                break;
        }
    }
}
