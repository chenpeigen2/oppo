package androidx.core.text.util;

import android.icu.number.NumberFormatter;
import android.icu.number.UnlocalizedNumberFormatter;
import android.icu.text.DateFormat;
import android.icu.text.DateTimePatternGenerator;
import android.icu.util.Calendar;
import android.icu.util.MeasureUnit;
import com.oplus.systemui.keyguard.data.personalise.PersonalityData;
import java.util.Locale;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class LocalePreferences {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: androidx.core.text.util.LocalePreferences$1, reason: invalid class name */
    public abstract /* synthetic */ class AnonymousClass1 {
        public static final /* synthetic */ int[] $SwitchMap$android$icu$text$DateFormat$HourCycle;

        static {
            int[] iArr = new int[DateFormat.HourCycle.values().length];
            $SwitchMap$android$icu$text$DateFormat$HourCycle = iArr;
            try {
                iArr[DateFormat.HourCycle.HOUR_CYCLE_11.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$android$icu$text$DateFormat$HourCycle[DateFormat.HourCycle.HOUR_CYCLE_12.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$android$icu$text$DateFormat$HourCycle[DateFormat.HourCycle.HOUR_CYCLE_23.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$android$icu$text$DateFormat$HourCycle[DateFormat.HourCycle.HOUR_CYCLE_24.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api24Impl {
        public static Locale getDefaultLocale() {
            return Locale.getDefault(Locale.Category.FORMAT);
        }
    }

    public static String getCalendarType() {
        Locale defaultLocale = Api24Impl.getDefaultLocale();
        String unicodeLocaleType = defaultLocale.getUnicodeLocaleType("ca");
        if (unicodeLocaleType == null) {
            unicodeLocaleType = null;
        }
        return unicodeLocaleType != null ? unicodeLocaleType : Calendar.getInstance(defaultLocale).getType();
    }

    private static Locale getDefaultLocale() {
        return Locale.getDefault();
    }

    public static String getFirstDayOfWeek() {
        Locale defaultLocale = Api24Impl.getDefaultLocale();
        String unicodeLocaleType = defaultLocale.getUnicodeLocaleType("fw");
        if (unicodeLocaleType == null) {
            unicodeLocaleType = null;
        }
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        int firstDayOfWeek = java.util.Calendar.getInstance(defaultLocale).getFirstDayOfWeek();
        return (firstDayOfWeek < 1 || firstDayOfWeek > 7) ? "" : new String[]{"sun", "mon", "tue", "wed", "thu", "fri", "sat"}[firstDayOfWeek - 1];
    }

    public static String getHourCycle() {
        Locale defaultLocale = Api24Impl.getDefaultLocale();
        String unicodeLocaleType = defaultLocale.getUnicodeLocaleType("hc");
        if (unicodeLocaleType == null) {
            unicodeLocaleType = null;
        }
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        int i = AnonymousClass1.$SwitchMap$android$icu$text$DateFormat$HourCycle[DateTimePatternGenerator.getInstance(defaultLocale).getDefaultHourCycle().ordinal()];
        return i != 1 ? i != 2 ? i != 3 ? i != 4 ? "" : "h24" : "h23" : "h12" : "h11";
    }

    public static String getTemperatureUnit() {
        Locale defaultLocale = Api24Impl.getDefaultLocale();
        String unicodeLocaleType = defaultLocale.getUnicodeLocaleType("mu");
        if (unicodeLocaleType == null) {
            unicodeLocaleType = null;
        }
        if (unicodeLocaleType != null) {
            return unicodeLocaleType;
        }
        String identifier = ((UnlocalizedNumberFormatter) ((UnlocalizedNumberFormatter) NumberFormatter.with().usage(PersonalityData.WEATHER_LIVE_CLOCK)).unit(MeasureUnit.CELSIUS)).locale(defaultLocale).format(1L).getOutputUnit().getIdentifier();
        return identifier.startsWith("fahrenhe") ? "fahrenhe" : identifier;
    }
}
