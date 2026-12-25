package com.android.systemui.camera;

import android.content.Context;
import android.os.Handler;
import com.android.systemui.camera.CameraGestureHelper;
import com.android.systemui.settings.UserTracker;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class CameraGestureHelper$userChangedCallback$1 implements UserTracker.Callback {
    public /* synthetic */ CameraGestureHelper this$0;

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onBeforeUserSwitching(int i, Runnable runnable) {
        super.onBeforeUserSwitching(i, runnable);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onProfilesChanged(List list) {
        super.onProfilesChanged(list);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public final void onUserChanged(int i, Context context) {
        CameraGestureHelper cameraGestureHelper = this.this$0;
        Handler handler = cameraGestureHelper.bgHandler;
        CameraGestureHelper.AnonymousClass1 anonymousClass1 = new CameraGestureHelper.AnonymousClass1(1);
        anonymousClass1.$runnable = cameraGestureHelper;
        VarHandle.storeStoreFence();
        handler.post(anonymousClass1);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context) {
        super.onUserChanging(i, context);
    }

    @Override // com.android.systemui.settings.UserTracker.Callback
    public /* bridge */ /* synthetic */ void onUserChanging(int i, Context context, Runnable runnable) {
        super.onUserChanging(i, context, runnable);
    }
}
