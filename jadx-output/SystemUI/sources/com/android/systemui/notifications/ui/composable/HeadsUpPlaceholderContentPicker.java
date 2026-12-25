package com.android.systemui.notifications.ui.composable;

import com.android.compose.animation.scene.ContentKey;
import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.scene.shared.model.Scenes;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class HeadsUpPlaceholderContentPicker implements NotificationContentPicker {
    private final LowestZContentPicker defaultPicker;

    public HeadsUpPlaceholderContentPicker(LowestZContentPicker lowestZContentPicker) {
        this.defaultPicker = lowestZContentPicker;
    }

    @Override // com.android.systemui.notifications.ui.composable.NotificationContentPicker
    public ContentKey pickContentFrom(Set<? extends ContentKey> set) {
        if (set.contains(Scenes.Lockscreen)) {
            SceneKey sceneKey = Scenes.Shade;
            if (set.contains(sceneKey)) {
                return sceneKey;
            }
        }
        return this.defaultPicker.pickContentFrom(set);
    }
}
