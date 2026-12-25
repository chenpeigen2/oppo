package com.oplus.systemui.qs;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.android.systemui.R;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplus.systemui.qs.base.util.QsDateClickUtil;
import com.oplusos.systemui.qs.util.QsStatisticUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class OplusQSFooterViewController$$ExternalSyntheticLambda2 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSFooterViewController f$0;
    public /* synthetic */ Context f$1;

    public /* synthetic */ OplusQSFooterViewController$$ExternalSyntheticLambda2(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                OplusQSFooterViewController oplusQSFooterViewController = this.f$0;
                Context context = this.f$1;
                Intent intent = new Intent();
                intent.setAction(context.getString(R.string.alarmclock_action));
                intent.addFlags(603979776);
                oplusQSFooterViewController.mOplusQSActivityStarter.onAnimationButtonClicked(view, intent, OplusQSActivityStarter.QSTransitionAnimator.SIMPLE_VIEW);
                QsStatisticUtil.collectShortcutsCenterEvent(context, "clock_click");
                break;
            default:
                OplusQSFooterViewController oplusQSFooterViewController2 = this.f$0;
                Context context2 = this.f$1;
                oplusQSFooterViewController2.mOplusQSActivityStarter.onAnimationButtonClicked(view, QsDateClickUtil.buildIntent(context2), OplusQSActivityStarter.QSTransitionAnimator.SIMPLE_VIEW);
                QsStatisticUtil.collectShortcutsCenterEvent(context2, "date_click");
                break;
        }
    }
}
