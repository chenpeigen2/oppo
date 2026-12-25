package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SwipeUpGestureBarTypeObserver extends AbstractObserver {
    public static final SwipeUpGestureBarTypeObserver INSTANCE = new SwipeUpGestureBarTypeObserver();
    public static int mSwipeUpGestureBarType;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_SWIPE_UP_GESTURE_BAR_TYPE;
    }

    public final int getSwipeUpGestureBarType() {
        return mSwipeUpGestureBarType;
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
        mSwipeUpGestureBarType = NavBarSettingsValueProxy.Companion.getSwipeUpGestureBarType(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        mSwipeUpGestureBarType = NavBarSettingsValueProxy.Companion.getSwipeUpGestureBarType(context);
    }
}
