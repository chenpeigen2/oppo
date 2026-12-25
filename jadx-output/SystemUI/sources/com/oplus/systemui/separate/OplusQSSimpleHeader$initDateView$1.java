package com.oplus.systemui.separate;

import android.content.Intent;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.oplus.keyguard.settings.KeyguardSettingUtil;
import com.oplus.systemui.qs.anim.OplusQSActivityStarter;
import com.oplusos.systemui.common.feature.QSFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusQSSimpleHeader$initDateView$1 implements View.OnClickListener {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ OplusQSSimpleHeader this$0;

    public /* synthetic */ OplusQSSimpleHeader$initDateView$1(int i) {
        this.$r8$classId = i;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$r8$classId) {
            case 0:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->Date view clicked");
                }
                Intent intent = new Intent("android.intent.action.MAIN");
                intent.addCategory("android.intent.category.APP_CALENDAR");
                String string = this.this$0.getContext().getString(R.string.calendar_cn_package);
                KeyguardSettingUtil.Companion companion = KeyguardSettingUtil.Companion;
                if (companion.isPackageInstalled(this.this$0.getContext(), string)) {
                    intent.setPackage(string);
                    intent.putExtra(OplusQSSimpleHeader.KEY_CHECK_PASSWORD, true);
                    intent.putExtra(OplusQSSimpleHeader.KEY_CALENDAR_ENTER_TYPE, 2);
                } else {
                    QSFeatureOption.INSTANCE.getClass();
                    if (QSFeatureOption.isCalendarCn || !companion.isPackageInstalled(this.this$0.getContext(), OplusQSSimpleHeader.GOOGLE_CALENDAR_PKG_NAME)) {
                        LogUtil.w$default(LogUtil.TAG_NOTIFICATION, OplusQSSimpleHeader.TAG, "No expected calendar package installed", null, 8);
                        break;
                    } else {
                        intent.setPackage(OplusQSSimpleHeader.GOOGLE_CALENDAR_PKG_NAME);
                    }
                }
                intent.addFlags(32768);
                intent.addFlags(268435456);
                OplusQSActivityStarter oplusQSActivityStarter = this.this$0.getOplusQSActivityStarter();
                view.getClass();
                oplusQSActivityStarter.onAnimationButtonClicked(view, intent, OplusQSActivityStarter.QSTransitionAnimator.SIMPLE_VIEW);
                break;
            case 1:
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_NOTIFICATION)) {
                    Log.d("SystemUi--Notification", "OplusQSSimpleHeader-->Clock view clicked.");
                }
                this.this$0.setStatusBarAnimateChangeDisabled(true);
                Intent intent2 = new Intent();
                intent2.setAction(this.this$0.getContext().getString(R.string.alarmclock_action));
                intent2.addFlags(603979776);
                OplusQSActivityStarter oplusQSActivityStarter2 = this.this$0.getOplusQSActivityStarter();
                view.getClass();
                oplusQSActivityStarter2.onAnimationButtonClicked(view, intent2, OplusQSActivityStarter.QSTransitionAnimator.SIMPLE_VIEW);
                break;
            default:
                Intent intent3 = new Intent();
                intent3.setAction("com.oplus.notificationmanager.app");
                intent3.addFlags(268435456);
                OplusQSActivityStarter oplusQSActivityStarter3 = this.this$0.getOplusQSActivityStarter();
                view.getClass();
                oplusQSActivityStarter3.onAnimationButtonClicked(view, intent3, OplusQSActivityStarter.QSTransitionAnimator.SETTINGS);
                break;
        }
    }
}
