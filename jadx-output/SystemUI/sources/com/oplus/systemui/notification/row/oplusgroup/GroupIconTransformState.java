package com.oplus.systemui.notification.row.oplusgroup;

import android.util.Pools;
import android.view.View;
import android.view.ViewPropertyAnimator;
import com.android.systemui.statusbar.notification.ImageTransformState;
import com.android.systemui.statusbar.notification.TransformState;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class GroupIconTransformState extends ImageTransformState {
    public static final Companion Companion = new Companion();
    private static final Pools.SimplePool<GroupIconTransformState> sInstancePool = new Pools.SimplePool<>(40);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final GroupIconTransformState obtain() {
            GroupIconTransformState groupIconTransformState = (GroupIconTransformState) GroupIconTransformState.sInstancePool.acquire();
            return groupIconTransformState != null ? groupIconTransformState : new GroupIconTransformState();
        }
    }

    @Override // com.android.systemui.statusbar.notification.ImageTransformState, com.android.systemui.statusbar.notification.TransformState
    public final void recycle() {
        super.recycle();
        if (GroupIconTransformState.class.equals(GroupIconTransformState.class)) {
            sInstancePool.release(this);
        }
    }

    @Override // com.android.systemui.statusbar.notification.TransformState
    public boolean transformViewTo(TransformState transformState, float f) {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        View transformedView = getTransformedView();
        if (transformedView != null && (viewPropertyAnimatorAnimate = transformedView.animate()) != null) {
            viewPropertyAnimatorAnimate.cancel();
        }
        transformViewFullyTo(transformState, f);
        return true;
    }
}
