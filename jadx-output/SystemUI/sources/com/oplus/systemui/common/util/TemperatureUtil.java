package com.oplus.systemui.common.util;

import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.IBinder;
import android.os.Parcel;
import android.util.Log;
import com.android.systemui.keyguard.KeyguardService$$ExternalSyntheticOutline0;
import com.android.systemui.plugins.keyguard.data.model.WeatherData;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.wrapper.os.ServiceManager;
import com.oplusos.systemui.common.util.LogUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class TemperatureUtil {
    private static final String DESCRIPTOR = "com.oplus.horae.IHoraeService";
    public static final TemperatureUtil INSTANCE = new TemperatureUtil();
    private static final Lazy IS_HORAE_ENABLE$delegate = LazyKt__LazyJVMKt.lazy(new TemperatureUtil$$ExternalSyntheticLambda0());
    private static final String SERVICE_NAME = "horae";
    private static final String TAG = "TemperatureUtil";

    public static final float getCurrentBatteryTemperature(Context context) {
        Object objM10817constructorimpl;
        Intent intentRegisterReceiver = context != null ? context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED")) : null;
        if (intentRegisterReceiver == null) {
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "TemperatureUtil-->getCurrentBatteryTemperature: intent is null!");
            }
            return -1.0f;
        }
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(Integer.valueOf(intentRegisterReceiver.getIntExtra(WeatherData.TEMPERATURE_KEY, Integer.MAX_VALUE)));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = Integer.MAX_VALUE;
        }
        int iIntValue = ((Number) objM10817constructorimpl).intValue();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            KeyguardService$$ExternalSyntheticOutline0.m(iIntValue, "getCurrentBatteryTemperature: temperature=", "TemperatureUtil-->", "SystemUi--Keyguard");
        }
        if (iIntValue == Integer.MAX_VALUE) {
            return -1.0f;
        }
        return iIntValue / 10.0f;
    }

    private static final float getCurrentSkinTemperature() {
        Object objM10817constructorimpl;
        Object objM10817constructorimpl2;
        float f = -1.0f;
        if (!INSTANCE.getIS_HORAE_ENABLE()) {
            return -1.0f;
        }
        try {
            objM10817constructorimpl = Result.m10817constructorimpl(ServiceManager.checkService(SERVICE_NAME));
        } catch (Throwable th) {
            objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
        }
        if (objM10817constructorimpl instanceof Result.Failure) {
            objM10817constructorimpl = null;
        }
        IBinder iBinder = (IBinder) objM10817constructorimpl;
        if (iBinder == null) {
            return -1.0f;
        }
        Parcel parcelObtain = Parcel.obtain();
        Parcel parcelObtain2 = Parcel.obtain();
        try {
            parcelObtain.writeInterfaceToken(DESCRIPTOR);
            iBinder.transact(17, parcelObtain, parcelObtain2, 0);
            f = parcelObtain2.readFloat();
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "TemperatureUtil-->".concat("getCurrentSkinTemperature: currentSkinTemperature=" + f));
            }
            objM10817constructorimpl2 = Result.m10817constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            objM10817constructorimpl2 = Result.m10817constructorimpl(ResultKt.createFailure(th2));
        }
        Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl2);
        if (thM10818exceptionOrNullimpl != null) {
            KeyguardVFXController$$ExternalSyntheticOutline0.m("getCurrentSkinTemperature failure! ", TAG, thM10818exceptionOrNullimpl);
        }
        parcelObtain2.recycle();
        parcelObtain.recycle();
        return f;
    }

    public static final synchronized float getCurrentTemperature(Context context) {
        Float fValueOf;
        try {
            float currentSkinTemperature = getCurrentSkinTemperature();
            fValueOf = Float.valueOf(currentSkinTemperature);
            if (currentSkinTemperature <= 0.0f) {
                fValueOf = null;
            }
        } catch (Throwable th) {
            throw th;
        }
        return fValueOf != null ? fValueOf.floatValue() : getCurrentBatteryTemperature(context);
    }

    private final boolean getIS_HORAE_ENABLE() {
        return ((Boolean) IS_HORAE_ENABLE$delegate.getValue()).booleanValue();
    }
}
