package com.oplus.systemui.shared.clocks;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.OplusBaseConfigurationAddon;
import android.content.res.Resources;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.R;
import com.android.systemui.application.impl.SystemUIApplicationImpl$$ExternalSyntheticOutline0;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.plugins.statusbar.StatusBarStateController;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clock.ClockSwitchHelper;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplus.systemui.keyguard.wallpaper.ShadowController;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.typeface.SystemTypefaceHelper;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.utils.DeviceUtil;
import com.oplusos.systemui.navigationbar.devicestate.DeviceStateController;
import java.lang.invoke.VarHandle;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import oplus.content.res.OplusFontUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualClockView extends RelativeLayout implements ConfigurationController.ConfigurationListener {
    private static final String CLOCK_SYMBOL_STR = ":";
    public static final Companion Companion = new Companion();
    private static final String TAG = "DualClockView";
    private TextView chargingView;
    public int clockMode;
    private TextView dualClockLocatedSymbol;
    private LinearLayout dualClockLocatedTimeContainer;
    private TextView dualClockResidentSymbol;
    private LinearLayout dualClockResidentTimeContainer;
    public int lastFont;
    public boolean lastLandLockEnable;
    private String lastLocale;
    private RelativeLayout locatedArea;
    private TextView locatedCity;
    private TextView locatedDate;
    private TextView locatedTimeAmpm;
    private TextView locatedTimeHour;
    private WeatherInfoParseHelper.TimeInfo locatedTimeInfo;
    private TextView locatedTimeMinute;
    private WeatherInfoParseHelper.WeatherInfo locatedWeatherInfo;
    private LogBuffer logBuffer;
    private final String mLastFontVariation;
    private final StatusBarStateController.StateListener mStateListener;
    public int orientation;
    private RelativeLayout residentArea;
    private TextView residentCity;
    private TextView residentDate;
    private TextView residentTimeAmpm;
    private TextView residentTimeHour;
    private WeatherInfoParseHelper.TimeInfo residentTimeInfo;
    private TextView residentTimeMinute;
    private WeatherInfoParseHelper.WeatherInfo residentWeatherInfo;
    public int smallestScreenWidthDp;
    private final StatusBarStateController statusBarStateController;
    private String symbol;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DualClockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.symbol = ":";
        DualClockView$mStateListener$1 dualClockView$mStateListener$1 = new DualClockView$mStateListener$1();
        dualClockView$mStateListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mStateListener = dualClockView$mStateListener$1;
        Context contextCreateConfigurationContext = ((RelativeLayout) this).mContext.createConfigurationContext(((RelativeLayout) this).mContext.getResources().getConfiguration());
        ((RelativeLayout) this).mContext = contextCreateConfigurationContext;
        this.clockMode = contextCreateConfigurationContext.getApplicationContext().getResources().getInteger(R.integer.keyguard_clock_mode);
        this.lastLocale = ((RelativeLayout) this).mContext.getApplicationContext().getResources().getConfiguration().getLocales().toLanguageTags();
        this.lastFont = OplusBaseConfigurationAddon.getFlipFont(getResources().getConfiguration());
        this.statusBarStateController = (StatusBarStateController) Dependency.sDependency.getDependencyInner(StatusBarStateController.class);
        this.orientation = ((RelativeLayout) this).mContext.getApplicationContext().getResources().getConfiguration().orientation;
    }

    public final LogBuffer getLogBuffer() {
        return this.logBuffer;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() throws Resources.NotFoundException {
        super.onAttachedToWindow();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DualClockView-->onAttachedToWindow");
        }
        DualClockView$updateLocatedTime$1 dualClockView$updateLocatedTime$1 = new DualClockView$updateLocatedTime$1(0);
        dualClockView$updateLocatedTime$1.this$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(dualClockView$updateLocatedTime$1);
        DualClockView$updateLocatedTime$1 dualClockView$updateLocatedTime$12 = new DualClockView$updateLocatedTime$1(1);
        dualClockView$updateLocatedTime$12.this$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(dualClockView$updateLocatedTime$12);
        updateKeyguardLandClock(false);
        boolean zShouldShowLandClockForDualClock = ClockSwitchHelper.Companion.getInstance(((RelativeLayout) this).mContext).shouldShowLandClockForDualClock();
        int i = this.clockMode;
        if (zShouldShowLandClockForDualClock || i == 1) {
            setMinuteViewMargin(0);
        } else {
            setMinuteViewMargin(((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.clock_port_minute_offset));
        }
        Context context = ((RelativeLayout) this).mContext;
        if (zShouldShowLandClockForDualClock) {
            setDateViewMargin(context.getResources().getDimensionPixelSize(R.dimen.dual_clock_date_text_margin_top_horizontal));
        } else {
            setDateViewMargin(context.getResources().getDimensionPixelSize(R.dimen.dual_clock_date_text_margin_top));
        }
        this.statusBarStateController.addCallback(this.mStateListener);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().addCallback(this);
        setTextFont();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onConfigChanged(Configuration configuration) throws Resources.NotFoundException {
        boolean z;
        FeatureOption.INSTANCE.getClass();
        boolean z2 = false;
        if (FeatureOption.isFoldDevice() && !FeatureOption.isFoldRemapDisabled()) {
            int i = this.smallestScreenWidthDp;
            int i2 = configuration.smallestScreenWidthDp;
            if (i != i2) {
                this.smallestScreenWidthDp = i2;
                z = true;
            } else {
                z = false;
            }
            int i3 = this.orientation;
            int i4 = configuration.orientation;
            if (i3 != i4) {
                this.orientation = i4;
                z = true;
            }
            if (z) {
                ((RelativeLayout) this).mContext = ((RelativeLayout) this).mContext.createConfigurationContext(configuration);
                updateKeyguardLandClock(true);
            }
        }
        int flipFont = OplusBaseConfigurationAddon.getFlipFont(configuration);
        String languageTags = configuration.getLocales().toLanguageTags();
        new Paint().getFontVariationSettings();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("mLastFont = ", this.lastFont, flipFont, " newFont = ", "DualClockView-->"));
        }
        if (flipFont != this.lastFont) {
            this.lastFont = flipFont;
            z2 = true;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("mLastLocale = ", this.lastLocale, " newLocale = ", languageTags, "DualClockView-->"));
        }
        if (!Intrinsics.areEqual(languageTags, this.lastLocale)) {
            this.lastLocale = languageTags;
            Context contextCreateConfigurationContext = ((RelativeLayout) this).mContext.createConfigurationContext(configuration);
            ((RelativeLayout) this).mContext = contextCreateConfigurationContext;
            KeyguardUtils.Companion.getKeyguardUtils(contextCreateConfigurationContext).updateClockColonSymbol();
            updateSymbol();
            z2 = true;
        }
        setTextFont();
        int integer = ((RelativeLayout) this).mContext.getApplicationContext().getResources().getInteger(R.integer.keyguard_clock_mode);
        if (this.clockMode != integer) {
            this.clockMode = integer;
            z2 = true;
        }
        if (z2) {
            refresh(true);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DualClockView-->onDetachedFromWindow");
        }
        this.statusBarStateController.removeCallback(this.mStateListener);
        ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getConfigurationController().removeCallback(this);
    }

    @Override // android.view.View
    public final void onFinishInflate() throws Resources.NotFoundException {
        super.onFinishInflate();
        this.residentArea = (RelativeLayout) findViewById(R.id.dual_clock_resident_layer);
        this.dualClockLocatedTimeContainer = (LinearLayout) findViewById(R.id.dual_clock_located_time_container);
        this.dualClockResidentTimeContainer = (LinearLayout) findViewById(R.id.dual_clock_resident_time_container);
        this.dualClockLocatedSymbol = (TextView) findViewById(R.id.dual_clock_located_time_symbol);
        this.dualClockResidentSymbol = (TextView) findViewById(R.id.dual_clock_resident_time_symbol);
        this.residentCity = (TextView) findViewById(R.id.dual_clock_resident_city);
        this.residentTimeHour = (TextView) findViewById(R.id.dual_clock_resident_time_hour_txt);
        this.residentTimeMinute = (TextView) findViewById(R.id.dual_clock_resident_time_minutes_txt);
        this.residentTimeAmpm = (TextView) findViewById(R.id.dual_clock_resident_time_ampm_txt);
        this.residentDate = (TextView) findViewById(R.id.dual_date_resident);
        this.locatedArea = (RelativeLayout) findViewById(R.id.dual_clock_located_layer);
        this.locatedCity = (TextView) findViewById(R.id.dual_clock_located_city);
        this.locatedTimeHour = (TextView) findViewById(R.id.dual_clock_located_time_hour_txt);
        this.locatedTimeMinute = (TextView) findViewById(R.id.dual_clock_located_time_minutes_txt);
        this.locatedTimeAmpm = (TextView) findViewById(R.id.dual_clock_located_time_ampm_txt);
        this.locatedDate = (TextView) findViewById(R.id.dual_date_located);
        this.chargingView = (TextView) findViewById(R.id.dual_clock_charging);
        setTextColor(((RelativeLayout) this).mContext.getApplicationContext().getResources().getColor(R.color.clock_text_color));
        updateSymbol();
        setClockPadding();
        setTextFont();
    }

    @Override // com.android.systemui.statusbar.policy.ConfigurationController.ConfigurationListener
    public void onMovedToDisplay(int i, Configuration configuration) {
        super.onMovedToDisplay(i, configuration);
    }

    public final void refresh(boolean z) throws Resources.NotFoundException {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "DualClockView-->refresh date and time");
        }
        DualClockView$updateLocatedTime$1 dualClockView$updateLocatedTime$1 = new DualClockView$updateLocatedTime$1(0);
        dualClockView$updateLocatedTime$1.this$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(dualClockView$updateLocatedTime$1);
        DualClockView$updateLocatedTime$1 dualClockView$updateLocatedTime$12 = new DualClockView$updateLocatedTime$1(1);
        dualClockView$updateLocatedTime$12.this$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(dualClockView$updateLocatedTime$12);
        updateKeyguardLandClock(z);
    }

    public final void setClockPadding() throws Resources.NotFoundException {
        if (DeviceStateController.getInstance().isOpenOrHalfOpen() && DeviceUtil.shouldUseLargeFoldConfig(((RelativeLayout) this).mContext.getResources())) {
            int dimensionPixelSize = ((KeyguardUtils.Companion.getKeyguardUtils(((RelativeLayout) this).mContext).getRealScreenSize()[0] - (((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.notification_panel_width) - (((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.notification_side_paddings) * 2))) / 2) - ((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.status_view_margin_horizontal);
            setPaddingRelative(dimensionPixelSize, 0, dimensionPixelSize, 0);
        } else if (KeyguardUtils.Companion.isSimpleMode(((RelativeLayout) this).mContext)) {
            setPadding(DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_view_simple_padding_start), 0, getContext().getResources().getDimensionPixelSize(R.dimen.dual_clock_view_simple_padding_start), 0);
        } else {
            int dimensionPixelSize2 = ((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.dual_clock_view_padding_start);
            setPaddingRelative(dimensionPixelSize2, 0, dimensionPixelSize2, 0);
        }
    }

    public final void setDateViewMargin(int i) {
        TextView textView = this.residentDate;
        if (textView != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) textView.getLayoutParams();
            marginLayoutParams.setMargins(0, i, 0, 0);
            TextView textView2 = this.residentDate;
            if (textView2 != null) {
                textView2.setLayoutParams(marginLayoutParams);
            }
        }
        TextView textView3 = this.locatedDate;
        if (textView3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) textView3.getLayoutParams();
            marginLayoutParams2.setMargins(0, i, 0, 0);
            TextView textView4 = this.locatedDate;
            if (textView4 != null) {
                textView4.setLayoutParams(marginLayoutParams2);
            }
        }
    }

    public final void setLogBuffer(LogBuffer logBuffer) {
        this.logBuffer = logBuffer;
    }

    public final void setMinuteViewMargin(int i) {
        TextView textView = this.residentTimeMinute;
        if (textView != null) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) textView.getLayoutParams();
            layoutParams.setMargins(0, i, 0, 0);
            TextView textView2 = this.residentTimeMinute;
            if (textView2 != null) {
                textView2.setLayoutParams(layoutParams);
            }
        }
        TextView textView3 = this.locatedTimeMinute;
        if (textView3 != null) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) textView3.getLayoutParams();
            layoutParams2.setMargins(0, i, 0, 0);
            TextView textView4 = this.locatedTimeMinute;
            if (textView4 != null) {
                textView4.setLayoutParams(layoutParams2);
            }
        }
    }

    public final void setTextColor(int i) {
        TextView textView = this.residentCity;
        if (textView != null) {
            textView.setTextColor(i);
        }
        TextView textView2 = this.residentTimeHour;
        if (textView2 != null) {
            textView2.setTextColor(i);
        }
        TextView textView3 = this.residentTimeMinute;
        if (textView3 != null) {
            textView3.setTextColor(i);
        }
        TextView textView4 = this.residentTimeAmpm;
        if (textView4 != null) {
            textView4.setTextColor(i);
        }
        TextView textView5 = this.residentDate;
        if (textView5 != null) {
            textView5.setTextColor(i);
        }
        TextView textView6 = this.locatedCity;
        if (textView6 != null) {
            textView6.setTextColor(i);
        }
        TextView textView7 = this.locatedTimeHour;
        if (textView7 != null) {
            textView7.setTextColor(i);
        }
        TextView textView8 = this.locatedTimeMinute;
        if (textView8 != null) {
            textView8.setTextColor(i);
        }
        TextView textView9 = this.locatedTimeAmpm;
        if (textView9 != null) {
            textView9.setTextColor(i);
        }
        TextView textView10 = this.locatedDate;
        if (textView10 != null) {
            textView10.setTextColor(i);
        }
        TextView textView11 = this.chargingView;
        if (textView11 != null) {
            textView11.setTextColor(i);
        }
        TextView textView12 = this.dualClockLocatedSymbol;
        if (textView12 != null) {
            textView12.setTextColor(i);
        }
        TextView textView13 = this.dualClockResidentSymbol;
        if (textView13 != null) {
            textView13.setTextColor(i);
        }
        ShadowController.INSTANCE.setShadowLayer(this.residentCity, this.residentTimeHour, this.residentTimeMinute, this.residentTimeAmpm, this.residentDate, this.dualClockResidentSymbol, this.locatedCity, this.locatedTimeHour, this.locatedTimeMinute, this.locatedTimeAmpm, this.locatedDate, this.dualClockLocatedSymbol, this.chargingView);
    }

    public final void setTextFont() {
        SystemTypefaceHelper.Companion companion = SystemTypefaceHelper.Companion;
        companion.getInstance(((RelativeLayout) this).mContext).getClass();
        Typeface clockTypeface = !OplusFontUtils.isFlipFontUsed ? companion.getInstance(((RelativeLayout) this).mContext).getClockTypeface() : Typeface.DEFAULT;
        TextView textView = this.locatedTimeHour;
        if (textView != null) {
            textView.setTypeface(clockTypeface);
        }
        TextView textView2 = this.locatedTimeMinute;
        if (textView2 != null) {
            textView2.setTypeface(clockTypeface);
        }
        TextView textView3 = this.residentTimeHour;
        if (textView3 != null) {
            textView3.setTypeface(clockTypeface);
        }
        TextView textView4 = this.residentTimeMinute;
        if (textView4 != null) {
            textView4.setTypeface(clockTypeface);
        }
        TextView textView5 = this.dualClockLocatedSymbol;
        if (textView5 != null) {
            textView5.setTypeface(clockTypeface);
        }
        TextView textView6 = this.dualClockResidentSymbol;
        if (textView6 != null) {
            textView6.setTypeface(clockTypeface);
        }
        TextView textView7 = this.locatedCity;
        if (textView7 != null) {
            textView7.setTypeface(clockTypeface);
        }
        TextView textView8 = this.residentCity;
        if (textView8 != null) {
            textView8.setTypeface(clockTypeface);
        }
        TextView textView9 = this.locatedDate;
        if (textView9 != null) {
            textView9.setTypeface(clockTypeface);
        }
        TextView textView10 = this.residentDate;
        if (textView10 != null) {
            textView10.setTypeface(clockTypeface);
        }
    }

    public final void setTimeContainerViewMargin(int i) {
        LinearLayout linearLayout = this.dualClockResidentTimeContainer;
        if (linearLayout != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) linearLayout.getLayoutParams();
            marginLayoutParams.setMargins(0, i, 0, 0);
            LinearLayout linearLayout2 = this.dualClockResidentTimeContainer;
            if (linearLayout2 != null) {
                linearLayout2.setLayoutParams(marginLayoutParams);
            }
        }
        LinearLayout linearLayout3 = this.dualClockLocatedTimeContainer;
        if (linearLayout3 != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) linearLayout3.getLayoutParams();
            marginLayoutParams2.setMargins(0, i, 0, 0);
            LinearLayout linearLayout4 = this.dualClockLocatedTimeContainer;
            if (linearLayout4 != null) {
                linearLayout4.setLayoutParams(marginLayoutParams2);
            }
        }
    }

    public final void updateKeyguardLandClock(boolean z) throws Resources.NotFoundException {
        boolean zShouldShowLandClockForDualClock = ClockSwitchHelper.Companion.getInstance(((RelativeLayout) this).mContext).shouldShowLandClockForDualClock();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            SystemUIApplicationImpl$$ExternalSyntheticOutline0.m("DualClockView-->", "SystemUi--Keyguard", TextFieldImplKt$$ExternalSyntheticOutline0.m("updateKeyguardLandClock, mLastLandLockEnable:", ", landClockEnable:", ", forceUpdate:", this.lastLandLockEnable, zShouldShowLandClockForDualClock), z);
        }
        if (this.lastLandLockEnable != zShouldShowLandClockForDualClock || z) {
            this.lastLandLockEnable = zShouldShowLandClockForDualClock;
            setClockPadding();
            LinearLayout linearLayout = this.dualClockLocatedTimeContainer;
            if (zShouldShowLandClockForDualClock) {
                if (linearLayout != null) {
                    linearLayout.setOrientation(0);
                }
                LinearLayout linearLayout2 = this.dualClockResidentTimeContainer;
                if (linearLayout2 != null) {
                    linearLayout2.setOrientation(0);
                }
                TextView textView = this.dualClockLocatedSymbol;
                if (textView != null) {
                    textView.setVisibility(0);
                }
                TextView textView2 = this.dualClockResidentSymbol;
                if (textView2 != null) {
                    textView2.setVisibility(0);
                }
                boolean zIsSimpleMode = KeyguardUtils.Companion.isSimpleMode(((RelativeLayout) this).mContext);
                TextView textView3 = this.residentTimeHour;
                if (zIsSimpleMode) {
                    if (textView3 != null) {
                        textView3.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_simple_text_size));
                    }
                    TextView textView4 = this.residentTimeMinute;
                    if (textView4 != null) {
                        textView4.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_simple_text_size));
                    }
                    TextView textView5 = this.locatedTimeHour;
                    if (textView5 != null) {
                        textView5.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_simple_text_size));
                    }
                    TextView textView6 = this.locatedTimeMinute;
                    if (textView6 != null) {
                        textView6.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_simple_text_size));
                    }
                    TextView textView7 = this.dualClockLocatedSymbol;
                    if (textView7 != null) {
                        textView7.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_simple_text_size));
                    }
                    TextView textView8 = this.dualClockResidentSymbol;
                    if (textView8 != null) {
                        textView8.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_simple_text_size));
                    }
                    TextView textView9 = this.locatedCity;
                    if (textView9 != null) {
                        textView9.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_city_txt_size_land));
                    }
                    TextView textView10 = this.residentCity;
                    if (textView10 != null) {
                        textView10.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_city_txt_size_land));
                    }
                } else {
                    if (textView3 != null) {
                        textView3.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_text_size));
                    }
                    TextView textView11 = this.residentTimeMinute;
                    if (textView11 != null) {
                        textView11.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_text_size));
                    }
                    TextView textView12 = this.locatedTimeHour;
                    if (textView12 != null) {
                        textView12.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_text_size));
                    }
                    TextView textView13 = this.locatedTimeMinute;
                    if (textView13 != null) {
                        textView13.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_text_size));
                    }
                    TextView textView14 = this.dualClockLocatedSymbol;
                    if (textView14 != null) {
                        textView14.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_text_size));
                    }
                    TextView textView15 = this.dualClockResidentSymbol;
                    if (textView15 != null) {
                        textView15.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.clock_horizontal_dual_time_text_size));
                    }
                    TextView textView16 = this.locatedCity;
                    if (textView16 != null) {
                        textView16.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_city_txt_size_land));
                    }
                    TextView textView17 = this.residentCity;
                    if (textView17 != null) {
                        textView17.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_city_txt_size_land));
                    }
                }
            } else {
                if (linearLayout != null) {
                    linearLayout.setOrientation(1);
                }
                LinearLayout linearLayout3 = this.dualClockResidentTimeContainer;
                if (linearLayout3 != null) {
                    linearLayout3.setOrientation(1);
                }
                TextView textView18 = this.dualClockLocatedSymbol;
                if (textView18 != null) {
                    textView18.setVisibility(8);
                }
                TextView textView19 = this.dualClockResidentSymbol;
                if (textView19 != null) {
                    textView19.setVisibility(8);
                }
                TextView textView20 = this.residentTimeHour;
                if (textView20 != null) {
                    textView20.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_time_text_size));
                }
                TextView textView21 = this.residentTimeMinute;
                if (textView21 != null) {
                    textView21.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_time_text_size));
                }
                TextView textView22 = this.locatedTimeHour;
                if (textView22 != null) {
                    textView22.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_time_text_size));
                }
                TextView textView23 = this.locatedTimeMinute;
                if (textView23 != null) {
                    textView23.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_time_text_size));
                }
                TextView textView24 = this.locatedCity;
                if (textView24 != null) {
                    textView24.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_city_txt_size));
                }
                TextView textView25 = this.residentCity;
                if (textView25 != null) {
                    textView25.setTextSize(0, DualClockView$$ExternalSyntheticOutline0.m(this, R.dimen.dual_clock_city_txt_size));
                }
            }
            TextView textView26 = this.residentTimeHour;
            if (zShouldShowLandClockForDualClock) {
                if (textView26 != null) {
                    textView26.setFontFeatureSettings("");
                }
                TextView textView27 = this.residentTimeMinute;
                if (textView27 != null) {
                    textView27.setFontFeatureSettings("");
                }
                TextView textView28 = this.locatedTimeHour;
                if (textView28 != null) {
                    textView28.setFontFeatureSettings("");
                }
                TextView textView29 = this.locatedTimeMinute;
                if (textView29 != null) {
                    textView29.setFontFeatureSettings("");
                }
            } else {
                if (textView26 != null) {
                    textView26.setFontFeatureSettings("tnum");
                }
                TextView textView30 = this.residentTimeMinute;
                if (textView30 != null) {
                    textView30.setFontFeatureSettings("tnum");
                }
                TextView textView31 = this.locatedTimeHour;
                if (textView31 != null) {
                    textView31.setFontFeatureSettings("tnum");
                }
                TextView textView32 = this.locatedTimeMinute;
                if (textView32 != null) {
                    textView32.setFontFeatureSettings("tnum");
                }
            }
            Context context = ((RelativeLayout) this).mContext;
            if (zShouldShowLandClockForDualClock) {
                setTimeContainerViewMargin(context.getResources().getDimensionPixelSize(R.dimen.clock_land_time_container_offset));
            } else {
                setTimeContainerViewMargin(context.getResources().getDimensionPixelSize(R.dimen.clock_port_time_container_offset));
            }
            int i = this.clockMode;
            if (zShouldShowLandClockForDualClock || i == 1) {
                setMinuteViewMargin(0);
            } else {
                setMinuteViewMargin(((RelativeLayout) this).mContext.getResources().getDimensionPixelSize(R.dimen.clock_port_minute_offset));
            }
            Context context2 = ((RelativeLayout) this).mContext;
            if (zShouldShowLandClockForDualClock) {
                setDateViewMargin(context2.getResources().getDimensionPixelSize(R.dimen.dual_clock_date_text_margin_top_horizontal));
            } else {
                setDateViewMargin(context2.getResources().getDimensionPixelSize(R.dimen.dual_clock_date_text_margin_top));
            }
            requestLayout();
        }
    }

    public final void updateSymbol() throws Resources.NotFoundException {
        if (ClockSwitchHelper.Companion.getInstance(((RelativeLayout) this).mContext).shouldShowLandClockForDualClock()) {
            String clockColonSymbol = KeyguardUtils.Companion.getKeyguardUtils(((RelativeLayout) this).mContext).getClockColonSymbol();
            if (!TextUtils.equals(this.symbol, clockColonSymbol)) {
                this.symbol = clockColonSymbol;
                this.dualClockLocatedSymbol.setText(clockColonSymbol);
                this.dualClockResidentSymbol.setText(clockColonSymbol);
            }
            int dimensionPixelSize = ((RelativeLayout) this).mContext.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.dual_clock_symbol_padding_top);
            TextView textView = this.dualClockLocatedSymbol;
            if (textView != null) {
                textView.setPadding(0, dimensionPixelSize, 0, 0);
            }
            TextView textView2 = this.dualClockResidentSymbol;
            if (textView2 != null) {
                textView2.setPadding(0, dimensionPixelSize, 0, 0);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public DualClockView(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }

    public /* synthetic */ DualClockView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }
}
