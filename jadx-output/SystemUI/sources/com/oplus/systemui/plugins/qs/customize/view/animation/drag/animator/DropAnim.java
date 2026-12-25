package com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.GhostView;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.ChildHelper$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.IDeformationAnimationController;
import com.oplus.systemui.plugins.qs.customize.view.animation.deform.animator.IDeformableView;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MoveAnim;
import com.oplus.systemui.plugins.qs.customize.view.deformation.DeformationFrameLayout;
import com.oplus.systemui.qs.base.shareanimation.ShareTransitionProperty;
import com.oplusos.systemui.common.model.SpanCache;
import com.oplusos.systemui.common.model.SpanSize;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class DropAnim {
    public static final Companion Companion = new Companion();
    private static final SpanSize SIZE_1X1;
    private static final SpanSize SIZE_2X1;
    private static final String TAG = "DropAnim";
    public final Object data;
    private SpanSize fromSize;
    private Integer fromWidth;
    public boolean isDeformationEnded;
    public boolean isMoveAnimEnded;
    private IDeformationAnimationController lastController;
    private ViewGroup lastInnerView;
    private View lastItemView;
    private MoveAnim moveAnim;
    private Integer offsetX;
    private final Function0 onDropEnd;
    public boolean pendingDrop;
    private final int[] preLocation = new int[2];
    private final Function1 viewHolderProvider;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final SpanSize getSIZE_1X1() {
            return DropAnim.SIZE_1X1;
        }

        public final SpanSize getSIZE_2X1() {
            return DropAnim.SIZE_2X1;
        }
    }

    static {
        SpanCache spanCache = SpanCache.INSTANCE;
        SIZE_1X1 = spanCache.spanSize(1, 1);
        SIZE_2X1 = spanCache.spanSize(2, 1);
    }

    public DropAnim(Object obj, Function1 function1, Function0 function0) {
        this.data = obj;
        this.viewHolderProvider = function1;
        this.onDropEnd = function0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void checkAnimationCompletion(View view) {
        if (this.isDeformationEnded && this.isMoveAnimEnded) {
            IDeformableView iDeformableView = view instanceof IDeformableView ? (IDeformableView) view : null;
            if (iDeformableView != null) {
                ((DeformationFrameLayout) iDeformableView).endAnim();
            }
            completeAnimation(view);
        }
    }

    public final void completeAnimation(View view) {
        LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(view, "onDrop endDragAnim removeGhost "), null, 8);
        GhostView.removeGhost(view);
        MoveAnim moveAnim = this.moveAnim;
        if (moveAnim != null) {
            moveAnim.bindViewHolder(null);
        }
        this.moveAnim = null;
        this.isDeformationEnded = false;
        this.isMoveAnimEnded = false;
        if (!this.pendingDrop) {
            this.lastItemView = null;
            this.lastInnerView = null;
            this.lastController = null;
            this.fromWidth = 0;
            this.offsetX = 0;
            this.onDropEnd.invoke();
        }
        LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("Animation completed, pendingDrop = ", this.pendingDrop), null, 8);
    }

    public final Object getData() {
        return this.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void handleSizeTransition(RecyclerView.ViewHolder viewHolder, View view, int[] iArr, boolean z) {
        ViewGroup viewGroup;
        IDeformableView iDeformableView = view instanceof IDeformableView ? (IDeformableView) view : null;
        if (iDeformableView == null) {
            return;
        }
        KeyEvent.Callback callback = this.lastItemView;
        IDeformableView iDeformableView2 = callback instanceof IDeformableView ? (IDeformableView) callback : null;
        int i = 1;
        boolean z2 = iDeformableView2 != null && ((DeformationFrameLayout) iDeformableView2).isDeforming();
        if (z2) {
            IDeformationAnimationController iDeformationAnimationController = this.lastController;
            if (iDeformationAnimationController != null && (viewGroup = this.lastInnerView) != null) {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, "onDrop sizeAnimContinue", null, 8);
                DropAnim$$ExternalSyntheticLambda1 dropAnim$$ExternalSyntheticLambda1 = new DropAnim$$ExternalSyntheticLambda1(0);
                dropAnim$$ExternalSyntheticLambda1.f$0 = this;
                dropAnim$$ExternalSyntheticLambda1.f$1 = view;
                VarHandle.storeStoreFence();
                iDeformableView.sizeAnimContinue(iDeformationAnimationController, viewGroup, dropAnim$$ExternalSyntheticLambda1);
            }
        } else {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, "onDrop Starting new deformation animation", null, 8);
            SpanSize spanSize = this.fromSize;
            if (spanSize == null) {
                spanSize = SIZE_1X1;
            }
            DropAnim$$ExternalSyntheticLambda1 dropAnim$$ExternalSyntheticLambda12 = new DropAnim$$ExternalSyntheticLambda1(1);
            dropAnim$$ExternalSyntheticLambda12.f$0 = this;
            dropAnim$$ExternalSyntheticLambda12.f$1 = view;
            VarHandle.storeStoreFence();
            iDeformableView.executeSizeTransformAnimation(spanSize, dropAnim$$ExternalSyntheticLambda12);
        }
        Number numberValueOf = this.offsetX;
        if (numberValueOf == null) {
            numberValueOf = Float.valueOf(0.0f);
        }
        float fFloatValue = (z || z2) ? this.preLocation[0] : this.preLocation[0] - numberValueOf.floatValue();
        float fFloatValue2 = z ? numberValueOf.floatValue() + iArr[0] : iArr[0];
        float f = this.preLocation[1];
        float f2 = iArr[1];
        MoveAnim moveAnim = this.moveAnim;
        if (moveAnim != null) {
            moveAnim.bindViewHolder(viewHolder);
            moveAnim.startDragAnim(fFloatValue, f, false);
            DropAnim$$ExternalSyntheticLambda0 dropAnim$$ExternalSyntheticLambda0 = new DropAnim$$ExternalSyntheticLambda0(i);
            dropAnim$$ExternalSyntheticLambda0.f$0 = this;
            dropAnim$$ExternalSyntheticLambda0.f$1 = view;
            VarHandle.storeStoreFence();
            moveAnim.endDragAnim(dropAnim$$ExternalSyntheticLambda0, fFloatValue2, f2);
        }
    }

    public final void onDeformationEnd(View view, boolean z) {
        if (z) {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(view, "onDrop onDeformationCancel removeGhost: itemView:"), null, 8);
            GhostView.removeGhost(view);
        } else {
            LogUtil.i$default(LogUtil.TAG_QS, TAG, KeyguardLogger$$ExternalSyntheticOutline0.m("onDrop Deformation animation ended isMoveAnimEnded = ", this.isMoveAnimEnded), null, 8);
            this.isDeformationEnded = true;
            checkAnimationCompletion(view);
        }
    }

    public final void onDrop() {
        int i = 0;
        this.pendingDrop = false;
        Object obj = this.data;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, OpaqueKey$$ExternalSyntheticOutline0.m(obj, "onDrop data="), null, 8);
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.viewHolderProvider.invoke(obj);
        if (viewHolder != null) {
            int[] iArr = new int[2];
            viewHolder.itemView.setTranslationX(0.0f);
            viewHolder.itemView.setTranslationY(0.0f);
            viewHolder.itemView.getLocationInWindow(iArr);
            KeyEvent.Callback callback = viewHolder.itemView;
            IDeformableView iDeformableView = callback instanceof IDeformableView ? (IDeformableView) callback : null;
            SpanSize spanSize = iDeformableView != null ? iDeformableView.getSpanSize() : null;
            int measuredWidth = viewHolder.itemView.getMeasuredWidth();
            Integer num = this.fromWidth;
            int iIntValue = num != null ? num.intValue() : measuredWidth;
            SpanSize spanSize2 = this.fromSize;
            StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onDrop curWidth = ", measuredWidth, iIntValue, ", fromWidth = ", " curSize = ");
            sbM.append(spanSize);
            sbM.append(", fromSize = ");
            sbM.append(spanSize2);
            LogUtil.i$default(LogUtil.TAG_QS, TAG, sbM.toString(), null, 8);
            this.offsetX = Integer.valueOf((measuredWidth - iIntValue) / 2);
            if (this.moveAnim == null) {
                this.moveAnim = new MoveAnim(MoveAnim.Type.SWAP);
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(viewHolder.itemView, "onDrop removeGhost "), null, 8);
            GhostView.removeGhost(viewHolder.itemView);
            MoveAnim moveAnim = this.moveAnim;
            if (moveAnim != null) {
                moveAnim.cancel();
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(viewHolder.itemView, "onDrop addGhost "), null, 8);
            View view = viewHolder.itemView;
            view.setRight(Math.max(measuredWidth, iIntValue) + view.getLeft());
            View view2 = viewHolder.itemView;
            ViewParent parent = view2.getParent();
            ViewParent parent2 = parent != null ? parent.getParent() : null;
            GhostView.addGhost(view2, parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null);
            View view3 = viewHolder.itemView;
            if (view3.isAttachedToWindow()) {
                DropAnim$onDrop$lambda$2$$inlined$doOnDetach$1 dropAnim$onDrop$lambda$2$$inlined$doOnDetach$1 = new DropAnim$onDrop$lambda$2$$inlined$doOnDetach$1();
                dropAnim$onDrop$lambda$2$$inlined$doOnDetach$1.$this_doOnDetach = view3;
                VarHandle.storeStoreFence();
                view3.addOnAttachStateChangeListener(dropAnim$onDrop$lambda$2$$inlined$doOnDetach$1);
            } else {
                LogUtil.i$default(LogUtil.TAG_QS, TAG, ChildHelper$$ExternalSyntheticOutline0.m(view3, "onDrop doOnDetach removeGhost "), null, 8);
                GhostView.removeGhost(view3);
            }
            if (!Intrinsics.areEqual(spanSize, this.fromSize)) {
                View view4 = viewHolder.itemView;
                SpanSize spanSize3 = SIZE_1X1;
                if (Intrinsics.areEqual(spanSize, spanSize3) && Intrinsics.areEqual(this.fromSize, SIZE_2X1)) {
                    LogUtil.i$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("onDrop 2x1 -> 1x1 transition itemView:", ShareTransitionProperty.Companion.simpleNameAndHash(view4)), null, 8);
                    handleSizeTransition(viewHolder, view4, iArr, true);
                    return;
                } else {
                    if (Intrinsics.areEqual(spanSize, SIZE_2X1) && Intrinsics.areEqual(this.fromSize, spanSize3)) {
                        LogUtil.i$default(LogUtil.TAG_QS, TAG, FileProvider$$ExternalSyntheticOutline0.m("onDrop 1x1 -> 2x1 transition itemView:", ShareTransitionProperty.Companion.simpleNameAndHash(view4)), null, 8);
                        handleSizeTransition(viewHolder, view4, iArr, false);
                        return;
                    }
                    return;
                }
            }
            MoveAnim moveAnim2 = this.moveAnim;
            if (moveAnim2 != null) {
                moveAnim2.bindViewHolder(viewHolder);
            }
            MoveAnim moveAnim3 = this.moveAnim;
            if (moveAnim3 != null) {
                int[] iArr2 = this.preLocation;
                moveAnim3.startDragAnim(iArr2[0], iArr2[1], false);
            }
            MoveAnim moveAnim4 = this.moveAnim;
            if (moveAnim4 != null) {
                DropAnim$$ExternalSyntheticLambda0 dropAnim$$ExternalSyntheticLambda0 = new DropAnim$$ExternalSyntheticLambda0(i);
                dropAnim$$ExternalSyntheticLambda0.f$0 = this;
                dropAnim$$ExternalSyntheticLambda0.f$1 = viewHolder;
                VarHandle.storeStoreFence();
                moveAnim4.endDragAnim(dropAnim$$ExternalSyntheticLambda0, iArr[0], iArr[1]);
            }
            LogUtil.i$default(LogUtil.TAG_QS, TAG, TextFieldBuffer$$ExternalSyntheticOutline0.m(iArr[0], iArr[1], "onDrop curLocation=", ", "), null, 8);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void onPreDrop() {
        Function1 function1 = this.viewHolderProvider;
        Object obj = this.data;
        RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) function1.invoke(obj);
        if (viewHolder == null) {
            return;
        }
        View view = viewHolder.itemView;
        ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
        if (viewGroup != null) {
            viewGroup.suppressLayout(false);
        }
        View view2 = viewHolder.itemView;
        this.lastItemView = view2;
        IDeformableView iDeformableView = view2 instanceof IDeformableView ? (IDeformableView) view2 : null;
        this.lastInnerView = iDeformableView != null ? iDeformableView.getHostView() : null;
        KeyEvent.Callback callback = this.lastItemView;
        IDeformableView iDeformableView2 = callback instanceof IDeformableView ? (IDeformableView) callback : null;
        this.lastController = iDeformableView2 != null ? iDeformableView2.getController() : null;
        KeyEvent.Callback callback2 = this.lastItemView;
        IDeformableView iDeformableView3 = callback2 instanceof IDeformableView ? (IDeformableView) callback2 : null;
        this.fromSize = iDeformableView3 != null ? iDeformableView3.getSpanSize() : null;
        View view3 = this.lastItemView;
        this.fromWidth = view3 != null ? Integer.valueOf(view3.getMeasuredWidth()) : 0;
        View view4 = this.lastItemView;
        if (view4 != null) {
            view4.getLocationInWindow(this.preLocation);
        }
        this.pendingDrop = true;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onPreDrop lastController=" + this.lastController + " lastInnerView=" + this.lastInnerView, null, 8);
        int[] iArr = this.preLocation;
        LogUtil.i$default(LogUtil.TAG_QS, TAG, "onPreDrop data=" + obj + " preLocation=" + iArr[0] + ", " + iArr[1], null, 8);
    }
}
