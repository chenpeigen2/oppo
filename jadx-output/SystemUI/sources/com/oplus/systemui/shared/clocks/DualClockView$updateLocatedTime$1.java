package com.oplus.systemui.shared.clocks;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.Log;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.android.settingslib.utils.ThreadUtils;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0;
import com.oplus.systemui.keyguard.clock.ClockSwitchHelper;
import com.oplus.systemui.keyguard.clock.ImageClockHelper;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DualClockView$updateLocatedTime$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ DualClockView this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.shared.clocks.DualClockView$updateLocatedTime$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ WeatherInfoParseHelper.WeatherInfo $finalLocatedWeatherInfo;
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ DualClockView this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            float f;
            CharSequence hour;
            String hour2;
            switch (this.$r8$classId) {
                case 0:
                    boolean zIs24HourFormat = DateFormat.is24HourFormat(((RelativeLayout) this.this$0).mContext, -2);
                    WeatherInfoParseHelper.WeatherInfo weatherInfo = this.$finalLocatedWeatherInfo;
                    String localCityName = weatherInfo != null ? weatherInfo.getLocalCityName() : null;
                    TextView textView = this.this$0.locatedCity;
                    if (textView != null) {
                        textView.setText(localCityName);
                    }
                    DualClockView dualClockView = this.this$0;
                    if (zIs24HourFormat) {
                        TextView textView2 = dualClockView.locatedTimeAmpm;
                        if (textView2 != null) {
                            textView2.setText((CharSequence) null);
                        }
                    } else {
                        TextView textView3 = dualClockView.locatedTimeAmpm;
                        if (textView3 != null) {
                            WeatherInfoParseHelper.TimeInfo timeInfo = this.this$0.locatedTimeInfo;
                            textView3.setText(timeInfo != null ? timeInfo.getAmpm() : null);
                        }
                    }
                    TextView textView4 = this.this$0.locatedTimeHour;
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) (textView4 != null ? textView4.getLayoutParams() : null);
                    TextView textView5 = this.this$0.locatedTimeMinute;
                    LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) (textView5 != null ? textView5.getLayoutParams() : null);
                    DualClockView dualClockView2 = this.this$0;
                    int i = dualClockView2.clockMode;
                    if (i == 0) {
                        TextView textView6 = dualClockView2.locatedTimeHour;
                        if (textView6 != null) {
                            textView6.setCompoundDrawables(null, null, null, null);
                        }
                        TextView textView7 = this.this$0.locatedTimeMinute;
                        if (textView7 != null) {
                            textView7.setCompoundDrawables(null, null, null, null);
                        }
                        TextView textView8 = this.this$0.locatedTimeHour;
                        if (textView8 != null) {
                            FlavorTwoFeatureOption.INSTANCE.getClass();
                            if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                                KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                                Context context = this.this$0.getContext();
                                WeatherInfoParseHelper.TimeInfo timeInfo2 = this.this$0.locatedTimeInfo;
                                if (timeInfo2 == null || (hour2 = timeInfo2.getHour()) == null) {
                                    hour2 = "";
                                }
                                hour = companion.getSpannedHourString(context, hour2);
                            } else {
                                WeatherInfoParseHelper.TimeInfo timeInfo3 = this.this$0.locatedTimeInfo;
                                hour = timeInfo3 != null ? timeInfo3.getHour() : null;
                            }
                            textView8.setText(hour);
                        }
                        TextView textView9 = this.this$0.locatedTimeMinute;
                        if (textView9 != null) {
                            WeatherInfoParseHelper.TimeInfo timeInfo4 = this.this$0.locatedTimeInfo;
                            textView9.setText(timeInfo4 != null ? timeInfo4.getMinute() : null);
                        }
                        layoutParams.height = -2;
                        layoutParams2.height = -2;
                    } else if (i == 1) {
                        f = ClockSwitchHelper.Companion.getInstance(((RelativeLayout) dualClockView2).mContext).shouldShowLandClockForDualClock() ? 0.78f : 0.0f;
                        ImageClockHelper.Companion companion2 = ImageClockHelper.Companion;
                        ImageClockHelper companion3 = companion2.getInstance(((RelativeLayout) this.this$0).mContext);
                        TextView textView10 = this.this$0.locatedTimeHour;
                        WeatherInfoParseHelper.TimeInfo timeInfo5 = this.this$0.locatedTimeInfo;
                        companion3.setTextImg(textView10, timeInfo5 != null ? timeInfo5.getHour() : null, f);
                        ImageClockHelper companion4 = companion2.getInstance(((RelativeLayout) this.this$0).mContext);
                        TextView textView11 = this.this$0.locatedTimeMinute;
                        WeatherInfoParseHelper.TimeInfo timeInfo6 = this.this$0.locatedTimeInfo;
                        companion4.setTextImg(textView11, timeInfo6 != null ? timeInfo6.getMinute() : null, f);
                        layoutParams.height = dimensionPixelSize;
                        layoutParams2.height = dimensionPixelSize;
                    }
                    TextView textView12 = this.this$0.locatedTimeHour;
                    if (textView12 != null) {
                        textView12.setLayoutParams(layoutParams);
                    }
                    TextView textView13 = this.this$0.locatedTimeMinute;
                    if (textView13 != null) {
                        textView13.setLayoutParams(layoutParams2);
                    }
                    TextView textView14 = this.this$0.locatedDate;
                    if (textView14 != null) {
                        WeatherInfoParseHelper.TimeInfo timeInfo7 = this.this$0.locatedTimeInfo;
                        textView14.setText(timeInfo7 != null ? timeInfo7.getDateInfo() : null);
                    }
                    LinearLayout linearLayout = this.this$0.dualClockLocatedTimeContainer;
                    if (linearLayout != null) {
                        WeatherInfoParseHelper.TimeInfo timeInfo8 = this.this$0.locatedTimeInfo;
                        linearLayout.setContentDescription(timeInfo8 != null ? timeInfo8.getTime() : null);
                    }
                    DualClockView dualClockView3 = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        WeatherInfoParseHelper.TimeInfo timeInfo9 = dualClockView3.locatedTimeInfo;
                        Log.d("SystemUi--Keyguard", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("updateLocatedTime, 24hfmt=", ", str=", timeInfo9 != null ? timeInfo9.getShortTime() : null, zIs24HourFormat, "DualClockView-->"));
                        break;
                    }
                    break;
                default:
                    boolean zIs24HourFormat2 = DateFormat.is24HourFormat(((RelativeLayout) this.this$0).mContext, -2);
                    WeatherInfoParseHelper.WeatherInfo weatherInfo2 = this.$finalLocatedWeatherInfo;
                    String localCityName2 = weatherInfo2 != null ? weatherInfo2.getLocalCityName() : null;
                    TextView textView15 = this.this$0.residentCity;
                    if (textView15 != null) {
                        textView15.setText(localCityName2);
                    }
                    DualClockView dualClockView4 = this.this$0;
                    if (zIs24HourFormat2) {
                        TextView textView16 = dualClockView4.residentTimeAmpm;
                        if (textView16 != null) {
                            textView16.setText((CharSequence) null);
                        }
                    } else {
                        TextView textView17 = dualClockView4.residentTimeAmpm;
                        if (textView17 != null) {
                            WeatherInfoParseHelper.TimeInfo timeInfo10 = this.this$0.residentTimeInfo;
                            textView17.setText(timeInfo10 != null ? timeInfo10.getAmpm() : null);
                        }
                    }
                    TextView textView18 = this.this$0.residentTimeHour;
                    LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) (textView18 != null ? textView18.getLayoutParams() : null);
                    TextView textView19 = this.this$0.residentTimeMinute;
                    LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) (textView19 != null ? textView19.getLayoutParams() : null);
                    DualClockView dualClockView5 = this.this$0;
                    int i2 = dualClockView5.clockMode;
                    if (i2 == 0) {
                        TextView textView20 = dualClockView5.residentTimeHour;
                        if (textView20 != null) {
                            textView20.setCompoundDrawables(null, null, null, null);
                        }
                        TextView textView21 = this.this$0.residentTimeMinute;
                        if (textView21 != null) {
                            textView21.setCompoundDrawables(null, null, null, null);
                        }
                        TextView textView22 = this.this$0.residentTimeHour;
                        if (textView22 != null) {
                            WeatherInfoParseHelper.TimeInfo timeInfo11 = this.this$0.residentTimeInfo;
                            textView22.setText(timeInfo11 != null ? timeInfo11.getHour() : null);
                        }
                        TextView textView23 = this.this$0.residentTimeMinute;
                        if (textView23 != null) {
                            WeatherInfoParseHelper.TimeInfo timeInfo12 = this.this$0.residentTimeInfo;
                            textView23.setText(timeInfo12 != null ? timeInfo12.getMinute() : null);
                        }
                        layoutParams3.height = -2;
                        layoutParams4.height = -2;
                    } else if (i2 == 1) {
                        f = ClockSwitchHelper.Companion.getInstance(((RelativeLayout) dualClockView5).mContext).shouldShowLandClockForDualClock() ? 0.78f : 0.0f;
                        ImageClockHelper.Companion companion5 = ImageClockHelper.Companion;
                        ImageClockHelper companion6 = companion5.getInstance(((RelativeLayout) this.this$0).mContext);
                        TextView textView24 = this.this$0.residentTimeHour;
                        WeatherInfoParseHelper.TimeInfo timeInfo13 = this.this$0.residentTimeInfo;
                        companion6.setTextImg(textView24, timeInfo13 != null ? timeInfo13.getHour() : null, f);
                        ImageClockHelper companion7 = companion5.getInstance(((RelativeLayout) this.this$0).mContext);
                        TextView textView25 = this.this$0.residentTimeMinute;
                        WeatherInfoParseHelper.TimeInfo timeInfo14 = this.this$0.residentTimeInfo;
                        companion7.setTextImg(textView25, timeInfo14 != null ? timeInfo14.getMinute() : null, f);
                        layoutParams3.height = dimensionPixelSize;
                        layoutParams4.height = dimensionPixelSize;
                    }
                    TextView textView26 = this.this$0.residentTimeHour;
                    if (textView26 != null) {
                        textView26.setLayoutParams(layoutParams3);
                    }
                    TextView textView27 = this.this$0.residentTimeMinute;
                    if (textView27 != null) {
                        textView27.setLayoutParams(layoutParams4);
                    }
                    TextView textView28 = this.this$0.residentDate;
                    if (textView28 != null) {
                        WeatherInfoParseHelper.TimeInfo timeInfo15 = this.this$0.residentTimeInfo;
                        textView28.setText(timeInfo15 != null ? timeInfo15.getDateInfo() : null);
                    }
                    LinearLayout linearLayout2 = this.this$0.dualClockResidentTimeContainer;
                    if (linearLayout2 != null) {
                        WeatherInfoParseHelper.TimeInfo timeInfo16 = this.this$0.residentTimeInfo;
                        linearLayout2.setContentDescription(timeInfo16 != null ? timeInfo16.getTime() : null);
                    }
                    DualClockView dualClockView6 = this.this$0;
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        WeatherInfoParseHelper.TimeInfo timeInfo17 = dualClockView6.residentTimeInfo;
                        Log.d("SystemUi--Keyguard", OplusKeyguardViewMediatorExImpl$$ExternalSyntheticOutline0.m("updateResidentTime, 24hfmt=", ", str=", timeInfo17 != null ? timeInfo17.getShortTime() : null, zIs24HourFormat2, "DualClockView-->"));
                        break;
                    }
                    break;
            }
        }
    }

    public /* synthetic */ DualClockView$updateLocatedTime$1(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String timeZone;
        switch (this.$r8$classId) {
            case 0:
                ClockSwitchHelper.Companion companion = ClockSwitchHelper.Companion;
                WeatherInfoParseHelper.WeatherInfo locatedWeatherInfo = companion.getInstance(((RelativeLayout) this.this$0).mContext).getLocatedWeatherInfo();
                DualClockView dualClockView = this.this$0;
                dualClockView.locatedWeatherInfo = companion.getInstance(((RelativeLayout) dualClockView).mContext).getLocatedWeatherInfoCache();
                if (locatedWeatherInfo == null) {
                    locatedWeatherInfo = this.this$0.locatedWeatherInfo == null ? new WeatherInfoParseHelper.WeatherInfo() : this.this$0.locatedWeatherInfo;
                }
                this.this$0.locatedTimeInfo = WeatherInfoParseHelper.Companion.getInstance().getLocalTimeInfo(((RelativeLayout) this.this$0).mContext);
                if (this.this$0.locatedTimeInfo != null) {
                    DualClockView dualClockView2 = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(0);
                    anonymousClass1.this$0 = dualClockView2;
                    anonymousClass1.$finalLocatedWeatherInfo = locatedWeatherInfo;
                    VarHandle.storeStoreFence();
                    ThreadUtils.postOnMainThread(anonymousClass1);
                    break;
                }
                break;
            default:
                ClockSwitchHelper.Companion companion2 = ClockSwitchHelper.Companion;
                WeatherInfoParseHelper.WeatherInfo residentWeatherInfo = companion2.getInstance(((RelativeLayout) this.this$0).mContext).getResidentWeatherInfo();
                DualClockView dualClockView3 = this.this$0;
                dualClockView3.residentWeatherInfo = companion2.getInstance(((RelativeLayout) dualClockView3).mContext).getResidentWeatherInfoCache();
                if (residentWeatherInfo == null) {
                    residentWeatherInfo = this.this$0.residentWeatherInfo == null ? new WeatherInfoParseHelper.WeatherInfo() : this.this$0.residentWeatherInfo;
                }
                DualClockView dualClockView4 = this.this$0;
                WeatherInfoParseHelper companion3 = WeatherInfoParseHelper.Companion.getInstance();
                Context context = ((RelativeLayout) this.this$0).mContext;
                if (residentWeatherInfo == null || (timeZone = residentWeatherInfo.getTimeZone()) == null) {
                    timeZone = "0.0";
                }
                dualClockView4.residentTimeInfo = companion3.getResidentTimeInfo(context, timeZone);
                if (this.this$0.residentTimeInfo != null) {
                    DualClockView dualClockView5 = this.this$0;
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
                    anonymousClass12.this$0 = dualClockView5;
                    anonymousClass12.$finalLocatedWeatherInfo = residentWeatherInfo;
                    VarHandle.storeStoreFence();
                    ThreadUtils.postOnMainThread(anonymousClass12);
                    break;
                }
                break;
        }
    }
}
