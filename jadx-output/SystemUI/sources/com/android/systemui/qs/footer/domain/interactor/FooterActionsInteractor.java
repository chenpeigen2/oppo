package com.android.systemui.qs.footer.domain.interactor;

import android.content.Context;
import com.android.systemui.animation.Expandable;
import com.android.systemui.globalactions.GlobalActionsDialogLite;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface FooterActionsInteractor {
    Flow getDeviceMonitoringDialogRequests();

    Flow getForegroundServicesCount();

    Flow getHasNewForegroundServices();

    Flow getSecurityButtonConfig();

    Flow getUserSwitcherStatus();

    void showDeviceMonitoringDialog(Context context, Expandable expandable);

    void showForegroundServicesDialog(Expandable expandable);

    void showPowerMenuDialog(GlobalActionsDialogLite globalActionsDialogLite, Expandable expandable);

    void showSettings(Expandable expandable);

    void showUserSwitcher(Expandable expandable);
}
