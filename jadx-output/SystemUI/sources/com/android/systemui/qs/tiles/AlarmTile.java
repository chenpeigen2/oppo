package com.android.systemui.qs.tiles;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.widget.Button;
import com.android.internal.logging.MetricsLogger;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.plugins.FalsingManager;
import com.android.systemui.plugins.qs.QSTile;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.qs.QSHost;
import com.android.systemui.qs.QsEventLogger;
import com.android.systemui.qs.logging.QSLogger;
import com.android.systemui.qs.tileimpl.QSTileImpl;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.policy.NextAlarmController;
import java.lang.invoke.VarHandle;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class AlarmTile extends QSTileImpl {
    public static final Companion Companion = new Companion();
    public static final String TILE_SPEC = "alarm";
    private final NextAlarmController.NextAlarmChangeCallback callback;
    private final Intent defaultIntent;
    private QSTile.Icon icon;
    private AlarmManager.AlarmClockInfo lastAlarmInfo;
    private final UserTracker userTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public AlarmTile(QSHost qSHost, QsEventLogger qsEventLogger, Looper looper, Handler handler, FalsingManager falsingManager, MetricsLogger metricsLogger, StatusBarStateController statusBarStateController, ActivityStarter activityStarter, QSLogger qSLogger, UserTracker userTracker, NextAlarmController nextAlarmController) {
        super(qSHost, qsEventLogger, looper, handler, falsingManager, metricsLogger, statusBarStateController, activityStarter, qSLogger);
        this.userTracker = userTracker;
        this.defaultIntent = new Intent("android.intent.action.SHOW_ALARMS");
        AlarmTile$callback$1 alarmTile$callback$1 = new AlarmTile$callback$1();
        alarmTile$callback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.callback = alarmTile$callback$1;
        nextAlarmController.getClass();
        nextAlarmController.observe(getLifecycle(), alarmTile$callback$1);
    }

    public static /* synthetic */ void getDefaultIntent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core$annotations() {
    }

    public final Intent getDefaultIntent$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.defaultIntent;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public Intent getLongClickIntent() {
        return null;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public int getMetricsCategory() {
        return 0;
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl, com.android.systemui.plugins.qs.QSTile
    public CharSequence getTileLabel() {
        return this.mContext.getString(R.string.status_bar_alarm);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleClick(Expandable expandable) {
        ActivityTransitionAnimator.Controller controllerActivityTransitionController = expandable != null ? expandable.activityTransitionController(32) : null;
        AlarmManager.AlarmClockInfo alarmClockInfo = this.lastAlarmInfo;
        PendingIntent showIntent = alarmClockInfo != null ? alarmClockInfo.getShowIntent() : null;
        ActivityStarter activityStarter = this.mActivityStarter;
        if (showIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(showIntent, controllerActivityTransitionController);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(this.defaultIntent, 0, controllerActivityTransitionController);
        }
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public void handleUpdateState(QSTile.State state, Object obj) {
        if (this.icon == null) {
            this.icon = QSTileImpl.maybeLoadResourceIcon(R.drawable.ic_alarm, this.mContext);
        }
        state.icon = this.icon;
        state.label = getTileLabel();
        AlarmManager.AlarmClockInfo alarmClockInfo = this.lastAlarmInfo;
        Context context = this.mContext;
        if (alarmClockInfo != null) {
            state.secondaryLabel = DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), DateFormat.is24HourFormat(context, this.userTracker.getUserId()) ? "EHm" : "Ehma"), alarmClockInfo.getTriggerTime()).toString();
            state.state = 2;
        } else {
            state.secondaryLabel = context.getString(R.string.qs_alarm_tile_no_alarm);
            state.state = 1;
        }
        state.contentDescription = TextUtils.concat(state.label, ", ", state.secondaryLabel);
    }

    @Override // com.android.systemui.qs.tileimpl.QSTileImpl
    public QSTile.State newTileState() {
        QSTile.State state = new QSTile.State();
        state.handlesLongClick = false;
        state.expandedAccessibilityClassName = Button.class.getName();
        return state;
    }
}
