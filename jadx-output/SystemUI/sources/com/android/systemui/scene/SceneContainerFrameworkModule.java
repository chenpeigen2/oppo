package com.android.systemui.scene;

import android.content.Context;
import com.android.compose.animation.scene.OverlayKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.internal.widget.LockPatternUtils;
import com.android.systemui.scene.shared.model.Overlays;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.shared.model.Scenes;
import com.android.systemui.scene.ui.composable.SceneContainerTransitions;
import com.android.systemui.shade.shared.flag.DualShadeFlag;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface SceneContainerFrameworkModule {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final SceneContainerConfig containerConfig(Context context, LockPatternUtils lockPatternUtils) {
            DualShadeFlag.INSTANCE.getClass();
            SceneKey sceneKey = Scenes.Gone;
            SceneKey sceneKey2 = Scenes.Communal;
            SceneKey sceneKey3 = Scenes.Dream;
            SceneKey sceneKey4 = Scenes.Occluded;
            SceneKey sceneKey5 = Scenes.Lockscreen;
            SceneKey sceneKey6 = Scenes.QuickSettings;
            SceneKey sceneKey7 = Scenes.Shade;
            List listListOfNotNull = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new SceneKey[]{sceneKey, sceneKey2, sceneKey3, sceneKey4, sceneKey5, sceneKey6, sceneKey7});
            List listListOfNotNull2 = CollectionsKt__CollectionsKt.listOfNotNull((Object[]) new OverlayKey[]{Overlays.NotificationsShade, Overlays.QuickSettingsShade, null, Overlays.Bouncer});
            Map mapCreateMapBuilder = MapsKt__MapsJVMKt.createMapBuilder();
            MapsKt__MapsKt.putAll(mapCreateMapBuilder, new Pair[]{TuplesKt.to(sceneKey, 0), TuplesKt.to(sceneKey5, 0), TuplesKt.to(sceneKey2, 1), TuplesKt.to(sceneKey3, 2), TuplesKt.to(sceneKey4, 3)});
            MapsKt__MapsKt.putAll(mapCreateMapBuilder, new Pair[]{TuplesKt.to(sceneKey7, 4), TuplesKt.to(sceneKey6, 5)});
            return new SceneContainerConfig(listListOfNotNull, sceneKey5, listListOfNotNull2, MapsKt__MapsJVMKt.build(mapCreateMapBuilder), new SceneContainerTransitions());
        }
    }
}
