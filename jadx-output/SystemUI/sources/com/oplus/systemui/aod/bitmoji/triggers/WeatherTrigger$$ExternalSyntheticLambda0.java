package com.oplus.systemui.aod.bitmoji.triggers;

import android.net.Uri;
import android.os.Handler;
import android.util.Log;
import com.oplus.systemui.aod.bitmoji.triggers.WeatherTrigger;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class WeatherTrigger$$ExternalSyntheticLambda0 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ WeatherTrigger f$0;

    public /* synthetic */ WeatherTrigger$$ExternalSyntheticLambda0(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.$r8$classId;
        WeatherTrigger weatherTrigger = this.f$0;
        switch (i) {
            case 0:
                ExecutorService executorServiceNewSingleThreadExecutor = Executors.newSingleThreadExecutor();
                WeatherTrigger.AnonymousClass1 anonymousClass1 = new WeatherTrigger.AnonymousClass1();
                anonymousClass1.this$0 = weatherTrigger;
                VarHandle.storeStoreFence();
                FutureTask futureTask = new FutureTask(anonymousClass1);
                executorServiceNewSingleThreadExecutor.execute(futureTask);
                try {
                    try {
                        try {
                            ArrayList arrayList = (ArrayList) futureTask.get(20L, TimeUnit.SECONDS);
                            synchronized (weatherTrigger.mWeatherData) {
                                try {
                                    weatherTrigger.mWeatherData.clear();
                                    if (arrayList.size() > 0) {
                                        int size = arrayList.size();
                                        int i2 = 0;
                                        while (i2 < size) {
                                            Object obj = arrayList.get(i2);
                                            i2++;
                                            WeatherTrigger.WeatherInfo weatherInfo = (WeatherTrigger.WeatherInfo) obj;
                                            weatherTrigger.mWeatherData.put(weatherInfo.getTime(), weatherInfo);
                                        }
                                    }
                                } finally {
                                }
                            }
                            int i3 = 1;
                            if (weatherTrigger.getHandler() != null) {
                                Handler handler = weatherTrigger.getHandler();
                                WeatherTrigger$$ExternalSyntheticLambda0 weatherTrigger$$ExternalSyntheticLambda0 = new WeatherTrigger$$ExternalSyntheticLambda0(i3);
                                weatherTrigger$$ExternalSyntheticLambda0.f$0 = weatherTrigger;
                                VarHandle.storeStoreFence();
                                handler.post(weatherTrigger$$ExternalSyntheticLambda0);
                            }
                            if (arrayList.size() > 0) {
                                weatherTrigger.mDataValid = true;
                                weatherTrigger.startSchedule((((WeatherTrigger.WeatherInfo) arrayList.get(arrayList.size() - 1)).getTime() + 3600) * 1000);
                            }
                            if (LogUtil.getNormalDebug()) {
                                LogUtil.d(LogUtil.TAG_AOD, weatherTrigger.mTag, "queryWeatherInfoIfNeeded: success, data valid= " + weatherTrigger.mDataValid);
                            }
                        } finally {
                            if (!weatherTrigger.mDataValid) {
                                weatherTrigger.startSchedule(System.currentTimeMillis() + 3600000);
                                if (LogUtil.getNormalDebug()) {
                                    LogUtil.d(LogUtil.TAG_AOD, weatherTrigger.mTag, "queryWeatherInfoIfNeeded: data is still invalid");
                                }
                            }
                        }
                    } catch (TimeoutException e) {
                        Log.e(weatherTrigger.mTag, "queryWeatherInfoIfNeeded: timeout", e);
                        executorServiceNewSingleThreadExecutor.shutdownNow();
                        if (!weatherTrigger.mDataValid) {
                            weatherTrigger.startSchedule(System.currentTimeMillis() + 3600000);
                            if (LogUtil.getNormalDebug()) {
                            }
                        }
                    }
                } catch (Exception e2) {
                    Log.e(weatherTrigger.mTag, "queryWeatherInfoIfNeeded: occur error", e2);
                    if (!weatherTrigger.mDataValid) {
                        weatherTrigger.startSchedule(System.currentTimeMillis() + 3600000);
                        if (LogUtil.getNormalDebug()) {
                        }
                    }
                }
                if (!weatherTrigger.mDataValid) {
                    weatherTrigger.startSchedule(System.currentTimeMillis() + 3600000);
                    if (LogUtil.getNormalDebug()) {
                        LogUtil.d(LogUtil.TAG_AOD, weatherTrigger.mTag, "queryWeatherInfoIfNeeded: data is still invalid");
                    }
                }
                weatherTrigger.mQueryTask = null;
                return;
            case 1:
                weatherTrigger.updateCurrentWeather();
                return;
            case 2:
                Uri uri = WeatherTrigger.WEATHER_INFO_CONTENT_URI;
                weatherTrigger.updateCurrentWeather();
                return;
            case 3:
                Uri uri2 = WeatherTrigger.WEATHER_INFO_CONTENT_URI;
                weatherTrigger.queryWeatherInfoIfNeeded();
                return;
            case 4:
                Uri uri3 = WeatherTrigger.WEATHER_INFO_CONTENT_URI;
                weatherTrigger.queryWeatherInfoIfNeeded();
                return;
            default:
                Uri uri4 = WeatherTrigger.WEATHER_INFO_CONTENT_URI;
                weatherTrigger.mAlarmManager.cancel(weatherTrigger);
                weatherTrigger.mOnAlarmTime = 0L;
                return;
        }
    }
}
