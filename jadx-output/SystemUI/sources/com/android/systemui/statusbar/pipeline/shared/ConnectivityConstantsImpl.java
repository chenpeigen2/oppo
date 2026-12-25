package com.android.systemui.statusbar.pipeline.shared;

import android.content.Context;
import android.telephony.TelephonyManager;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.R;
import com.android.systemui.dump.DumpManager;
import java.io.PrintWriter;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ConnectivityConstantsImpl implements ConnectivityConstants, Dumpable {
    public final boolean hasDataCapabilities;
    public final boolean shouldShowActivityConfig;

    public ConnectivityConstantsImpl(Context context, DumpManager dumpManager, TelephonyManager telephonyManager) {
        dumpManager.registerNormalDumpable("ConnectivityConstants", this);
        this.hasDataCapabilities = telephonyManager.isDataCapable();
        this.shouldShowActivityConfig = context.getResources().getBoolean(R.bool.config_showActivity);
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        printWriter.println("hasDataCapabilities=" + getHasDataCapabilities());
        OplusLockIconView$$ExternalSyntheticOutline0.m(printWriter, "shouldShowActivityConfig=", getShouldShowActivityConfig());
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants
    public boolean getHasDataCapabilities() {
        return this.hasDataCapabilities;
    }

    @Override // com.android.systemui.statusbar.pipeline.shared.ConnectivityConstants
    public boolean getShouldShowActivityConfig() {
        return this.shouldShowActivityConfig;
    }
}
