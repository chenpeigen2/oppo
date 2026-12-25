package com.android.systemui.statusbar.phone;

import com.android.systemui.ExpandHelper$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class StatusIconContainer$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ StatusIconContainer f$0;
    public /* synthetic */ boolean f$1;

    @Override // java.lang.Runnable
    public final void run() {
        StatusIconContainer statusIconContainer = this.f$0;
        if (this.f$1) {
            int i = StatusIconContainer.mSetUXCount;
            if (LogUtil.getNormalDebug()) {
                ExpandHelper$$ExternalSyntheticOutline0.m(LogUtil.TAG_STATUSBAR, "StatusIconContainer", new StringBuilder("postUpdateStates: "), statusIconContainer.mIsPostUpdateStates);
            }
        }
        if (statusIconContainer.mIsPostUpdateStates) {
            statusIconContainer.updateStates();
        }
    }
}
