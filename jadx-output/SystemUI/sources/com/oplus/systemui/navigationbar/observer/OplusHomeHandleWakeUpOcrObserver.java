package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusHomeHandleWakeUpOcrObserver extends AbstractObserver {
    public static final OplusHomeHandleWakeUpOcrObserver INSTANCE = new OplusHomeHandleWakeUpOcrObserver();
    public static int OPLUS_HOME_HANDLE_WAKE_UP_OCR = -1;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.OPLUS_HOME_HANDLE_WAKE_UP_OCR;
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
        OPLUS_HOME_HANDLE_WAKE_UP_OCR = NavBarSettingsValueProxy.Companion.getNavbarHandlerOcrEnable(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        OPLUS_HOME_HANDLE_WAKE_UP_OCR = NavBarSettingsValueProxy.Companion.getNavbarHandlerOcrEnable(context);
    }
}
