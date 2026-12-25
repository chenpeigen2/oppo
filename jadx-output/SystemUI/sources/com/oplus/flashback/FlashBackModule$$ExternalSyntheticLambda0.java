package com.oplus.flashback;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Handler;
import com.android.systemui.R;
import com.oplus.flashback.base.BgHandlerThread;
import com.oplus.flashback.manager.ConfigurationManager;
import com.oplus.flashback.manager.DisplayConfigurationManager;
import com.oplus.flashback.manager.FlashBackManager;
import com.oplus.flashback.manager.FlavorsHelper;
import com.oplus.flashback.manager.OplusTrackManager;
import com.oplus.flashback.manager.RusManager;
import com.oplus.flashback.manager.panel.FlashViewsWindowManager;
import com.oplus.flashback.monitor.MonitorManager;
import com.oplus.flashback.utils.DumpHelper;
import com.oplus.flashback.utils.LogUtils;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final /* synthetic */ class FlashBackModule$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ int f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ Application f$2;

    @Override // java.lang.Runnable
    public final void run() {
        int i = this.f$0;
        boolean z = this.f$1;
        Application application = this.f$2;
        FlavorsHelper.INSTANCE.getClass();
        FlavorsHelper.init(i, z);
        FlashBackDisplay flashBackDisplay = FlashBackDisplay.getInstance();
        flashBackDisplay.getClass();
        Configuration configuration = new Configuration(application.getResources().getConfiguration());
        Handler handler = BgHandlerThread.getInstance().getHandler();
        FlashBackDisplay$$ExternalSyntheticLambda0 flashBackDisplay$$ExternalSyntheticLambda0 = new FlashBackDisplay$$ExternalSyntheticLambda0();
        flashBackDisplay$$ExternalSyntheticLambda0.f$0 = flashBackDisplay;
        VarHandle.storeStoreFence();
        handler.post(flashBackDisplay$$ExternalSyntheticLambda0);
        configuration.densityDpi = flashBackDisplay.mDefaultDensityDpi;
        configuration.fontScale = 1.0f;
        LogUtils.i("FlashBackDisplay", "configuration : " + configuration.densityDpi);
        flashBackDisplay.mApp = application;
        flashBackDisplay.mContext = application.getBaseContext().createConfigurationContext(configuration);
        Context context = FlashBackDisplay.getInstance().getContext();
        ConfigurationManager.INSTANCE.initEnv(context);
        DisplayConfigurationManager.INSTANCE.init(context);
        FlashBackManager.INSTANCE.onServiceCreated(context);
        FlashViewsWindowManager.getInstance(context);
        MonitorManager monitorManager = MonitorManager.getInstance();
        monitorManager.mContext = context;
        if (context != null) {
            if (!FlavorsHelper.isExpRegion) {
                monitorManager.mDomainList.clear();
                monitorManager.mDomainList.add("publictransit");
                monitorManager.mDomainList.add("ridehailing");
                monitorManager.registerAndQuerySwitchStateForAutoNavi();
                List list = MonitorManager.CONTENTS_AUTO_NAVI_TAKE_TAXI;
                list.clear();
                list.addAll(Arrays.asList(monitorManager.mContext.getResources().getStringArray(R.array.contents_auto_navi_take_taxi)));
            }
            LogUtils.d("MonitorManager", "initContext to checkAndEnableMainSwitch !");
            monitorManager.checkAndEnableMainSwitch();
        }
        OplusTrackManager.INSTANCE.initTracker(application);
        DumpHelper.INSTANCE.initEnv(application.getApplicationContext());
        RusManager.INSTANCE.init(application.getApplicationContext());
        LogUtils.i(FlashBackModule.TAG, "load initSuccess !");
        FlashBackModule.isInitSuccess = true;
    }
}
