package com.oplus.systemui.common.dialog;

import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSDetailDialogProvider$$ExternalSyntheticLambda0 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return ((CentralSurfacesImpl) DependencyEx.sDependency.getDependency(CentralSurfacesImpl.class)).getNotificationShadeWindowView().findViewById(R.id.notification_container_parent);
    }
}
