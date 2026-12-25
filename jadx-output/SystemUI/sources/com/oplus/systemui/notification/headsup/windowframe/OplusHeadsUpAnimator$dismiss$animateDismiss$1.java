package com.oplus.systemui.notification.headsup.windowframe;

import android.util.Log;
import com.android.systemui.statusbar.notification.row.ExpandableNotificationRow;
import com.android.systemui.util.JankUtils;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusHeadsUpAnimator$dismiss$animateDismiss$1 implements Runnable {
    public /* synthetic */ Function1 $onEnd;
    public /* synthetic */ OplusHeadsUpAnimator this$0;

    @Override // java.lang.Runnable
    public final void run() {
        if (this.this$0.control.getView() == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                Log.d("SystemUi--Notification", "HeadsUpAnimator-->dismiss: control.view == null");
            }
            Function1 function1 = this.$onEnd;
            if (function1 != null) {
                function1.invoke(null);
                return;
            }
            return;
        }
        int i = 1;
        this.this$0.notifInflateDelayStrategy.startWaitAction(1);
        JankUtils.callGcSupression(800);
        JankUtils.gfxSceneBegin(this.this$0.context, 42, JankUtils.BANNER_NF_DISAPPEAR, 0L, 4L, true);
        OplusHeadsUpAnimator oplusHeadsUpAnimator = this.this$0;
        float fMin = oplusHeadsUpAnimator.control.getView() instanceof ExpandableNotificationRow ? Math.min((-((ExpandableNotificationRow) r2).getActualHeight()) * 1.048205f, -430.0f) : -430.0f;
        OplusHeadsUpAnimator oplusHeadsUpAnimator2 = this.this$0;
        Function1 function12 = this.$onEnd;
        OplusHeadsUpAnimator$$ExternalSyntheticLambda0 oplusHeadsUpAnimator$$ExternalSyntheticLambda0 = new OplusHeadsUpAnimator$$ExternalSyntheticLambda0(i);
        oplusHeadsUpAnimator$$ExternalSyntheticLambda0.f$1 = oplusHeadsUpAnimator2;
        oplusHeadsUpAnimator$$ExternalSyntheticLambda0.f$0 = function12;
        VarHandle.storeStoreFence();
        oplusHeadsUpAnimator.animateTo(fMin, oplusHeadsUpAnimator$$ExternalSyntheticLambda0);
    }
}
