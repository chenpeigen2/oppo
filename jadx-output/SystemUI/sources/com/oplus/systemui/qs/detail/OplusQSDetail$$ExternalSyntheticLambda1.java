package com.oplus.systemui.qs.detail;

import android.content.Intent;
import android.view.View;
import com.android.systemui.plugins.qs.DetailAdapter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSDetail$$ExternalSyntheticLambda1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSDetail f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ OplusQSDetail$$ExternalSyntheticLambda1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusQSDetail oplusQSDetail = this.f$0;
                DetailAdapter detailAdapter = (DetailAdapter) this.f$1;
                int i = OplusQSDetail.$r8$clinit;
                Boolean toggleState = detailAdapter.getToggleState();
                boolean zIsChecked = oplusQSDetail.mQsDetailHeaderSwitch.isChecked();
                if (toggleState != null && toggleState.booleanValue() != zIsChecked) {
                    detailAdapter.setToggleState(zIsChecked);
                    break;
                }
                break;
            default:
                OplusQSDetail.$r8$lambda$z7rjplqbcx68LseTc9u7gUL0Rcc(this.f$0, (Intent) this.f$1);
                break;
        }
    }
}
