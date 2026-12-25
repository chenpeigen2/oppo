package com.android.systemui.plugins.keyguard.ui.composable.elements;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.HighestZIndexContentPicker;
import com.android.compose.animation.scene.MovableElementKey;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.StaticElementContentPicker;
import com.android.compose.animation.scene.content.state.TransitionState;
import com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenMovableParentKeys;
import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class LockscreenElementKeys {
    public static final LockscreenElementKeys INSTANCE = new LockscreenElementKeys();
    private static final StaticElementContentPicker ContentPicker = new StaticElementContentPicker() { // from class: com.android.systemui.plugins.keyguard.ui.composable.elements.LockscreenElementKeys$ContentPicker$1
        private final Set<ContentKey> contents;

        {
            LockscreenMovableParentKeys lockscreenMovableParentKeys = LockscreenMovableParentKeys.INSTANCE;
            SceneKey lockscreen = lockscreenMovableParentKeys.getLockscreen();
            OverlayKey notificationsShade = lockscreenMovableParentKeys.getNotificationsShade();
            LockscreenMovableParentKeys.UpperRegion.NarrowLayout narrowLayout = LockscreenMovableParentKeys.UpperRegion.NarrowLayout.INSTANCE;
            SceneKey largeClock = narrowLayout.getLargeClock();
            SceneKey smallClock = narrowLayout.getSmallClock();
            SceneKey centeredClock = LockscreenMovableParentKeys.UpperRegion.WideLayout.INSTANCE.getCenteredClock();
            LockscreenMovableParentKeys.UpperRegion.WideLayout.TwoColumn twoColumn = LockscreenMovableParentKeys.UpperRegion.WideLayout.TwoColumn.INSTANCE;
            this.contents = SetsKt__SetsKt.setOf((Object[]) new ContentKey[]{lockscreen, notificationsShade, largeClock, smallClock, centeredClock, twoColumn.getLargeClock(), twoColumn.getSmallClock()});
        }

        @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
        public ContentKey contentDuringTransition(ElementKey elementKey, TransitionState.Transition transition, long j, long j2) {
            return HighestZIndexContentPicker.INSTANCE.contentDuringTransition(elementKey, transition, j, j2);
        }

        @Override // com.android.compose.animation.scene.StaticElementContentPicker
        public Set<ContentKey> getContents() {
            return this.contents;
        }

        @Override // com.android.compose.animation.scene.StaticElementContentPicker, com.android.compose.animation.scene.ElementContentPicker
        public ContentKey pickSingleContentIn(Set<? extends ContentKey> set, TransitionState.Transition transition, ElementKey elementKey) {
            return super.pickSingleContentIn(set, transition, elementKey);
        }
    };
    private static final ElementKey Root = new ElementKey("LockscreenRoot", null, null, false, 14, null);
    private static final ElementKey BehindScrim = new ElementKey("LockscreenBehindScrim", null, null, false, 14, null);
    private static final ElementKey MediaCarousel = new ElementKey("LockscreenMediaCarousel", null, null, false, 14, null);
    private static final ElementKey LockIcon = new ElementKey("LockIcon", null, null, false, 14, null);
    private static final ElementKey SettingsMenu = new ElementKey("SettingsMenu", null, null, false, 14, null);
    private static final ElementKey StatusBar = new ElementKey("LockscreenStatusBar", null, null, false, 14, null);
    private static final ElementKey IndicationArea = new ElementKey("IndicationArea", null, null, false, 14, null);
    private static final ElementKey AmbientIndicationArea = new ElementKey("AmbientIndicationArea", null, null, false, 14, null);
    public static final int $stable = 8;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Clock {
        public static final int $stable = 0;
        public static final Clock INSTANCE = new Clock();
        private static final MovableElementKey Large;
        private static final MovableElementKey Small;

        static {
            LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
            Large = new MovableElementKey("LargeClock", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
            Small = new MovableElementKey("SmallClock", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
        }

        private Clock() {
        }

        public final MovableElementKey getLarge() {
            return Large;
        }

        public final MovableElementKey getSmall() {
            return Small;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Notifications {
        public static final int $stable = 0;
        public static final Notifications INSTANCE = new Notifications();
        private static final ElementKey Stack = new ElementKey("LockscreenNotificationStack", null, null, false, 14, null);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class AOD {
            public static final int $stable = 0;
            public static final AOD INSTANCE = new AOD();
            private static final MovableElementKey IconShelf = new MovableElementKey("AODNotificationIconShelf", LockscreenElementKeys.INSTANCE.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
            private static final ElementKey Promoted = new ElementKey("AODPromotedNotifications", null, null, false, 14, null);

            private AOD() {
            }

            public final MovableElementKey getIconShelf() {
                return IconShelf;
            }

            public final ElementKey getPromoted() {
                return Promoted;
            }
        }

        private Notifications() {
        }

        public final ElementKey getStack() {
            return Stack;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Region {
        public static final int $stable = 0;
        public static final Region INSTANCE = new Region();
        private static final ElementKey Upper = new ElementKey("LockscreenUpperRegion", null, null, false, 14, null);
        private static final ElementKey Lower = new ElementKey("LockscreenLowerRegion", null, null, false, 14, null);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Clock {
            public static final int $stable = 0;
            public static final Clock INSTANCE = new Clock();
            private static final ElementKey Large = new ElementKey("LargeClockRegion", null, null, false, 14, null);
            private static final ElementKey Small = new ElementKey("SmallClockRegion", null, null, false, 14, null);

            private Clock() {
            }

            public final ElementKey getLarge() {
                return Large;
            }

            public final ElementKey getSmall() {
                return Small;
            }
        }

        private Region() {
        }

        public final ElementKey getLower() {
            return Lower;
        }

        public final ElementKey getUpper() {
            return Upper;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Shortcuts {
        public static final int $stable = 0;
        public static final Shortcuts INSTANCE = new Shortcuts();
        private static final ElementKey Start = new ElementKey("ShortcutStart", null, null, false, 14, null);
        private static final ElementKey End = new ElementKey("ShortcutEnd", null, null, false, 14, null);

        private Shortcuts() {
        }

        public final ElementKey getEnd() {
            return End;
        }

        public final ElementKey getStart() {
            return Start;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Smartspace {
        public static final int $stable = 0;
        public static final Smartspace INSTANCE = new Smartspace();
        private static final MovableElementKey Cards = new MovableElementKey("SmartspaceCards", LockscreenElementKeys.INSTANCE.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DWA {
            public static final int $stable = 0;
            public static final DWA INSTANCE = new DWA();

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class LargeClock {
                public static final int $stable = 0;
                private static final MovableElementKey Above;
                private static final MovableElementKey Below;
                public static final LargeClock INSTANCE = new LargeClock();

                static {
                    LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
                    Above = new MovableElementKey("SmartspaceDWA-LargeClock-Above", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                    Below = new MovableElementKey("SmartspaceDWA-LargeClock-Below", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                }

                private LargeClock() {
                }

                public final MovableElementKey getAbove() {
                    return Above;
                }

                public final MovableElementKey getBelow() {
                    return Below;
                }
            }

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            public final class SmallClock {
                public static final int $stable = 0;
                private static final MovableElementKey Column;
                public static final SmallClock INSTANCE = new SmallClock();
                private static final MovableElementKey Row;

                static {
                    LockscreenElementKeys lockscreenElementKeys = LockscreenElementKeys.INSTANCE;
                    Column = new MovableElementKey("SmartspaceDWA-SmallClock-Column", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                    Row = new MovableElementKey("SmartspaceDWA-SmallClock-Row", lockscreenElementKeys.getContentPicker(), (Object) null, 4, (DefaultConstructorMarker) null);
                }

                private SmallClock() {
                }

                public final MovableElementKey getColumn() {
                    return Column;
                }

                public final MovableElementKey getRow() {
                    return Row;
                }
            }

            private DWA() {
            }
        }

        private Smartspace() {
        }

        public final MovableElementKey getCards() {
            return Cards;
        }
    }

    private LockscreenElementKeys() {
    }

    public final ElementKey getAmbientIndicationArea() {
        return AmbientIndicationArea;
    }

    public final ElementKey getBehindScrim() {
        return BehindScrim;
    }

    public final StaticElementContentPicker getContentPicker() {
        return ContentPicker;
    }

    public final ElementKey getIndicationArea() {
        return IndicationArea;
    }

    public final ElementKey getLockIcon() {
        return LockIcon;
    }

    public final ElementKey getMediaCarousel() {
        return MediaCarousel;
    }

    public final ElementKey getRoot() {
        return Root;
    }

    public final ElementKey getSettingsMenu() {
        return SettingsMenu;
    }

    public final ElementKey getStatusBar() {
        return StatusBar;
    }
}
