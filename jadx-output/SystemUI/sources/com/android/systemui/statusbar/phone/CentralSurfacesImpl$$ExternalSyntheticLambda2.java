package com.android.systemui.statusbar.phone;

import android.view.MotionEvent;
import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final /* synthetic */ class CentralSurfacesImpl$$ExternalSyntheticLambda2 implements View.OnTouchListener {
    public /* synthetic */ CentralSurfacesImpl f$0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        CentralSurfacesImpl centralSurfacesImpl = this.f$0;
        centralSurfacesImpl.mAutoHideController.checkUserAutoHide(motionEvent);
        centralSurfacesImpl.mRemoteInputManager.checkRemoteInputOutside(motionEvent);
        if (centralSurfacesImpl.mQsController.isCustomizing()) {
            centralSurfacesImpl.mShadeController.onStatusBarTouch(motionEvent);
        }
        return centralSurfacesImpl.getNotificationShadeWindowView().onTouchEvent(motionEvent);
    }
}
