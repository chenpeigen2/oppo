package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface TopAppBarScrollBehavior {
    DecayAnimationSpec getFlingAnimationSpec();

    NestedScrollConnection getNestedScrollConnection();

    AnimationSpec getSnapAnimationSpec();

    TopAppBarState getState();

    boolean isPinned();
}
