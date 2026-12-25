package com.android.systemui.navigationbar;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public interface NavigationBarControllerModuleEx {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final NavigationBarGestureEx providesNavigationBarGesture() {
            return new NavigationBarGestureEx();
        }

        public final NavigationBarSubDisplayEx providesNavigationBarSubDisplay() {
            return new NavigationBarSubDisplayEx();
        }
    }
}
