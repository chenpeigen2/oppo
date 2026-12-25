package com.oplus.systemui.navigationbar.observer;

import android.content.Context;
import android.net.Uri;
import com.oplus.systemui.navigationbar.gesture.proxy.NavBarSettingsValueProxy;
import com.oplusos.systemui.common.multiuser.MultiUserContentHelper;
import com.oplusos.systemui.common.observer.AbstractObserver;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SwipeSideGestureBackVibrateObserver extends AbstractObserver {
    public static final SwipeSideGestureBackVibrateObserver INSTANCE = new SwipeSideGestureBackVibrateObserver();
    public static int mSwipeSideEnableBackVibrate;

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public String getKey() {
        return NavBarSettingsValueProxy.KEY_SWIPE_SIDE_GESTURE_BACK_VIBRATE_ENABLE;
    }

    public final int getSwipeSideEnableBackVibrate() {
        return mSwipeSideEnableBackVibrate;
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
        mSwipeSideEnableBackVibrate = NavBarSettingsValueProxy.Companion.getSwipeSideEnableBackVibrate(context);
        super.onChange(z);
    }

    @Override // com.oplusos.systemui.common.observer.AbstractObserver
    public void onRegister(Context context) {
        super.onRegister(context);
        mSwipeSideEnableBackVibrate = NavBarSettingsValueProxy.Companion.getSwipeSideEnableBackVibrate(context);
    }
}
