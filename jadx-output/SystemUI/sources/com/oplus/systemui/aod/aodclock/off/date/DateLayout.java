package com.oplus.systemui.aod.aodclock.off.date;

import android.content.Context;
import android.graphics.Typeface;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.systemui.aod.aodclock.constant.AodData;
import com.oplus.systemui.aod.aodclock.helper.AodClockHelper;
import com.oplus.systemui.aod.aodclock.helper.NotificationMediaHelper;
import com.oplus.systemui.aod.aodclock.off.media.AodMediaLayout;
import com.oplus.systemui.aod.aodclock.util.CalendarUtils;
import com.oplus.systemui.aod.utils.AodUtils;
import com.oplusos.systemui.common.feature.AodFeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class DateLayout extends LinearLayout implements AodMediaLayout.MediaVisibleListener {
    public final Context mContext;
    public TextView mDateText;
    public int mDateTextColor;
    public boolean mHasMediaNotification;
    public TextView mLunarTextView;

    public DateLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mContext = context;
        setOrientation(1);
        AodFeatureOption aodFeatureOption = AodFeatureOption.INSTANCE;
        aodFeatureOption.getClass();
        if (AodFeatureOption.isSupportAod() && AodData.getInstance(context).mAodOptionsMgr.isCurrentAodSwitchEnable() && !AodData.getInstance(context).shouldUseNewRenderMethod()) {
            aodFeatureOption.getClass();
            this.mHasMediaNotification = !AodFeatureOption.isSupportRamLessAod() && NotificationMediaHelper.getInstance().hasMediaSessionNotification();
            if (shouldHideDateLayout()) {
                setVisibility(8);
            } else {
                initDateLunarView(context);
                setVisibility(0);
            }
        }
    }

    public final void initDateLunarView(Context context) {
        Typeface typefaceCreate;
        Typeface typefaceCreate2;
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, "DateLayout", "initDateLunarView");
        }
        AodClockHelper aodClockHelper = AodClockHelper.getInstance();
        Context context2 = this.mContext;
        aodClockHelper.getClass();
        this.mDateTextColor = AodClockHelper.getTextColorForLockScreen(context2);
        View view = this.mDateText;
        if (view != null) {
            removeView(view);
        }
        View view2 = this.mLunarTextView;
        if (view2 != null) {
            removeView(view2);
        }
        if (AodData.getInstance(context).getAodEnableDateMode() == 1 && CalendarUtils.isChinese(getContext())) {
            this.mLunarTextView = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 1;
            this.mLunarTextView.setLayoutParams(layoutParams);
            this.mLunarTextView.setGravity(16);
            this.mLunarTextView.setTextSize(1, 14.0f);
            TextView textView = this.mLunarTextView;
            try {
                typefaceCreate2 = Typeface.create("sans-serif-medium", 0);
            } catch (Exception unused) {
                typefaceCreate2 = Typeface.DEFAULT;
            }
            textView.setTypeface(typefaceCreate2);
            this.mLunarTextView.setTextColor(this.mDateTextColor);
            if (this.mLunarTextView != null && AodData.getInstance(this.mContext).getAodEnableDateMode() != 1) {
                removeView(this.mLunarTextView);
            }
            addView(this.mLunarTextView, layoutParams);
        }
        if (AodData.getInstance(context).getAodEnableDateMode() == 1 || AodData.getInstance(context).getAodEnableDateMode() == 0) {
            this.mDateText = new TextView(getContext());
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-2, -2);
            layoutParams2.gravity = 1;
            if (AodData.getInstance(this.mContext).mShowSamllFontLanaguage) {
                this.mDateText.setHeight(getResources().getDimensionPixelSize(R.dimen.aod_date_text_for_rm_mm));
            }
            this.mDateText.setLayoutParams(layoutParams2);
            this.mDateText.setGravity(16);
            this.mDateText.setTextSize(1, 14.0f);
            TextView textView2 = this.mDateText;
            try {
                typefaceCreate = Typeface.create("sans-serif-medium", 0);
            } catch (Exception unused2) {
                typefaceCreate = Typeface.DEFAULT;
            }
            textView2.setTypeface(typefaceCreate);
            this.mDateText.setTextColor(this.mDateTextColor);
            updateDateText();
            addView(this.mDateText, layoutParams2);
        }
    }

    public final boolean shouldHideDateLayout() {
        if (AodData.getInstance(this.mContext).getAodEnableDateMode() == 2 || AodData.getInstance(this.mContext).getAodEnableClockOnly() == 1) {
            return true;
        }
        return this.mHasMediaNotification && AodUtils.isShowAodView();
    }

    public final void updateDateText() {
        String dateTime;
        if (this.mDateText == null) {
            return;
        }
        if (AodData.getInstance(this.mContext).getAodEnableDateMode() != 1 && AodData.getInstance(this.mContext).getAodEnableDateMode() != 0) {
            removeView(this.mDateText);
            return;
        }
        TextView textView = this.mDateText;
        Context context = this.mContext;
        Calendar calendar = Calendar.getInstance();
        if (CalendarUtils.isChinese(context)) {
            dateTime = new SimpleDateFormat(context.getResources().getString(R.string.aod_abbrev_day_month_day_no_year_alarm)).format(calendar.getTime());
        } else {
            String string = context.getResources().getConfiguration().locale.toString();
            dateTime = (string == null || !string.equalsIgnoreCase("ug_CN")) ? DateUtils.formatDateTime(context, calendar.getTimeInMillis(), 98330) : new SimpleDateFormat(context.getResources().getString(R.string.abbrev_chinese_ug_date)).format(calendar.getTime());
        }
        textView.setText(dateTime);
    }

    public DateLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public DateLayout(Context context) {
        this(context, null);
    }
}
