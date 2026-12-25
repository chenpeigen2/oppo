package com.android.systemui.statusbar.phone.ui;

import com.android.systemui.statusbar.policy.PolicyObserver;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class StatusBarIconControllerImpl$$ExternalSyntheticLambda3 implements PolicyObserver.IconBlockCallback {
    public /* synthetic */ StatusBarIconControllerImpl f$0;

    @Override // com.android.systemui.statusbar.policy.PolicyObserver.IconBlockCallback
    public final void onChanged(List list) {
        StatusBarIconControllerImpl statusBarIconControllerImpl = this.f$0;
        statusBarIconControllerImpl.mIconHidePolicyList.clear();
        statusBarIconControllerImpl.mIconHidePolicyList.addAll(list);
        statusBarIconControllerImpl.refreshStatusBarIconList();
    }
}
