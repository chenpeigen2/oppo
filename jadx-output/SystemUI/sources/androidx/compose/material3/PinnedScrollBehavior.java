package androidx.compose.material3;

import androidx.compose.animation.core.AnimationSpec;
import androidx.compose.animation.core.DecayAnimationSpec;
import androidx.compose.ui.input.nestedscroll.NestedScrollConnection;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PinnedScrollBehavior implements TopAppBarScrollBehavior {
    private final Function0 canScroll;
    private final DecayAnimationSpec flingAnimationSpec;
    public final boolean isPinned;
    private final Function0 isScrollingContentAtStart;
    private NestedScrollConnection nestedScrollConnection;
    private final AnimationSpec snapAnimationSpec;
    private final TopAppBarState state;

    public PinnedScrollBehavior(TopAppBarState topAppBarState, Function0 function0, Function0 function02) {
        this.state = topAppBarState;
        this.canScroll = function0;
        this.isScrollingContentAtStart = function02;
        getState().setScrollingContentAtStart$material3(function02);
        this.isPinned = true;
        PinnedScrollBehavior$nestedScrollConnection$1 pinnedScrollBehavior$nestedScrollConnection$1 = new PinnedScrollBehavior$nestedScrollConnection$1();
        pinnedScrollBehavior$nestedScrollConnection$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.nestedScrollConnection = pinnedScrollBehavior$nestedScrollConnection$1;
    }

    public final Function0 getCanScroll() {
        return this.canScroll;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public DecayAnimationSpec getFlingAnimationSpec() {
        return this.flingAnimationSpec;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public NestedScrollConnection getNestedScrollConnection() {
        return this.nestedScrollConnection;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public AnimationSpec getSnapAnimationSpec() {
        return this.snapAnimationSpec;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public TopAppBarState getState() {
        return this.state;
    }

    @Override // androidx.compose.material3.TopAppBarScrollBehavior
    public final boolean isPinned() {
        return this.isPinned;
    }

    public final Function0 isScrollingContentAtStart() {
        return this.isScrollingContentAtStart;
    }

    public void setNestedScrollConnection(NestedScrollConnection nestedScrollConnection) {
        this.nestedScrollConnection = nestedScrollConnection;
    }
}
