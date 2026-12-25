package com.android.systemui.ambient.touch;

import com.android.systemui.statusbar.phone.CentralSurfaces;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class BouncerSwipeTouchHandler$onGestureListener$1$onScroll$2$1 implements Runnable {
    public /* synthetic */ BouncerSwipeTouchHandler this$0;

    @Override // java.lang.Runnable
    public final void run() {
        ((CentralSurfacesImpl) ((CentralSurfaces) this.this$0.centralSurfaces.get())).awakenDreams();
    }
}
