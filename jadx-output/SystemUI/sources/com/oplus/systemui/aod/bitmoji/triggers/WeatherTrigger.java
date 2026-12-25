package com.oplus.systemui.aod.bitmoji.triggers;

import android.app.AlarmManager;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.util.LongSparseArray;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.car.app.navigation.model.Maneuver;
import com.android.internal.util.IndentingPrintWriter;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.mediaprojection.permission.MediaProjectionPermissionActivity$$ExternalSyntheticOutline0;
import com.android.systemui.recordissue.IssueRecordingState;
import com.google.protobuf.DescriptorProtos;
import com.oplus.channel.client.data.Action;
import com.oplus.ocs.icdf.utils.a$$ExternalSyntheticBUOutline0;
import com.oplus.systemui.aod.bitmoji.OplusBitmojiManager;
import com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.Callable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class WeatherTrigger extends CategoryTrigger implements AlarmManager.OnAlarmListener {
    public static final Uri WEATHER_INFO_CONTENT_URI = Uri.parse("content://com.oplusos.weather.service.provider.data/intraday_weather_info");
    public final AlarmManager mAlarmManager;
    public int mCurrentWeatherCode;
    public volatile boolean mDataValid;
    public int mLastWeatherCode;
    public int mNextWeatherCode;
    public long mOnAlarmTime;
    public Thread mQueryTask;
    public final KeyguardUpdateMonitorCallback mUpdateCallback;
    public final LongSparseArray mWeatherData;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.triggers.WeatherTrigger$1, reason: invalid class name */
    public final class AnonymousClass1 implements Callable {
        public /* synthetic */ WeatherTrigger this$0;

        @Override // java.util.concurrent.Callable
        public final Object call() {
            WeatherTrigger weatherTrigger = this.this$0;
            String str = weatherTrigger.mTag;
            ArrayList arrayList = new ArrayList();
            Cursor cursorQuery = null;
            try {
                try {
                    cursorQuery = weatherTrigger.mContext.getContentResolver().query(WeatherTrigger.WEATHER_INFO_CONTENT_URI, null, null, null, null);
                    if (cursorQuery != null) {
                        while (cursorQuery.moveToNext()) {
                            try {
                                arrayList.add(WeatherInfo.parse(cursorQuery));
                            } catch (Exception e) {
                                Log.e(str, "weather data is invalid", e);
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e(str, "read weather data occur error", e2);
                    if (cursorQuery != null) {
                    }
                }
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                return arrayList;
            } finally {
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.aod.bitmoji.triggers.WeatherTrigger$2, reason: invalid class name */
    public final class AnonymousClass2 extends KeyguardUpdateMonitorCallback {
        public /* synthetic */ WeatherTrigger this$0;

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onDreamingStateChanged(boolean z) {
            Handler handler = this.this$0.getHandler();
            WeatherTrigger weatherTrigger = this.this$0;
            if (handler == null) {
                Log.e(weatherTrigger.mTag, "onDreamingStateChanged: handler is null");
                return;
            }
            if (z) {
                Handler handler2 = weatherTrigger.getHandler();
                WeatherTrigger weatherTrigger2 = this.this$0;
                WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda0 = new WeatherTrigger$$ExternalSyntheticLambda0(4);
                weatherTrigger$$ExternalSyntheticLambda0.f$0 = weatherTrigger2;
                VarHandle.storeStoreFence();
                handler2.post(weatherTrigger$$ExternalSyntheticLambda0);
                return;
            }
            if (weatherTrigger.mDataValid) {
                return;
            }
            Handler handler3 = this.this$0.getHandler();
            WeatherTrigger weatherTrigger3 = this.this$0;
            WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda02 = new WeatherTrigger$$ExternalSyntheticLambda0(5);
            weatherTrigger$$ExternalSyntheticLambda02.f$0 = weatherTrigger3;
            VarHandle.storeStoreFence();
            handler3.post(weatherTrigger$$ExternalSyntheticLambda02);
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onTimeChanged() {
            WeatherTrigger weatherTrigger = this.this$0;
            if (weatherTrigger.getHandler() != null) {
                Handler handler = weatherTrigger.getHandler();
                WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda0 = new WeatherTrigger$$ExternalSyntheticLambda0(2);
                weatherTrigger$$ExternalSyntheticLambda0.f$0 = weatherTrigger;
                VarHandle.storeStoreFence();
                handler.post(weatherTrigger$$ExternalSyntheticLambda0);
            }
        }

        @Override // com.android.keyguard.KeyguardUpdateMonitorCallback
        public final void onUserUnlocked() {
            WeatherTrigger weatherTrigger = this.this$0;
            if (weatherTrigger.getHandler() == null) {
                Log.e(weatherTrigger.mTag, "onUserUnlocked: handler is null");
                return;
            }
            Handler handler = weatherTrigger.getHandler();
            WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda0 = new WeatherTrigger$$ExternalSyntheticLambda0(3);
            weatherTrigger$$ExternalSyntheticLambda0.f$0 = weatherTrigger;
            VarHandle.storeStoreFence();
            handler.post(weatherTrigger$$ExternalSyntheticLambda0);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class WeatherInfo {
        public long mTime;
        public int mWeatherCode;

        public static WeatherInfo parse(Cursor cursor) throws NumberFormatException {
            String string = cursor.getString(cursor.getColumnIndex("weather_phenomena"));
            if (TextUtils.isEmpty(string)) {
                a$$ExternalSyntheticBUOutline0.m("type must not be empty");
                return null;
            }
            long j = cursor.getLong(cursor.getColumnIndex("forcast_time")) / 1000;
            if (j < 0) {
                a$$ExternalSyntheticBUOutline0.m("epochTime is less than 0");
                return null;
            }
            int i = Integer.parseInt(string);
            WeatherInfo weatherInfo = new WeatherInfo();
            weatherInfo.mWeatherCode = i;
            weatherInfo.mTime = j;
            return weatherInfo;
        }

        public long getTime() {
            return this.mTime;
        }

        public int getWeatherCode() {
            return this.mWeatherCode;
        }

        public void setWeatherCode(int i) {
            this.mWeatherCode = i;
        }

        public final String toString() {
            return "time=" + this.mTime + "\nweatherCode=" + getWeatherCode() + " (" + WeatherTrigger.translateCode(getWeatherCode()) + ")";
        }
    }

    public WeatherTrigger(Context context, OplusBitmojiManager oplusBitmojiManager) {
        super(context, oplusBitmojiManager);
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.this$0 = this;
        VarHandle.storeStoreFence();
        this.mUpdateCallback = anonymousClass2;
        this.mAlarmManager = (AlarmManager) context.getSystemService(AlarmManager.class);
        this.mNextWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        this.mLastWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        this.mCurrentWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        this.mWeatherData = new LongSparseArray();
    }

    private int getCurrentTime() {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        return (int) (jCurrentTimeMillis - (jCurrentTimeMillis % 3600));
    }

    public static String translateCode(int i) {
        switch (i) {
            case 1:
                return "sun";
            case 2:
                return "cloud";
            case 3:
            case 19:
            case 21:
            case 22:
            case 23:
            case 24:
            case 33:
            default:
                return "";
            case 4:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 20:
            case 25:
            case 26:
            case 27:
            case 28:
            case Maneuver.TYPE_MERGE_SIDE_UNSPECIFIED /* 29 */:
                return "rain";
            case 7:
            case 14:
            case 15:
            case 16:
            case 17:
            case 18:
            case 30:
            case 31:
            case 32:
            case 34:
                return "snow";
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger, com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void dumpDetail(IndentingPrintWriter indentingPrintWriter, String[] strArr) {
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        indentingPrintWriter.println("currentTime=" + jCurrentTimeMillis);
        indentingPrintWriter.println("valid=" + this.mDataValid);
        indentingPrintWriter.println("lastWeatherCode=" + this.mLastWeatherCode + " (" + translateCode(this.mLastWeatherCode) + ")");
        indentingPrintWriter.println("currentWeatherCode=" + this.mCurrentWeatherCode + " (" + translateCode(this.mCurrentWeatherCode) + ")");
        indentingPrintWriter.println("nextWeatherCode=" + this.mNextWeatherCode + " (" + translateCode(this.mNextWeatherCode) + ")");
        long j = this.mOnAlarmTime;
        if (j > 0) {
            long jCurrentTimeMillis2 = (j - System.currentTimeMillis()) / 1000;
            indentingPrintWriter.println("nextQueryTime= after ".concat(String.format("%02d:%02d:%02d", Long.valueOf(jCurrentTimeMillis2 / 3600), Long.valueOf((jCurrentTimeMillis2 / 60) % 60), Long.valueOf(jCurrentTimeMillis2 % 60))));
        } else {
            indentingPrintWriter.println("nextQueryTime= not valid");
        }
        indentingPrintWriter.println();
        indentingPrintWriter.println("list for 24 hours:");
        indentingPrintWriter.println("-----------------------------------------------");
        synchronized (this.mWeatherData) {
            try {
                if (this.mWeatherData.size() > 0) {
                    indentingPrintWriter.increaseIndent();
                    int i = 0;
                    while (i < this.mWeatherData.size()) {
                        StringBuilder sb = new StringBuilder();
                        int i2 = i + 1;
                        sb.append(i2);
                        sb.append(IssueRecordingState.TAG_TITLE_DELIMITER);
                        WeatherInfo weatherInfo = (WeatherInfo) this.mWeatherData.valueAt(i);
                        long j2 = jCurrentTimeMillis - weatherInfo.mTime;
                        sb.append(weatherInfo.toString().concat((j2 < 0 || j2 >= 3600) ? "" : "\ncurrent"));
                        indentingPrintWriter.println(sb.toString());
                        indentingPrintWriter.println("------------------------------------------");
                        i = i2;
                    }
                    indentingPrintWriter.decreaseIndent();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void dynamicConfig(String[] strArr) throws NumberFormatException {
        if (strArr.length <= 0) {
            Log.w(this.mTag, "dynamicConfig: args error");
            return;
        }
        try {
            if (strArr.length != 2) {
                if (strArr.length == 3) {
                    int i = Integer.parseInt(strArr[1]);
                    int i2 = Integer.parseInt(strArr[2]);
                    synchronized (this.mWeatherData) {
                        try {
                            if (this.mWeatherData.size() > 0) {
                                WeatherInfo weatherInfo = (WeatherInfo) this.mWeatherData.get(i);
                                if (weatherInfo != null) {
                                    weatherInfo.setWeatherCode(i2);
                                    if (getHandler() != null) {
                                        Handler handler = getHandler();
                                        WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda0 = new WeatherTrigger$$ExternalSyntheticLambda0(1);
                                        weatherTrigger$$ExternalSyntheticLambda0.f$0 = this;
                                        VarHandle.storeStoreFence();
                                        handler.post(weatherTrigger$$ExternalSyntheticLambda0);
                                    }
                                } else {
                                    Log.d(this.mTag, "key not found " + i);
                                }
                            }
                        } finally {
                        }
                    }
                    return;
                }
                return;
            }
            String str = strArr[1];
            if (!Action.LIFE_CIRCLE_VALUE_CREATE.equals(str)) {
                if ("clear".equals(str)) {
                    synchronized (this.mWeatherData) {
                        this.mWeatherData.clear();
                    }
                    this.mDataValid = false;
                    return;
                }
                return;
            }
            this.mDataValid = true;
            synchronized (this.mWeatherData) {
                try {
                    this.mWeatherData.clear();
                    int currentTime = getCurrentTime();
                    for (int i3 = 0; i3 < 25; i3++) {
                        WeatherInfo weatherInfo2 = new WeatherInfo();
                        weatherInfo2.mTime = currentTime;
                        int iRandom = (int) (Math.random() * 4.0d);
                        if (iRandom == 0) {
                            weatherInfo2.mWeatherCode = 1;
                        } else if (iRandom == 1) {
                            weatherInfo2.mWeatherCode = 2;
                        } else if (iRandom == 2) {
                            weatherInfo2.mWeatherCode = 4;
                        } else if (iRandom == 3) {
                            weatherInfo2.mWeatherCode = 34;
                        }
                        this.mWeatherData.put(weatherInfo2.getTime(), weatherInfo2);
                        currentTime += 3600;
                    }
                } finally {
                }
            }
            if (getHandler() != null) {
                Handler handler2 = getHandler();
                WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda02 = new WeatherTrigger$$ExternalSyntheticLambda0(1);
                weatherTrigger$$ExternalSyntheticLambda02.f$0 = this;
                VarHandle.storeStoreFence();
                handler2.post(weatherTrigger$$ExternalSyntheticLambda02);
                return;
            }
            return;
        } catch (Exception e) {
            Log.e(this.mTag, "dynamicConfig: occur error", e);
        }
        Log.e(this.mTag, "dynamicConfig: occur error", e);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String[] getCategories() {
        return new String[]{"sun", "cloud", "rain", "snow"};
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.CategoryTrigger
    public String getCurrentCategory() {
        return isActive() ? translateCode(this.mCurrentWeatherCode) : "";
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public String getMdmLabel() {
        String currentCategory = getCurrentCategory();
        currentCategory.hashCode();
        switch (currentCategory) {
            case "sun":
                return "weather_sun";
            case "rain":
                return "weather_rain";
            case "snow":
                return "weather_snow";
            case "cloud":
                return "weather_cloud";
            default:
                return null;
        }
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final void init() {
        getKeyguardUpdateMonitor().registerCallback(this.mUpdateCallback);
    }

    @Override // com.oplus.systemui.aod.bitmoji.triggers.base.Trigger
    public final boolean isActive() {
        int i;
        int i2;
        int i3 = this.mCurrentWeatherCode;
        return i3 != 9999 && (i = this.mLastWeatherCode) != 9999 && (i2 = this.mNextWeatherCode) != 9999 && i3 == i && i3 == i2 && i == i2;
    }

    @Override // android.app.AlarmManager.OnAlarmListener
    public final void onAlarm() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, this.mTag, "requeryWeatherData: reason= onAlarm");
        }
        this.mDataValid = false;
        this.mNextWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        this.mLastWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        this.mCurrentWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
        synchronized (this.mWeatherData) {
            this.mWeatherData.clear();
        }
        queryWeatherInfoIfNeeded();
    }

    public final void queryWeatherInfoIfNeeded() {
        if (LogUtil.getNormalDebug()) {
            LogUtil.d(LogUtil.TAG_AOD, this.mTag, "queryWeatherInfoIfNeeded()");
        }
        if (this.mDataValid) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, this.mTag, "data is valid, no need to requery");
                return;
            }
            return;
        }
        if (this.mQueryTask != null) {
            if (LogUtil.getNormalDebug()) {
                LogUtil.d(LogUtil.TAG_AOD, this.mTag, "queryWeatherInfoIfNeeded: query task is still running, interrupt it");
            }
            this.mQueryTask.interrupt();
        }
        WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda0 = new WeatherTrigger$$ExternalSyntheticLambda0(0);
        weatherTrigger$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        Thread thread = new Thread(weatherTrigger$$ExternalSyntheticLambda0);
        this.mQueryTask = thread;
        thread.start();
    }

    public final void startSchedule(long j) {
        this.mAlarmManager.cancel(this);
        this.mOnAlarmTime = 0L;
        long jCurrentTimeMillis = j - System.currentTimeMillis();
        if (LogUtil.getNormalDebug()) {
            String str = this.mTag;
            StringBuilder sbM = TimerSpan$$ExternalSyntheticOutline0.m(j, "startSchedule: nextQueryTime= ", ", delayTime= ");
            sbM.append(jCurrentTimeMillis);
            LogUtil.d(LogUtil.TAG_AOD, str, sbM.toString());
        }
        if (jCurrentTimeMillis > 0) {
            this.mOnAlarmTime = j;
            this.mAlarmManager.setExact(2, SystemClock.elapsedRealtime() + jCurrentTimeMillis, "Bitmoji#WeatherTrigger", this, this.mBitmojiManager.getHandler());
        }
    }

    public final void updateCurrentWeather() {
        int currentTime = getCurrentTime();
        if (LogUtil.getNormalDebug()) {
            MediaProjectionPermissionActivity$$ExternalSyntheticOutline0.m(currentTime, "updateCurrentWeather: currentTime= ", LogUtil.TAG_AOD, this.mTag);
        }
        synchronized (this.mWeatherData) {
            try {
                long j = currentTime;
                WeatherInfo weatherInfo = (WeatherInfo) this.mWeatherData.get(j);
                if (weatherInfo != null) {
                    this.mCurrentWeatherCode = weatherInfo.getWeatherCode();
                    int iIndexOfKey = this.mWeatherData.indexOfKey(j);
                    if (iIndexOfKey == 0) {
                        this.mLastWeatherCode = this.mCurrentWeatherCode;
                    } else {
                        this.mLastWeatherCode = ((WeatherInfo) this.mWeatherData.valueAt(iIndexOfKey - 1)).getWeatherCode();
                    }
                    if (iIndexOfKey == this.mWeatherData.size() - 1) {
                        this.mNextWeatherCode = this.mCurrentWeatherCode;
                    } else {
                        this.mNextWeatherCode = ((WeatherInfo) this.mWeatherData.valueAt(iIndexOfKey + 1)).getWeatherCode();
                    }
                } else {
                    this.mNextWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
                    this.mLastWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
                    this.mCurrentWeatherCode = DescriptorProtos.Edition.EDITION_UNSTABLE_VALUE;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
