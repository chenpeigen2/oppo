package com.oplus.systemui.statusbar.notification.stack;

import android.animation.ObjectAnimator;
import android.view.NotificationHeaderView;
import android.view.View;
import com.android.systemui.statusbar.notification.PhysicsProperty;
import com.android.systemui.statusbar.notification.row.ExpandableView;
import com.android.systemui.statusbar.notification.stack.AnimationProperties;
import com.android.systemui.statusbar.notification.stack.NotificationChildrenContainer;
import com.android.systemui.statusbar.notification.stack.OplusViewStateEx;
import com.android.systemui.statusbar.notification.stack.ViewState;
import com.android.systemui.statusbar.phone.CentralSurfacesImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class OplusViewStateExImpl implements OplusViewStateEx {
    private ViewState base;
    private final Lazy centralSurfaces$delegate = LazyKt__LazyJVMKt.lazy(new OplusViewStateExImpl$$ExternalSyntheticLambda0());

    private final CentralSurfacesImpl getCentralSurfaces() {
        return (CentralSurfacesImpl) this.centralSurfaces$delegate.getValue();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    public boolean isSummaryHeader(View view) {
        if (view instanceof NotificationHeaderView) {
            return ((NotificationHeaderView) view).getParent() instanceof NotificationChildrenContainer;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    public void onBeforeStartYTranslationAnimation(ObjectAnimator objectAnimator, AnimationProperties animationProperties) {
        animationProperties.getClass();
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    public boolean shouldFilterAnimateY(View view, float f) {
        ExpandableView expandableView = view instanceof ExpandableView ? (ExpandableView) view : null;
        int actualHeight = expandableView != null ? expandableView.getActualHeight() : view.getHeight();
        float displayHeight = getCentralSurfaces().getDisplayHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i = iArr[1];
        if (i + actualHeight < 0 || i > displayHeight) {
            return ((float) actualHeight) + f < 0.0f || f > displayHeight;
        }
        return false;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx
    public boolean shouldUsePhysicsForMovement(View view, PhysicsProperty physicsProperty) {
        return true;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx, com.oplusos.systemui.common.BaseBinder
    public ViewState getBase() {
        return this.base;
    }

    @Override // com.android.systemui.statusbar.notification.stack.OplusViewStateEx, com.oplusos.systemui.common.BaseBinder
    public void setBase(ViewState viewState) {
        this.base = viewState;
    }
}
