package com.android.systemui.statusbar.policy;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.icu.lang.UCharacter;
import android.icu.text.DateTimePatternGenerator;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.UserHandle;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.applications.InterestingConfigChanges;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.FontSizeUtils;
import com.android.systemui.R;
import com.android.systemui.broadcast.BroadcastDispatcher;
import com.android.systemui.clock.domain.interactor.ClockInteractor;
import com.android.systemui.common.clock.OplusClockEx;
import com.android.systemui.demomode.DemoModeCommandReceiver;
import com.android.systemui.plugins.DarkIconDispatcher;
import com.android.systemui.res.R$styleable;
import com.android.systemui.settings.UserTracker;
import com.android.systemui.statusbar.pipeline.shared.data.repository.ConnectivityRepositoryImpl;
import com.android.systemui.statusbar.window.StatusBarWindowController;
import com.android.systemui.statusbar.window.StatusBarWindowControllerImpl;
import com.android.systemui.statusbar.window.StatusBarWindowControllerStore;
import com.android.systemui.statusbar.window.StatusBarWindowView;
import com.android.systemui.tuner.TunerService;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.observer.IObserverListener;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public class Clock extends TextView implements DemoModeCommandReceiver, TunerService.Tunable, DarkIconDispatcher.DarkReceiver {
    public static volatile NumberFormat sIntegerFormat;
    public static volatile Locale sIntegerFormatLocale;
    public volatile boolean isRedOneStyleChange;
    public final int mAmPmStyle;
    public boolean mAttached;
    public final BroadcastDispatcher mBroadcastDispatcher;
    public Locale mCachedSecondsSuffixLocale;
    public float mCachedSecondsSuffixMaxWidth;
    public String mCachedSecondsSuffixShape;
    public float mCachedSecondsSuffixTextSize;
    public Calendar mCalendar;
    public SimpleDateFormat mClockFormat;
    public SimpleDateFormat mContentDescriptionFormat;
    public String mContentDescriptionFormatString;
    public int mCurrentUserId;
    public DateTimePatternGenerator mDateTimePatternGenerator;
    public boolean mDemoMode;
    public final OplusClockEx mEx;
    public final AnonymousClass2 mIntentReceiver;
    public final InterestingConfigChanges mInterestingConfigChanges;
    public String mLastMinutesText;
    public Locale mLocale;
    public int mNonAdaptedColor;
    public final AnonymousClass4 mRedOneStyleObserver;
    public final AnonymousClass2 mScreenReceiver;
    public boolean mScreenReceiverRegistered;
    public final AnonymousClass3 mSecondTick;
    public int mSecondsFixedWidth;
    public Handler mSecondsHandler;
    public boolean mShouldApplyPadding;
    public boolean mShowSeconds;
    public final AnonymousClass3 mTicker;
    public final UserTracker.Callback mUserChangedCallback;
    public final UserTracker mUserTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.Clock$2, reason: invalid class name */
    public final class AnonymousClass2 extends BroadcastReceiver {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ Clock this$0;

        public /* synthetic */ AnonymousClass2(Clock clock, int i) {
            this.$r8$classId = i;
            this.this$0 = clock;
        }

        @Override // android.content.BroadcastReceiver
        public final void onReceive(Context context, Intent intent) {
            Clock clock;
            Handler handler;
            switch (this.$r8$classId) {
                case 0:
                    Handler handler2 = this.this$0.getHandler();
                    if (handler2 != null) {
                        String action = intent.getAction();
                        if (action.equals("android.intent.action.TIMEZONE_CHANGED")) {
                            String stringExtra = intent.getStringExtra("time-zone");
                            Clock$2$$ExternalSyntheticLambda0 clock$2$$ExternalSyntheticLambda0 = new Clock$2$$ExternalSyntheticLambda0();
                            clock$2$$ExternalSyntheticLambda0.f$0 = this;
                            clock$2$$ExternalSyntheticLambda0.f$1 = stringExtra;
                            VarHandle.storeStoreFence();
                            handler2.post(clock$2$$ExternalSyntheticLambda0);
                        } else if (action.equals("android.intent.action.CONFIGURATION_CHANGED")) {
                            Clock$2$$ExternalSyntheticLambda1 clock$2$$ExternalSyntheticLambda1 = new Clock$2$$ExternalSyntheticLambda1();
                            clock$2$$ExternalSyntheticLambda1.f$0 = this;
                            VarHandle.storeStoreFence();
                            handler2.post(clock$2$$ExternalSyntheticLambda1);
                        }
                        handler2.removeCallbacks(this.this$0.mTicker);
                        handler2.post(this.this$0.mTicker);
                        break;
                    }
                    break;
                default:
                    String action2 = intent.getAction();
                    if (!"android.intent.action.SCREEN_OFF".equals(action2)) {
                        if ("android.intent.action.SCREEN_ON".equals(action2) && (handler = (clock = this.this$0).mSecondsHandler) != null) {
                            handler.postAtTime(clock.mSecondTick, ((SystemClock.uptimeMillis() / 1000) * 1000) + 1000);
                            break;
                        }
                    } else {
                        Clock clock2 = this.this$0;
                        Handler handler3 = clock2.mSecondsHandler;
                        if (handler3 != null) {
                            handler3.removeCallbacks(clock2.mSecondTick);
                            break;
                        }
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.Clock$3, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass3 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ Clock this$0;

        public /* synthetic */ AnonymousClass3(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            switch (this.$r8$classId) {
                case 0:
                    this.this$0.removeCallbacks(this);
                    this.this$0.updateClock();
                    Clock clock = this.this$0;
                    if (!clock.mShowSeconds) {
                        Instant instant = clock.mCalendar.toInstant();
                        long millis = Duration.between(instant, instant.atZone(this.this$0.mCalendar.getTimeZone().toZoneId()).plusMinutes(1L).withSecond(0).withNano(0).toInstant()).toMillis();
                        this.this$0.postDelayed(this, millis >= 0 ? millis : 1000L);
                        break;
                    }
                    break;
                default:
                    Clock clock2 = this.this$0;
                    if (clock2.mCalendar != null) {
                        clock2.updateClock();
                    }
                    Clock clock3 = this.this$0;
                    Handler handler = clock3.mSecondsHandler;
                    AnonymousClass3 anonymousClass3 = clock3.mSecondTick;
                    if (handler != null) {
                        handler.postDelayed(anonymousClass3, 1010 - (System.currentTimeMillis() % 1000));
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.Clock$4, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass4 implements IObserverListener {
        public /* synthetic */ Clock this$0;

        @Override // com.oplusos.systemui.common.observer.IObserverListener
        public final void onChange(boolean z) {
            this.this$0.isRedOneStyleChange = true;
            this.this$0.updateClock();
        }
    }

    public Clock(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        int i2 = 1;
        this.mShouldApplyPadding = true;
        this.mSecondsFixedWidth = -1;
        this.mCachedSecondsSuffixMaxWidth = -1.0f;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUserChangedCallback = anonymousClass1;
        int i3 = 0;
        this.mIntentReceiver = new AnonymousClass2(this, i3);
        AnonymousClass3 anonymousClass3 = new AnonymousClass3(i3);
        anonymousClass3.this$0 = this;
        VarHandle.storeStoreFence();
        this.mTicker = anonymousClass3;
        this.isRedOneStyleChange = false;
        AnonymousClass4 anonymousClass4 = new AnonymousClass4();
        anonymousClass4.this$0 = this;
        VarHandle.storeStoreFence();
        this.mRedOneStyleObserver = anonymousClass4;
        this.mScreenReceiver = new AnonymousClass2(this, i2);
        AnonymousClass3 anonymousClass32 = new AnonymousClass3(i2);
        anonymousClass32.this$0 = this;
        VarHandle.storeStoreFence();
        this.mSecondTick = anonymousClass32;
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R$styleable.Clock, 0, 0);
        try {
            this.mAmPmStyle = typedArrayObtainStyledAttributes.getInt(0, 2);
            this.mNonAdaptedColor = getCurrentTextColor();
            typedArrayObtainStyledAttributes.recycle();
            this.mBroadcastDispatcher = (BroadcastDispatcher) Dependency.sDependency.getDependencyInner(BroadcastDispatcher.class);
            this.mUserTracker = (UserTracker) Dependency.sDependency.getDependencyInner(UserTracker.class);
            this.mInterestingConfigChanges = new InterestingConfigChanges(1073745920);
            setIncludeFontPadding(false);
            OplusClockEx oplusClockEx = (OplusClockEx) DependencyEx.sDependency.createNewInstance(OplusClockEx.class);
            this.mEx = oplusClockEx;
            oplusClockEx.init(context, attributeSet, i);
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }

    public static NumberFormat getCachedIntegerFormat() {
        NumberFormat numberFormat;
        Locale locale = Locale.getDefault();
        NumberFormat numberFormat2 = sIntegerFormat;
        if (numberFormat2 != null && locale.equals(sIntegerFormatLocale)) {
            return numberFormat2;
        }
        synchronized (Clock.class) {
            try {
                if (sIntegerFormat == null || !locale.equals(sIntegerFormatLocale)) {
                    sIntegerFormat = NumberFormat.getIntegerInstance(locale);
                    sIntegerFormatLocale = locale;
                }
                numberFormat = sIntegerFormat;
            } catch (Throwable th) {
                throw th;
            }
        }
        return numberFormat;
    }

    private CharSequence getSmallTime() {
        Context context = getContext();
        boolean zIs24HourFormat = DateFormat.is24HourFormat(context, this.mCurrentUserId);
        if (this.mDateTimePatternGenerator == null) {
            if (Locale.getDefault().getLanguage().trim().equals("ko") && zIs24HourFormat) {
                this.mDateTimePatternGenerator = DateTimePatternGenerator.getInstance(Locale.CHINA);
            } else {
                this.mDateTimePatternGenerator = DateTimePatternGenerator.getInstance(context.getResources().getConfiguration().locale);
            }
        }
        String bestPattern = this.mDateTimePatternGenerator.getBestPattern(this.mShowSeconds ? zIs24HourFormat ? "Hms" : "hms" : zIs24HourFormat ? "Hm" : "hm");
        if (!bestPattern.equals(this.mContentDescriptionFormatString)) {
            this.mContentDescriptionFormatString = bestPattern;
            TimeZone timeZone = this.mCalendar.getTimeZone();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat(bestPattern);
            this.mContentDescriptionFormat = simpleDateFormat;
            simpleDateFormat.setTimeZone(timeZone);
            if (this.mAmPmStyle != 0) {
                int i = 0;
                boolean z = false;
                while (true) {
                    if (i >= bestPattern.length()) {
                        i = -1;
                        break;
                    }
                    char cCharAt = bestPattern.charAt(i);
                    if (cCharAt == '\'') {
                        z = !z;
                    }
                    if (!z && cCharAt == 'a') {
                        break;
                    }
                    i++;
                }
                if (i >= 0) {
                    int i2 = i;
                    while (i2 > 0 && UCharacter.isUWhiteSpace(bestPattern.charAt(i2 - 1))) {
                        i2--;
                    }
                    bestPattern = bestPattern.substring(0, i2) + (char) 61184 + bestPattern.substring(i2, i) + "a\uef01" + bestPattern.substring(i + 1);
                }
            }
            SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(bestPattern);
            this.mClockFormat = simpleDateFormat2;
            simpleDateFormat2.setTimeZone(timeZone);
        }
        String str = this.mClockFormat.format(this.mCalendar.getTime());
        if (this.mAmPmStyle != 0) {
            int iIndexOf = str.indexOf(61184);
            int iIndexOf2 = str.indexOf(61185);
            if (iIndexOf >= 0 && iIndexOf2 > iIndexOf) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(str);
                int i3 = this.mAmPmStyle;
                if (i3 == 2) {
                    spannableStringBuilder.delete(iIndexOf, iIndexOf2 + 1);
                    return spannableStringBuilder;
                }
                if (i3 == 1) {
                    spannableStringBuilder.setSpan(new RelativeSizeSpan(0.7f), iIndexOf, iIndexOf2, 34);
                }
                spannableStringBuilder.delete(iIndexOf2, iIndexOf2 + 1);
                spannableStringBuilder.delete(iIndexOf, iIndexOf + 1);
                return spannableStringBuilder;
            }
        }
        return str;
    }

    public static void refreshCachedIntegerFormat() {
        synchronized (Clock.class) {
            Locale locale = Locale.getDefault();
            sIntegerFormat = NumberFormat.getIntegerInstance(locale);
            sIntegerFormatLocale = locale;
        }
    }

    public static String replaceAllNumbersForSecondsWidth(String str, char c) {
        StringBuilder sb = new StringBuilder(str.length());
        for (int i = 0; i < str.length(); i++) {
            char cCharAt = str.charAt(i);
            if (Character.isDigit(cCharAt)) {
                cCharAt = c;
            }
            sb.append(cCharAt);
        }
        return sb.toString();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String stripSecondsFromClockText(java.lang.String r3) {
        /*
            if (r3 == 0) goto L39
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L9
            goto L39
        L9:
            boolean r0 = r3.isEmpty()
            if (r0 == 0) goto L10
            goto L28
        L10:
            r0 = 58
            int r1 = com.android.systemui.statusbar.policy.ClockTimeTextUtils.countChar(r3, r0)
            if (r1 <= 0) goto L19
            goto L22
        L19:
            r1 = 46
            int r2 = com.android.systemui.statusbar.policy.ClockTimeTextUtils.countChar(r3, r1)
            if (r2 <= 0) goto L22
            r0 = r1
        L22:
            int r1 = r3.indexOf(r0)
            if (r1 >= 0) goto L2a
        L28:
            r0 = -1
            goto L30
        L2a:
            int r1 = r1 + 1
            int r0 = r3.indexOf(r0, r1)
        L30:
            if (r0 >= 0) goto L33
            return r3
        L33:
            r1 = 0
            java.lang.String r3 = r3.substring(r1, r0)
            return r3
        L39:
            java.lang.String r3 = ""
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.Clock.stripSecondsFromClockText(java.lang.String):java.lang.String");
    }

    public final void applyShowSecondsFromController(boolean z) {
        if (this.mShowSeconds == z) {
            return;
        }
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG, "Clock", KeyguardLogger$$ExternalSyntheticOutline0.m(new StringBuilder("applyShowSecondsFromController "), this.mShowSeconds, " -> ", z));
        }
        this.mShowSeconds = z;
        updateShowSeconds();
    }

    public int computeSecondsFixedLayoutWidth() {
        return getSecondsWidthExtraPadding() + ((int) Math.ceil(computeSecondsTextMaxWidth()));
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final float computeSecondsTextMaxWidth() {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.Clock.computeSecondsTextMaxWidth():float");
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void dispatchDemoCommand(String str, Bundle bundle) throws NumberFormatException {
        String string = bundle.getString("millis");
        String string2 = bundle.getString("hhmm");
        if (string != null) {
            this.mCalendar.setTimeInMillis(Long.parseLong(string));
        } else if (string2 != null && string2.length() == 4) {
            int i = Integer.parseInt(string2.substring(0, 2));
            int i2 = Integer.parseInt(string2.substring(2));
            boolean zIs24HourFormat = DateFormat.is24HourFormat(getContext(), this.mCurrentUserId);
            Calendar calendar = this.mCalendar;
            if (zIs24HourFormat) {
                calendar.set(11, i);
            } else {
                calendar.set(10, i);
            }
            this.mCalendar.set(12, i2);
        }
        setText(getSmallTime());
        setContentDescription(this.mContentDescriptionFormat.format(this.mCalendar.getTime()));
    }

    public final int getSecondsFixedWidth() {
        return this.mSecondsFixedWidth;
    }

    public int getSecondsWidthExtraPadding() {
        return getPaddingEnd() + getPaddingStart();
    }

    @Override // android.widget.TextView, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (!this.mAttached) {
            this.mAttached = true;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.TIME_TICK");
            intentFilter.addAction("android.intent.action.TIME_SET");
            intentFilter.addAction("android.intent.action.TIMEZONE_CHANGED");
            intentFilter.addAction("android.intent.action.CONFIGURATION_CHANGED");
            this.mBroadcastDispatcher.registerReceiverWithHandler(this.mIntentReceiver, intentFilter, (Handler) Dependency.sDependency.getDependencyInner(Dependency.TIME_TICK_HANDLER), UserHandle.ALL);
            ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).addTunable(this, ClockInteractor.CLOCK_SECONDS_TUNER_KEY, ConnectivityRepositoryImpl.HIDDEN_ICONS_TUNABLE_KEY);
            this.mUserTracker.addCallback(this.mUserChangedCallback, ((TextView) this).mContext.getMainExecutor());
            this.mCurrentUserId = this.mUserTracker.getUserId();
        }
        this.mCalendar = Calendar.getInstance(TimeZone.getDefault());
        this.mContentDescriptionFormatString = "";
        this.mDateTimePatternGenerator = null;
        updateClock();
        updateShowSeconds();
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
            RedOneStyleObserver.getInstance().addListener(((TextView) this).mContext, this.mRedOneStyleObserver);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        boolean zApplyNewConfig = this.mInterestingConfigChanges.applyNewConfig(configuration);
        refreshCachedIntegerFormat();
        this.mCachedSecondsSuffixMaxWidth = -1.0f;
        if (zApplyNewConfig) {
            reloadDimens();
        }
        if (zApplyNewConfig) {
            return;
        }
        refreshWidth();
    }

    @Override // com.android.systemui.plugins.DarkIconDispatcher.DarkReceiver
    public void onDarkChanged(ArrayList arrayList, float f, int i) {
        this.mNonAdaptedColor = DarkIconDispatcher.getTint(arrayList, this, i);
        if (this.mCalendar == null) {
            this.mCalendar = Calendar.getInstance(TimeZone.getDefault());
        }
        if (this.mEx.setTextWithRedOneStyle(this, getSmallTime(), this.mShowSeconds)) {
            return;
        }
        setTextColor(this.mNonAdaptedColor);
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeFinished() {
        this.mDemoMode = false;
        updateClock();
    }

    @Override // com.android.systemui.demomode.DemoModeCommandReceiver
    public final void onDemoModeStarted() {
        this.mDemoMode = true;
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (this.mScreenReceiverRegistered) {
            this.mScreenReceiverRegistered = false;
            this.mBroadcastDispatcher.unregisterReceiver(this.mScreenReceiver);
            Handler handler = this.mSecondsHandler;
            if (handler != null) {
                handler.removeCallbacks(this.mSecondTick);
                this.mSecondsHandler = null;
            }
        }
        if (this.mAttached) {
            this.mBroadcastDispatcher.unregisterReceiver(this.mIntentReceiver);
            this.mAttached = false;
            ((TunerService) Dependency.sDependency.getDependencyInner(TunerService.class)).removeTunable(this);
            this.mUserTracker.removeCallback(this.mUserChangedCallback);
            removeCallbacks(this.mTicker);
        }
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
            RedOneStyleObserver.getInstance().removeListener(((TextView) this).mContext, this.mRedOneStyleObserver);
        }
    }

    @Override // android.widget.TextView, android.view.View
    public void onMeasure(int i, int i2) {
        if (!this.mShowSeconds) {
            super.onMeasure(i, i2);
            return;
        }
        if (this.mSecondsFixedWidth <= 0) {
            this.mSecondsFixedWidth = computeSecondsFixedLayoutWidth();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(this.mSecondsFixedWidth, 1073741824), i2);
    }

    @Override // android.widget.TextView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof Bundle)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        Bundle bundle = (Bundle) parcelable;
        super.onRestoreInstanceState(bundle.getParcelable("clock_super_parcelable"));
        if (bundle.containsKey("current_user_id")) {
            this.mCurrentUserId = bundle.getInt("current_user_id");
        }
        this.mShowSeconds = bundle.getBoolean("show_seconds", false);
        if (bundle.containsKey("visibility")) {
            super.setVisibility(bundle.getInt("visibility"));
        }
    }

    @Override // android.widget.TextView, android.view.View
    public Parcelable onSaveInstanceState() {
        Bundle bundle = new Bundle();
        bundle.putParcelable("clock_super_parcelable", super.onSaveInstanceState());
        bundle.putInt("current_user_id", this.mCurrentUserId);
        bundle.putBoolean("show_seconds", this.mShowSeconds);
        bundle.putInt("visibility", getVisibility());
        return bundle;
    }

    @Override // com.android.systemui.tuner.TunerService.Tunable
    public final void onTuningChanged(String str, String str2) {
        ClockInteractor.CLOCK_SECONDS_TUNER_KEY.equals(str);
    }

    public final void refreshDateTimePatternGenerator() {
        Handler handler = getHandler();
        if (handler == null) {
            return;
        }
        Locale locale = getResources().getConfiguration().locale;
        if (locale.equals(this.mLocale)) {
            return;
        }
        this.mLocale = locale;
        this.mContentDescriptionFormatString = "";
        this.mDateTimePatternGenerator = null;
        handler.removeCallbacks(this.mTicker);
        handler.post(this.mTicker);
    }

    public void refreshWidth() {
        if (!this.mShowSeconds) {
            this.mSecondsFixedWidth = -1;
            ViewGroup.LayoutParams layoutParams = getLayoutParams();
            if (layoutParams == null || layoutParams.width == -2) {
                return;
            }
            layoutParams.width = -2;
            requestLayout();
            return;
        }
        int iComputeSecondsFixedLayoutWidth = computeSecondsFixedLayoutWidth();
        this.mSecondsFixedWidth = iComputeSecondsFixedLayoutWidth;
        ViewGroup.LayoutParams layoutParams2 = getLayoutParams();
        if (layoutParams2 == null || layoutParams2.width == iComputeSecondsFixedLayoutWidth) {
            return;
        }
        layoutParams2.width = iComputeSecondsFixedLayoutWidth;
        requestLayout();
    }

    public void reloadDimens() {
        FontSizeUtils.updateFontSize(this, R.dimen.status_bar_clock_size);
        if (this.mShouldApplyPadding) {
            setPaddingRelative(((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_clock_starting_padding), 0, ((TextView) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_bar_clock_end_padding), 0);
        }
        refreshWidth();
    }

    public void setFontTypeface(Typeface typeface, int i) {
        setTypeface(typeface);
    }

    public void setShouldApplyPadding(boolean z) {
        this.mShouldApplyPadding = z;
    }

    @Override // android.widget.TextView
    public void setTypeface(Typeface typeface) {
        super.setTypeface(typeface);
        this.mCachedSecondsSuffixMaxWidth = -1.0f;
        if (isAttachedToWindow()) {
            refreshWidth();
        }
    }

    public final void updateClock() {
        if (this.mDemoMode) {
            return;
        }
        if (this.mCalendar == null) {
            this.mCalendar = Calendar.getInstance(TimeZone.getDefault());
        }
        this.mCalendar.setTimeInMillis(System.currentTimeMillis());
        CharSequence smallTime = getSmallTime();
        if (!TextUtils.equals(smallTime, getText()) || this.isRedOneStyleChange) {
            this.isRedOneStyleChange = false;
            setText(smallTime);
            this.mEx.setTextWithRedOneStyle(this, smallTime, this.mShowSeconds);
            if (!this.mShowSeconds) {
                LogUtil.i(LogUtil.TAG, "Clock", "smallTime: " + ((Object) smallTime));
            }
        }
        setContentDescription(this.mContentDescriptionFormat.format(this.mCalendar.getTime()));
        String strStripSecondsFromClockText = stripSecondsFromClockText(smallTime == null ? "" : smallTime.toString());
        if (strStripSecondsFromClockText.equals(this.mLastMinutesText)) {
            return;
        }
        this.mLastMinutesText = strStripSecondsFromClockText;
        if (isAttachedToWindow() && this.mShowSeconds) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG, "Clock", "refreshWidth minutes=".concat(strStripSecondsFromClockText));
            }
            refreshWidth();
        }
    }

    public final void updateShowSeconds() {
        StatusBarWindowController statusBarWindowController;
        boolean z = this.mShowSeconds;
        Handler handler = this.mSecondsHandler;
        if (z) {
            if (handler == null && getDisplay() != null) {
                this.mSecondsHandler = new Handler();
                if (getDisplay().getState() == 2) {
                    this.mSecondTick.run();
                    removeCallbacks(this.mTicker);
                }
                this.mScreenReceiverRegistered = true;
                IntentFilter intentFilter = new IntentFilter("android.intent.action.SCREEN_OFF");
                intentFilter.addAction("android.intent.action.SCREEN_ON");
                this.mBroadcastDispatcher.registerReceiver(this.mScreenReceiver, intentFilter);
            }
        } else if (handler != null) {
            this.mScreenReceiverRegistered = false;
            this.mBroadcastDispatcher.unregisterReceiver(this.mScreenReceiver);
            this.mSecondsHandler.removeCallbacks(this.mSecondTick);
            this.mSecondsHandler = null;
            this.mTicker.run();
        }
        refreshWidth();
        if (!(getRootView() instanceof StatusBarWindowView) || getDisplay() == null || (statusBarWindowController = (StatusBarWindowController) ((StatusBarWindowControllerStore) Dependency.sDependency.getDependencyInner(StatusBarWindowControllerStore.class)).forDisplay(getDisplay().getDisplayId())) == null) {
            return;
        }
        ((StatusBarWindowControllerImpl) statusBarWindowController).setFrameRatePowerSavingsBalanced(!this.mShowSeconds);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.Clock$1, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass1 implements UserTracker.Callback {
        public /* synthetic */ Clock this$0;

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
            super.onBeforeUserSwitching(i, runnable);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
            super.onProfilesChanged(list);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public final void onUserChanged(int i, Context context) {
            Clock clock = this.this$0;
            clock.mCurrentUserId = i;
            LogUtil.i(LogUtil.TAG, "Clock", "mCurrentUserId: " + clock.mCurrentUserId + ", is24: " + DateFormat.is24HourFormat(clock.getContext(), clock.mCurrentUserId));
            clock.updateClock();
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
            super.onUserChanging(i, context);
        }

        @Override // com.android.systemui.settings.UserTracker.Callback
        public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
            super.onUserChanging(i, context, runnable);
        }
    }

    public Clock(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
