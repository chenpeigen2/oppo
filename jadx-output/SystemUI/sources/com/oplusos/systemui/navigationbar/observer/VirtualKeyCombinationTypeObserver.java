package com.oplusos.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class VirtualKeyCombinationTypeObserver extends AbstractObserver {
    public static final VirtualKeyCombinationTypeObserver INSTANCE = new VirtualKeyCombinationTypeObserver();
    public static int mVirtualKeyCombinationType;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_VIRTUAL_KEY_COMBINATION_TYPE;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public Uri getUri(Context context) {
        return MultiUserContentHelper.Companion.getSecureUri(getKey());
    }

    public final int getVirtualKeyCombinationType() {
        return mVirtualKeyCombinationType;
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public final void onChange(boolean z) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        int i = mVirtualKeyCombinationType;
        NavBarSettingsValueProxy.Companion companion = NavBarSettingsValueProxy.Companion;
        if (i != companion.getVirtualKeyCombinationType(context)) {
            mVirtualKeyCombinationType = companion.getVirtualKeyCombinationType(context);
            super.onChange(z);
        }
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        mVirtualKeyCombinationType = NavBarSettingsValueProxy.Companion.getVirtualKeyCombinationType(context);
    }
}
