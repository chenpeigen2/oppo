package com.oplus.charge.view;

import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChargeLevelAndLogoView$changeToSpeedChargeText$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ ChargeLevelAndLogoView this$0;

    public /* synthetic */ ChargeLevelAndLogoView$changeToSpeedChargeText$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ChargeLevelAndLogoView chargeLevelAndLogoView = this.this$0;
                chargeLevelAndLogoView.setTipsText(chargeLevelAndLogoView.getResources().getString(R.string.long_press_to_speed));
                break;
            default:
                ChargeLevelAndLogoView.access$relinesTipsTextView(this.this$0);
                break;
        }
    }
}
