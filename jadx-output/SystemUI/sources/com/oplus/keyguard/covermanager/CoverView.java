package com.oplus.keyguard.covermanager;

import android.content.Context;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.room.util.CursorUtil$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Arrays;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class CoverView extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String HOUR_FORMAT_12 = "h";
    private static final String HOUR_FORMAT_24 = "H";
    private static final String MINUTE_FORMAT = "mm";
    private static final String TAG = "CoverView";
    private Calendar mCalendar;
    private TextView mClockTimeSymbol;
    private TextView mDate;
    private String mHour;
    public boolean mIs24HourFormat;
    private String mMinutes;
    private TextView mTimeHour;
    private TextView mTimeMinute;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public CoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mCalendar = Calendar.getInstance();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        update();
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.mTimeHour = (TextView) findViewById(R.id.clock_time_hour_txt);
        this.mClockTimeSymbol = (TextView) findViewById(R.id.clock_time_symbol);
        this.mTimeMinute = (TextView) findViewById(R.id.clock_time_minutes_txt);
        this.mDate = (TextView) findViewById(R.id.date);
    }

    public final void update() {
        this.mIs24HourFormat = DateFormat.is24HourFormat(((LinearLayout) this).mContext, -2);
        Calendar calendar = Calendar.getInstance();
        this.mCalendar = calendar;
        if (calendar != null) {
            calendar.setTimeInMillis(System.currentTimeMillis());
        }
        Calendar calendar2 = this.mCalendar;
        if (calendar2 != null) {
            try {
                this.mMinutes = (String) DateFormat.format(MINUTE_FORMAT, calendar2);
                if (this.mIs24HourFormat) {
                    String str = (String) DateFormat.format(HOUR_FORMAT_24, this.mCalendar);
                    this.mHour = str;
                    this.mHour = String.format("%02d", Arrays.copyOf(new Object[]{str != null ? Integer.valueOf(Integer.parseInt(str)) : null}, 1));
                } else {
                    this.mHour = (String) DateFormat.format(HOUR_FORMAT_12, this.mCalendar);
                }
                TextView textView = this.mTimeHour;
                if (textView != null) {
                    textView.setText(this.mHour);
                }
                TextView textView2 = this.mTimeMinute;
                if (textView2 != null) {
                    textView2.setText(this.mMinutes);
                }
            } catch (NumberFormatException unused) {
                LogUtil.w$default("Keyguard", TAG, CursorUtil$$ExternalSyntheticOutline0.m("fail to parse, mMinutes:", this.mMinutes, ",mHour:", this.mHour), null, 8);
            }
        }
        TextView textView3 = this.mClockTimeSymbol;
        if (textView3 != null) {
            textView3.setText(KeyguardUtils.Companion.getKeyguardUtils(((LinearLayout) this).mContext).getClockColonSymbol());
        }
        WeatherInfoParseHelper.TimeInfo localTimeInfo = WeatherInfoParseHelper.Companion.getInstance().getLocalTimeInfo(((LinearLayout) this).mContext);
        TextView textView4 = this.mDate;
        if (textView4 != null) {
            textView4.setText(localTimeInfo != null ? localTimeInfo.getDateInfo() : null);
        }
    }
}
