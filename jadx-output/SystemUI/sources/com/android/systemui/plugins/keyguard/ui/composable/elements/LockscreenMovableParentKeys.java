package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class LockscreenMovableParentKeys {
    public static final int $stable = 0;
    public static final LockscreenMovableParentKeys INSTANCE = new LockscreenMovableParentKeys();
    private static final SceneKey Lockscreen = new SceneKey("lockscreen");
    private static final OverlayKey NotificationsShade = new OverlayKey("notifications_shade");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes6.dex */
    public final class UpperRegion {
        public static final int $stable = 0;
        public static final UpperRegion INSTANCE = new UpperRegion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class NarrowLayout {
            public static final int $stable = 0;
            public static final NarrowLayout INSTANCE = new NarrowLayout();
            private static final SceneKey LargeClock = new SceneKey("UpperRegion-NarrowLayout-LargeClock");
            private static final SceneKey SmallClock = new SceneKey("UpperRegion-NarrowLayout-SmallClock");

            private NarrowLayout() {
            }

            public final SceneKey getLargeClock() {
                return LargeClock;
            }

            public final SceneKey getSmallClock() {
                return SmallClock;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class WideLayout {
            public static final int $stable = 0;
            public static final WideLayout INSTANCE = new WideLayout();
            private static final SceneKey CenteredClock = new SceneKey("UpperRegion-WideLayout-CenteredClock");

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class TwoColumn {
                public static final int $stable = 0;
                public static final TwoColumn INSTANCE = new TwoColumn();
                private static final SceneKey LargeClock = new SceneKey("UpperRegion-WideLayout-TwoColumns-LargeClock");
                private static final SceneKey SmallClock = new SceneKey("UpperRegion-WideLayout-TwoColumns-SmallClock");

                private TwoColumn() {
                }

                public final SceneKey getLargeClock() {
                    return LargeClock;
                }

                public final SceneKey getSmallClock() {
                    return SmallClock;
                }
            }

            private WideLayout() {
            }

            public final SceneKey getCenteredClock() {
                return CenteredClock;
            }
        }

        private UpperRegion() {
        }
    }

    private LockscreenMovableParentKeys() {
    }

    public final SceneKey getLockscreen() {
        return Lockscreen;
    }

    public final OverlayKey getNotificationsShade() {
        return NotificationsShade;
    }
}
