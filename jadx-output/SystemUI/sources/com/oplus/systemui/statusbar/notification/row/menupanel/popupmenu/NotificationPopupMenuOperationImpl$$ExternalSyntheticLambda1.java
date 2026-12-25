package com.oplus.systemui.statusbar.notification.row.menupanel.popupmenu;

import android.os.ServiceManager;
import com.android.internal.statusbar.IStatusBarService;
import com.oplus.systemui.statusbar.clock.ClockSecondsStatisticsUtil;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class NotificationPopupMenuOperationImpl$$ExternalSyntheticLambda1 implements Function0 {
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        return IStatusBarService.Stub.asInterface(ServiceManager.getService(ClockSecondsStatisticsUtil.SOURCE_STATUSBAR));
    }
}
