package com.android.systemui.clock.domain.interactor;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.UserHandle;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clock.data.repository.ClockRepository;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.tuner.TunerService;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import java.lang.invoke.VarHandle;
import java.util.Date;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.SharingStarted;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ClockInteractor {
    public static final String CLOCK_SECONDS_TUNER_KEY = "clock_seconds";
    public static final Companion Companion = new Companion();
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationScope;
    private final CoroutineScope backgroundScope;
    private final BroadcastDispatcher broadcastDispatcher;
    private final Context context;
    private final StateFlow currentTime;
    private final Flow longerDateFormat;
    private final String longerPattern;
    private final Flow onTimeFormatChange;
    private final ClockRepository repository;
    private final Flow shorterDateFormat;
    private final String shorterPattern;
    private final StateFlow showSeconds;
    private final SystemClock systemClock;
    private final TunerService tunerService;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getCLOCK_SECONDS_TUNER_KEY$annotations() {
        }
    }

    public ClockInteractor(Context context, ClockRepository clockRepository, ActivityStarter activityStarter, BroadcastDispatcher broadcastDispatcher, SystemClock systemClock, CoroutineScope coroutineScope, CoroutineScope coroutineScope2, TunerService tunerService) {
        this.context = context;
        this.repository = clockRepository;
        this.activityStarter = activityStarter;
        this.broadcastDispatcher = broadcastDispatcher;
        this.systemClock = systemClock;
        this.applicationScope = coroutineScope;
        this.backgroundScope = coroutineScope2;
        this.tunerService = tunerService;
        Flow flowOnStart = FlowKt.onStart(broadcastFlowForActions$default(this, new String[]{"android.intent.action.TIMEZONE_CHANGED", "android.intent.action.LOCALE_CHANGED", "android.intent.action.TIME_SET", "android.intent.action.CONFIGURATION_CHANGED", "android.intent.action.USER_SWITCHED"}), new ClockInteractor$special$$inlined$emitOnStart$1(2, null));
        this.onTimeFormatChange = flowOnStart;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.showSeconds = MutableStateFlow;
        Flow flowTransformLatest = FlowKt.transformLatest(MutableStateFlow, new ClockInteractor$special$$inlined$flatMapLatest$1(this, null));
        ClockInteractor$special$$inlined$map$1 clockInteractor$special$$inlined$map$1 = new ClockInteractor$special$$inlined$map$1();
        clockInteractor$special$$inlined$map$1.$this_unsafeTransform$inlined = flowTransformLatest;
        clockInteractor$special$$inlined$map$1.this$0 = this;
        VarHandle.storeStoreFence();
        SharingStarted eagerly = SharingStarted.Companion.getEagerly();
        ((SystemClockImpl) systemClock).getClass();
        this.currentTime = FlowKt.stateIn(clockInteractor$special$$inlined$map$1, coroutineScope2, eagerly, new Date(System.currentTimeMillis()));
        this.longerPattern = context.getString(R.string.abbrev_wday_month_day_no_year_alarm);
        this.shorterPattern = context.getString(R.string.abbrev_month_day_no_year);
        this.longerDateFormat = FlowKt.mapLatest(flowOnStart, new ClockInteractor$longerDateFormat$1(this, null));
        this.shorterDateFormat = FlowKt.mapLatest(flowOnStart, new ClockInteractor$shorterDateFormat$1(this, null));
    }

    public static Flow broadcastFlowForActions$default(ClockInteractor clockInteractor, String[] strArr) {
        UserHandle userHandle = UserHandle.SYSTEM;
        BroadcastDispatcher broadcastDispatcher = clockInteractor.broadcastDispatcher;
        IntentFilter intentFilter = new IntentFilter();
        for (String str : strArr) {
            intentFilter.addAction(str);
        }
        return BroadcastDispatcher.broadcastFlow$default(broadcastDispatcher, intentFilter, userHandle, 0, (String) null, 12);
    }

    public static /* synthetic */ void getCurrentTime$annotations() {
    }

    public static /* synthetic */ void getLongerDateFormat$annotations() {
    }

    public static /* synthetic */ void getShorterDateFormat$annotations() {
    }

    public final StateFlow getCurrentTime() {
        return this.currentTime;
    }

    public final Flow getLongerDateFormat() {
        return this.longerDateFormat;
    }

    public final Flow getOnTimeFormatChange() {
        return this.onTimeFormatChange;
    }

    public final Flow getShorterDateFormat() {
        return this.shorterDateFormat;
    }

    public final StateFlow getShowSeconds() {
        return this.showSeconds;
    }

    public final void launchClockActivity() {
        PendingIntent nextAlarmIntent = this.repository.getNextAlarmIntent();
        ActivityStarter activityStarter = this.activityStarter;
        if (nextAlarmIntent != null) {
            activityStarter.postStartActivityDismissingKeyguard(nextAlarmIntent);
        } else {
            activityStarter.postStartActivityDismissingKeyguard(new Intent("android.intent.action.SHOW_ALARMS"), 0);
        }
    }
}
