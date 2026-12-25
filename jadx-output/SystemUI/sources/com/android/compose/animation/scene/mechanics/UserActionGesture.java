package com.android.compose.animation.scene.mechanics;

import com.android.compose.animation.scene.UserActionDistance;
import com.android.mechanics.spec.SemanticKey;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface UserActionGesture extends UserActionDistance {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static final SemanticKey ShouldCommit = new SemanticKey("Commit STL Gesture");

        public final SemanticKey getShouldCommit() {
            return ShouldCommit;
        }
    }
}
