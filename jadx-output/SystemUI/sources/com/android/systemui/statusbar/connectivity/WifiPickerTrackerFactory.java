package com.android.systemui.statusbar.connectivity;

import android.app.admin.DevicePolicyManager;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SimpleClock;
import android.os.UserManager;
import android.security.advancedprotection.AdvancedProtectionManager;
import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.util.ArraySet;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import com.android.systemui.R;
import com.android.systemui.util.concurrency.ThreadFactory;
import com.android.systemui.util.concurrency.ThreadFactoryImpl;
import com.android.systemui.util.time.SystemClock;
import com.android.systemui.util.time.SystemClockImpl;
import com.android.wifitrackerlib.WifiPickerTracker;
import com.android.wifitrackerlib.WifiTrackerInjector;
import java.lang.invoke.VarHandle;
import java.time.Clock;
import java.time.ZoneOffset;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class WifiPickerTrackerFactory {
    public static final Companion Companion = new Companion();
    private final Context applicationContext;
    private final Clock clock;
    private final ConnectivityManager connectivityManager;
    private final Handler mainHandler;
    private final SystemClock systemClock;
    private final ThreadFactory threadFactory;
    private final WifiManager wifiManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class SafeWifiPickerTrackerHandler extends Handler {
        public static final Companion Companion = new Companion();
        private static final String PERMISSION_KEYWORD = "NETWORK_STACK";
        private static final String TAG = "WifiPickerTrackerFactory";
        private static final String WIFI_MANAGER_CLASS = "android.net.wifi.WifiManager";
        private static final String WIFI_TRACKERLIB_PREFIX = "com.android.wifitrackerlib.";
        private final String name;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes3.dex */
        public final class Companion {
        }

        public SafeWifiPickerTrackerHandler(Looper looper, String str) {
            super(looper);
            this.name = str;
        }

        @Override // android.os.Handler
        public void dispatchMessage(Message message) throws Throwable {
            Object objM10817constructorimpl;
            try {
                super.dispatchMessage(message);
                objM10817constructorimpl = Result.m10817constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                objM10817constructorimpl = Result.m10817constructorimpl(ResultKt.createFailure(th));
            }
            Throwable thM10818exceptionOrNullimpl = Result.m10818exceptionOrNullimpl(objM10817constructorimpl);
            if (thM10818exceptionOrNullimpl == null) {
                return;
            }
            Companion.getClass();
            SecurityException securityException = (SecurityException) SequencesKt___SequencesKt.firstOrNull(SequencesKt___SequencesKt.filter(SequencesKt__SequencesKt.generateSequence(thM10818exceptionOrNullimpl, new WifiPickerTrackerFactory$SafeWifiPickerTrackerHandler$Companion$$ExternalSyntheticLambda0()), WifiPickerTrackerFactory$SafeWifiPickerTrackerHandler$Companion$isKnownWifiTrackerSecurityFailure$$inlined$filterIsInstance$1.INSTANCE));
            if (securityException != null) {
                String message2 = securityException.getMessage();
                if (message2 == null) {
                    message2 = "";
                }
                if (StringsKt__StringsKt.contains((CharSequence) message2, (CharSequence) PERMISSION_KEYWORD, false)) {
                    for (StackTraceElement stackTraceElement : securityException.getStackTrace()) {
                        if (StringsKt__StringsJVMKt.startsWith(stackTraceElement.getClassName(), WIFI_TRACKERLIB_PREFIX, false) || Intrinsics.areEqual(stackTraceElement.getClassName(), WIFI_MANAGER_CLASS)) {
                            Log.w(TAG, "[" + this.name + "] Suppress wifitracker SecurityException", thM10818exceptionOrNullimpl);
                            return;
                        }
                    }
                }
            }
            throw thM10818exceptionOrNullimpl;
        }
    }

    public WifiPickerTrackerFactory(Context context, WifiManager wifiManager, ConnectivityManager connectivityManager, SystemClock systemClock, Handler handler, ThreadFactory threadFactory) {
        this.applicationContext = context;
        this.wifiManager = wifiManager;
        this.connectivityManager = connectivityManager;
        this.systemClock = systemClock;
        this.mainHandler = handler;
        this.threadFactory = threadFactory;
        ZoneOffset zoneOffset = ZoneOffset.UTC;
        this.clock = new SimpleClock(this) { // from class: com.android.systemui.statusbar.connectivity.WifiPickerTrackerFactory$clock$1
            public final /* synthetic */ WifiPickerTrackerFactory this$0;

            /* JADX WARN: Illegal instructions before constructor call */
            {
                ZoneOffset zoneOffset2 = ZoneOffset.UTC;
                this.this$0 = this;
                super(zoneOffset2);
            }

            public final long millis() {
                ((SystemClockImpl) this.this$0.systemClock).getClass();
                return android.os.SystemClock.elapsedRealtime();
            }
        };
    }

    public final WifiPickerTracker create(Context context, Lifecycle lifecycle, WifiPickerTracker.WifiPickerTrackerCallback wifiPickerTrackerCallback, String str) {
        if (this.wifiManager == null) {
            return null;
        }
        ThreadFactory threadFactory = this.threadFactory;
        String strM = FileProvider$$ExternalSyntheticOutline0.m("WifiPickerTracker-", str);
        ((ThreadFactoryImpl) threadFactory).getClass();
        HandlerThread handlerThread = new HandlerThread(strM);
        handlerThread.start();
        Looper looper = handlerThread.getLooper();
        looper.getClass();
        SafeWifiPickerTrackerHandler safeWifiPickerTrackerHandler = new SafeWifiPickerTrackerHandler(looper, str);
        WifiManager wifiManager = this.wifiManager;
        ConnectivityManager connectivityManager = this.connectivityManager;
        Handler handler = this.mainHandler;
        Clock clock = this.clock;
        WifiTrackerInjector wifiTrackerInjector = new WifiTrackerInjector();
        wifiTrackerInjector.mCachedWifiState = 1;
        wifiTrackerInjector.mCachedWifiManagerVerboseLoggingValue = false;
        wifiTrackerInjector.mIsVerboseLoggingDisabledByClient = false;
        wifiTrackerInjector.mIsAapmEnabled = false;
        wifiTrackerInjector.mContext = context;
        wifiTrackerInjector.mClock = clock;
        wifiTrackerInjector.mConnectivityManager = (ConnectivityManager) context.getSystemService(ConnectivityManager.class);
        wifiTrackerInjector.mIsDemoMode = UserManager.isDeviceInDemoMode(context);
        wifiTrackerInjector.mUserManager = (UserManager) context.getSystemService(UserManager.class);
        wifiTrackerInjector.mDevicePolicyManager = (DevicePolicyManager) context.getSystemService(DevicePolicyManager.class);
        wifiTrackerInjector.mNoAttributionAnnotationPackages = new ArraySet();
        for (String str2 : context.getString(R.string.wifitrackerlib_no_attribution_annotation_packages).split(",")) {
            ((ArraySet) wifiTrackerInjector.mNoAttributionAnnotationPackages).add(str2);
        }
        wifiTrackerInjector.mIsVerboseLoggingEnabledForUserdebug = context.getResources().getBoolean(R.bool.wifitrackerlib_enable_verbose_logging_for_userdebug) && Build.TYPE.equals("userdebug");
        AdvancedProtectionManager advancedProtectionManager = (AdvancedProtectionManager) wifiTrackerInjector.mContext.getSystemService(AdvancedProtectionManager.class);
        if (advancedProtectionManager != null) {
            wifiTrackerInjector.mIsAapmEnabled = advancedProtectionManager.isAdvancedProtectionEnabled();
        }
        VarHandle.storeStoreFence();
        return new WifiPickerTracker(wifiTrackerInjector, lifecycle, context, wifiManager, connectivityManager, handler, safeWifiPickerTrackerHandler, clock, 15000L, 10000L, wifiPickerTrackerCallback);
    }

    public final Context getContext() {
        return this.applicationContext;
    }

    public final boolean isSupported() {
        return this.wifiManager != null;
    }
}
