package com.oplus.systemui.aod.aodclock.off.clock;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.text.format.DateFormat;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.android.systemui.R;
import com.android.systemui.clipboardoverlay.ClipboardOverlayView$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class DefaultClockView extends RelativeLayout {
    public final LinearLayout mGlobalHorizontal;
    public final LinearLayout mGlobalVertical;
    public final int[] mHorizontalClock;
    public final ImageView mHorizontalColon;
    public final ImageView mHorizontalHourOne;
    public final ImageView mHorizontalHourTwo;
    public final ImageView mHorizontalMinuteOne;
    public final ImageView mHorizontalMinuteTwo;
    public int mHour1;
    public int mHour2;
    public final boolean mIs24HourFormat;
    public int mMin1;
    public int mMin2;
    public final int[] mVerticalClock;
    public final ImageView mVerticalHourOne;
    public final ImageView mVerticalHourTwo;
    public final ImageView mVerticalMinuteOne;
    public final ImageView mVerticalMinuteTwo;

    public DefaultClockView(Context context, AttributeSet attributeSet, int i) throws Resources.NotFoundException {
        super(context, attributeSet, i);
        AodFeatureOption.INSTANCE.getClass();
        AodFeatureOption.isSupportRamLessAod();
        this.mIs24HourFormat = DateFormat.is24HourFormat(context, -2);
        LayoutInflater.from(context).inflate(R.layout.aod_off_clock_layout, (ViewGroup) this, true);
        TypedArray typedArrayObtainTypedArray = getResources().obtainTypedArray(R.array.aod_global_off_horizontal_drawable);
        TypedArray typedArrayObtainTypedArray2 = getResources().obtainTypedArray(R.array.aod_global_off_vertical_drawable);
        this.mHorizontalClock = new int[10];
        this.mVerticalClock = new int[10];
        for (int i2 = 0; i2 < 10; i2++) {
            this.mHorizontalClock[i2] = typedArrayObtainTypedArray.getResourceId(i2, -1);
            this.mVerticalClock[i2] = typedArrayObtainTypedArray2.getResourceId(i2, -1);
        }
        typedArrayObtainTypedArray.recycle();
        typedArrayObtainTypedArray2.recycle();
        this.mGlobalHorizontal = (LinearLayout) findViewById(R.id.aod_global_horizontal_clock_layout);
        this.mHorizontalHourOne = (ImageView) findViewById(R.id.aod_horizontal_clock_hour_1);
        this.mHorizontalHourTwo = (ImageView) findViewById(R.id.aod_horizontal_clock_hour_2);
        this.mHorizontalColon = (ImageView) findViewById(R.id.aod_horizontal_clock_colon);
        this.mHorizontalMinuteOne = (ImageView) findViewById(R.id.aod_horizontal_clock_min_1);
        this.mHorizontalMinuteTwo = (ImageView) findViewById(R.id.aod_horizontal_clock_min_2);
        this.mGlobalVertical = (LinearLayout) findViewById(R.id.aod_global_vertical_clock_layout);
        this.mVerticalHourOne = (ImageView) findViewById(R.id.aod_off_clock_hour_1);
        this.mVerticalHourTwo = (ImageView) findViewById(R.id.aod_off_clock_hour_2);
        this.mVerticalMinuteOne = (ImageView) findViewById(R.id.aod_off_clock_min_1);
        this.mVerticalMinuteTwo = (ImageView) findViewById(R.id.aod_off_clock_min_2);
    }

    private void getTime() {
        int i;
        if (this.mIs24HourFormat) {
            i = Calendar.getInstance().get(11);
        } else {
            i = Calendar.getInstance().get(10);
            if (i == 0) {
                i = 12;
            }
        }
        this.mHour1 = i / 10;
        this.mHour2 = i % 10;
        int i2 = Calendar.getInstance().get(12);
        this.mMin1 = i2 / 10;
        this.mMin2 = i2 % 10;
        if (LogUtil.getNormalDebug()) {
            StringBuilder sb = new StringBuilder(": Hour = ");
            sb.append(this.mHour1);
            sb.append(" : ");
            sb.append(this.mHour2);
            sb.append(" minute = ");
            sb.append(this.mMin1);
            sb.append(" : ");
            ClipboardOverlayView$$ExternalSyntheticOutline0.m(this.mMin2, LogUtil.TAG_AOD, "DefaultClockView", sb);
        }
    }

    public final void updateTime(boolean z, boolean z2) {
        if (z2) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, "DefaultClockView", "updateTime return, isDefaultTheme");
                return;
            }
            return;
        }
        this.mGlobalHorizontal.setVisibility(0);
        this.mGlobalVertical.setVisibility(0);
        getTime();
        ImageView imageView = this.mHorizontalColon;
        if (!z) {
            imageView.setVisibility(8);
            if (this.mIs24HourFormat || this.mHour1 != 0) {
                this.mVerticalHourOne.setVisibility(0);
                this.mVerticalHourOne.setImageResource(this.mVerticalClock[this.mHour1]);
            } else {
                this.mVerticalHourOne.setVisibility(8);
            }
            this.mVerticalHourTwo.setImageResource(this.mVerticalClock[this.mHour2]);
            this.mVerticalMinuteOne.setImageResource(this.mVerticalClock[this.mMin1]);
            this.mVerticalMinuteTwo.setImageResource(this.mVerticalClock[this.mMin2]);
            return;
        }
        imageView.setVisibility(0);
        this.mHorizontalColon.setImageDrawable(getResources().getDrawable(R.drawable.aod_clock_drawable_horizontal_colon));
        if (this.mIs24HourFormat || this.mHour1 != 0) {
            this.mHorizontalHourOne.setVisibility(0);
            this.mHorizontalHourOne.setImageResource(this.mHorizontalClock[this.mHour1]);
        } else {
            this.mHorizontalHourOne.setVisibility(8);
        }
        this.mHorizontalHourTwo.setImageResource(this.mHorizontalClock[this.mHour2]);
        this.mHorizontalMinuteOne.setImageResource(this.mHorizontalClock[this.mMin1]);
        this.mHorizontalMinuteTwo.setImageResource(this.mHorizontalClock[this.mMin2]);
    }

    public DefaultClockView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DefaultClockView(Context context) {
        this(context, null);
    }
}
