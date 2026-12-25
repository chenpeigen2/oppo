package com.android.systemui.statusbar.pipeline.mobile.ui.model;

import com.android.systemui.log.table.TableLogBuffer;
import com.android.systemui.statusbar.pipeline.mobile.domain.model.SignalIconModel;
import java.lang.invoke.VarHandle;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class DualSimKt {
    public static final void logDualSimDiff(DualSim dualSim, DualSim dualSim2, TableLogBuffer tableLogBuffer) {
        if (dualSim != null && dualSim2 != null) {
            DualSimKt$$ExternalSyntheticLambda0 dualSimKt$$ExternalSyntheticLambda0 = new DualSimKt$$ExternalSyntheticLambda0();
            dualSimKt$$ExternalSyntheticLambda0.f$0 = dualSim2;
            dualSimKt$$ExternalSyntheticLambda0.f$1 = dualSim;
            VarHandle.storeStoreFence();
            tableLogBuffer.logChange("", false, dualSimKt$$ExternalSyntheticLambda0);
            return;
        }
        if (dualSim != null || dualSim2 == null) {
            if (dualSim != null) {
                tableLogBuffer.logChange("", false, new DualSimKt$$ExternalSyntheticLambda2());
            }
        } else {
            DualSimKt$$ExternalSyntheticLambda1 dualSimKt$$ExternalSyntheticLambda1 = new DualSimKt$$ExternalSyntheticLambda1();
            dualSimKt$$ExternalSyntheticLambda1.f$0 = dualSim2;
            VarHandle.storeStoreFence();
            tableLogBuffer.logChange("", false, dualSimKt$$ExternalSyntheticLambda1);
        }
    }

    public static final DualSim tryParseDualSim(List<? extends Pair<Integer, ? extends SignalIconModel>> list) {
        Pair pair = null;
        Pair pair2 = null;
        for (Pair<Integer, ? extends SignalIconModel> pair3 : list) {
            int iIntValue = ((Number) pair3.component1()).intValue();
            SignalIconModel signalIconModel = (SignalIconModel) pair3.component2();
            if (signalIconModel instanceof SignalIconModel.CellularTypeIconModel.Cellular) {
                if (pair == null) {
                    pair = TuplesKt.to(Integer.valueOf(iIntValue), signalIconModel);
                } else {
                    if (pair2 != null) {
                        return null;
                    }
                    pair2 = TuplesKt.to(Integer.valueOf(iIntValue), signalIconModel);
                }
            }
        }
        if (pair == null || pair2 == null) {
            return null;
        }
        return new DualSim(pair, pair2);
    }
}
