package com.oplus.systemui.statusbar.observer;

import android.net.Uri;
import android.os.Handler;
import com.oplus.systemui.statusbar.notification.helper.SuperPowerNotificationHelper;
import com.oplus.systemui.statusbar.notification.helper.SuperPowerNotificationHelper$$ExternalSyntheticLambda0;
import com.oplusos.systemui.common.observer.AbstractObserver;
import com.oplusos.systemui.common.settingsvalue.CommonSettingsValueProxy;
import com.oplusos.systemui.common.util.ThreadManager;
import java.lang.invoke.VarHandle;
import java.util.function.Function;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SuperPowerListSettingsObserver extends AbstractObserver {
    public static volatile SuperPowerListSettingsObserver sInstance;

    public static SuperPowerListSettingsObserver getInstance() {
        if (sInstance == null) {
            synchronized (SuperPowerListSettingsObserver.class) {
                try {
                    if (sInstance == null) {
                        sInstance = new SuperPowerListSettingsObserver();
                    }
                } finally {
                }
            }
        }
        return sInstance;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return CommonSettingsValueProxy.SUPER_POWER_SAVE_DESKTOP_APP_LIST;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Function<String, Uri> getUri() {
        return AbstractObserver.toSystemUri();
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        if (getContext() == null) {
            return;
        }
        SuperPowerNotificationHelper.getInstance(getContext()).updateSuperPowerList();
        SuperPowerNotificationHelper superPowerNotificationHelper = SuperPowerNotificationHelper.getInstance(getContext());
        superPowerNotificationHelper.getClass();
        if (ThreadManager.getInstance().getMainHandler() != null) {
            Handler mainHandler = ThreadManager.getInstance().getMainHandler();
            SuperPowerNotificationHelper$$ExternalSyntheticLambda0 superPowerNotificationHelper$$ExternalSyntheticLambda0 = new SuperPowerNotificationHelper$$ExternalSyntheticLambda0();
            superPowerNotificationHelper$$ExternalSyntheticLambda0.f$0 = superPowerNotificationHelper;
            VarHandle.storeStoreFence();
            mainHandler.post(superPowerNotificationHelper$$ExternalSyntheticLambda0);
        }
        super.onChange(z);
    }
}
