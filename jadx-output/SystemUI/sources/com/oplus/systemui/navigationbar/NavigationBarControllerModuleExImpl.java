package com.oplus.systemui.navigationbar;

import com.android.systemui.navigationbar.NavigationBarGestureEx;
import com.android.systemui.navigationbar.NavigationBarSubDisplayEx;
import com.oplus.systemui.navigationbar.eximpl.NavigationBarGestureExImpl;
import com.oplus.systemui.navigationbar.eximpl.NavigationBarSubDisplayExImpl;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface NavigationBarControllerModuleExImpl {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NavigationBarGestureEx providesNavigationBarGesture() {
            return new NavigationBarGestureExImpl();
        }

        public final NavigationBarSubDisplayEx providesNavigationBarSubDisplay() {
            return new NavigationBarSubDisplayExImpl();
        }
    }
}
