package com.oplus.systemui.qs.base.widget.recyclerview;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewPropertyAnimator;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.spatial.RectList$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusItemSpringAnimator extends SimpleItemAnimator {
    public static final Companion Companion = new Companion();
    private static final String TAG = "OplusItemSpringAnimator";
    public long addAnimatorDelay;
    public long changeAnimatorDelay;
    private TimeInterpolator defaultInterpolator;
    private final AbsOplusItemAnimator itemAnimator;
    private final RecyclerViewAnimationListener recyclerViewListener;
    private final ArrayList<RecyclerView.ViewHolder> pendingRemovals = new ArrayList<>();
    private final ArrayList<RecyclerView.ViewHolder> pendingAdditions = new ArrayList<>();
    private final ArrayList<MoveInfo> pendingMoves = new ArrayList<>();
    private final ArrayList<ChangeInfo> pendingChanges = new ArrayList<>();
    private final ArrayList<ArrayList<RecyclerView.ViewHolder>> additionsList = new ArrayList<>();
    private final ArrayList<ArrayList<MoveInfo>> movesList = new ArrayList<>();
    private final ArrayList<ArrayList<ChangeInfo>> changesList = new ArrayList<>();
    private final ArrayList<RecyclerView.ViewHolder> addAnimations = new ArrayList<>();
    private final ArrayList<RecyclerView.ViewHolder> moveAnimations = new ArrayList<>();
    private final ArrayList<RecyclerView.ViewHolder> removeAnimations = new ArrayList<>();
    private final ArrayList<RecyclerView.ViewHolder> changeAnimations = new ArrayList<>();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ChangeInfo {
        public int fromX;
        public int fromY;
        private RecyclerView.ViewHolder newHolder;
        private RecyclerView.ViewHolder oldHolder;
        public int toX;
        public int toY;

        public ChangeInfo(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
            this.newHolder = viewHolder2;
            this.oldHolder = viewHolder;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }

        public final int getFromX() {
            return this.fromX;
        }

        public final int getFromY() {
            return this.fromY;
        }

        public final RecyclerView.ViewHolder getNewHolder() {
            return this.newHolder;
        }

        public final RecyclerView.ViewHolder getOldHolder() {
            return this.oldHolder;
        }

        public final int getToX() {
            return this.toX;
        }

        public final int getToY() {
            return this.toY;
        }

        public final void setFromX(int i) {
            this.fromX = i;
        }

        public final void setFromY(int i) {
            this.fromY = i;
        }

        public final void setNewHolder(RecyclerView.ViewHolder viewHolder) {
            this.newHolder = viewHolder;
        }

        public final void setOldHolder(RecyclerView.ViewHolder viewHolder) {
            this.oldHolder = viewHolder;
        }

        public final void setToX(int i) {
            this.toX = i;
        }

        public final void setToY(int i) {
            this.toY = i;
        }

        public String toString() {
            RecyclerView.ViewHolder viewHolder = this.oldHolder;
            RecyclerView.ViewHolder viewHolder2 = this.newHolder;
            int i = this.fromX;
            int i2 = this.fromY;
            int i3 = this.toX;
            int i4 = this.toY;
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(viewHolder);
            sb.append(", newHolder=");
            sb.append(viewHolder2);
            sb.append(", fromX=");
            RectList$$ExternalSyntheticOutline0.m(i, i2, ", fromY=", ", toX=", sb);
            return TimerSpan$$ExternalSyntheticOutline0.m(i3, i4, ", toY=", "}", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface ItemAnimationListener {
        boolean getNeedItemAddAnimation();

        boolean getNeedItemChangeAnimation();

        boolean getNeedItemMoveAnimation();

        boolean getNeedItemRemoveAnimation();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MoveInfo {
        public final int fromX;
        public final int fromY;
        private final RecyclerView.ViewHolder holder;
        public final int toX;
        public final int toY;

        public MoveInfo(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            this.holder = viewHolder;
            this.fromX = i;
            this.fromY = i2;
            this.toX = i3;
            this.toY = i4;
        }

        public final RecyclerView.ViewHolder component1() {
            return this.holder;
        }

        public final MoveInfo copy(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
            return new MoveInfo(viewHolder, i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof MoveInfo)) {
                return false;
            }
            MoveInfo moveInfo = (MoveInfo) obj;
            return Intrinsics.areEqual(this.holder, moveInfo.holder) && this.fromX == moveInfo.fromX && this.fromY == moveInfo.fromY && this.toX == moveInfo.toX && this.toY == moveInfo.toY;
        }

        public final int getFromX() {
            return this.fromX;
        }

        public final int getFromY() {
            return this.fromY;
        }

        public final RecyclerView.ViewHolder getHolder() {
            return this.holder;
        }

        public final int getToX() {
            return this.toX;
        }

        public final int getToY() {
            return this.toY;
        }

        public final int hashCode() {
            return Integer.hashCode(this.toY) + MonoSpline$$ExternalSyntheticOutline0.m(this.toX, MonoSpline$$ExternalSyntheticOutline0.m(this.fromY, MonoSpline$$ExternalSyntheticOutline0.m(this.fromX, this.holder.hashCode() * 31, 31), 31), 31);
        }

        public String toString() {
            RecyclerView.ViewHolder viewHolder = this.holder;
            StringBuilder sb = new StringBuilder("MoveInfo(holder=");
            sb.append(viewHolder);
            sb.append(", fromX=");
            sb.append(this.fromX);
            sb.append(", fromY=");
            RectList$$ExternalSyntheticOutline0.m(this.fromY, this.toX, ", toX=", ", toY=", sb);
            return SurfaceContainer$$ExternalSyntheticOutline0.m(this.toY, ")", sb);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface RecyclerViewAnimationListener {
        boolean onAnimateAdd(RecyclerView.ViewHolder viewHolder);
    }

    public OplusItemSpringAnimator(AbsOplusItemAnimator absOplusItemAnimator, RecyclerViewAnimationListener recyclerViewAnimationListener) {
        this.itemAnimator = absOplusItemAnimator;
        this.recyclerViewListener = recyclerViewAnimationListener;
    }

    public static final void access$animateAddImpl(OplusItemSpringAnimator oplusItemSpringAnimator, RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        oplusItemSpringAnimator.addAnimations.add(viewHolder);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateAddImpl: start, " + viewHolder + " "));
        }
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateAddAnimationHolder = oplusItemSpringAnimator.itemAnimator.createAddAnimationHolder(view);
        OplusItemSpringAnimator$animateAddImpl$2$1 oplusItemSpringAnimator$animateAddImpl$2$1 = new OplusItemSpringAnimator$animateAddImpl$2$1(0);
        oplusItemSpringAnimator$animateAddImpl$2$1.$view = view;
        oplusItemSpringAnimator$animateAddImpl$2$1.this$0 = oplusItemSpringAnimator;
        oplusItemSpringAnimator$animateAddImpl$2$1.$holder = viewHolder;
        oplusItemSpringAnimator$animateAddImpl$2$1.$this_apply = oplusItemSpringAnimationHolderCreateAddAnimationHolder;
        VarHandle.storeStoreFence();
        oplusItemSpringAnimationHolderCreateAddAnimationHolder.setListener(oplusItemSpringAnimator$animateAddImpl$2$1);
        oplusItemSpringAnimationHolderCreateAddAnimationHolder.startSpringAnimation(oplusItemSpringAnimator.addAnimatorDelay);
        oplusItemSpringAnimator.addAnimatorDelay = 0L;
    }

    public static final void access$animateChangeImpl(final OplusItemSpringAnimator oplusItemSpringAnimator, final ChangeInfo changeInfo) {
        ChangeInfo changeInfo2;
        View view;
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            StringBuilder sb = new StringBuilder("animateChangeImpl: start , ");
            changeInfo2 = changeInfo;
            sb.append(changeInfo2);
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat(sb.toString()));
        } else {
            changeInfo2 = changeInfo;
        }
        if (changeInfo2.getFromX() != changeInfo2.getToX() || changeInfo2.getFromY() != changeInfo2.getToY()) {
            RecyclerView.ViewHolder oldHolder = changeInfo2.getOldHolder();
            final View view2 = oldHolder != null ? oldHolder.itemView : null;
            RecyclerView.ViewHolder newHolder = changeInfo2.getNewHolder();
            final View view3 = newHolder != null ? newHolder.itemView : null;
            if (view2 != null) {
                final ViewPropertyAnimator duration = view2.animate().setDuration(oplusItemSpringAnimator.getChangeDuration());
                oplusItemSpringAnimator.changeAnimations.add(changeInfo2.getOldHolder());
                duration.translationX(changeInfo2.getToX() - changeInfo2.getFromX());
                duration.translationY(changeInfo2.getToY() - changeInfo2.getFromY());
                final int i = 0;
                duration.alpha(0.0f).setListener(new AnimatorListenerAdapter(oplusItemSpringAnimator) { // from class: com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator$animateChangeImpl$2
                    public final /* synthetic */ OplusItemSpringAnimator this$0;

                    {
                        this.this$0 = oplusItemSpringAnimator;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i) {
                            case 0:
                                duration.setListener(null);
                                view2.setAlpha(1.0f);
                                view2.setTranslationX(0.0f);
                                view2.setTranslationY(0.0f);
                                this.this$0.dispatchAnimationFinished(changeInfo.getOldHolder());
                                this.this$0.changeAnimations.remove(changeInfo.getOldHolder());
                                this.this$0.dispatchFinishedWhenDone();
                                break;
                            default:
                                duration.setListener(null);
                                view2.setAlpha(1.0f);
                                view2.setTranslationX(0.0f);
                                view2.setTranslationY(0.0f);
                                this.this$0.dispatchAnimationFinished(changeInfo.getNewHolder());
                                this.this$0.changeAnimations.remove(changeInfo.getNewHolder());
                                this.this$0.dispatchFinishedWhenDone();
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        switch (i) {
                            case 0:
                                changeInfo.getOldHolder();
                                break;
                            default:
                                changeInfo.getNewHolder();
                                break;
                        }
                    }
                }).start();
            }
            if (view3 != null) {
                final ViewPropertyAnimator viewPropertyAnimatorAnimate = view3.animate();
                oplusItemSpringAnimator.changeAnimations.add(changeInfo.getNewHolder());
                final int i2 = 1;
                viewPropertyAnimatorAnimate.translationX(0.0f).translationY(0.0f).setDuration(oplusItemSpringAnimator.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter(oplusItemSpringAnimator) { // from class: com.oplus.systemui.qs.base.widget.recyclerview.OplusItemSpringAnimator$animateChangeImpl$2
                    public final /* synthetic */ OplusItemSpringAnimator this$0;

                    {
                        this.this$0 = oplusItemSpringAnimator;
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        switch (i2) {
                            case 0:
                                viewPropertyAnimatorAnimate.setListener(null);
                                view3.setAlpha(1.0f);
                                view3.setTranslationX(0.0f);
                                view3.setTranslationY(0.0f);
                                this.this$0.dispatchAnimationFinished(changeInfo.getOldHolder());
                                this.this$0.changeAnimations.remove(changeInfo.getOldHolder());
                                this.this$0.dispatchFinishedWhenDone();
                                break;
                            default:
                                viewPropertyAnimatorAnimate.setListener(null);
                                view3.setAlpha(1.0f);
                                view3.setTranslationX(0.0f);
                                view3.setTranslationY(0.0f);
                                this.this$0.dispatchAnimationFinished(changeInfo.getNewHolder());
                                this.this$0.changeAnimations.remove(changeInfo.getNewHolder());
                                this.this$0.dispatchFinishedWhenDone();
                                break;
                        }
                    }

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        switch (i2) {
                            case 0:
                                changeInfo.getOldHolder();
                                break;
                            default:
                                changeInfo.getNewHolder();
                                break;
                        }
                    }
                }).start();
                return;
            }
            return;
        }
        RecyclerView.ViewHolder oldHolder2 = changeInfo2.getOldHolder();
        RecyclerView.ViewHolder newHolder2 = changeInfo2.getNewHolder();
        boolean z = oldHolder2 == newHolder2;
        if (newHolder2 == null || (view = newHolder2.itemView) == null) {
            return;
        }
        if (z) {
            view.setAlpha(1.0f);
        }
        oplusItemSpringAnimator.changeAnimations.add(newHolder2);
        int translationX = (int) view.getTranslationX();
        int translationY = (int) view.getTranslationY();
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", OplusKeyguardSimInputViewController$$ExternalSyntheticOutline0.m("createMoveAnimationHolder:deltaX:", translationX, translationY, " deltaY:", "OplusItemSpringAnimator-->"));
        }
        if (translationX != 0 || translationY != 0) {
            oplusItemSpringAnimator.itemAnimator.createMoveAnimationHolder(view, false, false, translationX, translationY);
        }
        if (!z && oldHolder2 != null) {
            View view4 = oldHolder2.itemView;
            int translationX2 = (int) view4.getTranslationX();
            int translationY2 = (int) view4.getTranslationY();
            if (translationX2 != 0 || translationY2 != 0) {
                oplusItemSpringAnimator.moveAnimations.add(oldHolder2);
                OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateMoveAnimationHolder = oplusItemSpringAnimator.itemAnimator.createMoveAnimationHolder(view4, false, false, translationX2, translationY2);
                OplusItemSpringAnimator$animateAddImpl$2$1 oplusItemSpringAnimator$animateAddImpl$2$1 = new OplusItemSpringAnimator$animateAddImpl$2$1(2);
                oplusItemSpringAnimator$animateAddImpl$2$1.$view = view4;
                oplusItemSpringAnimator$animateAddImpl$2$1.$this_apply = oplusItemSpringAnimationHolderCreateMoveAnimationHolder;
                oplusItemSpringAnimator$animateAddImpl$2$1.this$0 = oplusItemSpringAnimator;
                oplusItemSpringAnimator$animateAddImpl$2$1.$holder = oldHolder2;
                VarHandle.storeStoreFence();
                oplusItemSpringAnimationHolderCreateMoveAnimationHolder.setListener(oplusItemSpringAnimator$animateAddImpl$2$1);
                oplusItemSpringAnimationHolderCreateMoveAnimationHolder.startSpringAnimation(0L);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateChangeImpl:newViewAnimation start ");
        }
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateChangeAnimationHolder = oplusItemSpringAnimator.itemAnimator.createChangeAnimationHolder(view);
        OplusItemSpringAnimator$animateChangeSameItem$1$2$1 oplusItemSpringAnimator$animateChangeSameItem$1$2$1 = new OplusItemSpringAnimator$animateChangeSameItem$1$2$1();
        oplusItemSpringAnimator$animateChangeSameItem$1$2$1.$isSameHolder = z;
        oplusItemSpringAnimator$animateChangeSameItem$1$2$1.$oldHolder = oldHolder2;
        oplusItemSpringAnimator$animateChangeSameItem$1$2$1.$view = view;
        oplusItemSpringAnimator$animateChangeSameItem$1$2$1.this$0 = oplusItemSpringAnimator;
        oplusItemSpringAnimator$animateChangeSameItem$1$2$1.$newHolder = newHolder2;
        oplusItemSpringAnimator$animateChangeSameItem$1$2$1.$this_apply = oplusItemSpringAnimationHolderCreateChangeAnimationHolder;
        VarHandle.storeStoreFence();
        oplusItemSpringAnimationHolderCreateChangeAnimationHolder.setListener(oplusItemSpringAnimator$animateChangeSameItem$1$2$1);
        oplusItemSpringAnimationHolderCreateChangeAnimationHolder.startSpringAnimation(oplusItemSpringAnimator.changeAnimatorDelay);
        oplusItemSpringAnimator.changeAnimatorDelay = 0L;
    }

    public static final void access$animateMoveImpl(OplusItemSpringAnimator oplusItemSpringAnimator, RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        int right;
        ViewGroup viewGroup;
        int i5;
        View view = viewHolder.itemView;
        boolean z = false;
        boolean z2 = true;
        boolean z3 = view.getContext().getResources().getConfiguration().getLayoutDirection() == 1;
        int right2 = Integer.MAX_VALUE;
        if (z3) {
            ViewParent parent = view.getParent();
            ViewGroup viewGroup2 = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            right = viewGroup2 != null ? viewGroup2.getLeft() : Integer.MIN_VALUE;
        } else {
            ViewParent parent2 = view.getParent();
            ViewGroup viewGroup3 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            right = viewGroup3 != null ? viewGroup3.getRight() : Integer.MAX_VALUE;
        }
        if (z3) {
            ViewParent parent3 = view.getParent();
            viewGroup = parent3 instanceof ViewGroup ? (ViewGroup) parent3 : null;
            if (viewGroup != null) {
                right2 = viewGroup.getRight();
            }
        } else {
            ViewParent parent4 = view.getParent();
            viewGroup = parent4 instanceof ViewGroup ? (ViewGroup) parent4 : null;
            right2 = viewGroup != null ? viewGroup.getLeft() : Integer.MIN_VALUE;
        }
        int i6 = i3 - i;
        int i7 = i4 - i2;
        int i8 = i3 + 1;
        if ((i8 <= right && right <= i && !z3) || ((i5 = i + 1) <= right && right <= i3 && z3)) {
            z2 = false;
            z = true;
        } else if ((((i5 > right || right > i3) && (i8 > right2 || right2 > i)) || z3) && (((i8 > right || right > i) && (i5 > right2 || right2 > i3)) || !z3)) {
            z2 = false;
        }
        oplusItemSpringAnimator.moveAnimations.add(viewHolder);
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateMoveAnimationHolder = oplusItemSpringAnimator.itemAnimator.createMoveAnimationHolder(view, z, z2, i6, i7);
        OplusItemSpringAnimator$animateMoveImpl$1 oplusItemSpringAnimator$animateMoveImpl$1 = new OplusItemSpringAnimator$animateMoveImpl$1();
        oplusItemSpringAnimator$animateMoveImpl$1.$moveInScreen = z;
        oplusItemSpringAnimator$animateMoveImpl$1.$deltaX = i6;
        oplusItemSpringAnimator$animateMoveImpl$1.$view = view;
        oplusItemSpringAnimator$animateMoveImpl$1.$deltaY = i7;
        oplusItemSpringAnimator$animateMoveImpl$1.this$0 = oplusItemSpringAnimator;
        oplusItemSpringAnimator$animateMoveImpl$1.$holder = viewHolder;
        oplusItemSpringAnimator$animateMoveImpl$1.$moveOutScreen = z2;
        oplusItemSpringAnimator$animateMoveImpl$1.$springAnimationHolder = oplusItemSpringAnimationHolderCreateMoveAnimationHolder;
        VarHandle.storeStoreFence();
        oplusItemSpringAnimationHolderCreateMoveAnimationHolder.setListener(oplusItemSpringAnimator$animateMoveImpl$1);
        oplusItemSpringAnimationHolderCreateMoveAnimationHolder.startSpringAnimation(0L);
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateMoveImpl: start ," + viewHolder));
        }
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        RecyclerViewAnimationListener recyclerViewAnimationListener = this.recyclerViewListener;
        if (Intrinsics.areEqual(recyclerViewAnimationListener != null ? Boolean.valueOf(recyclerViewAnimationListener.onAnimateAdd(viewHolder)) : null, Boolean.TRUE)) {
            dispatchAnimationFinished(viewHolder);
            return false;
        }
        KeyEvent.Callback callback = viewHolder.itemView;
        ItemAnimationListener itemAnimationListener = callback instanceof ItemAnimationListener ? (ItemAnimationListener) callback : null;
        if (Intrinsics.areEqual(itemAnimationListener != null ? Boolean.valueOf(itemAnimationListener.getNeedItemAddAnimation()) : null, Boolean.FALSE)) {
            dispatchAnimationFinished(viewHolder);
            return false;
        }
        resetAnimation$2(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.pendingAdditions.add(viewHolder);
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
            return true;
        }
        Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateAdd: start , ");
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        KeyEvent.Callback callback = viewHolder2 != null ? viewHolder2.itemView : null;
        ItemAnimationListener itemAnimationListener = callback instanceof ItemAnimationListener ? (ItemAnimationListener) callback : null;
        if (Intrinsics.areEqual(itemAnimationListener != null ? Boolean.valueOf(itemAnimationListener.getNeedItemChangeAnimation()) : null, Boolean.FALSE)) {
            dispatchAnimationFinished(viewHolder);
            if (Intrinsics.areEqual(viewHolder2, viewHolder)) {
                return false;
            }
            dispatchAnimationFinished(viewHolder2);
            return false;
        }
        if (viewHolder == viewHolder2 && (i != i3 || i2 != i4)) {
            return animateMove(viewHolder, i, i2, i3, i4);
        }
        float translationX = viewHolder.itemView.getTranslationX();
        float translationY = viewHolder.itemView.getTranslationY();
        float alpha = viewHolder.itemView.getAlpha();
        resetAnimation$2(viewHolder);
        int i5 = (int) ((i3 - i) - translationX);
        int i6 = (int) ((i4 - i2) - translationY);
        viewHolder.itemView.setTranslationX(translationX);
        viewHolder.itemView.setTranslationY(translationY);
        viewHolder.itemView.setAlpha(alpha);
        if (viewHolder2 != null) {
            resetAnimation$2(viewHolder2);
            viewHolder2.itemView.setTranslationX(-i5);
            viewHolder2.itemView.setTranslationY(-i6);
            if (!viewHolder2.equals(viewHolder)) {
                viewHolder2.itemView.setAlpha(0.0f);
            }
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateChange: start , ");
        }
        this.pendingChanges.add(new ChangeInfo(viewHolder, viewHolder2, i, i2, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        KeyEvent.Callback callback = viewHolder.itemView;
        ItemAnimationListener itemAnimationListener = callback instanceof ItemAnimationListener ? (ItemAnimationListener) callback : null;
        if (Intrinsics.areEqual(itemAnimationListener != null ? Boolean.valueOf(itemAnimationListener.getNeedItemMoveAnimation()) : null, Boolean.FALSE)) {
            dispatchAnimationFinished(viewHolder);
            return false;
        }
        View view = viewHolder.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        resetAnimation$2(viewHolder);
        int i5 = i3 - translationX;
        int i6 = i4 - translationY;
        if (i5 == 0 && i6 == 0) {
            dispatchAnimationFinished(viewHolder);
            return false;
        }
        if (i5 != 0) {
            view.setTranslationX(-i5);
        }
        if (i6 != 0) {
            view.setTranslationY(-i6);
        }
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateMove: start , ");
        }
        this.pendingMoves.add(new MoveInfo(viewHolder, translationX, translationY, i3, i4));
        return true;
    }

    @Override // androidx.recyclerview.widget.SimpleItemAnimator
    public boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        KeyEvent.Callback callback = viewHolder.itemView;
        ItemAnimationListener itemAnimationListener = callback instanceof ItemAnimationListener ? (ItemAnimationListener) callback : null;
        if (Intrinsics.areEqual(itemAnimationListener != null ? Boolean.valueOf(itemAnimationListener.getNeedItemRemoveAnimation()) : null, Boolean.FALSE)) {
            dispatchAnimationFinished(viewHolder);
            return false;
        }
        resetAnimation$2(viewHolder);
        this.pendingRemovals.add(viewHolder);
        if (!LogUtil.getNormalDebug() || !LogUtil.isTagValid(LogUtil.TAG_QS)) {
            return true;
        }
        Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->animateRemove: start , ");
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List<? extends Object> list) {
        return (list.isEmpty() && this.mSupportsChangeAnimations && !viewHolder.isInvalid()) ? false : true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void cancelAll(List<? extends RecyclerView.ViewHolder> list) {
        View view;
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            RecyclerView.ViewHolder viewHolder = list.get(size);
            if (viewHolder != null && (view = viewHolder.itemView) != 0) {
                view.animate().cancel();
                OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderSpringAnimationHolder = OplusItemSpringAnimationHolder.Companion.springAnimationHolder(view);
                if (oplusItemSpringAnimationHolderSpringAnimationHolder != null) {
                    oplusItemSpringAnimationHolderSpringAnimationHolder.cancel();
                }
                if (view instanceof ItemAnimationListener) {
                }
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public void endAnimation(RecyclerView.ViewHolder viewHolder) {
        if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
            Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("[endAnimation] : start , " + viewHolder + " "));
        }
        View view = viewHolder.itemView;
        view.animate().cancel();
        OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderSpringAnimationHolder = OplusItemSpringAnimationHolder.Companion.springAnimationHolder(view);
        if (oplusItemSpringAnimationHolderSpringAnimationHolder != null) {
            oplusItemSpringAnimationHolderSpringAnimationHolder.cancel();
        }
        int size = this.pendingMoves.size() - 1;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                if (this.pendingMoves.get(size).getHolder() == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchAnimationFinished(viewHolder);
                    this.pendingMoves.remove(size);
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        endChangeAnimation$2(viewHolder, this.pendingChanges);
        if (this.pendingRemovals.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
        }
        if (this.pendingAdditions.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
        }
        int size2 = this.changesList.size() - 1;
        if (size2 >= 0) {
            while (true) {
                int i2 = size2 - 1;
                ArrayList<ChangeInfo> arrayList = this.changesList.get(size2);
                endChangeAnimation$2(viewHolder, arrayList);
                if (arrayList.isEmpty()) {
                    this.changesList.remove(size2);
                }
                if (i2 < 0) {
                    break;
                } else {
                    size2 = i2;
                }
            }
        }
        int size3 = this.movesList.size() - 1;
        if (size3 >= 0) {
            while (true) {
                int i3 = size3 - 1;
                ArrayList<MoveInfo> arrayList2 = this.movesList.get(size3);
                int size4 = arrayList2.size() - 1;
                if (size4 >= 0) {
                    while (true) {
                        int i4 = size4 - 1;
                        if (arrayList2.get(size4).getHolder() == viewHolder) {
                            view.setTranslationY(0.0f);
                            view.setTranslationX(0.0f);
                            dispatchAnimationFinished(viewHolder);
                            arrayList2.remove(size4);
                            if (arrayList2.isEmpty()) {
                                this.movesList.remove(size3);
                            }
                        } else if (i4 < 0) {
                            break;
                        } else {
                            size4 = i4;
                        }
                    }
                }
                if (i3 < 0) {
                    break;
                } else {
                    size3 = i3;
                }
            }
        }
        int size5 = this.additionsList.size() - 1;
        if (size5 >= 0) {
            while (true) {
                int i5 = size5 - 1;
                ArrayList<RecyclerView.ViewHolder> arrayList3 = this.additionsList.get(size5);
                if (arrayList3.remove(viewHolder)) {
                    view.setAlpha(1.0f);
                    dispatchAnimationFinished(viewHolder);
                    if (arrayList3.isEmpty()) {
                        this.additionsList.remove(size5);
                    }
                }
                if (i5 < 0) {
                    break;
                } else {
                    size5 = i5;
                }
            }
        }
        this.removeAnimations.remove(viewHolder);
        this.addAnimations.remove(viewHolder);
        this.changeAnimations.remove(viewHolder);
        this.moveAnimations.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList<ChangeInfo> arrayList;
        int size = this.pendingMoves.size();
        while (true) {
            size--;
            if (-1 >= size) {
                break;
            }
            MoveInfo moveInfo = this.pendingMoves.get(size);
            View view = moveInfo.getHolder().itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchAnimationFinished(moveInfo.getHolder());
            this.pendingMoves.remove(size);
        }
        for (int size2 = this.pendingRemovals.size() - 1; -1 < size2; size2--) {
            dispatchAnimationFinished(this.pendingRemovals.get(size2));
            this.pendingRemovals.remove(size2);
        }
        int size3 = this.pendingAdditions.size();
        while (true) {
            size3--;
            if (-1 >= size3) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = this.pendingAdditions.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
            this.pendingAdditions.remove(size3);
        }
        int size4 = this.pendingChanges.size();
        while (true) {
            size4--;
            arrayList = this.pendingChanges;
            if (-1 >= size4) {
                break;
            } else {
                endChangeAnimationIfNecessary(arrayList.get(size4));
            }
        }
        arrayList.clear();
        if (isRunning()) {
            for (int size5 = this.movesList.size() - 1; -1 < size5; size5--) {
                ArrayList<MoveInfo> arrayList2 = this.movesList.get(size5);
                for (int size6 = arrayList2.size() - 1; -1 < size6; size6--) {
                    MoveInfo moveInfo2 = arrayList2.get(size6);
                    View view2 = moveInfo2.getHolder().itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchAnimationFinished(moveInfo2.getHolder());
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.movesList.remove(arrayList2);
                    }
                }
            }
            for (int size7 = this.additionsList.size() - 1; -1 < size7; size7--) {
                ArrayList<RecyclerView.ViewHolder> arrayList3 = this.additionsList.get(size7);
                for (int size8 = arrayList3.size() - 1; -1 < size8; size8--) {
                    RecyclerView.ViewHolder viewHolder2 = arrayList3.get(size8);
                    viewHolder2.itemView.setAlpha(1.0f);
                    dispatchAnimationFinished(viewHolder2);
                    arrayList3.remove(size8);
                    if (arrayList3.isEmpty()) {
                        this.additionsList.remove(arrayList3);
                    }
                }
            }
            for (int size9 = this.changesList.size() - 1; -1 < size9; size9--) {
                ArrayList<ChangeInfo> arrayList4 = this.changesList.get(size9);
                for (int size10 = arrayList4.size() - 1; -1 < size10; size10--) {
                    endChangeAnimationIfNecessary(arrayList4.get(size10));
                    if (arrayList4.isEmpty()) {
                        this.changesList.remove(arrayList4);
                    }
                }
            }
            cancelAll(this.removeAnimations);
            cancelAll(this.moveAnimations);
            cancelAll(this.addAnimations);
            cancelAll(this.changeAnimations);
            dispatchAnimationsFinished();
        }
    }

    public final void endChangeAnimation$2(RecyclerView.ViewHolder viewHolder, List list) {
        int size = list.size() - 1;
        if (size < 0) {
            return;
        }
        while (true) {
            int i = size - 1;
            ChangeInfo changeInfo = (ChangeInfo) list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, viewHolder) && changeInfo.getOldHolder() == null && changeInfo.getNewHolder() == null) {
                list.remove(changeInfo);
            }
            if (i < 0) {
                return;
            } else {
                size = i;
            }
        }
    }

    public final boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        if (changeInfo.getNewHolder() == viewHolder) {
            changeInfo.setNewHolder(null);
        } else {
            if (changeInfo.getOldHolder() != viewHolder) {
                return false;
            }
            changeInfo.setOldHolder(null);
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchAnimationFinished(viewHolder);
        return true;
    }

    public final long getAddAnimatorDelay() {
        return this.addAnimatorDelay;
    }

    public final long getChangeAnimatorDelay() {
        return this.changeAnimatorDelay;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.pendingAdditions.isEmpty() && this.pendingChanges.isEmpty() && this.pendingMoves.isEmpty() && this.pendingRemovals.isEmpty() && this.moveAnimations.isEmpty() && this.removeAnimations.isEmpty() && this.addAnimations.isEmpty() && this.changeAnimations.isEmpty() && this.movesList.isEmpty() && this.additionsList.isEmpty() && this.changesList.isEmpty()) ? false : true;
    }

    public final void resetAnimation$2(RecyclerView.ViewHolder viewHolder) {
        if (this.defaultInterpolator == null) {
            this.defaultInterpolator = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(this.defaultInterpolator);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        int i;
        View view;
        boolean zIsEmpty = this.pendingRemovals.isEmpty();
        boolean zIsEmpty2 = this.pendingMoves.isEmpty();
        boolean zIsEmpty3 = this.pendingChanges.isEmpty();
        boolean zIsEmpty4 = this.pendingAdditions.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList = this.pendingRemovals;
        int size = arrayList.size();
        int i2 = 0;
        int i3 = 0;
        while (true) {
            i = 1;
            if (i3 >= size) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = arrayList.get(i3);
            i3++;
            RecyclerView.ViewHolder viewHolder2 = viewHolder;
            View view2 = viewHolder2.itemView;
            this.removeAnimations.add(viewHolder2);
            if (LogUtil.getNormalDebug() && LogUtil.isTagValid(LogUtil.TAG_QS)) {
                Log.d("SystemUi--QuickSettings", "OplusItemSpringAnimator-->".concat("animateRemoveImpl: start ," + viewHolder2));
            }
            OplusItemSpringAnimationHolder oplusItemSpringAnimationHolderCreateRemoveAnimationHolder = this.itemAnimator.createRemoveAnimationHolder(view2);
            OplusItemSpringAnimator$animateAddImpl$2$1 oplusItemSpringAnimator$animateAddImpl$2$1 = new OplusItemSpringAnimator$animateAddImpl$2$1(i);
            oplusItemSpringAnimator$animateAddImpl$2$1.this$0 = this;
            oplusItemSpringAnimator$animateAddImpl$2$1.$holder = viewHolder2;
            oplusItemSpringAnimator$animateAddImpl$2$1.$this_apply = oplusItemSpringAnimationHolderCreateRemoveAnimationHolder;
            oplusItemSpringAnimator$animateAddImpl$2$1.$view = view2;
            VarHandle.storeStoreFence();
            oplusItemSpringAnimationHolderCreateRemoveAnimationHolder.setListener(oplusItemSpringAnimator$animateAddImpl$2$1);
            oplusItemSpringAnimationHolderCreateRemoveAnimationHolder.startSpringAnimation(0L);
        }
        this.pendingRemovals.clear();
        if (!zIsEmpty2) {
            ArrayList<MoveInfo> arrayList2 = new ArrayList<>();
            arrayList2.addAll(this.pendingMoves);
            this.movesList.add(arrayList2);
            this.pendingMoves.clear();
            OplusItemSpringAnimator$runPendingAnimations$adder$1 oplusItemSpringAnimator$runPendingAnimations$adder$1 = new OplusItemSpringAnimator$runPendingAnimations$adder$1(2);
            oplusItemSpringAnimator$runPendingAnimations$adder$1.$additions = arrayList2;
            oplusItemSpringAnimator$runPendingAnimations$adder$1.this$0 = this;
            VarHandle.storeStoreFence();
            if (zIsEmpty) {
                oplusItemSpringAnimator$runPendingAnimations$adder$1.run();
            } else {
                arrayList2.get(0).getHolder().itemView.postOnAnimationDelayed(oplusItemSpringAnimator$runPendingAnimations$adder$1, getRemoveDuration());
            }
        }
        if (!zIsEmpty3) {
            ArrayList<ChangeInfo> arrayList3 = new ArrayList<>();
            arrayList3.addAll(this.pendingChanges);
            this.changesList.add(arrayList3);
            this.pendingChanges.clear();
            OplusItemSpringAnimator$runPendingAnimations$adder$1 oplusItemSpringAnimator$runPendingAnimations$adder$12 = new OplusItemSpringAnimator$runPendingAnimations$adder$1(i);
            oplusItemSpringAnimator$runPendingAnimations$adder$12.$additions = arrayList3;
            oplusItemSpringAnimator$runPendingAnimations$adder$12.this$0 = this;
            VarHandle.storeStoreFence();
            if (zIsEmpty) {
                oplusItemSpringAnimator$runPendingAnimations$adder$12.run();
            } else {
                RecyclerView.ViewHolder oldHolder = arrayList3.get(0).getOldHolder();
                if (oldHolder != null && (view = oldHolder.itemView) != null) {
                    view.postOnAnimationDelayed(oplusItemSpringAnimator$runPendingAnimations$adder$12, getRemoveDuration());
                }
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList<RecyclerView.ViewHolder> arrayList4 = new ArrayList<>();
        arrayList4.addAll(this.pendingAdditions);
        this.additionsList.add(arrayList4);
        this.pendingAdditions.clear();
        OplusItemSpringAnimator$runPendingAnimations$adder$1 oplusItemSpringAnimator$runPendingAnimations$adder$13 = new OplusItemSpringAnimator$runPendingAnimations$adder$1(i2);
        oplusItemSpringAnimator$runPendingAnimations$adder$13.$additions = arrayList4;
        oplusItemSpringAnimator$runPendingAnimations$adder$13.this$0 = this;
        VarHandle.storeStoreFence();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            oplusItemSpringAnimator$runPendingAnimations$adder$13.run();
        } else {
            arrayList4.get(0).itemView.postOnAnimationDelayed(oplusItemSpringAnimator$runPendingAnimations$adder$13, (long) (Math.max(!zIsEmpty2 ? getMoveDuration() : 0L, zIsEmpty3 ? 0L : getChangeDuration()) + (!zIsEmpty ? getRemoveDuration() : 0L)));
        }
    }

    public final void setAddAnimatorDelay(long j) {
        this.addAnimatorDelay = j;
    }

    public final void setChangeAnimatorDelay(long j) {
        this.changeAnimatorDelay = j;
    }

    public final void endChangeAnimationIfNecessary(ChangeInfo changeInfo) {
        if (changeInfo.getOldHolder() != null) {
            RecyclerView.ViewHolder oldHolder = changeInfo.getOldHolder();
            oldHolder.getClass();
            endChangeAnimationIfNecessary(changeInfo, oldHolder);
        }
        if (changeInfo.getNewHolder() != null) {
            RecyclerView.ViewHolder newHolder = changeInfo.getNewHolder();
            newHolder.getClass();
            endChangeAnimationIfNecessary(changeInfo, newHolder);
        }
    }
}
