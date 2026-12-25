package com.oplus.systemui.shared.clocks;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.ContentObserver;
import android.graphics.Typeface;
import android.os.Handler;
import android.provider.Settings;
import android.text.TextUtils;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextClock;
import android.widget.TextView;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.statusbar.OlockStateUtil$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.settings.proxy.KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clock.LunarHelper;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplus.systemui.keyguard.data.personalise.observer.LunarSwitchObserver;
import com.oplus.systemui.keyguard.wallpaper.ShadowController;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.observer.ObserverDispatcher;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Calendar;
import java.util.Locale;
import kotlin.jvm.internal.DefaultConstructorMarker;
import oplus.content.res.OplusFontUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class RedHorizontalSingleClockView extends LinearLayout implements ConfigurationController.ConfigurationListener {
    private static final String CLOCK_SYMBOL_STR = ":";
    public static final Companion Companion = new Companion();
    private static final String KEY_IS_SHOW_LUNAR_CALENDAR = "key_is_show_lunar_calendar";
    private static final String TAG = "OnePHorizontalClockView";
    public boolean canShowLunarCalendar;
    private RelativeLayout clockRelativeLayout;
    private String formatRule;
    public boolean isShowLunarCalendarSwitchOpen;
    private String lastLocale;
    private LogBuffer logBuffer;
    private final ContentObserver showLunarObserver;
    private String symbol;
    private TextView tvColon;
    private TextView tvDate;
    private TextView tvExtraContent;
    private TextView tvExtraContentBig;
    private RedTextClock tvHour;
    private TextClock tvMinute;
    private TextClock tvWeek;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public RedHorizontalSingleClockView(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.symbol = ":";
        this.formatRule = ((LinearLayout) this).mContext.getResources().getString(R.string.clock_red_chinese_date_format);
        final Handler handler = new Handler();
        this.showLunarObserver = new ContentObserver(handler) { // from class: com.oplus.systemui.shared.clocks.RedHorizontalSingleClockView$showLunarObserver$1
            @Override // android.database.ContentObserver
            public final void onChange(boolean z) throws NumberFormatException {
                super.onChange(z);
                RedHorizontalSingleClockView redHorizontalSingleClockView = this.this$0;
                redHorizontalSingleClockView.isShowLunarCalendarSwitchOpen = TextUtils.equals("true", Settings.System.getStringForUser(((LinearLayout) redHorizontalSingleClockView).mContext.getContentResolver(), LunarSwitchObserver.KEY_IS_SHOW_LUNAR_CALENDAR, -2));
                RedHorizontalSingleClockView redHorizontalSingleClockView2 = this.this$0;
                if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                    OplusLockIconView$$ExternalSyntheticOutline0.m("mShowLunarObserver onChange:", "OnePHorizontalClockView-->", "SystemUi--Keyguard", redHorizontalSingleClockView2.isShowLunarCalendarSwitchOpen);
                }
                this.this$0.refreshDate();
            }
        };
        Context context2 = ((LinearLayout) this).mContext;
        Context contextCreateConfigurationContext = context2.createConfigurationContext(context2.getResources().getConfiguration());
        ((LinearLayout) this).mContext = contextCreateConfigurationContext;
        this.lastLocale = contextCreateConfigurationContext.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags();
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws NumberFormatException {
        super.onAttachedToWindow();
        setTextFont$1();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().addCallback(this);
        ObserverDispatcher.getInstance().registerObserver(Settings.System.getUriFor("key_is_show_lunar_calendar"), this.showLunarObserver, -1);
        updateSwitchParametersState();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) throws Resources.NotFoundException, NumberFormatException {
        String languageTags = configuration.getLocales().toLanguageTags();
        KeyguardSettingBackupRestoreProxy$$ExternalSyntheticOutline0.m("mLastLocale = ", this.lastLocale, ",newLocale = ", languageTags, TAG);
        LunarHelper.Companion.getInstance(((LinearLayout) this).mContext).getClass();
        this.canShowLunarCalendar = LunarHelper.canShowLunarCalendar();
        String str = this.lastLocale;
        if (str == null || languageTags.charAt(0) != str.charAt(0)) {
            this.lastLocale = languageTags;
            setDateFormat();
            updateClockRelativeLayoutMargin();
            updateClockTextSize();
            KeyguardUtils.Companion.getKeyguardUtils(((LinearLayout) this).mContext).updateClockColonSymbol();
            updateSymbol$1();
        }
        setTextFont$1();
        refresh();
        FeatureOption.INSTANCE.getClass();
        int dimensionPixelSize = FeatureOption.isTablet() ? getResources().getDimensionPixelSize(R.dimen.single_clock_padding_start) : getResources().getDimensionPixelSize(R.dimen.red_horizontal_single_clock_margin_start);
        setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().removeCallback(this);
        ObserverDispatcher.getInstance().unregisterObserver(this.showLunarObserver);
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.tvWeek = (TextClock) findViewById(R.id.tv_week);
        this.tvHour = (RedTextClock) findViewById(R.id.tv_hour);
        this.tvColon = (TextView) findViewById(R.id.tv_colon);
        this.tvMinute = (TextClock) findViewById(R.id.tv_minute);
        this.tvDate = (TextView) findViewById(R.id.tv_date);
        this.tvExtraContent = (TextView) findViewById(R.id.tv_extra_content);
        this.tvExtraContentBig = (TextView) findViewById(R.id.tv_extra_content_big);
        this.clockRelativeLayout = (RelativeLayout) findViewById(R.id.rl_clock);
        RedTextClock redTextClock = this.tvHour;
        if (redTextClock != null) {
            redTextClock.setFormat12Hour(((LinearLayout) this).mContext.getResources().getString(R.string.clock_red_12hour_format));
        }
        RedTextClock redTextClock2 = this.tvHour;
        if (redTextClock2 != null) {
            redTextClock2.setFormat24Hour(((LinearLayout) this).mContext.getResources().getString(R.string.clock_red_24hour_format));
        }
        setDateFormat();
        this.lastLocale = ((LinearLayout) this).mContext.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags();
        ShadowController.INSTANCE.setShadowLayer(this.tvWeek, this.tvHour, this.tvColon, this.tvMinute, this.tvDate, this.tvExtraContent);
        setTextFont$1();
        RedTextClock redTextClock3 = this.tvHour;
        if (redTextClock3 != null) {
            redTextClock3.setShowCurrentUserTime(true);
        }
        TextView textView = this.tvDate;
        if (textView != null) {
            textView.setFontVariationSettings(KeyguardUtils.FONT_VARIATION_CLOCK_HOUR_WGHT_VALUE);
        }
        TextView textView2 = this.tvExtraContent;
        if (textView2 != null) {
            textView2.setFontVariationSettings(KeyguardUtils.FONT_VARIATION_CLOCK_HOUR_WGHT_VALUE);
        }
        FeatureOption.INSTANCE.getClass();
        int dimensionPixelSize = FeatureOption.isTablet() ? getResources().getDimensionPixelSize(R.dimen.single_clock_padding_start) : getResources().getDimensionPixelSize(R.dimen.red_horizontal_single_clock_margin_start);
        setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        updateClockRelativeLayoutMargin();
        updateClockTextSize();
        updateSymbol$1();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onMovedToDisplay(int i, Configuration configuration) {
        super.onMovedToDisplay(i, configuration);
    }

    public final void refresh() throws NumberFormatException {
        TextClock textClock = this.tvWeek;
        if (textClock != null) {
            textClock.refreshTime();
        }
        RedTextClock redTextClock = this.tvHour;
        if (redTextClock != null) {
            redTextClock.onTimeChanged();
            redTextClock.invalidate();
        }
        TextClock textClock2 = this.tvMinute;
        if (textClock2 != null) {
            textClock2.refreshTime();
        }
        refreshDate();
    }

    public final void refreshDate() throws NumberFormatException {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        CharSequence charSequence = DateFormat.format(this.formatRule, calendar);
        if (!this.isShowLunarCalendarSwitchOpen || !this.canShowLunarCalendar) {
            TextView textView = this.tvDate;
            if (textView != null) {
                textView.setText(charSequence);
                return;
            }
            return;
        }
        String dateToString = LunarHelper.Companion.getInstance(((LinearLayout) this).mContext).getDateToString(System.currentTimeMillis());
        StringBuilder sb = new StringBuilder(charSequence);
        sb.append(" ");
        sb.append(dateToString);
        TextView textView2 = this.tvDate;
        if (textView2 != null) {
            textView2.setText(sb);
        }
    }

    public final void setDateFormat() {
        if (WeatherInfoParseHelper.Companion.isZh(getContext().getApplicationContext())) {
            this.formatRule = ((LinearLayout) this).mContext.getResources().getString(R.string.clock_red_chinese_date_format);
        } else {
            this.formatRule = DateFormat.getBestDateTimePattern(Locale.getDefault(), ((LinearLayout) this).mContext.getResources().getString(R.string.clock_red_date_format));
        }
    }

    public final void setLogBuffer(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void setTextColor(int i) {
        TextClock textClock = this.tvWeek;
        if (textClock != null) {
            textClock.setTextColor(i);
        }
        RedTextClock redTextClock = this.tvHour;
        if (redTextClock != null) {
            redTextClock.setTextColor(i);
        }
        TextView textView = this.tvColon;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextClock textClock2 = this.tvMinute;
        if (textClock2 != null) {
            textClock2.setTextColor(i);
        }
        TextView textView2 = this.tvDate;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
        TextView textView3 = this.tvExtraContent;
        if (textView3 != null) {
            textView3.setTextColor(i);
        }
        TextView textView4 = this.tvExtraContentBig;
        if (textView4 != null) {
            textView4.setTextColor(i);
        }
        ShadowController.INSTANCE.setShadowLayer(this.tvWeek, this.tvHour, this.tvColon, this.tvMinute, this.tvDate, this.tvExtraContent);
    }

    public final void setTextFont$1() {
        SystemTypefaceHelper.Companion companion = SystemTypefaceHelper.Companion;
        companion.getInstance(getContext()).getClass();
        boolean z = OplusFontUtils.isFlipFontUsed;
        boolean z2 = !z;
        Typeface clockTypeface = !z ? companion.getInstance(getContext()).getClockTypeface() : Typeface.DEFAULT;
        KgdLogUtil.i(TAG, "setTextFont defaultTypeface: " + z2 + ", typeface: " + clockTypeface);
        TextClock textClock = this.tvWeek;
        if (textClock != null) {
            textClock.setTypeface(clockTypeface);
        }
        RedTextClock redTextClock = this.tvHour;
        if (redTextClock != null) {
            redTextClock.setTypeface(clockTypeface);
        }
        TextView textView = this.tvColon;
        if (textView != null) {
            textView.setTypeface(clockTypeface);
        }
        TextClock textClock2 = this.tvMinute;
        if (textClock2 != null) {
            textClock2.setTypeface(clockTypeface);
        }
        TextView textView2 = this.tvDate;
        if (textView2 != null) {
            textView2.setTypeface(clockTypeface);
        }
        TextView textView3 = this.tvExtraContent;
        if (textView3 != null) {
            textView3.setTypeface(clockTypeface);
        }
    }

    public final void updateClockRelativeLayoutMargin() throws Resources.NotFoundException {
        RelativeLayout relativeLayout = this.clockRelativeLayout;
        ViewGroup.LayoutParams layoutParams = relativeLayout != null ? relativeLayout.getLayoutParams() : null;
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            int dimensionPixelSize = ((LinearLayout) this).mContext.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.red_horizontal_single_clock_time_container_margin);
            marginLayoutParams.setMargins(0, dimensionPixelSize, 0, dimensionPixelSize);
            RelativeLayout relativeLayout2 = this.clockRelativeLayout;
            if (relativeLayout2 != null) {
                relativeLayout2.setLayoutParams(marginLayoutParams);
            }
        }
    }

    public final void updateClockTextSize() {
        RedTextClock redTextClock = this.tvHour;
        if (redTextClock != null) {
            redTextClock.setTextSize(0, ((LinearLayout) this).mContext.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.red_horizontal_single_clock_hour_size));
        }
        TextView textView = this.tvColon;
        if (textView != null) {
            textView.setTextSize(0, ((LinearLayout) this).mContext.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.red_horizontal_single_clock_colon_size));
        }
        TextClock textClock = this.tvMinute;
        if (textClock != null) {
            textClock.setTextSize(0, ((LinearLayout) this).mContext.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.red_horizontal_single_clock_minute_size));
        }
    }

    public final void updateSwitchParametersState() throws NumberFormatException {
        this.isShowLunarCalendarSwitchOpen = TextUtils.equals("true", Settings.System.getStringForUser(((LinearLayout) this).mContext.getContentResolver(), "key_is_show_lunar_calendar", -2));
        LunarHelper.Companion.getInstance(((LinearLayout) this).mContext).getClass();
        boolean zCanShowLunarCalendar = LunarHelper.canShowLunarCalendar();
        this.canShowLunarCalendar = zCanShowLunarCalendar;
        OlockStateUtil$$ExternalSyntheticOutline0.m("updateSwitchParametersState isShowLunarCalendarSwitchOpen =", ", canShowLunarCalendar=", TAG, this.isShowLunarCalendarSwitchOpen, zCanShowLunarCalendar);
        refreshDate();
    }

    public final void updateSymbol$1() {
        String clockColonSymbol = KeyguardUtils.Companion.getKeyguardUtils(((LinearLayout) this).mContext).getClockColonSymbol();
        if (!TextUtils.equals(this.symbol, clockColonSymbol)) {
            this.symbol = clockColonSymbol;
            TextView textView = this.tvColon;
            if (textView != null) {
                textView.setText(clockColonSymbol);
            }
        }
        TextView textView2 = this.tvColon;
        if (textView2 != null) {
            textView2.setPadding(0, ((LinearLayout) this).mContext.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.red_single_clock_symbol_padding_top), 0, 0);
        }
    }

    public RedHorizontalSingleClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public RedHorizontalSingleClockView(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ RedHorizontalSingleClockView(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public RedHorizontalSingleClockView(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
