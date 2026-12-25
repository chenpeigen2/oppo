package com.oplus.systemui.statusbar.shared.lifecycle;

import android.util.Log;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.phone.StatusIconContainer;
import com.android.systemui.statusbar.phone.StatusIconContainer$$ExternalSyntheticLambda0;
import com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher;
import com.oplusos.systemui.common.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusStatusBarViewLifecycleListenerImpl$bindSICHiddenDispatcher$hiddenReceiver$1 implements HiddenIconDispatcher.HiddenReceiver {
    public /* synthetic */ StatusIconContainer $statusIconContainer;
    public boolean allowUpdate;

    @Override // com.android.systemui.Dumpable
    public final void dump(PrintWriter printWriter, String[] strArr) {
    }

    public final boolean getAllowUpdate() {
        return this.allowUpdate;
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public final void onHiddenChanged(ArrayList arrayList, boolean z) {
        StatusIconContainer statusIconContainer = this.$statusIconContainer;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_STATUSBAR)) {
            Log.d("SystemUi--Statusbar", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("allowUpdate:", ", requested:", "OplusStatusBarViewLifecycleListenerImpl-->", this.allowUpdate, statusIconContainer.isLayoutRequested()));
        }
        if (!this.allowUpdate || statusIconContainer.isLayoutRequested()) {
            return;
        }
        statusIconContainer.mIsPostUpdateStates = true;
        statusIconContainer.mForceDisappearAnimateOnce = true;
        StatusIconContainer$$ExternalSyntheticLambda0 statusIconContainer$$ExternalSyntheticLambda0 = new StatusIconContainer$$ExternalSyntheticLambda0();
        statusIconContainer$$ExternalSyntheticLambda0.f$0 = statusIconContainer;
        statusIconContainer$$ExternalSyntheticLambda0.f$1 = true;
        VarHandle.storeStoreFence();
        statusIconContainer.post(statusIconContainer$$ExternalSyntheticLambda0);
    }

    public final void setAllowUpdate(boolean z) {
        this.allowUpdate = z;
    }

    @Override // com.oplus.systemui.statusbar.seeding.HiddenIconDispatcher.HiddenReceiver
    public /* bridge */ /* synthetic */ void setHiddenIconListChanged(boolean z, ArrayList arrayList) {
        super.setHiddenIconListChanged(z, arrayList);
    }
}
