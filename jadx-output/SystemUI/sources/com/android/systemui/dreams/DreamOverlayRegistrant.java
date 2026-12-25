package com.android.systemui.dreams;

import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.os.RemoteException;
import android.service.dreams.IDreamManager;
import android.util.Log;
import com.android.systemui.communal.domain.interactor.CommunalSettingsInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.log.core.LogMessage;
import com.android.systemui.shared.condition.Monitor;
import com.android.systemui.util.condition.ConditionalCoreStartable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class DreamOverlayRegistrant extends ConditionalCoreStartable {
    private final CommunalSettingsInteractor communalSettingsInteractor;
    private final Context context;
    public boolean currentRegisteredState;
    private final IDreamManager dreamManager;
    private final LogBuffer logBuffer;
    private final DreamLogger logger;
    private final ComponentName overlayServiceComponent;
    private final PackageManager packageManager;
    private final BroadcastReceiver receiver;
    public static final Companion Companion = new Companion();
    private static final String TAG = "DreamOverlayRegistrant";
    public static final boolean DEBUG = Log.isLoggable(TAG, 3);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public DreamOverlayRegistrant(Context context, ComponentName componentName, Monitor monitor, PackageManager packageManager, IDreamManager iDreamManager, CommunalSettingsInteractor communalSettingsInteractor, LogBuffer logBuffer) {
        super(monitor);
        this.context = context;
        this.overlayServiceComponent = componentName;
        this.packageManager = packageManager;
        this.dreamManager = iDreamManager;
        this.communalSettingsInteractor = communalSettingsInteractor;
        this.logBuffer = logBuffer;
        this.logger = new DreamLogger(logBuffer, TAG);
        this.receiver = new BroadcastReceiver() { // from class: com.android.systemui.dreams.DreamOverlayRegistrant$receiver$1
            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context2, Intent intent) {
                if (DreamOverlayRegistrant.DEBUG) {
                    Log.d("DreamOverlayRegistrant", "package changed receiver - onReceive");
                }
                this.this$0.registerOverlayService();
            }
        };
    }

    public final boolean getEnabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        if (this.packageManager.getComponentEnabledSetting(this.overlayServiceComponent) == 2) {
            return false;
        }
        return getEnabledInManifest$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() || this.packageManager.getComponentEnabledSetting(this.overlayServiceComponent) == 1;
    }

    public final boolean getEnabledInManifest$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core() {
        return this.packageManager.getServiceInfo(this.overlayServiceComponent, 640).enabled;
    }

    @Override // com.android.systemui.util.condition.ConditionalCoreStartable
    public final void onStart() {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_CHANGED");
        intentFilter.addDataScheme("package");
        intentFilter.addDataSchemeSpecificPart(this.overlayServiceComponent.getPackageName(), 0);
        this.context.registerReceiver(this.receiver, intentFilter);
        registerOverlayService();
        if (getEnabledInManifest$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()) {
            return;
        }
        if (this.packageManager.hasSystemFeature("android.hardware.type.automotive") || this.packageManager.hasSystemFeature("android.software.leanback") || this.packageManager.hasSystemFeature("android.software.leanback_only")) {
            if (DEBUG) {
                Log.d(TAG, "unsupported platform");
            }
        } else {
            if (this.packageManager.getComponentEnabledSetting(this.overlayServiceComponent) != 0) {
                return;
            }
            this.packageManager.setComponentEnabledSetting(this.overlayServiceComponent, 1, 1);
        }
    }

    public final void registerOverlayService() {
        boolean enabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
        String str;
        try {
            Log.d(TAG, "trying to find component:" + this.overlayServiceComponent);
            enabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getEnabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        } catch (PackageManager.NameNotFoundException unused) {
            Log.e(TAG, "could not find dream overlay service");
            enabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = false;
        }
        if (this.currentRegisteredState == enabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core) {
            return;
        }
        this.currentRegisteredState = enabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
        try {
            if (DEBUG) {
                if (enabled$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core) {
                    str = "registering dream overlay service:" + this.overlayServiceComponent;
                } else {
                    str = "clearing dream overlay service";
                }
                Log.d(TAG, str);
            }
            this.dreamManager.registerDreamOverlayService(this.currentRegisteredState ? this.overlayServiceComponent : null);
            DreamLogger dreamLogger = this.logger;
            boolean z = this.currentRegisteredState;
            dreamLogger.getClass();
            LogMessage logMessageObtain = dreamLogger.getBuffer().obtain(dreamLogger.getTag(), LogLevel.DEBUG, new DreamLogger$$ExternalSyntheticLambda0(2), null);
            logMessageObtain.setBool1(z);
            dreamLogger.getBuffer().commit(logMessageObtain);
        } catch (RemoteException e) {
            Log.e(TAG, "could not register dream overlay service:" + e);
        }
    }
}
