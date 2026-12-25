package com.android.systemui.statusbar.connectivity;

import com.android.systemui.qs.OplusAccessPointControllerEx;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class AccessPointControllerImpl$$ExternalSyntheticLambda5 implements OplusAccessPointControllerEx.ScanForAccessPointsCallback {
    public /* synthetic */ AccessPointControllerImpl f$0;

    @Override // com.android.systemui.qs.OplusAccessPointControllerEx.ScanForAccessPointsCallback
    public final void onScanResult(List list) {
        this.f$0.mAPs = list;
    }
}
