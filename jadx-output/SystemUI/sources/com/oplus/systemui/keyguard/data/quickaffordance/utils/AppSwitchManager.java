package com.oplus.systemui.keyguard.data.quickaffordance.utils;

import android.content.Context;
import android.os.Handler;
import com.android.keyguard.OplusLockIconView$$ExternalSyntheticOutline0;
import com.oplus.app.OplusAppSwitchConfig;
import com.oplus.app.OplusAppSwitchManager;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class AppSwitchManager {
    private static final String AFFORDANCE_ACTIVITY_NAME = "com.oplus.wallpapers.themes.edit.ThemeEditActivity";
    private static final String AFFORDANCE_ACTIVITY_NAME_CONTROLS_FAV = "com.android.systemui.controls.management.ControlsFavoritingActivity";
    private static final String AFFORDANCE_ACTIVITY_NAME_PERSONAL = "com.oplus.wallpapers.personal.PersonalActivity";
    private static final String AFFORDANCE_ACTIVITY_NAME_PROVIDER_SELECTOR = "com.android.systemui.controls.management.ControlsProviderSelectorActivity";
    private static final String TAG = "AppSwitchManager";
    private static OplusAppSwitchManager.OnAppSwitchObserver launcherSwitchObserver;
    private static Runnable registerRunnable;
    public static int retryCount;
    public static final AppSwitchManager INSTANCE = new AppSwitchManager();
    private static Handler handler = new Handler();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.keyguard.data.quickaffordance.utils.AppSwitchManager$registerSwitchObserver$2, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass2 implements Runnable {
        public /* synthetic */ Context $context;
        public /* synthetic */ OplusAppSwitchManager.OnAppSwitchObserver $launcherSwitchObserver;

        @Override // java.lang.Runnable
        public final void run() {
            AppSwitchManager.retryCount++;
            OplusAppSwitchManager oplusAppSwitchManager = OplusAppSwitchManager.getInstance();
            Context context = this.$context;
            AppSwitchManager appSwitchManager = AppSwitchManager.INSTANCE;
            oplusAppSwitchManager.unregisterAppSwitchObserver(context, appSwitchManager.getLauncherSwitchObserver());
            appSwitchManager.registerSwitchObserver(this.$context, this.$launcherSwitchObserver);
        }
    }

    public final OplusAppSwitchManager.OnAppSwitchObserver getLauncherSwitchObserver() {
        return launcherSwitchObserver;
    }

    public final void registerSwitchObserver(Context context, OplusAppSwitchManager.OnAppSwitchObserver onAppSwitchObserver) {
        OplusAppSwitchConfig oplusAppSwitchConfig = new OplusAppSwitchConfig();
        ArrayList arrayList = new ArrayList();
        arrayList.add(AFFORDANCE_ACTIVITY_NAME);
        arrayList.add(AFFORDANCE_ACTIVITY_NAME_PERSONAL);
        arrayList.add(AFFORDANCE_ACTIVITY_NAME_PROVIDER_SELECTOR);
        arrayList.add(AFFORDANCE_ACTIVITY_NAME_CONTROLS_FAV);
        oplusAppSwitchConfig.addAppConfig(1, arrayList);
        boolean zRegisterAppSwitchObserver = OplusAppSwitchManager.getInstance().registerAppSwitchObserver(context, onAppSwitchObserver, oplusAppSwitchConfig);
        launcherSwitchObserver = onAppSwitchObserver;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid("Keyguard")) {
            OplusLockIconView$$ExternalSyntheticOutline0.m("register app switch observer result:", "AppSwitchManager-->", "SystemUi--Keyguard", zRegisterAppSwitchObserver);
        }
        if (zRegisterAppSwitchObserver || retryCount >= 10) {
            return;
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2();
        anonymousClass2.$context = context;
        anonymousClass2.$launcherSwitchObserver = onAppSwitchObserver;
        VarHandle.storeStoreFence();
        registerRunnable = anonymousClass2;
        handler.postDelayed(anonymousClass2, 500L);
    }

    public final void setLauncherSwitchObserver(OplusAppSwitchManager.OnAppSwitchObserver onAppSwitchObserver) {
        launcherSwitchObserver = onAppSwitchObserver;
    }

    public final void unregisterSwitchObserver(Context context) {
        Runnable runnable = registerRunnable;
        if (runnable != null) {
            handler.removeCallbacks(runnable);
        }
        OplusAppSwitchManager.getInstance().unregisterAppSwitchObserver(context, launcherSwitchObserver);
    }
}
