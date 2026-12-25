package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class SwipeSideGestureBarTypeObserver extends AbstractObserver {
    public static final SwipeSideGestureBarTypeObserver INSTANCE = new SwipeSideGestureBarTypeObserver();
    public static int mSwipeSideGestureBarType;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_SWIPE_SIDE_GESTURE_BAR_TYPE;
    }

    public final int getSwipeSideGestureBarType() {
        return mSwipeSideGestureBarType;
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
        mSwipeSideGestureBarType = NavBarSettingsValueProxy.Companion.getSwipeSideGestureBarType(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        mSwipeSideGestureBarType = NavBarSettingsValueProxy.Companion.getSwipeSideGestureBarType(context);
    }
}
