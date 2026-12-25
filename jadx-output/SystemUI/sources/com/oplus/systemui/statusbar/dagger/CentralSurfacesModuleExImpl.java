package com.oplus.systemui.statusbar.dagger;

import com.android.systemui.statusbar.OplusLockscreenShadeTransitionControllerEx;
import com.android.systemui.statusbar.PulseExpansionHandlerExt;
import com.android.systemui.statusbar.phone.OplusCentralSurfacesEx;
import com.oplus.systemui.notification.lockscreen.stack.OplusLockscreenShadeTransitionControllerExImpl;
import com.oplus.systemui.statusbar.PulseExpansionHandlerExtImpl;
import com.oplus.systemui.statusbar.phone.OplusCentralSurfacesExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface CentralSurfacesModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final OplusCentralSurfacesEx provideCentralSurfacesEx(OplusCentralSurfacesExImpl oplusCentralSurfacesExImpl) {
            return oplusCentralSurfacesExImpl;
        }

        public final OplusLockscreenShadeTransitionControllerEx provideLockscreenShadeTransitionControllerEx(OplusLockscreenShadeTransitionControllerExImpl oplusLockscreenShadeTransitionControllerExImpl) {
            return oplusLockscreenShadeTransitionControllerExImpl;
        }

        public final PulseExpansionHandlerExt providePulseExpansionHandlerExt(PulseExpansionHandlerExtImpl pulseExpansionHandlerExtImpl) {
            return pulseExpansionHandlerExtImpl;
        }
    }
}
