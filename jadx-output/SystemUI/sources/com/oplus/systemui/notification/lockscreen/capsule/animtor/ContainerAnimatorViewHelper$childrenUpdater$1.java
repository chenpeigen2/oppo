package com.oplus.systemui.notification.lockscreen.capsule.animtor;

import android.util.Log;
import android.view.ViewTreeObserver;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class ContainerAnimatorViewHelper$childrenUpdater$1 implements ViewTreeObserver.OnPreDrawListener {
    public /* synthetic */ ContainerAnimatorViewHelper this$0;

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public final boolean onPreDraw() {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
            Log.d("SystemUi--Notification", "ContainerAnimatorViewHe-->onPreDraw: Capule");
        }
        this.this$0.onBeforeChildrenUpdate();
        ContainerAnimatorViewHelper.access$updateChildren(this.this$0);
        ContainerAnimatorViewHelper containerAnimatorViewHelper = this.this$0;
        containerAnimatorViewHelper.childrenUpdateRequested = false;
        containerAnimatorViewHelper.hostView.getViewTreeObserver().removeOnPreDrawListener(this);
        return true;
    }
}
