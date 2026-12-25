package com.android.systemui.media.remedia.ui.compose;

import android.util.Log;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.compose.ui.unit.Dp;
import com.android.compose.animation.scene.ElementKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.compose.animation.scene.SceneTransitions;
import com.android.compose.animation.scene.TransitionBuilder;
import com.android.compose.animation.scene.TransitionDslKt;
import com.oplus.systemui.notification.mediapanel.util.AodMediaStatisticUtil;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class Media {
    public static final String TAG = "Media";
    public static final Media INSTANCE = new Media();
    private static final SceneTransitions Transitions = TransitionDslKt.transitions(new Media$$ExternalSyntheticLambda0(0));
    public static final boolean DEBUG = Log.isLoggable("Media", 3);
    public static final float DEFAULT_HEIGHT = Dp.m4514constructorimpl(176.0f);
    public static final float COMPRESSED_HEIGHT = Dp.m4514constructorimpl(128.0f);
    public static final float COMPACT_HEIGHT = Dp.m4514constructorimpl(80.0f);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Elements {
        public static final Elements INSTANCE = new Elements();
        private static final ElementKey AppIcon = new ElementKey("app_icon", null, null, false, 14, null);
        private static final ElementKey PlayPauseButton = new ElementKey("play_pause", null, null, false, 14, null);
        private static final ElementKey Metadata = new ElementKey("metadata", null, null, false, 14, null);
        private static final ElementKey PrevButton = new ElementKey(AodMediaStatisticUtil.EVENT_PREV, null, null, false, 14, null);
        private static final ElementKey NextButton = new ElementKey(AodMediaStatisticUtil.EVENT_NEXT, null, null, false, 14, null);
        private static final ElementKey SeekBarSlider = new ElementKey("seek_bar_slider", null, null, false, 14, null);
        private static final ElementKey OutputSwitcherButton = new ElementKey("output_switcher", null, null, false, 14, null);
        private static final ElementKey MediaCarousel = new ElementKey("media_carousel", null, null, false, 14, null);

        public final ElementKey additionalActionButton(int i) {
            String strM = ListPopupWindow$$ExternalSyntheticOutline0.m(i, "additional_action_");
            return new ElementKey(strM, strM, null, false, 12, null);
        }

        public final ElementKey getAppIcon() {
            return AppIcon;
        }

        public final ElementKey getMediaCarousel() {
            return MediaCarousel;
        }

        public final ElementKey getMetadata() {
            return Metadata;
        }

        public final ElementKey getNextButton() {
            return NextButton;
        }

        public final ElementKey getOutputSwitcherButton() {
            return OutputSwitcherButton;
        }

        public final ElementKey getPlayPauseButton() {
            return PlayPauseButton;
        }

        public final ElementKey getPrevButton() {
            return PrevButton;
        }

        public final ElementKey getSeekBarSlider() {
            return SeekBarSlider;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class LayoutId {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LayoutId[] $VALUES;
        public static final LayoutId CardForeground;
        public static final LayoutId CardGuts;
        public static final LayoutId CardRevealedContent;

        static {
            LayoutId layoutId = new LayoutId("CardForeground", 0);
            CardForeground = layoutId;
            LayoutId layoutId2 = new LayoutId("CardGuts", 1);
            CardGuts = layoutId2;
            LayoutId layoutId3 = new LayoutId("CardRevealedContent", 2);
            CardRevealedContent = layoutId3;
            LayoutId[] layoutIdArr = {layoutId, layoutId2, layoutId3};
            $VALUES = layoutIdArr;
            $ENTRIES = EnumEntriesKt.enumEntries(layoutIdArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static LayoutId valueOf(String str) {
            return (LayoutId) Enum.valueOf(LayoutId.class, str);
        }

        public static LayoutId[] values() {
            return (LayoutId[]) $VALUES.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Location {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Location[] $VALUES;
        public static final Location LOCKSCREEN;
        public static final Location QS;
        public static final Location SHADE;

        static {
            Location location = new Location("QS", 0);
            QS = location;
            Location location2 = new Location("SHADE", 1);
            SHADE = location2;
            Location location3 = new Location("LOCKSCREEN", 2);
            LOCKSCREEN = location3;
            Location[] locationArr = {location, location2, location3, new Location("COMMUNAL_HUB", 3), new Location("STATUS_BAR_POPUP", 4)};
            $VALUES = locationArr;
            $ENTRIES = EnumEntriesKt.enumEntries(locationArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Location valueOf(String str) {
            return (Location) Enum.valueOf(Location.class, str);
        }

        public static Location[] values() {
            return (Location[]) $VALUES.clone();
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Scenes {
        public static final Scenes INSTANCE = new Scenes();
        private static final SceneKey Default = new SceneKey("default");
        private static final SceneKey Large = new SceneKey("large");
        private static final SceneKey Compressed = new SceneKey("compressed");
        private static final SceneKey Compact = new SceneKey("compact");
        private static final SceneKey Thumbnail = new SceneKey("thumbnail");

        public final SceneKey getCompact() {
            return Compact;
        }

        public final SceneKey getCompressed() {
            return Compressed;
        }

        public final SceneKey getDefault() {
            return Default;
        }

        public final SceneKey getLarge() {
            return Large;
        }

        public final SceneKey getThumbnail() {
            return Thumbnail;
        }
    }

    static {
        SceneTransitions.Companion companion = SceneTransitions.Companion;
    }

    public static void fadeAll(TransitionBuilder transitionBuilder) {
        Elements elements = Elements.INSTANCE;
        transitionBuilder.fade(elements.getAppIcon());
        transitionBuilder.fade(elements.getPlayPauseButton());
        transitionBuilder.fade(elements.getMetadata());
        transitionBuilder.fade(elements.getPrevButton());
        transitionBuilder.fade(elements.getNextButton());
        transitionBuilder.fade(elements.getSeekBarSlider());
        transitionBuilder.fade(elements.getOutputSwitcherButton());
        for (int i = 0; i < 6; i++) {
            transitionBuilder.fade(Elements.INSTANCE.additionalActionButton(i));
        }
    }

    /* renamed from: getCOMPACT_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m6109getCOMPACT_HEIGHTD9Ej5fM() {
        return COMPACT_HEIGHT;
    }

    /* renamed from: getCOMPRESSED_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m6110getCOMPRESSED_HEIGHTD9Ej5fM() {
        return COMPRESSED_HEIGHT;
    }

    public final boolean getDEBUG() {
        return DEBUG;
    }

    /* renamed from: getDEFAULT_HEIGHT-D9Ej5fM, reason: not valid java name */
    public final float m6111getDEFAULT_HEIGHTD9Ej5fM() {
        return DEFAULT_HEIGHT;
    }

    public final SceneTransitions getTransitions() {
        return Transitions;
    }
}
