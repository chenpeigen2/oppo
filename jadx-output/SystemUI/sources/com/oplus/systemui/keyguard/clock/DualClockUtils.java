package com.oplus.systemui.keyguard.clock;

import android.text.BidiFormatter;
import android.text.TextDirectionHeuristics;
import android.text.TextUtils;
import android.util.Log;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class DualClockUtils {
    public static final DualClockUtils INSTANCE = new DualClockUtils();
    private static final String TAG = "DualClockUtils";

    public static final String getFormattedTimeZone(String str) {
        Object objM10817constructorimpl;
        String timeZoneText$default = "";
        try {
            timeZoneText$default = getTimeZoneText$default((TextUtils.isEmpty(str) ? Calendar.getInstance() : Calendar.getInstance(TimeZone.getTimeZone(str))).getTimeZone());
            objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
        if (thM10818exceptionOrNullimpl != null) {
            Log.e(TAG, "getTimeZoneText: " + thM10818exceptionOrNullimpl.getMessage());
        }
        return timeZoneText$default;
    }

    public static final String getLocalTimeZone() {
        return getFormattedTimeZone("");
    }

    public static final String getTargetTimeZone(String str) {
        return getFormattedTimeZone(str);
    }

    public static String getTimeZoneText$default(TimeZone timeZone) {
        Log.d(TAG, "getTimeZoneText: includeName: false");
        Date date = new Date();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("ZZZZ");
        simpleDateFormat.setTimeZone(timeZone);
        String strUnicodeWrap = BidiFormatter.getInstance().unicodeWrap(simpleDateFormat.format(date), TextUtils.getLayoutDirectionFromLocale(Locale.getDefault()) == 1 ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR);
        Log.d(TAG, "getTimeZoneText: gmtString: " + strUnicodeWrap);
        strUnicodeWrap.getClass();
        return strUnicodeWrap;
    }
}
