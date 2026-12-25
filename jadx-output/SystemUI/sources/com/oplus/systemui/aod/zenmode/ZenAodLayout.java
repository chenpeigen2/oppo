package com.oplus.systemui.aod.zenmode;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.BroadcastReceiver;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.provider.Settings;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextClock;
import android.widget.TextView;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.aod.aodclock.off.AodUpdateManager;
import com.oplus.systemui.aod.aodclock.off.battery.BatteryStatus;
import com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy;
import com.oplus.systemui.aod.common.AodManager;
import com.oplus.systemui.aod.common.DreamHelper;
import com.oplus.systemui.aod.common.IDreamPolicy;
import com.oplus.systemui.aod.controller.ZenAodController;
import com.oplus.systemui.aod.display.AODDisplayUtil;
import com.oplus.systemui.aod.receiver.ZenAodRestFinishReceiver;
import com.oplus.systemui.aod.zenmode.ZenAodData;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.receiver.IReceiverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Locale;
import java.util.Random;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ZenAodLayout extends RelativeLayout implements IAodClockPolicy {
    private static final String TAG = "ZenAodLayout";
    private BatteryLayout mBatteryLayout;
    public long mBeginTime;
    private CircleProgressView mCircleProgressView;
    private AlarmManager mClockAlarmManager;
    public int mClockState;
    private final BroadcastReceiver mDateChangeReceiver;
    public long mDurationMillis;
    public boolean mFirstShowFromSleep;
    public long mHadFocusMillis;
    private ImageView mIvZenForRest;
    public int mLastShowPosition;
    private final IReceiverListener mRestFinishReceiver;
    private final ContentObserver mRestObserver;
    private TextClock mTextClock;
    public int mTimingType;
    private TextView mTvDate;
    private TextView mTvRestTip;
    private TextView mTvZenTime;
    private TextView mTvZenTimeTitle;
    private TextView mTvZenTitle;
    private final ContentObserver mZenAodDataObserver;
    private ViewGroup mZenInfoContainer;
    private ViewGroup mZenTimeContainer;
    private ViewGroup mZenTitleContainer;
    private final Runnable showZenAodTask;
    private ZenAodController zenAodController;
    public static final Companion Companion = new Companion();
    private static final int[] ZEN_AOD_TITLE_RES = {R.string.zen_aod_rest_title_one, R.string.zen_aod_rest_title_two, R.string.zen_aod_rest_title_three};
    private static final int[] ZEN_AOD_REST_IMG_RES = {R.drawable.aod_zen_rest_1, R.drawable.aod_zen_rest_2, R.drawable.aod_zen_rest_3};

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public ZenAodLayout(final Context context, AttributeSet attributeSet, ZenAodController zenAodController, int i) {
        super(KeyguardUtils.Companion.updateDisplayConfiguration$default(KeyguardUtils.Companion, context, false, 6), attributeSet, i);
        this.zenAodController = zenAodController;
        this.mFirstShowFromSleep = true;
        this.mTimingType = 1;
        this.mClockState = -1;
        final Handler handler = getHandler();
        this.mZenAodDataObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.aod.zenmode.ZenAodLayout$mZenAodDataObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z, Uri uri) {
                LogUtil.i$default(LogUtil.TAG_AOD, "ZenAodLayout", FileProvider$$ExternalSyntheticOutline0.m(uri, "zen aod data onChange "), null, 8);
                Handler handler2 = this.this$0.getHandler();
                Context context2 = context;
                ZenAodLayout zenAodLayout = this.this$0;
                ZenAodLayout$mZenAodDataObserver$1$onChange$1 zenAodLayout$mZenAodDataObserver$1$onChange$1 = new ZenAodLayout$mZenAodDataObserver$1$onChange$1();
                zenAodLayout$mZenAodDataObserver$1$onChange$1.$context = context2;
                zenAodLayout$mZenAodDataObserver$1$onChange$1.this$0 = this;
                zenAodLayout$mZenAodDataObserver$1$onChange$1.this$1 = zenAodLayout;
                VarHandle.storeStoreFence();
                handler2.post(zenAodLayout$mZenAodDataObserver$1$onChange$1);
            }
        };
        final Handler handler2 = getHandler();
        ContentObserver contentObserver = new ContentObserver(handler2) { // from class: com.oplus.systemui.aod.zenmode.ZenAodLayout$mRestObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) {
                ZenAodLayout zenAodLayout = this.this$0;
                ZenAodLayout$showZenAodTask$1 zenAodLayout$showZenAodTask$1 = new ZenAodLayout$showZenAodTask$1(1);
                zenAodLayout$showZenAodTask$1.this$0 = zenAodLayout;
                VarHandle.storeStoreFence();
                zenAodLayout.getHandler().post(zenAodLayout$showZenAodTask$1);
            }
        };
        this.mRestObserver = contentObserver;
        ZenAodLayout$mRestFinishReceiver$1 zenAodLayout$mRestFinishReceiver$1 = new ZenAodLayout$mRestFinishReceiver$1();
        zenAodLayout$mRestFinishReceiver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRestFinishReceiver = zenAodLayout$mRestFinishReceiver$1;
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: com.oplus.systemui.aod.zenmode.ZenAodLayout$mDateChangeReceiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                String action = intent.getAction();
                LogUtil.i$default(LogUtil.TAG_AOD, "ZenAodLayout", FileProvider$$ExternalSyntheticOutline0.m("date change receiver action ", action), null, 8);
                if ("android.intent.action.DATE_CHANGED".equals(action)) {
                    WeatherInfoParseHelper.TimeInfo localTimeInfo = WeatherInfoParseHelper.Companion.getInstance().getLocalTimeInfo(context2);
                    TextView textView = this.this$0.mTvDate;
                    if (textView != null) {
                        textView.setText(localTimeInfo != null ? localTimeInfo.getDateInfo() : null);
                    }
                }
            }
        };
        this.mDateChangeReceiver = broadcastReceiver;
        ZenAodLayout$showZenAodTask$1 zenAodLayout$showZenAodTask$1 = new ZenAodLayout$showZenAodTask$1(0);
        zenAodLayout$showZenAodTask$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.showZenAodTask = zenAodLayout$showZenAodTask$1;
        LayoutInflater.from(getContext()).inflate(R.layout.zen_aod_layout, (ViewGroup) this, true);
        this.mZenInfoContainer = (ViewGroup) findViewById(R.id.rl_zen_info_container);
        this.mZenTitleContainer = (ViewGroup) findViewById(R.id.ll_zen_aod_title_container);
        this.mTextClock = (TextClock) findViewById(R.id.tv_zen_aod_clock);
        this.mTvDate = (TextView) findViewById(R.id.tv_zen_aod_date);
        this.mCircleProgressView = (CircleProgressView) findViewById(R.id.circle_progress);
        this.mZenTimeContainer = (ViewGroup) findViewById(R.id.rl_zen_time_container);
        this.mTvZenTime = (TextView) findViewById(R.id.tv_zen_time);
        this.mTvZenTimeTitle = (TextView) findViewById(R.id.tv_zen_time_title);
        this.mTvZenTitle = (TextView) findViewById(R.id.tv_zen_aod_title);
        this.mTvRestTip = (TextView) findViewById(R.id.tv_zen_aod_rest_tip);
        this.mIvZenForRest = (ImageView) findViewById(R.id.iv_zen_for_rest);
        this.mBatteryLayout = (BatteryLayout) findViewById(R.id.zen_aod_battery_layout);
        AodManager.getInstance(getContext()).acquireWakeLock(3000L);
        this.zenAodController.setUpdateCount(0);
        ZenAodRestFinishReceiver.Companion companion = ZenAodRestFinishReceiver.Companion;
        ZenAodRestFinishReceiver companion2 = companion.getInstance();
        if (companion2 != null) {
            companion2.register(getContext());
        }
        ZenAodRestFinishReceiver companion3 = companion.getInstance();
        if (companion3 != null) {
            companion3.addListener(zenAodLayout$mRestFinishReceiver$1);
        }
        initZenData();
        if (AodUpdateManager.getInstance(((RelativeLayout) this).mContext) != null) {
            long timeToAlarm = getTimeToAlarm();
            if (timeToAlarm != 0) {
                AodUpdateManager.getInstance(((RelativeLayout) this).mContext).setExactTimeForUpdateAlarm(timeToAlarm);
            }
        }
        this.mClockAlarmManager = (AlarmManager) context.getSystemService("alarm");
        ContentResolver contentResolver = context.getContentResolver();
        if (contentResolver != null) {
            contentResolver.registerContentObserver(Settings.Secure.getUriFor(ZenAodConstants.SETTINGS_KEY_ZEN_AOD_REST), false, contentObserver, -2);
        }
        Context context2 = getContext();
        if (context2 != null) {
            context2.registerReceiver(broadcastReceiver, new IntentFilter("android.intent.action.DATE_CHANGED"));
        }
    }

    public static final void access$setRestFinishAlarm(ZenAodLayout zenAodLayout) {
        Intent intent = new Intent(ZenAodConstants.AOD_ZEN_REST_FINISH_ACTION);
        Context context = zenAodLayout.getContext();
        intent.setPackage(context != null ? context.getPackageName() : null);
        PendingIntent broadcast = PendingIntent.getBroadcast(zenAodLayout.getContext(), 0, intent, 335544320);
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, "setRestFinishAlarm", null, 8);
        AlarmManager alarmManager = zenAodLayout.mClockAlarmManager;
        if (alarmManager != null) {
            alarmManager.setExactAndAllowWhileIdle(2, SystemClock.elapsedRealtime() + 60000, broadcast);
        }
    }

    public final void changeStateTo(int i, boolean z) {
        this.mClockState = i;
        if (i == -1) {
            ViewGroup viewGroup = this.mZenInfoContainer;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            ViewGroup viewGroup2 = this.mZenTitleContainer;
            if (viewGroup2 != null) {
                viewGroup2.setVisibility(8);
            }
        }
        if (i == 2) {
            ViewGroup viewGroup3 = this.mZenInfoContainer;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(0);
            }
            ViewGroup viewGroup4 = this.mZenTitleContainer;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
            ViewGroup viewGroup5 = this.mZenTimeContainer;
            if (viewGroup5 != null) {
                viewGroup5.setVisibility(8);
            }
            CircleProgressView circleProgressView = this.mCircleProgressView;
            if (circleProgressView != null) {
                circleProgressView.setVisibility(8);
            }
            TextView textView = this.mTvRestTip;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ImageView imageView = this.mIvZenForRest;
            if (imageView != null) {
                imageView.setVisibility(0);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            int iNextInt = new Random(jCurrentTimeMillis).nextInt(3);
            TextView textView2 = this.mTvZenTitle;
            if (textView2 != null) {
                textView2.setText(getResources().getString(ZEN_AOD_TITLE_RES[iNextInt]));
            }
            ImageView imageView2 = this.mIvZenForRest;
            if (imageView2 != null) {
                imageView2.setImageResource(ZEN_AOD_REST_IMG_RES[iNextInt]);
            }
            long j = (jCurrentTimeMillis - this.mBeginTime) / 60000;
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(jCurrentTimeMillis, "change to rest timeMillis ", ", zenTimeTotal ");
            sbM.append(j);
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, sbM.toString(), null, 8);
            TextView textView3 = this.mTvRestTip;
            if (textView3 != null) {
                textView3.setText(getResources().getString(R.string.zen_aod_rest_tips, Long.valueOf(j)));
            }
        }
        if (i == 1) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "change to zen aod clock", null, 8);
            ViewGroup viewGroup6 = this.mZenInfoContainer;
            if (viewGroup6 != null) {
                viewGroup6.setVisibility(0);
            }
            ViewGroup viewGroup7 = this.mZenTitleContainer;
            if (viewGroup7 != null) {
                viewGroup7.setVisibility(0);
            }
            ViewGroup viewGroup8 = this.mZenTimeContainer;
            if (viewGroup8 != null) {
                viewGroup8.setVisibility(0);
            }
            CircleProgressView circleProgressView2 = this.mCircleProgressView;
            if (circleProgressView2 != null) {
                circleProgressView2.setVisibility(0);
            }
            TextView textView4 = this.mTvRestTip;
            if (textView4 != null) {
                textView4.setVisibility(8);
            }
            ImageView imageView3 = this.mIvZenForRest;
            if (imageView3 != null) {
                imageView3.setVisibility(8);
            }
            TextView textView5 = this.mTvZenTitle;
            if (textView5 != null) {
                textView5.setText(getResources().getString(R.string.zen_aod_title));
            }
            if (z) {
                updateZenInfoView();
            }
        }
    }

    @Override // com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy
    public long getTimeToAlarm() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.mClockState == -1) {
            LogUtil.w$default(LogUtil.TAG_AOD, TAG, "set clock alarm zen aod data not init", null, 8);
            return 0L;
        }
        long j = jCurrentTimeMillis - this.mBeginTime;
        this.mHadFocusMillis = j;
        if (this.mTimingType == 2 && j > this.mDurationMillis) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "set clock alarm zen time finish", null, 8);
            ZenAodUtils.setZenAodSwitchOff(getContext());
        }
        return (60000 - (this.mHadFocusMillis % 60000)) + jCurrentTimeMillis;
    }

    @Override // com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy
    public final void hideClock(int i) {
        ZenAodData.Companion companion = ZenAodData.Companion;
        ZenAodData companion2 = companion.getInstance(getContext());
        if (companion2 != null && !companion2.mIsZenAodInShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "return because focus is not displayed", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "hideClock, hideReason: "), null, 8);
        this.zenAodController.setUpdateCount(0);
        ZenAodData companion3 = companion.getInstance(getContext());
        if (companion3 != null) {
            companion3.setZenAodInShow(false);
        }
        setVisibility(8);
    }

    public final void initZenData() {
        ContentResolver contentResolver;
        long zenStartTime = ZenAodUtils.getZenStartTime(getContext());
        if (zenStartTime <= 0) {
            changeStateTo(-1, false);
            Context context = getContext();
            if (context == null || (contentResolver = context.getContentResolver()) == null) {
                return;
            }
            contentResolver.registerContentObserver(Settings.Secure.getUriFor(ZenAodConstants.SETTINGS_KEY_ZEN_START_TIME), false, this.mZenAodDataObserver, -2);
            return;
        }
        changeStateTo(1, false);
        this.mBeginTime = zenStartTime;
        long zenDuration = ZenAodUtils.getZenDuration(getContext());
        if (zenDuration > 0) {
            this.mTimingType = 2;
            this.mDurationMillis = 60000 * zenDuration;
        } else {
            this.mTimingType = 1;
        }
        long j = this.mBeginTime;
        int i = this.mTimingType;
        StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "init data beginTime: ", " duration: ");
        sbM.append(zenDuration);
        sbM.append(" timingType: ");
        sbM.append(i);
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, sbM.toString(), null, 8);
    }

    @Override // com.oplus.systemui.aod.aodclock.policy.IAodClockPolicy
    public final boolean needMediaPanel() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        super.onDetachedFromWindow();
        Context context = getContext();
        if (context != null && (contentResolver2 = context.getContentResolver()) != null) {
            contentResolver2.unregisterContentObserver(this.mRestObserver);
        }
        Context context2 = getContext();
        if (context2 != null && (contentResolver = context2.getContentResolver()) != null) {
            contentResolver.unregisterContentObserver(this.mZenAodDataObserver);
        }
        Context context3 = getContext();
        if (context3 != null) {
            context3.unregisterReceiver(this.mDateChangeReceiver);
        }
    }

    public final void onZenAodLayoutDestroy() {
        removeCallbacks(this.showZenAodTask);
        this.mClockAlarmManager = null;
        BatteryLayout batteryLayout = this.mBatteryLayout;
        if (batteryLayout != null) {
            batteryLayout.onBatteryLayoutDestroy();
        }
        ZenAodRestFinishReceiver.Companion companion = ZenAodRestFinishReceiver.Companion;
        ZenAodRestFinishReceiver companion2 = companion.getInstance();
        if (companion2 != null) {
            companion2.removeListener(this.mRestFinishReceiver);
        }
        ZenAodRestFinishReceiver companion3 = companion.getInstance();
        if (companion3 != null) {
            companion3.unregister(getContext());
        }
        hideClock(-1);
    }

    public final void performAodUpdate(boolean z) {
        int nextZenAodPosition;
        BatteryStatus aodBatteryStatus = this.zenAodController.getAodBatteryStatus();
        if (aodBatteryStatus != null) {
            aodBatteryStatus.updateInfo();
        }
        BatteryStatus aodBatteryStatus2 = this.zenAodController.getAodBatteryStatus();
        if (aodBatteryStatus2 != null && aodBatteryStatus2.isLowBattery()) {
            hideClock(10);
            return;
        }
        if (AodUpdateManager.getInstance(((RelativeLayout) this).mContext) != null) {
            long timeToAlarm = getTimeToAlarm();
            if (timeToAlarm != 0) {
                AodUpdateManager.getInstance(((RelativeLayout) this).mContext).setExactTimeForUpdateAlarm(timeToAlarm);
            }
        }
        ZenAodData.Companion companion = ZenAodData.Companion;
        ZenAodData companion2 = companion.getInstance(getContext());
        if (companion2 != null && !companion2.mIsZenAodInShow) {
            ZenAodData companion3 = companion.getInstance(getContext());
            if (companion3 != null) {
                companion3.setZenAodInShow(true);
            }
            AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, true);
        }
        AodFeatureOption.INSTANCE.getClass();
        boolean zIsSupportRamLessAod = AodFeatureOption.isSupportRamLessAod();
        boolean z2 = this.zenAodController.getUpdateCount() % ZenAodConstants.getPositionStayMinutes() == 0 && this.zenAodController.getUpdateCount() != 0;
        boolean z3 = (zIsSupportRamLessAod && AodManager.getInstance(getContext()).getScreenState() == 3) ? false : true;
        if ((z2 && z3) || this.mFirstShowFromSleep) {
            int nextPositionNum = ZenAodUtils.getNextPositionNum();
            while (Math.abs(this.mLastShowPosition - nextPositionNum) < 2) {
                nextPositionNum = ZenAodUtils.getNextPositionNum();
            }
            if (zIsSupportRamLessAod || this.mFirstShowFromSleep) {
                nextZenAodPosition = ZenAodUtils.getNextZenAodPosition(0, getContext());
                this.mLastShowPosition = 0;
            } else {
                nextZenAodPosition = ZenAodUtils.getNextZenAodPosition(nextPositionNum, getContext());
                this.mLastShowPosition = nextPositionNum;
            }
            IDreamPolicy iDreamPolicy = DreamHelper.getInstance().mDreamPolicy;
            if (iDreamPolicy != null) {
                iDreamPolicy.updateNextPosition(nextZenAodPosition);
            }
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(nextZenAodPosition, "updateContentAndPosition: position = "), null, 8);
            this.mFirstShowFromSleep = false;
        }
        if (updateZenInfoView()) {
            this.zenAodController.updateCount++;
        }
        setVisibility(0);
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != getVisibility()) {
            super.setVisibility(i);
            if (i == 0) {
                AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 3, true);
            } else {
                AODDisplayUtil.getInstance(getContext()).requestScreenState((View) this, 1, true);
            }
        }
    }

    public final void showClock(int i) {
        ZenAodData companion = ZenAodData.Companion.getInstance(getContext());
        if (companion != null && companion.mIsZenAodInShow) {
            LogUtil.i$default(LogUtil.TAG_AOD, TAG, "return because focus is already displayed", null, 8);
            return;
        }
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, ListPopupWindow$$ExternalSyntheticOutline0.m(i, "showClock, showReason: "), null, 8);
        this.zenAodController.setUpdateCount(0);
        this.mFirstShowFromSleep = true;
        performAodUpdate(false);
    }

    public final void startDelayShowZenAod() {
        postDelayed(this.showZenAodTask, 300L);
    }

    public final boolean updateZenInfoView() {
        CircleProgressView circleProgressView;
        LogUtil.i$default(LogUtil.TAG_AOD, TAG, ActionsConstraints$$ExternalSyntheticOutline0.m(this.mClockState, "updateZenView mClockState ", " "), null, 8);
        WeatherInfoParseHelper.TimeInfo localTimeInfo = WeatherInfoParseHelper.Companion.getInstance().getLocalTimeInfo(getContext());
        TextView textView = this.mTvDate;
        if (textView != null) {
            textView.setText(localTimeInfo != null ? localTimeInfo.getDateInfo() : null);
        }
        TextClock textClock = this.mTextClock;
        if (textClock != null) {
            textClock.refreshTime();
        }
        if (this.mClockState == -1) {
            return false;
        }
        int i = this.mTimingType;
        long j = i == 1 ? this.mHadFocusMillis : this.mDurationMillis - this.mHadFocusMillis;
        String str = String.format(Locale.getDefault(), "%d", Arrays.copyOf(new Object[]{Long.valueOf(i == 2 ? (j / 60000) + 1 : j / 60000)}, 1));
        TextView textView2 = this.mTvZenTime;
        if (textView2 != null) {
            textView2.setText(str);
        }
        if (this.mTimingType == 2) {
            long j2 = this.mDurationMillis;
            if (j2 > 0 && (circleProgressView = this.mCircleProgressView) != null) {
                circleProgressView.setProgress(j / j2);
            }
            TextView textView3 = this.mTvZenTimeTitle;
            if (textView3 != null) {
                textView3.setText(getResources().getString(R.string.zen_time_decrease_title));
                return true;
            }
        } else {
            TextView textView4 = this.mTvZenTimeTitle;
            if (textView4 != null) {
                textView4.setText(getResources().getString(R.string.zen_time_increase_title));
            }
        }
        return true;
    }

    public ZenAodLayout(Context context, ZenAodController zenAodController) {
        this(context, null, zenAodController, 10, 0);
    }

    public /* synthetic */ ZenAodLayout(Context context, AttributeSet attributeSet, ZenAodController zenAodController, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, zenAodController, 0);
    }

    public ZenAodLayout(Context context, AttributeSet attributeSet, ZenAodController zenAodController) {
        this(context, attributeSet, zenAodController, 8, 0);
    }
}
