package com.android.systemui.headline.ui.viewmodel;

import com.android.compose.animation.scene.SceneKey;
import com.android.systemui.lifecycle.SnapshotViewBindingKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class HeadlineViewModelKt {
    public static final Object toHeadlineItemKey(SceneKey sceneKey) {
        Object identity = sceneKey.getIdentity();
        Object objM5804unboximpl = identity instanceof HeadlineItemKey ? ((HeadlineItemKey) identity).m5804unboximpl() : null;
        if (objM5804unboximpl != null) {
            return objM5804unboximpl;
        }
        SnapshotViewBindingKt$$ExternalSyntheticBUOutline0.m(sceneKey, " was not created using HeadlineItemKey.toScene()");
        return null;
    }
}
