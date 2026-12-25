package com.android.systemui.communal.dagger;

import android.content.Context;
import android.content.res.Resources;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.R;
import com.android.systemui.communal.data.backup.CommunalBackupUtils;
import com.android.systemui.communal.shared.model.CommunalSceneDataSourceDelegator;
import com.android.systemui.communal.shared.model.CommunalScenes;
import com.android.systemui.communal.ui.compose.CommunalContainerKt;
import com.android.systemui.scene.shared.model.SceneContainerConfig;
import com.android.systemui.scene.ui.composable.ConstantSceneContainerTransitionsBuilder;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlinx.coroutines.CoroutineScope;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalModule {
    public static final Companion Companion = Companion.$$INSTANCE;
    public static final String LAUNCHER_PACKAGE = "launcher_package";
    public static final String LOGGABLE_PREFIXES = "loggable_prefixes";
    public static final String SHOW_UMO = "show_umo";
    public static final String SWIPE_TO_HUB = "swipe_to_hub";
    public static final String TOUCH_NOTIFICATION_RATE_LIMIT = "TOUCH_NOTIFICATION_RATE_LIMIT";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        public static final String LAUNCHER_PACKAGE = "launcher_package";
        public static final String LOGGABLE_PREFIXES = "loggable_prefixes";
        public static final String SHOW_UMO = "show_umo";
        public static final String SWIPE_TO_HUB = "swipe_to_hub";
        public static final String TOUCH_NOTIFICATION_RATE_LIMIT = "TOUCH_NOTIFICATION_RATE_LIMIT";

        public final String provideLauncherPackage(Resources resources) {
            return resources.getString(R.string.launcher_overlayable_package);
        }

        public final List<String> provideLoggablePrefixes(Context context) {
            return ArraysKt___ArraysKt.toList(context.getResources().getStringArray(android.R.array.config_packagesExemptFromSuspension));
        }

        public final boolean provideShowUmo(Resources resources) {
            return resources.getBoolean(R.bool.config_showUmoOnHub);
        }

        public final boolean provideSwipeToHub(Resources resources) {
            return resources.getBoolean(R.bool.config_swipeToOpenGlanceableHub);
        }

        public final CommunalBackupUtils providesCommunalBackupUtils(Context context) {
            return new CommunalBackupUtils(context);
        }

        public final CommunalSceneDataSourceDelegator providesCommunalSceneDataSourceDelegator(CoroutineScope coroutineScope) {
            SceneKey sceneKey = CommunalScenes.Blank;
            SceneKey sceneKey2 = CommunalScenes.Communal;
            return new CommunalSceneDataSourceDelegator(coroutineScope, new SceneContainerConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new SceneKey[]{sceneKey, sceneKey2}), sceneKey, CollectionsKt__CollectionsKt.emptyList(), MapsKt__MapsKt.mapOf(TuplesKt.to(sceneKey, 0), TuplesKt.to(sceneKey2, 1)), new ConstantSceneContainerTransitionsBuilder(CommunalContainerKt.getSceneTransitions())));
        }

        public final int providesRateLimit() {
            return 100;
        }
    }
}
