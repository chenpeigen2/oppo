package com.oplus.systemui.keyguard.clock;

import android.content.Context;
import android.content.res.Resources;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.media.controls.domain.pipeline.MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0;
import com.android.systemui.statusbar.pipeline.mobile.data.MobileInputLogger$$ExternalSyntheticOutline0;
import com.oplus.util.OplusChineseDateAndSolarDate;
import com.oplusos.systemui.common.util.LogUtil;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class LunarHelper {
    public static final Companion Companion = new Companion();
    private static final String LANGUAGE_CHINESE = "zh_";
    private static final String TAG = "LunarHelper";
    private static volatile LunarHelper sLunarHelper;
    private final String[] mAnimals;
    private final String[] mChineseDayTable;
    private final String[] mChineseMonthTable;
    private Context mContext;
    private final String[] mGan;
    private final String[] mLeapMonth;
    private final String[] mZhi;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final LunarHelper getInstance(Context context) {
            if (LunarHelper.sLunarHelper == null) {
                synchronized (LunarHelper.class) {
                    if (LunarHelper.sLunarHelper == null) {
                        LunarHelper.sLunarHelper = new LunarHelper(context);
                    }
                }
            }
            LunarHelper lunarHelper = LunarHelper.sLunarHelper;
            lunarHelper.getClass();
            return lunarHelper;
        }
    }

    public LunarHelper(Context context) {
        this.mContext = context;
        Context applicationContext = context.getApplicationContext();
        this.mContext = applicationContext;
        Resources resources = applicationContext.getResources();
        this.mLeapMonth = resources.getStringArray(R.array.kgd_chinese_leap_month);
        this.mAnimals = resources.getStringArray(R.array.kgd_chinese_animal_year);
        this.mGan = resources.getStringArray(R.array.kgd_chinese_tiangan);
        this.mZhi = resources.getStringArray(R.array.kgd_chinese_dizhi);
        this.mChineseMonthTable = resources.getStringArray(R.array.kgd_chinese_month_number);
        this.mChineseDayTable = resources.getStringArray(R.array.kgd_chinese_day_number);
    }

    public static boolean canShowLunarCalendar() {
        String string = Locale.getDefault().toString();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MediaTimeoutListener$PlaybackStateListener$$ExternalSyntheticOutline0.m("canShowLunarCalendar locale: ", string, "LunarHelper-->", "SystemUi--Keyguard");
        }
        return StringsKt__StringsKt.contains((CharSequence) string, (CharSequence) LANGUAGE_CHINESE, false);
    }

    public static final LunarHelper getInstance(Context context) {
        return Companion.getInstance(context);
    }

    public final String getChineseLunarMonthString(int i) {
        if (i > 12) {
            i -= 12;
        }
        return Bundler$$ExternalSyntheticOutline0.m(this.mChineseMonthTable[i], this.mLeapMonth[1]);
    }

    public final String getDateToString(long j) throws NumberFormatException {
        String chineseLunarMonthString;
        Date date = new Date(j);
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(this.mContext.getResources().getString(R.string.kgd_abbrev_chinese_year));
        SimpleDateFormat simpleDateFormat2 = new SimpleDateFormat(this.mContext.getResources().getString(R.string.kgd_abbrev_chinese_month));
        SimpleDateFormat simpleDateFormat3 = new SimpleDateFormat(this.mContext.getResources().getString(R.string.kgd_abbrev_chinese_day));
        int i = Integer.parseInt(simpleDateFormat.format(date));
        int i2 = Integer.parseInt(simpleDateFormat2.format(date));
        int i3 = Integer.parseInt(simpleDateFormat3.format(date));
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            MobileInputLogger$$ExternalSyntheticOutline0.m(i3, "LunarHelper-->", "SystemUi--Keyguard", FloatList$$ExternalSyntheticOutline0.m("year :", i, i2, " month :", " day :"));
        }
        StringBuilder sb = new StringBuilder();
        try {
            int[] iArrSunDateToChineseDate = OplusChineseDateAndSolarDate.SunDateToChineseDate(i, i2, i3);
            int iGetChLeapMonth = OplusChineseDateAndSolarDate.GetChLeapMonth(iArrSunDateToChineseDate[0]);
            int i4 = iArrSunDateToChineseDate[1];
            if (iGetChLeapMonth > 0 && iGetChLeapMonth < 13) {
                int i5 = iGetChLeapMonth + 1;
                if (i5 == i4) {
                    i4 = iGetChLeapMonth + 12;
                } else if (i4 > i5) {
                    i4--;
                }
            }
            iArrSunDateToChineseDate[1] = i4;
            if (iGetChLeapMonth <= 0 || iGetChLeapMonth >= 13 || i4 - 12 != iGetChLeapMonth) {
                chineseLunarMonthString = getChineseLunarMonthString(i4);
            } else {
                chineseLunarMonthString = this.mLeapMonth[0] + getChineseLunarMonthString(iGetChLeapMonth);
            }
            sb.append(chineseLunarMonthString);
            sb.append(this.mChineseDayTable[iArrSunDateToChineseDate[2] - 1]);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "LunarHelper-->".concat("lunar Data :" + ((Object) sb)));
            }
        } catch (Throwable th) {
            LogUtil.e("Keyguard", TAG, "LunarHelper#getLunarDate get an exception", th);
        }
        return sb.toString();
    }
}
