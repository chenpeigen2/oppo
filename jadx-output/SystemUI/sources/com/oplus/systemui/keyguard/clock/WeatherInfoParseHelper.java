package com.oplus.systemui.keyguard.clock;

import android.annotation.SuppressLint;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.UserHandle;
import android.text.TextUtils;
import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.core.provider.FontRequest$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.util.LogUtil;
import java.util.Calendar;
import java.util.TimeZone;
import java.util.function.Consumer;
import kotlin.Deprecated;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.MainCoroutineDispatcher;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WeatherInfoParseHelper {
    private static final String AM_PM_FORMAT = "a";
    private static final String CITY_NAME = "city_name";
    private static final String CITY_NAME_EN = "city_name_en";
    public static final Companion Companion = new Companion();
    private static final String HOUR_FORMAT_12 = "h";
    private static final String HOUR_FORMAT_24 = "H";
    private static final String MINUTE_FORMAT = "mm";
    private static final String TAG = "WeatherInfoParseHelper";
    private static final String TIME_ZONE = "time_zone";
    private static final String TIME_ZONE_NAME = "timezone_name";
    private String mFormat;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final WeatherInfoParseHelper getInstance() {
            return HolderInnerClass.INSTANCE.getInstance();
        }

        public final boolean isZh(Context context) {
            String language = context.getResources().getConfiguration().locale.getLanguage();
            language.getClass();
            return StringsKt__StringsJVMKt.endsWith(language, "zh", false);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class HolderInnerClass {
        public static final HolderInnerClass INSTANCE = new HolderInnerClass();
        private static final WeatherInfoParseHelper instance = new WeatherInfoParseHelper();

        public final WeatherInfoParseHelper getInstance() {
            return instance;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class TimeInfo {
        private String ampm;
        private String dateInfo;
        private String hour;
        private String minute;
        private String shortTime;
        private String time;
        private String timeZone;

        public final String getAmpm() {
            return this.ampm;
        }

        public final String getDateInfo() {
            return this.dateInfo;
        }

        public final String getHour() {
            return this.hour;
        }

        public final String getMinute() {
            return this.minute;
        }

        public final String getShortTime() {
            return this.shortTime;
        }

        public final String getTime() {
            return this.time;
        }

        public final String getTimeZone() {
            return this.timeZone;
        }

        public final void setAmpm(String str) {
            this.ampm = str;
        }

        public final void setDateInfo(String str) {
            this.dateInfo = str;
        }

        public final void setHour(String str) {
            this.hour = str;
        }

        public final void setMinute(String str) {
            this.minute = str;
        }

        public final void setShortTime(String str) {
            this.shortTime = str;
        }

        public final void setTime(String str) {
            this.time = str;
        }

        public final void setTimeZone(String str) {
            this.timeZone = str;
        }

        public String toString() {
            String str = this.hour;
            String str2 = this.minute;
            String str3 = this.ampm;
            String dateInfo = getDateInfo();
            String str4 = this.shortTime;
            String str5 = this.timeZone;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("TimeInfo{mHour='", str, "', mMinutes='", str2, "', mAmpm='");
            ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, str3, "', mDateInfo='", dateInfo, "', mShortTime='");
            return FontRequest$$ExternalSyntheticOutline0.m(sbM, str4, "', mTimeZone='", str5, "}");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes.dex */
    public final class WeatherInfo {
        private String localCityName;
        private String mEnglishCityName;
        private String timeZone;
        private String timezoneId;

        public static boolean isValid(String str) {
            return (str == null || str.length() == 0 || "null".equals(str)) ? false : true;
        }

        public final String getLocalCityName() {
            return this.localCityName;
        }

        public final String getMEnglishCityName() {
            return this.mEnglishCityName;
        }

        public final String getTimeZone() {
            return this.timeZone;
        }

        public final String getTimezoneId() {
            return this.timezoneId;
        }

        public final boolean isWeatherInfoValid() {
            if (!isValid(this.timeZone)) {
                return false;
            }
            if (isValid(this.localCityName)) {
                return true;
            }
            if (!isValid(this.mEnglishCityName)) {
                return false;
            }
            this.localCityName = this.mEnglishCityName;
            return true;
        }

        public final void setLocalCityName(String str) {
            this.localCityName = str;
        }

        public final void setMEnglishCityName(String str) {
            this.mEnglishCityName = str;
        }

        public final void setTimeZone(String str) {
            this.timeZone = str;
        }

        public final void setTimezoneId(String str) {
            this.timezoneId = str;
        }

        public String toString() {
            String str = this.localCityName;
            String str2 = this.mEnglishCityName;
            return FontRequest$$ExternalSyntheticOutline0.m(ExifInterface$$ExternalSyntheticOutline1.m("WeatherInfo{mLocalCityName='", str, "', mEnglishCityName='", str2, "', timeZone='"), this.timeZone, "', timezoneId='", this.timezoneId, "'}");
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$getLocalTimeInfo$1, reason: invalid class name */
    /* loaded from: classes.dex */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Context $context;
        final /* synthetic */ Consumer<TimeInfo> $mainCallback;
        Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$getLocalTimeInfo$1$1, reason: invalid class name and collision with other inner class name */
        final class C07131 extends SuspendLambda implements Function2 {
            final /* synthetic */ Consumer<TimeInfo> $mainCallback;
            final /* synthetic */ TimeInfo $timeInfo;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C07131(Consumer consumer, TimeInfo timeInfo, Continuation continuation) {
                super(2, continuation);
                this.$mainCallback = consumer;
                this.$timeInfo = timeInfo;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C07131(this.$mainCallback, this.$timeInfo, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C07131) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.$mainCallback.accept(this.$timeInfo);
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Consumer consumer, Continuation continuation) {
            super(2, continuation);
            this.$context = context;
            this.$mainCallback = consumer;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return WeatherInfoParseHelper.this.new AnonymousClass1(this.$context, this.$mainCallback, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                TimeInfo localTimeInfo = WeatherInfoParseHelper.this.getLocalTimeInfo(this.$context);
                MainCoroutineDispatcher main = Dispatchers.getMain();
                C07131 c07131 = new C07131(this.$mainCallback, localTimeInfo, null);
                this.L$0 = SpillingKt.nullOutSpilledVariable(localTimeInfo);
                this.label = 1;
                if (BuildersKt.withContext(main, c07131, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    @Deprecated
    public final TimeInfo getLocalTimeInfo(Context context) {
        if (context == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(System.currentTimeMillis());
        return packageTimeInfo(context, calendar);
    }

    public final TimeInfo getResidentTimeInfo(Context context, String str) {
        String string;
        float fFloatValue;
        int iCeil;
        int iAbs;
        String str2;
        if (context == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            string = "";
        } else {
            int length = str.length() - 1;
            int i = 0;
            boolean z = false;
            while (i <= length) {
                boolean z2 = Intrinsics.compare((int) str.charAt(!z ? i : length), 32) <= 0;
                if (z) {
                    if (!z2) {
                        break;
                    }
                    length--;
                } else if (z2) {
                    i++;
                } else {
                    z = true;
                }
            }
            string = str.subSequence(i, length + 1).toString();
        }
        if (TextUtils.isEmpty(string)) {
            str2 = null;
        } else {
            try {
                fFloatValue = Float.valueOf(string).floatValue();
            } catch (Exception e) {
                KgdLogUtil.e(TAG, CarZone$$ExternalSyntheticOutline0.m("formateTimeZone error, timeZone=", str, "   zone=", string, ",error = "), e);
                fFloatValue = 0.0f;
            }
            if (fFloatValue > 0.0f) {
                iCeil = (int) Math.floor(fFloatValue);
                iAbs = (int) ((fFloatValue - iCeil) * 60.0f);
            } else {
                iCeil = (int) Math.ceil(fFloatValue);
                iAbs = (int) Math.abs((fFloatValue - iCeil) * 60.0f);
            }
            String string2 = "00";
            if (iAbs != 0) {
                if (iAbs < 10) {
                    string2 = ListPopupWindow$$ExternalSyntheticOutline0.m(iAbs, "0");
                } else if (iAbs < 60) {
                    StringBuilder sb = new StringBuilder();
                    sb.append(iAbs);
                    string2 = sb.toString();
                }
            }
            String str3 = fFloatValue >= 0.0f ? "+" : "";
            str2 = "GMT" + ((Object) str3) + iCeil + UserA11yQsShortcutsRepository.SETTING_SEPARATOR + ((Object) string2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("formateTimeZone  hour = ", iCeil, iAbs, " -- minutes:", " -- mun =");
                sbM.append((Object) string2);
                sbM.append("  symbol:");
                sbM.append((Object) str3);
                sbM.append(",fullTime:");
                sbM.append((Object) str2);
                sbM.append(" time:");
                sbM.append(fFloatValue);
                Log.d("SystemUi--Keyguard", "WeatherInfoParseHelper-->".concat(sbM.toString()));
            }
        }
        if (str2 == null) {
            return null;
        }
        Calendar calendar = Calendar.getInstance(TimeZone.getTimeZone(str2));
        calendar.getClass();
        return packageTimeInfo(context, calendar);
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0210  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0213  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0292  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02e3  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0131  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01cd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper.TimeInfo packageTimeInfo(android.content.Context r22, java.util.Calendar r23) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper.packageTimeInfo(android.content.Context, java.util.Calendar):com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper$TimeInfo");
    }

    @SuppressLint({"Range"})
    public final WeatherInfo parseWeatherInfo(Context context, boolean z) throws Throwable {
        String str;
        Cursor cursorQuery = null;
        if (context == null) {
            if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid("Keyguard")) {
                return null;
            }
            Log.d("SystemUi--Keyguard", "WeatherInfoParseHelper-->context is null,return.");
            return null;
        }
        String[] strArr = {TIME_ZONE, TIME_ZONE_NAME, CITY_NAME, CITY_NAME_EN};
        WeatherInfo weatherInfo = new WeatherInfo();
        ClockSettingsValueProxy.Companion companion = ClockSettingsValueProxy.Companion;
        Uri uri_located_data = companion.getURI_LOCATED_DATA();
        if (z) {
            uri_located_data = companion.getURI_RESIDENT_DATA();
        }
        String[] strArr2 = {"1"};
        if (z) {
            strArr2 = null;
            str = null;
        } else {
            str = "location=?";
        }
        try {
            try {
            } catch (Throwable th) {
                th = th;
            }
        } catch (Exception e) {
            e = e;
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            cursorQuery = context.createPackageContextAsUser(context.getPackageName(), 0, new UserHandle(KeyguardUpdateMonitor.getCurrentUser())).getContentResolver().query(uri_located_data, strArr, str, strArr2, null);
            if (cursorQuery != null) {
                try {
                    if (cursorQuery.moveToFirst()) {
                        weatherInfo.setTimeZone(cursorQuery.getString(cursorQuery.getColumnIndex(TIME_ZONE)));
                        weatherInfo.setTimezoneId(cursorQuery.getString(cursorQuery.getColumnIndex(TIME_ZONE_NAME)));
                        weatherInfo.setLocalCityName(cursorQuery.getString(cursorQuery.getColumnIndex(CITY_NAME)));
                        weatherInfo.setMEnglishCityName(cursorQuery.getString(cursorQuery.getColumnIndex(CITY_NAME_EN)));
                    }
                } catch (Exception e2) {
                    e = e2;
                    KgdLogUtil.e(TAG, "parseWeatherInfo get an exception ", e);
                    if (cursorQuery != null) {
                        cursorQuery.close();
                    }
                    return weatherInfo;
                }
            }
        } catch (Exception e3) {
            e = e3;
            cursorQuery = null;
        } catch (Throwable th3) {
            th = th3;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        if (weatherInfo.isWeatherInfoValid()) {
            if (cursorQuery != null) {
                cursorQuery.close();
                return weatherInfo;
            }
            return weatherInfo;
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "WeatherInfoParseHelper-->weatherInfo is invalid,return.");
        }
        if (cursorQuery == null) {
            return null;
        }
        cursorQuery.close();
        return null;
    }

    public final void getLocalTimeInfo(Context context, Consumer<TimeInfo> consumer) {
        BuildersKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getDefault(), null, new AnonymousClass1(context, consumer, null), 2);
    }
}
