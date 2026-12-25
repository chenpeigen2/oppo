package com.android.settingslib.notification.modes;

import android.R;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.AlertDialog;
import android.app.NotificationManager;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.service.notification.Condition;
import android.service.notification.ZenModeConfig;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.RelativeSizeSpan;
import android.util.Log;
import android.util.Slog;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.policy.PhoneWindow;
import com.android.settingslib.internal.resource.InternalResLoader;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;
import java.util.Locale;
import java.util.Objects;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class EnableDndDialogFactory {

    @VisibleForTesting
    protected static final int COUNTDOWN_ALARM_CONDITION_INDEX = 2;

    @VisibleForTesting
    protected static final int COUNTDOWN_CONDITION_INDEX = 1;
    public static final boolean DEBUG = Log.isLoggable("EnableDndDialogFactory", 3);
    public static final int DEFAULT_BUCKET_INDEX;

    @VisibleForTesting
    protected static final int FOREVER_CONDITION_INDEX = 0;
    public static final int MAX_BUCKET_MINUTES;
    public static final int[] MINUTE_BUCKETS;
    public static final int MIN_BUCKET_MINUTES;
    public AlarmManager mAlarmManager;
    public int mBucketIndex;
    public final boolean mCancelIsNeutral;

    @VisibleForTesting
    protected Context mContext;

    @VisibleForTesting
    protected Uri mForeverId;

    @VisibleForTesting
    protected LayoutInflater mLayoutInflater;
    public final EnableDndDialogMetricsLogger mMetricsLogger;

    @VisibleForTesting
    protected NotificationManager mNotificationManager;
    public final int mThemeResId;
    public int mUserId;

    @VisibleForTesting
    protected TextView mZenAlarmWarning;
    public RadioGroup mZenRadioGroup;

    @VisibleForTesting
    protected LinearLayout mZenRadioGroupContent;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.notification.modes.EnableDndDialogFactory$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnClickListener {
        public /* synthetic */ EnableDndDialogFactory this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            ConditionTag conditionTagAt = this.this$0.getConditionTagAt(this.this$0.mZenRadioGroup.getCheckedRadioButtonId());
            boolean zIsForever = this.this$0.isForever(conditionTagAt.condition);
            EnableDndDialogFactory enableDndDialogFactory = this.this$0;
            if (zIsForever) {
                enableDndDialogFactory.mMetricsLogger.logOnEnableZenModeForever();
            } else {
                boolean zIsAlarm = enableDndDialogFactory.isAlarm(conditionTagAt.condition);
                EnableDndDialogFactory enableDndDialogFactory2 = this.this$0;
                if (zIsAlarm) {
                    enableDndDialogFactory2.mMetricsLogger.logOnEnableZenModeUntilAlarm();
                } else if (enableDndDialogFactory2.isCountdown(conditionTagAt.condition)) {
                    this.this$0.mMetricsLogger.logOnEnableZenModeUntilCountdown();
                } else {
                    Slog.d("EnableDndDialogFactory", "Invalid manual condition: " + conditionTagAt.condition);
                }
            }
            EnableDndDialogFactory enableDndDialogFactory3 = this.this$0;
            NotificationManager notificationManager = enableDndDialogFactory3.mNotificationManager;
            Condition condition = conditionTagAt.condition;
            notificationManager.setZenMode(1, (enableDndDialogFactory3.isForever(condition) || condition == null) ? null : condition.id, "EnableDndDialogFactory", true);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.notification.modes.EnableDndDialogFactory$2, reason: invalid class name */
    public final class AnonymousClass2 implements CompoundButton.OnCheckedChangeListener {
        public /* synthetic */ EnableDndDialogFactory this$0;
        public /* synthetic */ Uri val$conditionId;
        public /* synthetic */ ConditionTag val$tag;

        @Override // android.widget.CompoundButton.OnCheckedChangeListener
        public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
            if (z) {
                if (EnableDndDialogFactory.DEBUG) {
                    Log.d("EnableDndDialogFactory", "onCheckedChanged " + this.val$conditionId);
                }
                this.this$0.mMetricsLogger.logOnConditionSelected();
                EnableDndDialogFactory enableDndDialogFactory = this.this$0;
                String strComputeAlarmWarningText = enableDndDialogFactory.computeAlarmWarningText(this.val$tag.condition);
                enableDndDialogFactory.mZenAlarmWarning.setText(strComputeAlarmWarningText);
                enableDndDialogFactory.mZenAlarmWarning.setVisibility(strComputeAlarmWarningText == null ? 8 : 0);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.notification.modes.EnableDndDialogFactory$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnClickListener {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ EnableDndDialogFactory this$0;
        public /* synthetic */ View val$row;
        public /* synthetic */ int val$rowId;
        public /* synthetic */ ConditionTag val$tag;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            switch (this.$r8$classId) {
                case 0:
                    EnableDndDialogFactory.m5376$$Nest$monClickTimeButton(this.this$0, this.val$row, this.val$tag, false, this.val$rowId);
                    this.val$tag.rb.setAccessibilityLiveRegion(1);
                    break;
                default:
                    EnableDndDialogFactory.m5376$$Nest$monClickTimeButton(this.this$0, this.val$row, this.val$tag, true, this.val$rowId);
                    this.val$tag.rb.setAccessibilityLiveRegion(1);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    @VisibleForTesting
    public class ConditionTag {
        public Condition condition;
        public RadioButton rb;
    }

    /* renamed from: -$$Nest$monClickTimeButton, reason: not valid java name */
    public static void m5376$$Nest$monClickTimeButton(EnableDndDialogFactory enableDndDialogFactory, View view, ConditionTag conditionTag, boolean z, int i) {
        Condition timeCondition;
        enableDndDialogFactory.mMetricsLogger.logOnClickTimeButton(z);
        int[] iArr = MINUTE_BUCKETS;
        int length = iArr.length;
        int i2 = enableDndDialogFactory.mBucketIndex;
        if (i2 == -1) {
            Condition condition = conditionTag.condition;
            timeCondition = null;
            long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(condition != null ? condition.id : null);
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (int i3 = 0; i3 < length; i3++) {
                int i4 = z ? i3 : (length - 1) - i3;
                int i5 = iArr[i4];
                long j = jCurrentTimeMillis + (60000 * i5);
                if ((z && j > jTryParseCountdownConditionId) || (!z && j < jTryParseCountdownConditionId)) {
                    enableDndDialogFactory.mBucketIndex = i4;
                    timeCondition = ZenModeConfig.toTimeCondition(enableDndDialogFactory.mContext, j, i5, ActivityManager.getCurrentUser(), false);
                    break;
                }
            }
            if (timeCondition == null) {
                int i6 = DEFAULT_BUCKET_INDEX;
                enableDndDialogFactory.mBucketIndex = i6;
                timeCondition = ZenModeConfig.toTimeCondition(enableDndDialogFactory.mContext, iArr[i6], ActivityManager.getCurrentUser());
            }
        } else {
            int iMax = Math.max(0, Math.min(length - 1, i2 + (z ? 1 : -1)));
            enableDndDialogFactory.mBucketIndex = iMax;
            timeCondition = ZenModeConfig.toTimeCondition(enableDndDialogFactory.mContext, iArr[iMax], ActivityManager.getCurrentUser());
        }
        enableDndDialogFactory.bind(timeCondition, view, i);
        String strComputeAlarmWarningText = enableDndDialogFactory.computeAlarmWarningText(conditionTag.condition);
        enableDndDialogFactory.mZenAlarmWarning.setText(strComputeAlarmWarningText);
        enableDndDialogFactory.mZenAlarmWarning.setVisibility(strComputeAlarmWarningText == null ? 8 : 0);
        conditionTag.rb.setChecked(true);
    }

    static {
        int[] iArr = ZenModeConfig.MINUTE_BUCKETS;
        MINUTE_BUCKETS = iArr;
        MIN_BUCKET_MINUTES = iArr[0];
        MAX_BUCKET_MINUTES = iArr[iArr.length - 1];
        DEFAULT_BUCKET_INDEX = Arrays.binarySearch(iArr, 60);
    }

    public EnableDndDialogFactory(Context context, int i, boolean z, EnableDndDialogMetricsLogger enableDndDialogMetricsLogger) {
        this.mBucketIndex = -1;
        this.mContext = context;
        this.mThemeResId = i;
        this.mCancelIsNeutral = z;
        this.mMetricsLogger = enableDndDialogMetricsLogger;
    }

    private static void setToMidnight(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }

    @VisibleForTesting
    public void bind(Condition condition, View view, int i) {
        if (condition == null) {
            Path$$ExternalSyntheticBUOutline0.m("condition must not be null");
            return;
        }
        int i2 = 0;
        char c = 1;
        boolean z = condition.state == 1;
        ConditionTag conditionTag = view.getTag() != null ? (ConditionTag) view.getTag() : new ConditionTag();
        view.setTag(conditionTag);
        RadioButton radioButton = conditionTag.rb;
        boolean z2 = radioButton == null;
        if (radioButton == null) {
            conditionTag.rb = (RadioButton) this.mZenRadioGroup.getChildAt(i);
        }
        conditionTag.condition = condition;
        Uri uri = condition.id;
        if (DEBUG) {
            Log.d("EnableDndDialogFactory", "bind i=" + this.mZenRadioGroupContent.indexOfChild(view) + " first=" + z2 + " condition=" + uri);
        }
        conditionTag.rb.setEnabled(z);
        RadioButton radioButton2 = conditionTag.rb;
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        anonymousClass2.val$conditionId = uri;
        anonymousClass2.val$tag = conditionTag;
        VarHandle.storeStoreFence();
        radioButton2.setOnCheckedChangeListener(anonymousClass2);
        String str = !TextUtils.isEmpty(condition.line1) ? condition.line1 : condition.summary;
        String str2 = condition.line2;
        if (TextUtils.isEmpty(str2)) {
            conditionTag.rb.setText(str);
        } else {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            spannableStringBuilder.append((CharSequence) str).append((CharSequence) OplusKeyguardSimInputViewController.LINE_BREAKS).append(str2, new RelativeSizeSpan(0.875f), 0);
            conditionTag.rb.setText(spannableStringBuilder);
        }
        long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(uri);
        ImageView imageView = (ImageView) view.findViewById(R.id.button1);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.button2);
        if (i != 1 || jTryParseCountdownConditionId <= 0) {
            if (imageView != null) {
                ((ViewGroup) view).removeView(imageView);
            }
            if (imageView2 != null) {
                ((ViewGroup) view).removeView(imageView2);
            }
        } else {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(i2);
            anonymousClass3.this$0 = this;
            anonymousClass3.val$row = view;
            anonymousClass3.val$tag = conditionTag;
            anonymousClass3.val$rowId = i;
            VarHandle.storeStoreFence();
            imageView.setOnClickListener(anonymousClass3);
            AnonymousClass3 anonymousClass32 = new AnonymousClass3(c == true ? 1 : 0);
            anonymousClass32.this$0 = this;
            anonymousClass32.val$row = view;
            anonymousClass32.val$tag = conditionTag;
            anonymousClass32.val$rowId = i;
            VarHandle.storeStoreFence();
            imageView2.setOnClickListener(anonymousClass32);
            int i3 = this.mBucketIndex;
            if (i3 > -1) {
                imageView.setEnabled(i3 > 0);
                imageView2.setEnabled(this.mBucketIndex < MINUTE_BUCKETS.length - 1);
            } else {
                imageView.setEnabled(jTryParseCountdownConditionId - System.currentTimeMillis() > ((long) (MIN_BUCKET_MINUTES * 60000)));
                imageView2.setEnabled(!Objects.equals(condition.summary, ZenModeConfig.toTimeCondition(this.mContext, MAX_BUCKET_MINUTES, ActivityManager.getCurrentUser()).summary));
            }
            imageView.setAlpha(imageView.isEnabled() ? 1.0f : 0.5f);
            imageView2.setAlpha(imageView2.isEnabled() ? 1.0f : 0.5f);
        }
        view.setVisibility(0);
    }

    @VisibleForTesting
    public void bindConditions(Condition condition) {
        bind(forever(), this.mZenRadioGroupContent.getChildAt(0), 0);
        if (condition == null) {
            bindGenericCountdown();
            bindNextAlarm(getTimeUntilNextAlarmCondition());
            return;
        }
        if (isForever(condition)) {
            getConditionTagAt(0).rb.setChecked(true);
            bindGenericCountdown();
            bindNextAlarm(getTimeUntilNextAlarmCondition());
        } else if (isAlarm(condition)) {
            bindGenericCountdown();
            bindNextAlarm(condition);
            getConditionTagAt(2).rb.setChecked(true);
        } else if (isCountdown(condition)) {
            bindNextAlarm(getTimeUntilNextAlarmCondition());
            bind(condition, this.mZenRadioGroupContent.getChildAt(1), 1);
            getConditionTagAt(1).rb.setChecked(true);
        } else {
            Slog.d("EnableDndDialogFactory", "Invalid manual condition: " + condition);
        }
    }

    @VisibleForTesting
    public void bindGenericCountdown() {
        int i = DEFAULT_BUCKET_INDEX;
        this.mBucketIndex = i;
        bind(ZenModeConfig.toTimeCondition(this.mContext, MINUTE_BUCKETS[i], ActivityManager.getCurrentUser()), this.mZenRadioGroupContent.getChildAt(1), 1);
    }

    @VisibleForTesting
    public void bindNextAlarm(Condition condition) {
        View childAt = this.mZenRadioGroupContent.getChildAt(2);
        if (condition != null) {
            bind(condition, childAt, 2);
        }
        ConditionTag conditionTag = (ConditionTag) childAt.getTag();
        boolean z = (conditionTag == null || conditionTag.condition == null) ? false : true;
        this.mZenRadioGroup.getChildAt(2).setVisibility(z ? 0 : 8);
        childAt.setVisibility(z ? 0 : 8);
    }

    @VisibleForTesting
    public String computeAlarmWarningText(Condition condition) {
        int i;
        if ((this.mNotificationManager.getNotificationPolicy().priorityCategories & 32) != 0) {
            return null;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long nextAlarm = getNextAlarm();
        if (nextAlarm < jCurrentTimeMillis) {
            return null;
        }
        if (condition == null || isForever(condition)) {
            i = com.android.systemui.R.string.zen_alarm_warning_indef;
        } else {
            long jTryParseCountdownConditionId = ZenModeConfig.tryParseCountdownConditionId(condition.id);
            i = (jTryParseCountdownConditionId <= jCurrentTimeMillis || nextAlarm >= jTryParseCountdownConditionId) ? 0 : com.android.systemui.R.string.zen_alarm_warning;
        }
        if (i == 0) {
            return null;
        }
        return this.mContext.getResources().getString(i, getTime(nextAlarm, jCurrentTimeMillis));
    }

    public final AlertDialog createDialog() {
        this.mNotificationManager = (NotificationManager) this.mContext.getSystemService("notification");
        this.mForeverId = Condition.newId(this.mContext).appendPath("forever").build();
        this.mAlarmManager = (AlarmManager) this.mContext.getSystemService("alarm");
        this.mUserId = this.mContext.getUserId();
        AlertDialog.Builder title = new AlertDialog.Builder(this.mContext, this.mThemeResId).setTitle(com.android.systemui.R.string.zen_mode_settings_turn_on_dialog_title);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        AlertDialog.Builder positiveButton = title.setPositiveButton(com.android.systemui.R.string.zen_mode_enable_dialog_turn_on, anonymousClass1);
        if (this.mCancelIsNeutral) {
            positiveButton.setNeutralButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        } else {
            positiveButton.setNegativeButton(R.string.cancel, (DialogInterface.OnClickListener) null);
        }
        View contentView = getContentView();
        bindConditions(forever());
        positiveButton.setView(contentView);
        return positiveButton.create();
    }

    public final Condition forever() {
        Uri uriBuild = Condition.newId(this.mContext).appendPath("forever").build();
        Context context = this.mContext;
        return new Condition(uriBuild, context.getString(((Integer) InternalResLoader.getInternalResId(context, "com.android.internal.R.string.zen_mode_forever")).intValue()), "", "", 0, 1, 0);
    }

    @VisibleForTesting
    public ConditionTag getConditionTagAt(int i) {
        return (ConditionTag) this.mZenRadioGroupContent.getChildAt(i).getTag();
    }

    public View getContentView() {
        if (this.mLayoutInflater == null) {
            this.mLayoutInflater = new PhoneWindow(this.mContext).getLayoutInflater();
        }
        View viewInflate = this.mLayoutInflater.inflate(com.android.systemui.R.layout.zen_mode_turn_on_dialog_container, (ViewGroup) null);
        ScrollView scrollView = (ScrollView) viewInflate.findViewById(com.android.systemui.R.id.container);
        this.mZenRadioGroup = (RadioGroup) scrollView.findViewById(com.android.systemui.R.id.zen_radio_buttons);
        this.mZenRadioGroupContent = (LinearLayout) scrollView.findViewById(com.android.systemui.R.id.zen_radio_buttons_content);
        this.mZenAlarmWarning = (TextView) scrollView.findViewById(com.android.systemui.R.id.zen_alarm_warning);
        for (int i = 0; i < 3; i++) {
            View viewInflate2 = this.mLayoutInflater.inflate(com.android.systemui.R.layout.zen_mode_radio_button, (ViewGroup) this.mZenRadioGroup, false);
            this.mZenRadioGroup.addView(viewInflate2);
            viewInflate2.setId(i);
            View viewInflate3 = this.mLayoutInflater.inflate(com.android.systemui.R.layout.zen_mode_condition_plusminus, (ViewGroup) this.mZenRadioGroupContent, false);
            viewInflate3.setId(i + 3);
            this.mZenRadioGroupContent.addView(viewInflate3);
        }
        int childCount = this.mZenRadioGroupContent.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            this.mZenRadioGroupContent.getChildAt(i2).setVisibility(8);
        }
        this.mZenAlarmWarning.setVisibility(8);
        return viewInflate;
    }

    public long getNextAlarm() {
        AlarmManager.AlarmClockInfo nextAlarmClock = this.mAlarmManager.getNextAlarmClock(this.mUserId);
        if (nextAlarmClock != null) {
            return nextAlarmClock.getTriggerTime();
        }
        return 0L;
    }

    @VisibleForTesting
    public String getTime(long j, long j2) {
        boolean z = j - j2 < 86400000;
        boolean zIs24HourFormat = DateFormat.is24HourFormat(this.mContext, ActivityManager.getCurrentUser());
        return this.mContext.getResources().getString(z ? com.android.systemui.R.string.alarm_template : com.android.systemui.R.string.alarm_template_far, DateFormat.format(DateFormat.getBestDateTimePattern(Locale.getDefault(), z ? zIs24HourFormat ? "Hm" : "hma" : zIs24HourFormat ? "EEEHm" : "EEEhma"), j));
    }

    @VisibleForTesting
    public Condition getTimeUntilNextAlarmCondition() {
        GregorianCalendar gregorianCalendar = new GregorianCalendar();
        setToMidnight(gregorianCalendar);
        gregorianCalendar.add(5, 6);
        long nextAlarm = getNextAlarm();
        if (nextAlarm <= 0) {
            return null;
        }
        GregorianCalendar gregorianCalendar2 = new GregorianCalendar();
        gregorianCalendar2.setTimeInMillis(nextAlarm);
        setToMidnight(gregorianCalendar2);
        if (gregorianCalendar.compareTo((Calendar) gregorianCalendar2) >= 0) {
            return ZenModeConfig.toNextAlarmCondition(this.mContext, nextAlarm, ActivityManager.getCurrentUser());
        }
        return null;
    }

    @VisibleForTesting
    public boolean isAlarm(Condition condition) {
        return condition != null && ZenModeConfig.isValidCountdownToAlarmConditionId(condition.id);
    }

    @VisibleForTesting
    public boolean isCountdown(Condition condition) {
        return condition != null && ZenModeConfig.isValidCountdownConditionId(condition.id);
    }

    public final boolean isForever(Condition condition) {
        return condition != null && this.mForeverId.equals(condition.id);
    }

    public EnableDndDialogFactory(Context context) {
        this(context, 0, false, new EnableDndDialogMetricsLogger(context));
    }
}
