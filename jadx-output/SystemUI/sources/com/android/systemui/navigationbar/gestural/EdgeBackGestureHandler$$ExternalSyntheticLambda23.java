package com.android.systemui.navigationbar.gestural;

import android.view.MotionEvent;
import com.android.internal.view.AppearanceRegion;
import com.android.systemui.statusbar.phone.LightBarController;
import com.android.systemui.statusbar.phone.LightBarControllerImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final /* synthetic */ class EdgeBackGestureHandler$$ExternalSyntheticLambda23 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ EdgeBackGestureHandler f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ EdgeBackGestureHandler$$ExternalSyntheticLambda23(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                EdgeBackGestureHandler edgeBackGestureHandler = this.f$0;
                ((LightBarControllerImpl) ((LightBarController) edgeBackGestureHandler.mLightBarControllerProvider.get())).customizeStatusBarAppearance((AppearanceRegion) this.f$1);
                break;
            default:
                EdgeBackGestureHandler.$r8$lambda$kHZGHLhsJ29ijVg4dOahX71CzUw(this.f$0, (MotionEvent) this.f$1);
                break;
        }
    }
}
