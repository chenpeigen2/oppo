package com.oplus.systemui.keyguard.clock;

import android.content.ContentResolver;
import android.content.Context;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.LayoutInflater;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.keyguard.OplusKeyguardDependencyEx;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.android.keyguard.base.OplusKeyguardCtrl$$ExternalSyntheticOutline0;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.settingslib.utils.ThreadUtils;
import com.android.systemui.Dependency;
import com.android.systemui.DependencyEx;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import com.android.systemui.colorextraction.SysuiColorExtractor;
import com.android.systemui.keyguard.WakefulnessLifecycle;
import com.android.systemui.keyguard.anim.transition.OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0;
import com.android.systemui.keyguard.clockstyle.IKeyguardStyleClockController;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockProvider;
import com.android.systemui.plugins.keyguard.ui.clocks.ClockSettings;
import com.oplus.keyguard.KeyguardVFXController$$ExternalSyntheticOutline0;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clock.ClockSwitchHelper;
import com.oplus.systemui.keyguard.clock.WeatherInfoParseHelper;
import com.oplus.systemui.keyguard.data.personalise.observer.DualClockShowingStateObserver;
import com.oplus.systemui.keyguard.settingsvalue.ClockSettingsValueProxy;
import com.oplus.systemui.qs.observer.SuperPowerSaveSettingsObserver;
import com.oplus.systemui.shared.clocks.DualClockProvider;
import com.oplus.systemui.shared.clocks.RedHorizontalSingleClockProvider;
import com.oplus.systemui.shared.clocks.SingleClockProvider;
import com.oplusos.keyguard.utils.KgdLogUtil;
import com.oplusos.systemui.common.feature.FlavorTwoFeatureOption;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.util.BrandUtils;
import com.oplusos.systemui.common.util.LogUtil;
import com.oplusos.systemui.common.util.OplusTrackProxyUtil;
import com.oplusos.systemui.common.util.SystemUIThreadUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class ClockSwitchHelper {
    public static final Companion Companion = new Companion();
    private static final String EVENT_KEYGUARD_LAND_CLOCK = "keyguard_land_clock";
    private static final String EVENT_KEYGUARD_LAND_CLOCK_TITLE = "keyguard_land_clock_type";
    private static final String INVALID_ERROR_CODE_PREFIX = "-4100";
    private static final String KEY_SUPPORT_SECOND_CITY = "setting_support_second_city";
    private static final String PARAM_ERROR_CODE = "errorCode";
    private static final String SP_KEY_IS_LOCATED_CITY_VALID = "sp.is_located_city_valid";
    private static final String TAG = "ClockSwitchHelper";
    private static ClockSwitchHelper instance;
    public volatile boolean isLocatedCityValid;
    public volatile boolean isQueryCompleted;
    public volatile boolean isTimeZoneSame;
    private WeatherInfoParseHelper.WeatherInfo locatedWeatherInfoCache;
    private final KeyguardUpdateMonitorCallback mCallback;
    private Context mContext;
    private final ContentObserver mDualClockMainSwitchObserver;
    public volatile boolean mDualClockMainSwitchOn;
    public volatile boolean mDualClockOnScreenLock;
    private final ContentObserver mDualClockOnScreenLockObserver;
    private final ContentObserver mLandClockMainSwitchObserver;
    public volatile boolean mLandClockMainSwitchOn;
    private final ContentObserver mLocatedCityChangeObserver;
    private final ContentObserver mLocatedCityValidObserver;
    private final ContentObserver mResidentCityChangeObserver;
    private final Lazy mSupportNewDualClock$delegate;
    private WeatherInfoParseHelper.WeatherInfo residentWeatherInfoCache;
    private final Runnable timeoutRunnable;
    private final HashMap<Integer, Pair<WeatherInfoParseHelper.WeatherInfo, WeatherInfoParseHelper.WeatherInfo>> userWeatherInfoCache;
    private final WakefulnessLifecycle.Observer wakefulnessObserver;
    private final Object weatherLock;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$1, reason: invalid class name */
    /* loaded from: classes2.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ ClockSwitchHelper this$0;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() throws Throwable {
            boolean z = false;
            switch (this.$r8$classId) {
                case 0:
                    Context context = this.this$0.mContext;
                    if (context != null) {
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        KeyguardUtils.Companion companion = KeyguardUtils.Companion;
                        clockSwitchHelper.isTimeZoneSame = companion.getBooleanSpValues(context, String.valueOf(KeyguardUpdateMonitor.getCurrentUser()), true);
                        clockSwitchHelper.isLocatedCityValid = companion.getBooleanSpValues(context, ClockSwitchHelper.SP_KEY_IS_LOCATED_CITY_VALID, true);
                        break;
                    }
                    break;
                case 1:
                    ((KeyguardUpdateMonitor) Dependency.sDependency.getDependencyInner(KeyguardUpdateMonitor.class)).registerCallback(this.this$0.mCallback);
                    break;
                case 2:
                    this.this$0.recordDualTimeZoneDiff();
                    break;
                case 3:
                    ClockSwitchHelper.access$queryWeatherInfo(this.this$0);
                    ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(2);
                    anonymousClass1.this$0 = clockSwitchHelper2;
                    VarHandle.storeStoreFence();
                    ThreadUtils.postOnMainThread(anonymousClass1);
                    break;
                case 4:
                    this.this$0.refreshClockType(true);
                    break;
                case 5:
                    ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                    Context context2 = clockSwitchHelper3.mContext;
                    if (context2 != null && !KeyguardUtils.Companion.getBooleanSpValues(context2, String.valueOf(KeyguardUpdateMonitor.getCurrentUser()), true)) {
                        z = true;
                    }
                    clockSwitchHelper3.isTimeZoneSame = !z;
                    KgdLogUtil.i(ClockSwitchHelper.TAG, "locatedWeatherInfoCache: " + this.this$0.getLocatedWeatherInfoCache() + ", residentWeatherInfoCache: " + this.this$0.getResidentWeatherInfoCache() + ", isTimeZoneSame: " + this.this$0.isTimeZoneSame);
                    ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                    AnonymousClass1 anonymousClass12 = new AnonymousClass1(4);
                    anonymousClass12.this$0 = clockSwitchHelper4;
                    VarHandle.storeStoreFence();
                    ThreadUtils.postOnMainThread(anonymousClass12);
                    break;
                case 6:
                    Context context3 = this.this$0.mContext;
                    if (context3 != null) {
                        ClockSwitchHelper clockSwitchHelper5 = this.this$0;
                        KgdLogUtil.i(ClockSwitchHelper.TAG, "persist isTimeZoneSame isTimeZoneSame=" + clockSwitchHelper5.isTimeZoneSame + ", currentUser = " + KeyguardUpdateMonitor.getCurrentUser());
                        KeyguardUtils.Companion.setBooleanSpValues(context3, String.valueOf(KeyguardUpdateMonitor.getCurrentUser()), clockSwitchHelper5.isTimeZoneSame);
                        break;
                    }
                    break;
                case 7:
                    if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                        Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->timeoutRunnable");
                    }
                    this.this$0.isQueryCompleted = true;
                    break;
                case 8:
                    Context context4 = this.this$0.mContext;
                    if (context4 != null) {
                        KeyguardUtils.Companion.setBooleanSpValues(context4, ClockSwitchHelper.SP_KEY_IS_LOCATED_CITY_VALID, this.this$0.isLocatedCityValid);
                        break;
                    }
                    break;
                case 9:
                    this.this$0.recordDualTimeZoneDiff();
                    this.this$0.refreshClockType(true);
                    break;
                case 10:
                    ClockSwitchHelper.access$queryWeatherInfo(this.this$0);
                    ClockSwitchHelper clockSwitchHelper6 = this.this$0;
                    AnonymousClass1 anonymousClass13 = new AnonymousClass1(9);
                    anonymousClass13.this$0 = clockSwitchHelper6;
                    VarHandle.storeStoreFence();
                    ThreadUtils.postOnMainThread(anonymousClass13);
                    break;
                default:
                    boolean zAreEqual = Intrinsics.areEqual(ClockSettingsValueProxy.Companion.getKeyguardShouldShowDualClock(this.this$0.mContext), "1");
                    ClockSwitchHelper clockSwitchHelper7 = this.this$0;
                    if ((clockSwitchHelper7.mDualClockMainSwitchOn && clockSwitchHelper7.mDualClockOnScreenLock && !clockSwitchHelper7.isTimeZoneSame && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) != zAreEqual) {
                        this.this$0.refreshClockTypeSyn(false);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
        public final ClockSwitchHelper getInstance(Context context) {
            ClockSwitchHelper clockSwitchHelper;
            ClockSwitchHelper clockSwitchHelper2 = ClockSwitchHelper.instance;
            if (clockSwitchHelper2 != null) {
                return clockSwitchHelper2;
            }
            synchronized (ClockSwitchHelper.class) {
                clockSwitchHelper = ClockSwitchHelper.instance;
                if (clockSwitchHelper == null) {
                    clockSwitchHelper = new ClockSwitchHelper(context.getApplicationContext());
                    ClockSwitchHelper.instance = clockSwitchHelper;
                }
            }
            return clockSwitchHelper;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$refreshClockType$1, reason: invalid class name and case insensitive filesystem */
    /* loaded from: classes2.dex */
    public final class RunnableC20601 implements Runnable {
        public /* synthetic */ boolean $reload;
        public /* synthetic */ ClockSwitchHelper this$0;

        @Override // java.lang.Runnable
        public final void run() {
            this.this$0.refreshClockTypeSyn(this.$reload);
        }
    }

    public static boolean $r8$lambda$YqnyEFBRUdRNwkZJOhgtjq7BvQE(ClockSwitchHelper clockSwitchHelper) throws Settings.SettingNotFoundException {
        Context context = clockSwitchHelper.mContext;
        if (context == null) {
            return false;
        }
        try {
            KgdLogUtil.i(TAG, "supportNewDualClock:" + Settings.Secure.getInt(context.getContentResolver(), KEY_SUPPORT_SECOND_CITY));
            return true;
        } catch (Settings.SettingNotFoundException e) {
            KgdLogUtil.e(TAG, "supportNewDualClock SettingNotFoundException:", e);
            return false;
        } catch (Exception e2) {
            KgdLogUtil.e(TAG, "supportNewDualClock exception:", e2);
            return false;
        }
    }

    public ClockSwitchHelper(Context context) {
        boolean z;
        String str;
        Object objM10817constructorimpl;
        Unit unit;
        ClockSwitchHelper$$ExternalSyntheticLambda0 clockSwitchHelper$$ExternalSyntheticLambda0 = new ClockSwitchHelper$$ExternalSyntheticLambda0();
        clockSwitchHelper$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mSupportNewDualClock$delegate = LazyKt__LazyJVMKt.lazy(clockSwitchHelper$$ExternalSyntheticLambda0);
        this.weatherLock = new Object();
        this.userWeatherInfoCache = new HashMap<>();
        final int i = 1;
        this.isTimeZoneSame = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(7);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.timeoutRunnable = anonymousClass1;
        final Handler handler = new Handler();
        final int i2 = 2;
        ContentObserver contentObserver = new ContentObserver(this, handler) { // from class: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$mLocatedCityValidObserver$1
            public final /* synthetic */ ClockSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                switch (i2) {
                    case 1:
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.mDualClockMainSwitchOn = ClockSettingsValueProxy.Companion.getDualClockEnable(clockSwitchHelper.mContext) == 1;
                        KgdLogUtil.i("ClockSwitchHelper", "mDualClockMainSwitchObserver switch change " + this.this$0.mDualClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        this.this$0.refreshClockType(true);
                        break;
                    case 2:
                        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                        clockSwitchHelper2.mDualClockOnScreenLock = ClockSettingsValueProxy.Companion.getDualClockOnScreenLock(clockSwitchHelper2.mContext) == 1;
                        ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("mDualClockOnScreenLockObserver switch change ", "ClockSwitchHelper-->", "SystemUi--Keyguard", clockSwitchHelper3.mDualClockOnScreenLock);
                        }
                        this.this$0.refreshClockType(true);
                        break;
                    case 3:
                        ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                        clockSwitchHelper4.mLandClockMainSwitchOn = clockSwitchHelper4.getLandMainSwitchOn();
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                            this.this$0.refreshClockType(true);
                        }
                        KgdLogUtil.i("ClockSwitchHelper", "mLandClockMainSwitchObserver switch change " + this.this$0.mLandClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        HashMap map = new HashMap();
                        map.put("keyguard_land_clock_type", Integer.toString(this.this$0.mLandClockMainSwitchOn ? 1 : 0));
                        OplusTrackProxyUtil.onCommon(this.this$0.mContext, "20082003", "keyguard_land_clock", map);
                        break;
                    case 4:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityChangeObserver change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    case 5:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mResidentCityChangeObserver switch change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    default:
                        super.onChange(z2);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri) {
                switch (i2) {
                    case 0:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityValidObserver change");
                        }
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.isLocatedCityValid = !((uri != null ? uri.getQueryParameter("errorCode") : null) != null ? StringsKt__StringsJVMKt.startsWith(r4, "-4100", false) : false);
                        ClockSwitchHelper.AnonymousClass1 anonymousClass12 = new ClockSwitchHelper.AnonymousClass1(8);
                        anonymousClass12.this$0 = clockSwitchHelper;
                        VarHandle.storeStoreFence();
                        ThreadUtils.postOnBackgroundThread(anonymousClass12);
                        if (clockSwitchHelper.mDualClockMainSwitchOn && clockSwitchHelper.mDualClockOnScreenLock && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->update LocatedCity valid");
                            }
                            clockSwitchHelper.recordDualTimeZoneDiff();
                            clockSwitchHelper.refreshClockType(true);
                            break;
                        }
                        break;
                    default:
                        super.onChange(z2, uri);
                        break;
                }
            }
        };
        this.mDualClockOnScreenLockObserver = contentObserver;
        final Handler handler2 = new Handler();
        ContentObserver contentObserver2 = new ContentObserver(this, handler2) { // from class: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$mLocatedCityValidObserver$1
            public final /* synthetic */ ClockSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                switch (i) {
                    case 1:
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.mDualClockMainSwitchOn = ClockSettingsValueProxy.Companion.getDualClockEnable(clockSwitchHelper.mContext) == 1;
                        KgdLogUtil.i("ClockSwitchHelper", "mDualClockMainSwitchObserver switch change " + this.this$0.mDualClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        this.this$0.refreshClockType(true);
                        break;
                    case 2:
                        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                        clockSwitchHelper2.mDualClockOnScreenLock = ClockSettingsValueProxy.Companion.getDualClockOnScreenLock(clockSwitchHelper2.mContext) == 1;
                        ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("mDualClockOnScreenLockObserver switch change ", "ClockSwitchHelper-->", "SystemUi--Keyguard", clockSwitchHelper3.mDualClockOnScreenLock);
                        }
                        this.this$0.refreshClockType(true);
                        break;
                    case 3:
                        ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                        clockSwitchHelper4.mLandClockMainSwitchOn = clockSwitchHelper4.getLandMainSwitchOn();
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                            this.this$0.refreshClockType(true);
                        }
                        KgdLogUtil.i("ClockSwitchHelper", "mLandClockMainSwitchObserver switch change " + this.this$0.mLandClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        HashMap map = new HashMap();
                        map.put("keyguard_land_clock_type", Integer.toString(this.this$0.mLandClockMainSwitchOn ? 1 : 0));
                        OplusTrackProxyUtil.onCommon(this.this$0.mContext, "20082003", "keyguard_land_clock", map);
                        break;
                    case 4:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityChangeObserver change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    case 5:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mResidentCityChangeObserver switch change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    default:
                        super.onChange(z2);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri) {
                switch (i) {
                    case 0:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityValidObserver change");
                        }
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.isLocatedCityValid = !((uri != null ? uri.getQueryParameter("errorCode") : null) != null ? StringsKt__StringsJVMKt.startsWith(r4, "-4100", false) : false);
                        ClockSwitchHelper.AnonymousClass1 anonymousClass12 = new ClockSwitchHelper.AnonymousClass1(8);
                        anonymousClass12.this$0 = clockSwitchHelper;
                        VarHandle.storeStoreFence();
                        ThreadUtils.postOnBackgroundThread(anonymousClass12);
                        if (clockSwitchHelper.mDualClockMainSwitchOn && clockSwitchHelper.mDualClockOnScreenLock && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->update LocatedCity valid");
                            }
                            clockSwitchHelper.recordDualTimeZoneDiff();
                            clockSwitchHelper.refreshClockType(true);
                            break;
                        }
                        break;
                    default:
                        super.onChange(z2, uri);
                        break;
                }
            }
        };
        this.mDualClockMainSwitchObserver = contentObserver2;
        final Handler handler3 = new Handler();
        final int i3 = 3;
        ContentObserver contentObserver3 = new ContentObserver(this, handler3) { // from class: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$mLocatedCityValidObserver$1
            public final /* synthetic */ ClockSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                switch (i3) {
                    case 1:
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.mDualClockMainSwitchOn = ClockSettingsValueProxy.Companion.getDualClockEnable(clockSwitchHelper.mContext) == 1;
                        KgdLogUtil.i("ClockSwitchHelper", "mDualClockMainSwitchObserver switch change " + this.this$0.mDualClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        this.this$0.refreshClockType(true);
                        break;
                    case 2:
                        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                        clockSwitchHelper2.mDualClockOnScreenLock = ClockSettingsValueProxy.Companion.getDualClockOnScreenLock(clockSwitchHelper2.mContext) == 1;
                        ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("mDualClockOnScreenLockObserver switch change ", "ClockSwitchHelper-->", "SystemUi--Keyguard", clockSwitchHelper3.mDualClockOnScreenLock);
                        }
                        this.this$0.refreshClockType(true);
                        break;
                    case 3:
                        ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                        clockSwitchHelper4.mLandClockMainSwitchOn = clockSwitchHelper4.getLandMainSwitchOn();
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                            this.this$0.refreshClockType(true);
                        }
                        KgdLogUtil.i("ClockSwitchHelper", "mLandClockMainSwitchObserver switch change " + this.this$0.mLandClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        HashMap map = new HashMap();
                        map.put("keyguard_land_clock_type", Integer.toString(this.this$0.mLandClockMainSwitchOn ? 1 : 0));
                        OplusTrackProxyUtil.onCommon(this.this$0.mContext, "20082003", "keyguard_land_clock", map);
                        break;
                    case 4:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityChangeObserver change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    case 5:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mResidentCityChangeObserver switch change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    default:
                        super.onChange(z2);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri) {
                switch (i3) {
                    case 0:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityValidObserver change");
                        }
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.isLocatedCityValid = !((uri != null ? uri.getQueryParameter("errorCode") : null) != null ? StringsKt__StringsJVMKt.startsWith(r4, "-4100", false) : false);
                        ClockSwitchHelper.AnonymousClass1 anonymousClass12 = new ClockSwitchHelper.AnonymousClass1(8);
                        anonymousClass12.this$0 = clockSwitchHelper;
                        VarHandle.storeStoreFence();
                        ThreadUtils.postOnBackgroundThread(anonymousClass12);
                        if (clockSwitchHelper.mDualClockMainSwitchOn && clockSwitchHelper.mDualClockOnScreenLock && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->update LocatedCity valid");
                            }
                            clockSwitchHelper.recordDualTimeZoneDiff();
                            clockSwitchHelper.refreshClockType(true);
                            break;
                        }
                        break;
                    default:
                        super.onChange(z2, uri);
                        break;
                }
            }
        };
        this.mLandClockMainSwitchObserver = contentObserver3;
        final Handler handler4 = new Handler();
        final int i4 = 0;
        ContentObserver contentObserver4 = new ContentObserver(this, handler4) { // from class: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$mLocatedCityValidObserver$1
            public final /* synthetic */ ClockSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                switch (i4) {
                    case 1:
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.mDualClockMainSwitchOn = ClockSettingsValueProxy.Companion.getDualClockEnable(clockSwitchHelper.mContext) == 1;
                        KgdLogUtil.i("ClockSwitchHelper", "mDualClockMainSwitchObserver switch change " + this.this$0.mDualClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        this.this$0.refreshClockType(true);
                        break;
                    case 2:
                        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                        clockSwitchHelper2.mDualClockOnScreenLock = ClockSettingsValueProxy.Companion.getDualClockOnScreenLock(clockSwitchHelper2.mContext) == 1;
                        ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("mDualClockOnScreenLockObserver switch change ", "ClockSwitchHelper-->", "SystemUi--Keyguard", clockSwitchHelper3.mDualClockOnScreenLock);
                        }
                        this.this$0.refreshClockType(true);
                        break;
                    case 3:
                        ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                        clockSwitchHelper4.mLandClockMainSwitchOn = clockSwitchHelper4.getLandMainSwitchOn();
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                            this.this$0.refreshClockType(true);
                        }
                        KgdLogUtil.i("ClockSwitchHelper", "mLandClockMainSwitchObserver switch change " + this.this$0.mLandClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        HashMap map = new HashMap();
                        map.put("keyguard_land_clock_type", Integer.toString(this.this$0.mLandClockMainSwitchOn ? 1 : 0));
                        OplusTrackProxyUtil.onCommon(this.this$0.mContext, "20082003", "keyguard_land_clock", map);
                        break;
                    case 4:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityChangeObserver change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    case 5:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mResidentCityChangeObserver switch change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    default:
                        super.onChange(z2);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri) {
                switch (i4) {
                    case 0:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityValidObserver change");
                        }
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.isLocatedCityValid = !((uri != null ? uri.getQueryParameter("errorCode") : null) != null ? StringsKt__StringsJVMKt.startsWith(r4, "-4100", false) : false);
                        ClockSwitchHelper.AnonymousClass1 anonymousClass12 = new ClockSwitchHelper.AnonymousClass1(8);
                        anonymousClass12.this$0 = clockSwitchHelper;
                        VarHandle.storeStoreFence();
                        ThreadUtils.postOnBackgroundThread(anonymousClass12);
                        if (clockSwitchHelper.mDualClockMainSwitchOn && clockSwitchHelper.mDualClockOnScreenLock && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->update LocatedCity valid");
                            }
                            clockSwitchHelper.recordDualTimeZoneDiff();
                            clockSwitchHelper.refreshClockType(true);
                            break;
                        }
                        break;
                    default:
                        super.onChange(z2, uri);
                        break;
                }
            }
        };
        this.mLocatedCityValidObserver = contentObserver4;
        final Handler handler5 = new Handler();
        final int i5 = 5;
        ContentObserver contentObserver5 = new ContentObserver(this, handler5) { // from class: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$mLocatedCityValidObserver$1
            public final /* synthetic */ ClockSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                switch (i5) {
                    case 1:
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.mDualClockMainSwitchOn = ClockSettingsValueProxy.Companion.getDualClockEnable(clockSwitchHelper.mContext) == 1;
                        KgdLogUtil.i("ClockSwitchHelper", "mDualClockMainSwitchObserver switch change " + this.this$0.mDualClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        this.this$0.refreshClockType(true);
                        break;
                    case 2:
                        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                        clockSwitchHelper2.mDualClockOnScreenLock = ClockSettingsValueProxy.Companion.getDualClockOnScreenLock(clockSwitchHelper2.mContext) == 1;
                        ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("mDualClockOnScreenLockObserver switch change ", "ClockSwitchHelper-->", "SystemUi--Keyguard", clockSwitchHelper3.mDualClockOnScreenLock);
                        }
                        this.this$0.refreshClockType(true);
                        break;
                    case 3:
                        ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                        clockSwitchHelper4.mLandClockMainSwitchOn = clockSwitchHelper4.getLandMainSwitchOn();
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                            this.this$0.refreshClockType(true);
                        }
                        KgdLogUtil.i("ClockSwitchHelper", "mLandClockMainSwitchObserver switch change " + this.this$0.mLandClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        HashMap map = new HashMap();
                        map.put("keyguard_land_clock_type", Integer.toString(this.this$0.mLandClockMainSwitchOn ? 1 : 0));
                        OplusTrackProxyUtil.onCommon(this.this$0.mContext, "20082003", "keyguard_land_clock", map);
                        break;
                    case 4:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityChangeObserver change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    case 5:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mResidentCityChangeObserver switch change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    default:
                        super.onChange(z2);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri) {
                switch (i5) {
                    case 0:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityValidObserver change");
                        }
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.isLocatedCityValid = !((uri != null ? uri.getQueryParameter("errorCode") : null) != null ? StringsKt__StringsJVMKt.startsWith(r4, "-4100", false) : false);
                        ClockSwitchHelper.AnonymousClass1 anonymousClass12 = new ClockSwitchHelper.AnonymousClass1(8);
                        anonymousClass12.this$0 = clockSwitchHelper;
                        VarHandle.storeStoreFence();
                        ThreadUtils.postOnBackgroundThread(anonymousClass12);
                        if (clockSwitchHelper.mDualClockMainSwitchOn && clockSwitchHelper.mDualClockOnScreenLock && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->update LocatedCity valid");
                            }
                            clockSwitchHelper.recordDualTimeZoneDiff();
                            clockSwitchHelper.refreshClockType(true);
                            break;
                        }
                        break;
                    default:
                        super.onChange(z2, uri);
                        break;
                }
            }
        };
        this.mResidentCityChangeObserver = contentObserver5;
        final Handler handler6 = new Handler();
        final int i6 = 4;
        ContentObserver contentObserver6 = new ContentObserver(this, handler6) { // from class: com.oplus.systemui.keyguard.clock.ClockSwitchHelper$mLocatedCityValidObserver$1
            public final /* synthetic */ ClockSwitchHelper this$0;

            {
                this.this$0 = this;
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2) {
                switch (i6) {
                    case 1:
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.mDualClockMainSwitchOn = ClockSettingsValueProxy.Companion.getDualClockEnable(clockSwitchHelper.mContext) == 1;
                        KgdLogUtil.i("ClockSwitchHelper", "mDualClockMainSwitchObserver switch change " + this.this$0.mDualClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        this.this$0.refreshClockType(true);
                        break;
                    case 2:
                        ClockSwitchHelper clockSwitchHelper2 = this.this$0;
                        clockSwitchHelper2.mDualClockOnScreenLock = ClockSettingsValueProxy.Companion.getDualClockOnScreenLock(clockSwitchHelper2.mContext) == 1;
                        ClockSwitchHelper clockSwitchHelper3 = this.this$0;
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            OplusLockIconView$$ExternalSyntheticOutline0.m("mDualClockOnScreenLockObserver switch change ", "ClockSwitchHelper-->", "SystemUi--Keyguard", clockSwitchHelper3.mDualClockOnScreenLock);
                        }
                        this.this$0.refreshClockType(true);
                        break;
                    case 3:
                        ClockSwitchHelper clockSwitchHelper4 = this.this$0;
                        clockSwitchHelper4.mLandClockMainSwitchOn = clockSwitchHelper4.getLandMainSwitchOn();
                        FlavorTwoFeatureOption.INSTANCE.getClass();
                        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
                            this.this$0.refreshClockType(true);
                        }
                        KgdLogUtil.i("ClockSwitchHelper", "mLandClockMainSwitchObserver switch change " + this.this$0.mLandClockMainSwitchOn + ", user: " + KeyguardUpdateMonitor.getCurrentUser());
                        HashMap map = new HashMap();
                        map.put("keyguard_land_clock_type", Integer.toString(this.this$0.mLandClockMainSwitchOn ? 1 : 0));
                        OplusTrackProxyUtil.onCommon(this.this$0.mContext, "20082003", "keyguard_land_clock", map);
                        break;
                    case 4:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityChangeObserver change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    case 5:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mResidentCityChangeObserver switch change");
                        }
                        this.this$0.updateWeatherInfo();
                        break;
                    default:
                        super.onChange(z2);
                        break;
                }
            }

            @Override // android.database.ContentObserver
            public void onChange(boolean z2, Uri uri) {
                switch (i6) {
                    case 0:
                        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->mLocatedCityValidObserver change");
                        }
                        ClockSwitchHelper clockSwitchHelper = this.this$0;
                        clockSwitchHelper.isLocatedCityValid = !((uri != null ? uri.getQueryParameter("errorCode") : null) != null ? StringsKt__StringsJVMKt.startsWith(r4, "-4100", false) : false);
                        ClockSwitchHelper.AnonymousClass1 anonymousClass12 = new ClockSwitchHelper.AnonymousClass1(8);
                        anonymousClass12.this$0 = clockSwitchHelper;
                        VarHandle.storeStoreFence();
                        ThreadUtils.postOnBackgroundThread(anonymousClass12);
                        if (clockSwitchHelper.mDualClockMainSwitchOn && clockSwitchHelper.mDualClockOnScreenLock && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
                            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->update LocatedCity valid");
                            }
                            clockSwitchHelper.recordDualTimeZoneDiff();
                            clockSwitchHelper.refreshClockType(true);
                            break;
                        }
                        break;
                    default:
                        super.onChange(z2, uri);
                        break;
                }
            }
        };
        this.mLocatedCityChangeObserver = contentObserver6;
        ClockSwitchHelper$wakefulnessObserver$1 clockSwitchHelper$wakefulnessObserver$1 = new ClockSwitchHelper$wakefulnessObserver$1();
        clockSwitchHelper$wakefulnessObserver$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.wakefulnessObserver = clockSwitchHelper$wakefulnessObserver$1;
        ClockSwitchHelper$mCallback$1 clockSwitchHelper$mCallback$1 = new ClockSwitchHelper$mCallback$1();
        clockSwitchHelper$mCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mCallback = clockSwitchHelper$mCallback$1;
        this.mContext = context;
        AnonymousClass1 anonymousClass12 = new AnonymousClass1(i4);
        anonymousClass12.this$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass12);
        Context context2 = this.mContext;
        if (context2 != null) {
            MultiUserContentHelper.Companion companion = MultiUserContentHelper.Companion;
            companion.registerForUserSwitch(context2, companion.getSecureUri(ClockSettingsValueProxy.ENABLE_DUAL_CLOCK_SWITCH), false, contentObserver2, -1);
            Uri secureUri = companion.getSecureUri("enable_land_clock_screen_clock_switch");
            str = TAG;
            companion.registerForUserSwitch(context2, secureUri, false, contentObserver3, -1);
            z = false;
            companion.registerForUserSwitch(context2, companion.getSecureUri(ClockSettingsValueProxy.ENABLE_DUAL_CLOCK_SCREEN_CLOCK_SWITCH), false, contentObserver, -1);
            ClockSettingsValueProxy.Companion companion2 = ClockSettingsValueProxy.Companion;
            companion.registerForUserSwitch(context2, companion2.getURI_LOCATED_DATA(), false, contentObserver6, -1);
            companion.registerForUserSwitch(context2, companion2.getURI_LOCATED_VALID_DATA(), false, contentObserver4, -1);
            try {
                ContentResolver contentResolver = context2.getContentResolver();
                if (contentResolver != null) {
                    contentResolver.registerContentObserver(companion2.getURI_RESIDENT_DATA(), true, contentObserver5, -1);
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                objM10817constructorimpl = Result.m10817constructorimpl(unit);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl != null) {
                OplusTransitionExtendedInfoUtil$$ExternalSyntheticOutline0.m("residentCityChangeObserver exception=", thM10818exceptionOrNullimpl.getMessage(), str);
            }
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
                Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->startObserver success");
            }
        } else {
            z = false;
            str = TAG;
        }
        updateWeatherInfo();
        ClockSettingsValueProxy.Companion companion3 = ClockSettingsValueProxy.Companion;
        this.mDualClockMainSwitchOn = companion3.getDualClockEnable(this.mContext) == 1 ? true : z;
        this.mDualClockOnScreenLock = companion3.getDualClockOnScreenLock(this.mContext) == 1 ? true : z;
        this.mLandClockMainSwitchOn = getLandMainSwitchOn();
        boolean z2 = this.mDualClockMainSwitchOn;
        boolean z3 = this.mDualClockOnScreenLock;
        boolean z4 = this.mLandClockMainSwitchOn;
        boolean z5 = this.isTimeZoneSame;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("init value mDualClockMainSwitchOn: ", ", mDualClockOnScreenLock: ", ", mLandClockMainSwitchOn: ", z2, z3);
        sbM.append(z4);
        sbM.append(", isTimeZoneSame: ");
        sbM.append(z5);
        KgdLogUtil.i(str, sbM.toString());
        Handler mainHandler = SystemUIThreadUtil.getMainHandler();
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(i);
        anonymousClass13.this$0 = this;
        VarHandle.storeStoreFence();
        mainHandler.post(anonymousClass13);
        ((WakefulnessLifecycle) Dependency.sDependency.getDependencyInner(WakefulnessLifecycle.class)).addObserver(this.wakefulnessObserver);
    }

    public static final void access$queryWeatherInfo(ClockSwitchHelper clockSwitchHelper) throws Throwable {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            Log.d("SystemUi--Keyguard", "ClockSwitchHelper-->queryWeatherInfo");
        }
        SystemUIThreadUtil.removeCallbacksInWorkThread(clockSwitchHelper.timeoutRunnable);
        SystemUIThreadUtil.sWorkHandler.postDelayed(clockSwitchHelper.timeoutRunnable, 5000L);
        WeatherInfoParseHelper.Companion companion = WeatherInfoParseHelper.Companion;
        WeatherInfoParseHelper.WeatherInfo weatherInfo = companion.getInstance().parseWeatherInfo(clockSwitchHelper.mContext, false);
        WeatherInfoParseHelper.WeatherInfo weatherInfo2 = companion.getInstance().parseWeatherInfo(clockSwitchHelper.mContext, true);
        synchronized (clockSwitchHelper.weatherLock) {
            clockSwitchHelper.locatedWeatherInfoCache = weatherInfo;
            clockSwitchHelper.residentWeatherInfoCache = weatherInfo2;
            if (weatherInfo != null && weatherInfo2 != null) {
                clockSwitchHelper.userWeatherInfoCache.put(Integer.valueOf(KeyguardUpdateMonitor.getCurrentUser()), new Pair<>(clockSwitchHelper.locatedWeatherInfoCache, clockSwitchHelper.residentWeatherInfoCache));
            }
        }
        clockSwitchHelper.isQueryCompleted = true;
        SystemUIThreadUtil.removeCallbacksInWorkThread(clockSwitchHelper.timeoutRunnable);
    }

    public static String formatToJson(String str) {
        try {
            return ClockSettings.Companion.toJson(new ClockSettings(str, null, null, 6, null)).toString();
        } catch (JSONException e) {
            KgdLogUtil.e(TAG, "Failed migrating settings value to JSON format", e);
            return "";
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean getLandMainSwitchOn() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
            if (ClockSettingsValueProxy.Companion.getLandClockEnable(this.mContext) != 0) {
                return false;
            }
        } else if (ClockSettingsValueProxy.Companion.getLandClockEnable(this.mContext) != 1) {
            return false;
        }
        return true;
    }

    private final boolean getMSupportNewDualClock() {
        return ((Boolean) this.mSupportNewDualClock$delegate.getValue()).booleanValue();
    }

    private final Pair<String, String> getTimeZones() {
        String targetTimeZone;
        String timezoneId;
        WeatherInfoParseHelper.WeatherInfo locatedWeatherInfo = getLocatedWeatherInfo();
        WeatherInfoParseHelper.WeatherInfo residentWeatherInfo = getResidentWeatherInfo();
        if (getMSupportNewDualClock()) {
            targetTimeZone = DualClockUtils.getLocalTimeZone();
        } else {
            String timezoneId2 = locatedWeatherInfo != null ? locatedWeatherInfo.getTimezoneId() : null;
            KeyguardVFXController$$ExternalSyntheticOutline0.m("getTimeZones not support new dual clock:", timezoneId2, TAG);
            if (timezoneId2 == null) {
                return null;
            }
            targetTimeZone = DualClockUtils.getTargetTimeZone(timezoneId2);
        }
        return new Pair<>(targetTimeZone, (residentWeatherInfo == null || (timezoneId = residentWeatherInfo.getTimezoneId()) == null) ? targetTimeZone : DualClockUtils.getTargetTimeZone(timezoneId));
    }

    public final List<ClockProvider> buildAllClockProviders(SysuiColorExtractor sysuiColorExtractor) {
        ArrayList arrayList = new ArrayList();
        Context context = this.mContext;
        if (context == null) {
            return arrayList;
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(context);
        Context context2 = this.mContext;
        layoutInflaterFrom.getClass();
        arrayList.add(new DualClockProvider(context2, layoutInflaterFrom, sysuiColorExtractor));
        arrayList.add(new RedHorizontalSingleClockProvider(this.mContext, layoutInflaterFrom, sysuiColorExtractor));
        arrayList.add(new SingleClockProvider(this.mContext, layoutInflaterFrom, sysuiColorExtractor));
        OplusKeyguardCtrl$$ExternalSyntheticOutline0.m("build ", arrayList.size(), BrandUtils.getBrandProductCode(), " providers in total for flavor: ", TAG);
        return arrayList;
    }

    public final WeatherInfoParseHelper.WeatherInfo getLocatedWeatherInfo() {
        return this.locatedWeatherInfoCache;
    }

    public final WeatherInfoParseHelper.WeatherInfo getLocatedWeatherInfoCache() {
        return this.locatedWeatherInfoCache;
    }

    public final WeatherInfoParseHelper.WeatherInfo getResidentWeatherInfo() {
        return this.residentWeatherInfoCache;
    }

    public final WeatherInfoParseHelper.WeatherInfo getResidentWeatherInfoCache() {
        return this.residentWeatherInfoCache;
    }

    public final void recordDualTimeZoneDiff() {
        String timezoneId;
        OplusLockIconView$$ExternalSyntheticOutline0.m5137m("recordDualTimeZoneDiff supportNewDualClock=", TAG, getMSupportNewDualClock());
        Pair<String, String> timeZones = getTimeZones();
        if (timeZones != null) {
            String str = (String) timeZones.component1();
            String str2 = (String) timeZones.component2();
            boolean z = this.isLocatedCityValid;
            StringBuilder sbM = ExifInterface$$ExternalSyntheticOutline1.m("recordDualTimeZoneDiff locatedTimeZone=", str, " residentTimeZone=", str2, " locatedCityValid=");
            sbM.append(z);
            KgdLogUtil.i(TAG, sbM.toString());
            int length = str2.length() - 1;
            int i = 0;
            boolean z2 = false;
            while (i <= length) {
                boolean z3 = Intrinsics.compare((int) str2.charAt(!z2 ? i : length), 32) <= 0;
                if (z2) {
                    if (!z3) {
                        break;
                    } else {
                        length--;
                    }
                } else if (z3) {
                    i++;
                } else {
                    z2 = true;
                }
            }
            String string = str2.subSequence(i, length + 1).toString();
            int length2 = str.length() - 1;
            int i2 = 0;
            boolean z4 = false;
            while (i2 <= length2) {
                boolean z5 = Intrinsics.compare((int) str.charAt(!z4 ? i2 : length2), 32) <= 0;
                if (z4) {
                    if (!z5) {
                        break;
                    } else {
                        length2--;
                    }
                } else if (z5) {
                    i2++;
                } else {
                    z4 = true;
                }
            }
            this.isTimeZoneSame = Intrinsics.areEqual(string, str.subSequence(i2, length2 + 1).toString());
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(6);
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            ThreadUtils.postOnBackgroundThread(anonymousClass1);
            IKeyguardStyleClockController keyguardStyleClockController = ((OplusKeyguardDependencyEx) DependencyEx.sDependency.getDependency(OplusKeyguardDependencyEx.class)).getKeyguardStyleClockController();
            Bundle bundle = new Bundle();
            WeatherInfoParseHelper.WeatherInfo locatedWeatherInfo = getLocatedWeatherInfo();
            bundle.putString("localCity", locatedWeatherInfo != null ? locatedWeatherInfo.getLocalCityName() : null);
            WeatherInfoParseHelper.WeatherInfo residentWeatherInfo = getResidentWeatherInfo();
            bundle.putString("residentCity", residentWeatherInfo != null ? residentWeatherInfo.getLocalCityName() : null);
            WeatherInfoParseHelper.WeatherInfo residentWeatherInfo2 = getResidentWeatherInfo();
            if (residentWeatherInfo2 != null && (timezoneId = residentWeatherInfo2.getTimezoneId()) != null) {
                str2 = timezoneId;
            }
            bundle.putString("residentTimeZone", str2);
            bundle.putBoolean("isLocatedCityValid", this.isLocatedCityValid);
            keyguardStyleClockController.setDualClockCityAndTimeZone(bundle);
        }
    }

    public final void refreshClockType(boolean z) {
        if (!this.isQueryCompleted) {
            KgdLogUtil.i(TAG, "weatherInfo query not completed, skip refreshClockType");
            return;
        }
        RunnableC20601 runnableC20601 = new RunnableC20601();
        runnableC20601.this$0 = this;
        runnableC20601.$reload = z;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(runnableC20601);
    }

    public final void refreshClockTypeSyn(boolean z) {
        String toJson;
        boolean z2 = false;
        if (z) {
            ClockSettingsValueProxy.Companion companion = ClockSettingsValueProxy.Companion;
            this.mDualClockMainSwitchOn = companion.getDualClockEnable(this.mContext) == 1;
            this.mDualClockOnScreenLock = companion.getDualClockOnScreenLock(this.mContext) == 1;
        }
        if (this.mDualClockMainSwitchOn && this.mDualClockOnScreenLock && !this.isTimeZoneSame && !SuperPowerSaveSettingsObserver.Companion.getInstance().isSuperPowerSaveState) {
            z2 = true;
        }
        boolean zShouldShowLandClockForDualClock = z2 ? shouldShowLandClockForDualClock() : this.mLandClockMainSwitchOn;
        ClockSettingsValueProxy.Companion companion2 = ClockSettingsValueProxy.Companion;
        companion2.setKeyguardShouldShowDualClock(this.mContext, z2 ? "1" : "0");
        if (z2) {
            toJson = formatToJson(DualClockProvider.class.getName());
        } else {
            FlavorTwoFeatureOption.INSTANCE.getClass();
            toJson = (!FlavorTwoFeatureOption.isFlavorTwoDevice() || zShouldShowLandClockForDualClock) ? formatToJson(SingleClockProvider.class.getName()) : formatToJson(RedHorizontalSingleClockProvider.class.getName());
        }
        boolean z3 = this.isTimeZoneSame;
        boolean z4 = this.mDualClockMainSwitchOn;
        boolean z5 = this.mDualClockOnScreenLock;
        boolean z6 = this.mDualClockOnScreenLock;
        int currentUser = KeyguardUpdateMonitor.getCurrentUser();
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("isTimeZoneSame= ", " mDualClockMainSwitchOn= ", " mDualClockOnScreenLock= ", z3, z4);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" shouldShowDualClock= ", " landClockEnable= ", sbM, z5, z2);
        KeyguardLogger$$ExternalSyntheticOutline0.m(" OnScreen= ", " reload= ", sbM, zShouldShowLandClockForDualClock, z6);
        PromptIconState$$ExternalSyntheticOutline0.m(currentUser, " user ", " expected clock: ", sbM, z);
        KeyguardVFXController$$ExternalSyntheticOutline0.m(sbM, toJson, TAG);
        companion2.setCustomClockFace(this.mContext, toJson);
        Context context = this.mContext;
        if (context != null) {
            DualClockShowingStateObserver.Companion.putSettings(context, z2);
        }
    }

    public final boolean shouldShowLandClockForDualClock() {
        FlavorTwoFeatureOption.INSTANCE.getClass();
        if (FlavorTwoFeatureOption.isFlavorTwoDevice()) {
            return true;
        }
        return this.mLandClockMainSwitchOn;
    }

    public final void updateWeatherInfo() {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(10);
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        ThreadUtils.postOnBackgroundThread(anonymousClass1);
    }
}
