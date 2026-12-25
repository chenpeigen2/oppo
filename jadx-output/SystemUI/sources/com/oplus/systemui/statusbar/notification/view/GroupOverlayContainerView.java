package com.oplus.systemui.statusbar.notification.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.oplus.systemui.notification.base.radius.SmoothRoundExKt;
import com.oplus.systemui.statusbar.notification.row.menupanel.RoundClipView;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class GroupOverlayContainerView extends RoundClipView {
    private Function1 aodMaskDrawer;
    public int lockedVisibleHeight;
    private Function1 overlayMaskDrawer;
    private Function1 stackMaskDrawer;
    private final GroupOverlayContainerView$strokeAlignedOutlineProvider$1 strokeAlignedOutlineProvider;
    private final Path strokeAlignedPath;
    private Function0 strokeBoundsApplier;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.view.ViewOutlineProvider, com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView$strokeAlignedOutlineProvider$1] */
    public GroupOverlayContainerView(Context context) {
        super(context);
        this.strokeAlignedPath = new Path();
        ?? r1 = new ViewOutlineProvider() { // from class: com.oplus.systemui.statusbar.notification.view.GroupOverlayContainerView$strokeAlignedOutlineProvider$1
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                int clipTopAmount;
                if (outline == null) {
                    return;
                }
                this.this$0.strokeAlignedPath.reset();
                float clipLeftAmount = this.this$0.getClipLeftAmount();
                float clipTopAmount2 = this.this$0.getClipTopAmount();
                int clipRightAmount = this.this$0.getClipRightAmount();
                GroupOverlayContainerView groupOverlayContainerView = this.this$0;
                float clipRightAmount2 = clipRightAmount > 0 ? groupOverlayContainerView.getClipRightAmount() : groupOverlayContainerView.getMeasuredWidth();
                GroupOverlayContainerView groupOverlayContainerView2 = this.this$0;
                int measuredHeight = groupOverlayContainerView2.lockedVisibleHeight;
                if (measuredHeight <= 0 && (measuredHeight = groupOverlayContainerView2.getMeasuredHeight() - groupOverlayContainerView2.getClipBottomAmount()) < (clipTopAmount = groupOverlayContainerView2.getClipTopAmount())) {
                    measuredHeight = clipTopAmount;
                }
                float f = measuredHeight;
                if (f < clipTopAmount2) {
                    f = clipTopAmount2;
                }
                SmoothRoundExKt.addSmoothRoundRect$default(this.this$0.strokeAlignedPath, new RectF(clipLeftAmount, clipTopAmount2, clipRightAmount2, f), this.this$0.getTopCornerRadius(), this.this$0.getBottomCornerRadius(), false, 56);
                outline.setPath(this.this$0.strokeAlignedPath);
            }
        };
        this.strokeAlignedOutlineProvider = r1;
        setOutlineProvider(r1);
        setClipToOutline(true);
    }

    public final Function1 getAodMaskDrawer() {
        return this.aodMaskDrawer;
    }

    public final int getLockedVisibleHeight() {
        return this.lockedVisibleHeight;
    }

    public final Function1 getOverlayMaskDrawer() {
        return this.overlayMaskDrawer;
    }

    public final Function1 getStackMaskDrawer() {
        return this.stackMaskDrawer;
    }

    public final Function0 getStrokeBoundsApplier() {
        return this.strokeBoundsApplier;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Function1 function1 = this.overlayMaskDrawer;
        if (function1 != null) {
            function1.invoke(canvas);
        }
        Function1 function12 = this.stackMaskDrawer;
        if (function12 != null) {
            function12.invoke(canvas);
        }
        Function1 function13 = this.aodMaskDrawer;
        if (function13 != null) {
            function13.invoke(canvas);
        }
        super.onDraw(canvas);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        Function0 function0 = this.strokeBoundsApplier;
        if (function0 != null) {
            function0.invoke();
        }
    }

    public final void setAodMaskDrawer(Function1 function1) {
        this.aodMaskDrawer = function1;
    }

    public final void setLockedVisibleHeight(int i) {
        if (i < 0) {
            i = 0;
        }
        if (this.lockedVisibleHeight == i) {
            return;
        }
        this.lockedVisibleHeight = i;
        invalidateOutline();
    }

    public final void setOverlayMaskDrawer(Function1 function1) {
        this.overlayMaskDrawer = function1;
    }

    public final void setStackMaskDrawer(Function1 function1) {
        this.stackMaskDrawer = function1;
    }

    public final void setStrokeBoundsApplier(Function0 function0) {
        this.strokeBoundsApplier = function0;
    }

    @Override // com.oplus.systemui.statusbar.notification.row.menupanel.RoundClipView, android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        Function0 function0 = this.strokeBoundsApplier;
        if (function0 != null) {
            function0.invoke();
        }
    }
}
