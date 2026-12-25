package com.oplus.systemui.qs.tiles;

import com.android.systemui.plugins.qs.QSTile;
import com.oplusos.systemui.qs.util.QsSettingsValueProxy;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SuperPowerSaveModeTile$toggleStateRunnable$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SuperPowerSaveModeTile this$0;

    public /* synthetic */ SuperPowerSaveModeTile$toggleStateRunnable$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                SuperPowerSaveModeTile superPowerSaveModeTile = this.this$0;
                if (!((QSTile.BooleanState) superPowerSaveModeTile.mState).value) {
                    QsSettingsValueProxy.Companion.setSuperPowerSaveEnterAction(superPowerSaveModeTile.mHost.getContext(), 1);
                    break;
                }
                break;
            default:
                SuperPowerSaveModeTile superPowerSaveModeTile2 = this.this$0;
                superPowerSaveModeTile2.mClickHandler.postDelayed(superPowerSaveModeTile2.toggleStateRunnable, 400L);
                break;
        }
    }
}
