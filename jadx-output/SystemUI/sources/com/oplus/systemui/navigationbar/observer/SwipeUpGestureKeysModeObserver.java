package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SwipeUpGestureKeysModeObserver extends AbstractObserver {
    public static final SwipeUpGestureKeysModeObserver INSTANCE = new SwipeUpGestureKeysModeObserver();
    public static int mSwipeUpGestureKeysMode;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_SWIPE_UP_GESTURE_KEYS_MODE;
    }

    public final int getSwipeUpGestureKeysMode() {
        return mSwipeUpGestureKeysMode;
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
        mSwipeUpGestureKeysMode = NavBarSettingsValueProxy.Companion.getSwipeUpGestureKeysMode(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        mSwipeUpGestureKeysMode = NavBarSettingsValueProxy.Companion.getSwipeUpGestureKeysMode(context);
    }
}
