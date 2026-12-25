package com.oplus.systemui.qs;

import android.content.res.Resources;
import com.oplus.systemui.qs.OplusQSCarrierTextController;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class OplusQSCarrierTextController$$ExternalSyntheticLambda2 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ boolean f$1;

    public /* synthetic */ OplusQSCarrierTextController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        switch (this.$r8$classId) {
            case 0:
                OplusQSCarrierTextController.$r8$lambda$TsvvTFF76CaCVfAEBQ3hplPVLK8((OplusQSCarrierTextController) this.f$0, this.f$1);
                break;
            default:
                ((OplusQSCarrierTextController.CarrierTextCallback) this.f$0).setVisible(this.f$1);
                break;
        }
    }
}
