package com.oplus.systemui.aod.anim;

import android.hidl.base.V1_0.DebugInfo$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusAODMaskAnimController$startInterruptedMaskRollbackIfNeeded$6 implements LogUtil.IDebug {
    public /* synthetic */ float $currentAlpha;
    public /* synthetic */ long $duration;
    public /* synthetic */ String $reason;

    @Override // com.oplusos.systemui.common.util.LogUtil.IDebug
    public final String debugInfo() {
        float f = this.$currentAlpha;
        long j = this.$duration;
        String str = this.$reason;
        StringBuilder sb = new StringBuilder("start interrupted AOD mask , alpha=");
        sb.append(f);
        sb.append(", duration=");
        sb.append(j);
        return DebugInfo$$ExternalSyntheticOutline0.m(sb, ", reason=", str);
    }
}
