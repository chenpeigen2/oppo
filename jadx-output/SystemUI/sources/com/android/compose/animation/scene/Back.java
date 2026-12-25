package com.android.compose.animation.scene;

import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.UserAction;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Back extends UserAction {
    public static final Back INSTANCE = new Back();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resolved extends UserAction.Resolved {
        public static final Resolved INSTANCE = new Resolved();
    }

    public boolean equals(Object obj) {
        return this == obj || (obj instanceof Back);
    }

    public final int hashCode() {
        return -1278983141;
    }

    public String toString() {
        return "Back";
    }

    @Override // com.android.compose.animation.scene.UserAction
    public Resolved resolve$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(LayoutDirection layoutDirection) {
        return Resolved.INSTANCE;
    }
}
