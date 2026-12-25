package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusHomeButtonWakeUpCuiObserver extends AbstractObserver {
    public static final OplusHomeButtonWakeUpCuiObserver INSTANCE = new OplusHomeButtonWakeUpCuiObserver();
    public static int homeButtonWakeUpCuiState;

    public final boolean getHomeOcrScreenEnable() {
        return homeButtonWakeUpCuiState == 1;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_VIRTUAL_KEY_LONG_PRESS_HOME;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSecureUri(getKey());
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        homeButtonWakeUpCuiState = NavBarSettingsValueProxy.Companion.getVirtualKeyLongPressHomeCuiEnable(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        homeButtonWakeUpCuiState = NavBarSettingsValueProxy.Companion.getVirtualKeyLongPressHomeCuiEnable(context);
    }
}
