package com.android.systemui.statusbar.phone.ui;

import com.android.systemui.statusbar.OplusStatusBarDependencyInstance;
import com.android.systemui.statusbar.phone.StatusBarIconHolder;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class StatusBarIconControllerImpl$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ int f$0;
    public /* synthetic */ StatusBarIconHolder f$1;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        int i = this.f$0;
        StatusBarIconHolder statusBarIconHolder = this.f$1;
        IconManager iconManager = (IconManager) obj;
        String str = StatusBarIconControllerImpl.EXTERNAL_SLOT_SUFFIX;
        iconManager.getClass();
        int type = statusBarIconHolder.getType();
        if (type == 0) {
            iconManager.onSetIcon(i, statusBarIconHolder.getIcon());
        } else {
            if (type == 3 || type == 4 || type == 5) {
                return;
            }
            OplusStatusBarDependencyInstance.INSTANCE.getOplusStatusBarDependencyEx().getOplusNetworkSpeedControllerEx().onSetIconHolder(i, statusBarIconHolder, iconManager.mGroup);
        }
    }
}
