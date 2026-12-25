package com.oplus.systemui.keyguard.data.widgetinfo;

import android.app.AlarmManager;
import android.content.Context;
import android.os.Handler;
import com.android.systemui.util.AlarmTimeout;
import com.oplus.keyguard.utils.KeyguardUtils;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleClockControllerImpl;
import com.oplus.systemui.keyguard.clockstyle.KeyguardStyleWidgetUIControllerImpl;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class WidgetInfoUploadHelper {
    private static final String BASE_THEME_PACKAGE_NAME = "com.oplus.keyguard.clock.base";
    private static final String BIG_CLOCK_PKG_NAME = "com.oplus.keyguard.clock.big";
    private static final String DIGITAL_CLOCK_PKG_NAME = "com.oplus.keyguard.clock.digital";
    private static final String GALLERY_THEME_PACKAGE_NAME = "com.oplus.keyguard.clock.gallery";
    private static final String GRAFFITI_THEME_PACKAGE_NAME = "com.oplus.keyguard.clock.graffiti";
    private static final String MAGAZINE_THEME_PACKAGE_NAME = "com.oplus.keyguard.clock.magazine";
    private static final String TAG = "WidgetInfoUploadHelper";
    private static final String TEXT_CLOCK_PKG_NAME = "com.oplus.keyguard.clock.text";
    private Context context;
    private AlarmTimeout dailyAlarmTimeout;
    private Handler handler;
    private KeyguardStyleClockControllerImpl keyguardStyleClockController;
    private KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIController;
    public static final Companion Companion = new Companion();
    private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new WidgetInfoUploadHelper$$ExternalSyntheticLambda0());

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static /* synthetic */ void getInstance$annotations() {
        }

        public final WidgetInfoUploadHelper getInstance() {
            return (WidgetInfoUploadHelper) WidgetInfoUploadHelper.instance$delegate.getValue();
        }
    }

    public static final void access$uploadDailyWidgetInfoData(WidgetInfoUploadHelper widgetInfoUploadHelper) {
        AlarmTimeout alarmTimeout = widgetInfoUploadHelper.dailyAlarmTimeout;
        if (alarmTimeout != null) {
            alarmTimeout.schedule(2, 3, 86400000L);
        }
        KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl = widgetInfoUploadHelper.keyguardStyleWidgetUIController;
        if (keyguardStyleWidgetUIControllerImpl != null) {
            keyguardStyleWidgetUIControllerImpl.uploadWidgetInfo(widgetInfoUploadHelper.getKeyguardStyle());
        }
    }

    public static final WidgetInfoUploadHelper getInstance() {
        return Companion.getInstance();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private final int getKeyguardStyle() {
        KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl = this.keyguardStyleClockController;
        int i = -1;
        if (keyguardStyleClockControllerImpl != null) {
            String pkgForCurrentClock = keyguardStyleClockControllerImpl.getPkgForCurrentClock();
            switch (pkgForCurrentClock.hashCode()) {
                case -1135467652:
                    if (pkgForCurrentClock.equals("com.oplus.keyguard.clock.gallery")) {
                        i = 1;
                        break;
                    }
                    break;
                case 95541991:
                    if (pkgForCurrentClock.equals(BASE_THEME_PACKAGE_NAME)) {
                        i = 0;
                        break;
                    }
                    break;
                case 96082243:
                    if (pkgForCurrentClock.equals("com.oplus.keyguard.clock.text")) {
                        i = 7;
                        break;
                    }
                    break;
                case 721328706:
                    if (pkgForCurrentClock.equals(DIGITAL_CLOCK_PKG_NAME)) {
                        i = 6;
                        break;
                    }
                    break;
                case 874480810:
                    if (pkgForCurrentClock.equals("com.oplus.keyguard.clock.magazine")) {
                        i = 2;
                        break;
                    }
                    break;
                case 1042461150:
                    if (pkgForCurrentClock.equals("com.oplus.keyguard.clock.graffiti")) {
                        i = 3;
                        break;
                    }
                    break;
                case 1665650218:
                    if (pkgForCurrentClock.equals(BIG_CLOCK_PKG_NAME)) {
                        i = 5;
                        break;
                    }
                    break;
            }
        }
        Context context = this.context;
        if (context == null || KeyguardUtils.Companion.isDefaultKeyguardInSettings(context)) {
            return i;
        }
        return 4;
    }

    public final void init(Context context, Handler handler, KeyguardStyleClockControllerImpl keyguardStyleClockControllerImpl, KeyguardStyleWidgetUIControllerImpl keyguardStyleWidgetUIControllerImpl) {
        this.context = context;
        this.handler = handler;
        this.keyguardStyleClockController = keyguardStyleClockControllerImpl;
        this.keyguardStyleWidgetUIController = keyguardStyleWidgetUIControllerImpl;
        Object systemService = context != null ? context.getSystemService("alarm") : null;
        AlarmManager alarmManager = systemService instanceof AlarmManager ? (AlarmManager) systemService : null;
        if (alarmManager == null) {
            return;
        }
        WidgetInfoUploadHelper$initDailyAlarm$1 widgetInfoUploadHelper$initDailyAlarm$1 = new WidgetInfoUploadHelper$initDailyAlarm$1();
        widgetInfoUploadHelper$initDailyAlarm$1.this$0 = this;
        VarHandle.storeStoreFence();
        AlarmTimeout alarmTimeout = new AlarmTimeout(alarmManager, widgetInfoUploadHelper$initDailyAlarm$1, TAG, this.handler);
        this.dailyAlarmTimeout = alarmTimeout;
        alarmTimeout.schedule(2, 3, 86400000L);
    }
}
