package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.animation.dynamicanimation.COUISpringAnimation;
import com.coui.appcompat.animation.dynamicanimation.COUISpringForce;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.DragAnimationHelper;
import com.oplusos.systemui.common.olivelink.OliveLinkConnector;
import com.oplusos.systemui.common.olivelink.Spring;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class PressAnim {
    private static final String TAG = "PressAnim";
    private final PressAnim$endListener$1 endListener;
    private final COUISpringAnimation scaleAnimation;
    private RecyclerView.ViewHolder viewHolder;
    public static final Companion Companion = new Companion();
    private static final Spring scaleSpringOlive = OliveLinkConnector.safeSpring$default(OliveLinkConnector.INSTANCE, OliveLinkConnector.SEP_QS_SERVER_NAME, "拖拽按压", 0.0f, 0.25f, 0.0f, 0.0f, 0.0f, null, null, null, 1008);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public PressAnim() {
        PressAnim$endListener$1 pressAnim$endListener$1 = new PressAnim$endListener$1();
        pressAnim$endListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.endListener = pressAnim$endListener$1;
        DragAnimationHelper.Companion companion = DragAnimationHelper.Companion;
        Spring spring = scaleSpringOlive;
        COUISpringAnimation cOUISpringAnimationAnimateTo = companion.animateTo(spring.bounce(), spring.response());
        PressAnim$scaleAnimation$1$1 pressAnim$scaleAnimation$1$1 = new PressAnim$scaleAnimation$1$1();
        pressAnim$scaleAnimation$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUISpringAnimationAnimateTo.addUpdateListener(pressAnim$scaleAnimation$1$1);
        this.scaleAnimation = cOUISpringAnimationAnimateTo;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setViewHolder(RecyclerView.ViewHolder viewHolder) {
        View view;
        if (Intrinsics.areEqual(this.viewHolder, viewHolder)) {
            return;
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "animate host change, old: " + this.viewHolder + ", new: " + viewHolder, null, 8);
        RecyclerView.ViewHolder viewHolder2 = this.viewHolder;
        if (viewHolder2 != null) {
            if (viewHolder != null && (view = viewHolder.itemView) != null) {
                updateScale(view, viewHolder2.itemView.getScaleX(), viewHolder2.itemView.getScaleY());
            }
            updateScale(viewHolder2.itemView, 1.0f, 1.0f);
        }
        this.viewHolder = viewHolder;
    }

    public final void bindViewHolder(RecyclerView.ViewHolder viewHolder) {
        setViewHolder(viewHolder);
    }

    public final void cancel() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "cancelPressAnim", null, 8);
        this.scaleAnimation.cancel();
    }

    public final void endDragAnim(Function0 function0) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "endDragAnim", null, 8);
        this.endListener.setOnAnimationEnd(function0);
        this.scaleAnimation.addEndListener(this.endListener);
        this.scaleAnimation.animateToFinalPosition(1000.0f);
    }

    public final void resetPressAnim(Function0 function0) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "resetPressAnim", null, 8);
        this.endListener.setOnAnimationEnd(function0);
        this.scaleAnimation.addEndListener(this.endListener);
        this.scaleAnimation.animateToFinalPosition(1000.0f);
    }

    public final void startDragAnim() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "startDragAnim", null, 8);
        COUISpringForce spring = this.scaleAnimation.getSpring();
        if (spring != null) {
            spring.setBounce(scaleSpringOlive.bounce());
        }
        COUISpringForce spring2 = this.scaleAnimation.getSpring();
        if (spring2 != null) {
            spring2.setResponse(scaleSpringOlive.response());
        }
        this.scaleAnimation.animateToFinalPosition(1100.0f);
    }

    public final void startPressAnim() {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "startPressAnim", null, 8);
        RecyclerView.ViewHolder viewHolder = this.viewHolder;
        if (viewHolder == null) {
            return;
        }
        COUISpringAnimation cOUISpringAnimation = this.scaleAnimation;
        View view = viewHolder.itemView;
        cOUISpringAnimation.setStartValue((view != null ? view.getScaleX() : 1.0f) * 1000.0f);
        this.scaleAnimation.animateToFinalPosition(920.0f);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void updateScale(View view, float f, float f2) {
        if (!(view instanceof IMultiAnimView)) {
            view.setScaleX(f);
            view.setScaleY(f2);
        } else {
            IMultiAnimView iMultiAnimView = (IMultiAnimView) view;
            iMultiAnimView.setProperty(MultiAnimViewDelegate.PROPERTY_SCALE_X, f, DragAnimationHelper.TAG);
            iMultiAnimView.setProperty(MultiAnimViewDelegate.PROPERTY_SCALE_Y, f2, DragAnimationHelper.TAG);
        }
    }
}
