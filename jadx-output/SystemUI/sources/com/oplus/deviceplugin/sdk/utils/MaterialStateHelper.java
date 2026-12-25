package com.oplus.deviceplugin.sdk.utils;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.oplus.systemui.volume.utils.material.VolumeMaterialCapability;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class MaterialStateHelper implements OnMaterialStateChangeListener {
    public static final MaterialStateHelper INSTANCE = new MaterialStateHelper();
    private static final String TAG = "MaterialStateHelper";
    private static Boolean lastNotifiedBlur;
    private static Boolean lastNotifiedStroke;
    private static final CopyOnWriteArrayList<OnSpotLightStateChangedListener> listeners;
    private static final Handler mainHandler;
    private static Context observeContext;
    public static volatile boolean registered;
    private static final MaterialStateHelper$settingsObserver$1 settingsObserver;
    public static volatile boolean settingsObserverRegistered;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public interface OnSpotLightStateChangedListener {
        void onSpotLightStateChanged();
    }

    /* renamed from: $r8$lambda$JkDaC_QIQ90Ip0DcBsgcwqspC-o, reason: not valid java name */
    public static void m9946$r8$lambda$JkDaC_QIQ90Ip0DcBsgcwqspCo(int i, boolean z) {
        if (i == 1 || i == 2 || i == 4) {
            PlatformUtils platformUtils = PlatformUtils.INSTANCE;
            COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
            cOUIMaterialStateManager.getClass();
            PlatformUtils.setSpotLightEffectEnable(!COUIMaterialStateManager.materialVersionCheck() ? false : cOUIMaterialStateManager.getMATERIAL_SPOTLIGHT_ENABLE$coui_support_effect_release());
            if (i == 4) {
                Iterator<T> it = listeners.iterator();
                while (it.hasNext()) {
                    ((OnSpotLightStateChangedListener) it.next()).onSpotLightStateChanged();
                }
            }
            INSTANCE.getClass();
            notifyIfAppearanceChanged("onMaterialStateChange flag=" + i + " newState=" + z);
        }
    }

    static {
        Handler handler = new Handler(Looper.getMainLooper());
        mainHandler = handler;
        listeners = new CopyOnWriteArrayList<>();
        settingsObserver = new MaterialStateHelper$settingsObserver$1(handler);
    }

    public static final void access$onSettingsChanged(MaterialStateHelper materialStateHelper) {
        materialStateHelper.getClass();
        Context context = observeContext;
        if (context == null) {
            return;
        }
        PlatformUtils.refreshBlurStrokeEnable(context);
        notifyIfAppearanceChanged("onChange");
    }

    public static void notifyIfAppearanceChanged(String str) {
        Context context = observeContext;
        if (context == null) {
            return;
        }
        boolean zIsBlurStrokeEnable = PlatformUtils.isBlurStrokeEnable(context);
        boolean zIsEffectiveMaterialBlurEnable = PlatformUtils.isEffectiveMaterialBlurEnable(context);
        if (Boolean.valueOf(zIsBlurStrokeEnable).equals(lastNotifiedStroke) && Boolean.valueOf(zIsEffectiveMaterialBlurEnable).equals(lastNotifiedBlur)) {
            PluginLog.INSTANCE.d(TAG, str + " skip unchanged strokeEnable=" + zIsBlurStrokeEnable + " blurEnable=" + zIsEffectiveMaterialBlurEnable);
            return;
        }
        lastNotifiedStroke = Boolean.valueOf(zIsBlurStrokeEnable);
        lastNotifiedBlur = Boolean.valueOf(zIsEffectiveMaterialBlurEnable);
        PluginLog pluginLog = PluginLog.INSTANCE;
        CopyOnWriteArrayList<OnSpotLightStateChangedListener> copyOnWriteArrayList = listeners;
        pluginLog.d(TAG, str + " strokeEnable=" + zIsBlurStrokeEnable + " blurEnable=" + zIsEffectiveMaterialBlurEnable + ", notifying " + copyOnWriteArrayList.size() + " listeners");
        Iterator<T> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            ((OnSpotLightStateChangedListener) it.next()).onSpotLightStateChanged();
        }
    }

    public final void addOnSpotLightStateChangedListener(OnSpotLightStateChangedListener onSpotLightStateChangedListener) {
        CopyOnWriteArrayList<OnSpotLightStateChangedListener> copyOnWriteArrayList = listeners;
        copyOnWriteArrayList.add(onSpotLightStateChangedListener);
        PluginLog.INSTANCE.d(TAG, "addOnSpotLightStateChangedListener: listeners.size=" + copyOnWriteArrayList.size());
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public CharSequence onDump() {
        return TAG;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        Handler handler = mainHandler;
        MaterialStateHelper$$ExternalSyntheticLambda0 materialStateHelper$$ExternalSyntheticLambda0 = new MaterialStateHelper$$ExternalSyntheticLambda0();
        materialStateHelper$$ExternalSyntheticLambda0.f$0 = i;
        materialStateHelper$$ExternalSyntheticLambda0.f$1 = z;
        VarHandle.storeStoreFence();
        handler.post(materialStateHelper$$ExternalSyntheticLambda0);
    }

    public final void registerIfNeeded(Context context) {
        if (!settingsObserverRegistered) {
            synchronized (this) {
                if (!settingsObserverRegistered) {
                    Context contextCreateCurrentUserContext = PluginUtils.createCurrentUserContext(context);
                    observeContext = contextCreateCurrentUserContext;
                    ContentResolver contentResolver = contextCreateCurrentUserContext.getContentResolver();
                    Uri uriFor = Settings.System.getUriFor("system_material_blur_enable");
                    MaterialStateHelper$settingsObserver$1 materialStateHelper$settingsObserver$1 = settingsObserver;
                    contentResolver.registerContentObserver(uriFor, true, materialStateHelper$settingsObserver$1);
                    contentResolver.registerContentObserver(Settings.System.getUriFor(VolumeMaterialCapability.MATERIAL_STROKE_ENABLE_KEY), true, materialStateHelper$settingsObserver$1);
                    PlatformUtils.refreshBlurStrokeEnable(contextCreateCurrentUserContext);
                    settingsObserverRegistered = true;
                    PluginLog.INSTANCE.d(TAG, "registerMaterialSettingsObserver: blur and stroke observers registered");
                }
            }
        }
        if (registered) {
            return;
        }
        synchronized (this) {
            if (registered) {
                return;
            }
            COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
            cOUIMaterialStateManager.getClass();
            if (COUIMaterialStateManager.materialVersionCheck()) {
                cOUIMaterialStateManager.registerMaterialStateObserver(context, 7);
                cOUIMaterialStateManager.addOnMaterialStateChangedListener(this);
                registered = true;
                PluginLog.INSTANCE.d(TAG, "registerIfNeeded: material state observer registered");
            }
        }
    }

    public final void removeOnSpotLightStateChangedListener(OnSpotLightStateChangedListener onSpotLightStateChangedListener) {
        CopyOnWriteArrayList<OnSpotLightStateChangedListener> copyOnWriteArrayList = listeners;
        copyOnWriteArrayList.remove(onSpotLightStateChangedListener);
        PluginLog.INSTANCE.d(TAG, "removeOnSpotLightStateChangedListener: listeners.size=" + copyOnWriteArrayList.size());
    }
}
