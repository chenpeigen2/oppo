package com.oplus.systemui.navigationbar.gesture.sidegesture;

import android.os.UserHandle;
import android.provider.Settings;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final /* synthetic */ class SideGestureConfiguration$$ExternalSyntheticLambda0 implements Runnable {
    public /* synthetic */ SideGestureConfiguration f$0;
    public /* synthetic */ int f$1;

    @Override // java.lang.Runnable
    public final void run() {
        SideGestureConfiguration sideGestureConfiguration = this.f$0;
        Settings.System.putIntForUser(sideGestureConfiguration.mContext.getContentResolver(), "side_gesture_area_width", this.f$1, UserHandle.myUserId());
    }
}
