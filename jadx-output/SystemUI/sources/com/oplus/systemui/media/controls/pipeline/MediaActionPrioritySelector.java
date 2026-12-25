package com.oplus.systemui.media.controls.pipeline;

import android.media.MediaMetadata;
import com.android.systemui.media.controls.models.player.MediaActionPriority;
import com.android.systemui.media.controls.shared.model.MediaButton;
import com.android.systemui.media.controls.shared.model.MediaNotificationAction;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface MediaActionPrioritySelector {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(new MediaActionPrioritySelector$Companion$$ExternalSyntheticLambda0());

        public final MediaActionPrioritySelector getInstance() {
            return (MediaActionPrioritySelector) instance$delegate.getValue();
        }
    }

    List<OplusActionConfig> getActionConfigListforPkg(String str, MediaMetadata mediaMetadata);

    int getImmersiveFullBg(String str);

    int getLyricEnable(String str);

    int getLyricEntrance(String str);

    Pair<MediaActionPriority, String> getMediaActionPriority(String str, List<MediaNotificationAction> list, MediaButton mediaButton);

    Pair<MediaActionPriority, String> getMediaActionPriorityQs(String str, List<MediaNotificationAction> list, MediaButton mediaButton);

    boolean resolveLyricSupport(String str, MediaMetadata mediaMetadata);

    boolean supportOplusActionConfig(String str);

    void updatePkgActionsRule(Map<String, String> map, Map<String, String> map2, Map<String, String> map3, Map<String, String> map4, Map<String, String> map5, Map<String, String> map6, Map<String, String> map7);
}
