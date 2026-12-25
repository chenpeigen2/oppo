package com.android.systemui.statusbar.phone;

import com.android.systemui.shade.OplusSeparateNotificationAndQSEx;
import java.util.function.Supplier;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda18 implements Supplier {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // java.util.function.Supplier
    public final Object get() {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        return centralSurfacesImpl.getExt().createDefaultQSFragment(centralSurfacesImpl.mFragmentService, centralSurfacesImpl.getNotificationShadeWindowView(), ((OplusSeparateNotificationAndQSEx) centralSurfacesImpl.mSeparateNotificationAndQS.get()).enableSeparateNotificationAndQS());
    }
}
