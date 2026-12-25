package com.android.systemui.model;

import com.android.systemui.log.table.Diffable;
import com.android.systemui.log.table.TableRowLogger;
import com.android.systemui.shared.system.QuickStepContract;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class SysUiStateParams implements Diffable {
    public long flags = 0;

    public final long getFlags() {
        return this.flags;
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logDiffs(SysUiStateParams sysUiStateParams, TableRowLogger tableRowLogger) {
        long j = this.flags;
        long j2 = sysUiStateParams.flags;
        if (j == j2) {
            return;
        }
        long j3 = j2 ^ j;
        while (j3 != 0) {
            long jLowestOneBit = Long.lowestOneBit(j3);
            String systemUiStateString = QuickStepContract.getSystemUiStateString(jLowestOneBit);
            systemUiStateString.getClass();
            if (systemUiStateString.length() > 0) {
                tableRowLogger.logChange(systemUiStateString, (j & jLowestOneBit) != 0);
            }
            j3 &= ~jLowestOneBit;
        }
    }

    @Override // com.android.systemui.log.table.Diffable
    public void logFull(TableRowLogger tableRowLogger) {
        for (int i = 0; i < 64; i++) {
            long j = 1 << i;
            String systemUiStateString = QuickStepContract.getSystemUiStateString(j);
            systemUiStateString.getClass();
            if (systemUiStateString.length() > 0) {
                tableRowLogger.logChange(systemUiStateString, (j & this.flags) != 0);
            }
        }
    }

    public final void setFlags(long j) {
        this.flags = j;
    }
}
