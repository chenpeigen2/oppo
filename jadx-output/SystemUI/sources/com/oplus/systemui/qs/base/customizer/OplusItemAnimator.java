package com.oplus.systemui.qs.base.customizer;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.Interpolator;
import android.view.animation.PathInterpolator;
import android.widget.FrameLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.RecyclerView;
import com.oplus.onehanded.OneHandedConstant;
import com.oplus.systemui.qs.base.tile.OplusQSTileBaseView;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class OplusItemAnimator extends DefaultItemAnimator {
    public static final Interpolator ADD_REMOVE_INTERPOLATOR = new PathInterpolator(0.33f, 0.0f, 0.67f, 1.0f);
    public static final Interpolator SCALE_INTERPOLATOR = new PathInterpolator(0.3f, 0.0f, 0.1f, 1.0f);
    public static TimeInterpolator sDefaultInterpolator;
    public long mAlphaInDuration = 250;
    public long mAlphaOutDuration = 100;
    public int mMaxInPageTranslation = OneHandedConstant.DEFAULT_SCREEN_WIDTH;
    public final ArrayList mPendingRemovals = new ArrayList();
    public final ArrayList mPendingAdditions = new ArrayList();
    public final ArrayList mPendingMoves = new ArrayList();
    public final ArrayList mPendingChanges = new ArrayList();
    public final ArrayList mAdditionsList = new ArrayList();
    public final ArrayList mMovesList = new ArrayList();
    public final ArrayList mChangesList = new ArrayList();
    public final ArrayList mAddAnimations = new ArrayList();
    public final ArrayList mMoveAnimations = new ArrayList();
    public final ArrayList mRemoveAnimations = new ArrayList();
    public final ArrayList mChangeAnimations = new ArrayList();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.customizer.OplusItemAnimator$1, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass1 implements Runnable {
        public final /* synthetic */ int $r8$classId;
        public /* synthetic */ OplusItemAnimator this$0;
        public /* synthetic */ ArrayList val$moves;

        public /* synthetic */ AnonymousClass1(int i) {
            this.$r8$classId = i;
        }

        @Override // java.lang.Runnable
        public final void run() {
            final boolean z;
            float f = 0.0f;
            float f2 = 1.0f;
            int i = 0;
            switch (this.$r8$classId) {
                case 0:
                    ArrayList arrayList = this.val$moves;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (i2 < size) {
                        Object obj = arrayList.get(i2);
                        i2++;
                        MoveInfo moveInfo = (MoveInfo) obj;
                        final OplusItemAnimator oplusItemAnimator = this.this$0;
                        final RecyclerView.ViewHolder viewHolder = moveInfo.holder;
                        int i3 = moveInfo.fromX;
                        int i4 = moveInfo.fromY;
                        int i5 = moveInfo.toX;
                        int i6 = moveInfo.toY;
                        final View view = viewHolder.itemView;
                        final int i7 = i5 - i3;
                        final int i8 = i6 - i4;
                        int i9 = oplusItemAnimator.mMaxInPageTranslation;
                        final boolean z2 = true;
                        if (i3 >= i9 && i5 < i9) {
                            view.setAlpha(f);
                            view.animate().alpha(f2);
                            z = true;
                            z2 = false;
                        } else if (i3 >= i9 || i5 < i9) {
                            if (i7 != 0) {
                                view.animate().translationX(f);
                            }
                            if (i8 != 0) {
                                view.animate().translationY(f);
                            }
                            z = false;
                            z2 = false;
                        } else {
                            view.animate().alpha(f);
                            z = false;
                        }
                        final ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                        oplusItemAnimator.mMoveAnimations.add(viewHolder);
                        viewPropertyAnimatorAnimate.setDuration(z ? oplusItemAnimator.mAlphaInDuration : z2 ? oplusItemAnimator.mAlphaOutDuration : oplusItemAnimator.getMoveDuration()).setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.base.customizer.OplusItemAnimator.7
                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationCancel(Animator animator) {
                                if (i7 != 0) {
                                    view.setTranslationX(0.0f);
                                }
                                if (i8 != 0) {
                                    view.setTranslationY(0.0f);
                                }
                                view.setAlpha(1.0f);
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationEnd(Animator animator) {
                                if (z2) {
                                    view.setAlpha(1.0f);
                                    if (i7 != 0) {
                                        view.setTranslationX(0.0f);
                                    }
                                    if (i8 != 0) {
                                        view.setTranslationY(0.0f);
                                    }
                                }
                                viewPropertyAnimatorAnimate.setListener(null);
                                OplusItemAnimator.this.dispatchAnimationFinished(viewHolder);
                                OplusItemAnimator.this.mMoveAnimations.remove(viewHolder);
                                OplusItemAnimator.this.dispatchFinishedWhenDone();
                            }

                            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                            public final void onAnimationStart(Animator animator) {
                                if (z) {
                                    if (i7 != 0) {
                                        view.setTranslationX(0.0f);
                                    }
                                    if (i8 != 0) {
                                        view.setTranslationY(0.0f);
                                    }
                                }
                            }
                        }).start();
                        f = 0.0f;
                        f2 = 1.0f;
                    }
                    this.val$moves.clear();
                    this.this$0.mMovesList.remove(this.val$moves);
                    break;
                case 1:
                    ArrayList arrayList2 = this.val$moves;
                    int size2 = arrayList2.size();
                    while (i < size2) {
                        Object obj2 = arrayList2.get(i);
                        i++;
                        final ChangeInfo changeInfo = (ChangeInfo) obj2;
                        final OplusItemAnimator oplusItemAnimator2 = this.this$0;
                        RecyclerView.ViewHolder viewHolder2 = changeInfo.oldHolder;
                        final View view2 = viewHolder2 == null ? null : viewHolder2.itemView;
                        RecyclerView.ViewHolder viewHolder3 = changeInfo.newHolder;
                        final View view3 = viewHolder3 != null ? viewHolder3.itemView : null;
                        if (view2 != null) {
                            final ViewPropertyAnimator duration = view2.animate().setDuration(oplusItemAnimator2.getChangeDuration());
                            oplusItemAnimator2.mChangeAnimations.add(changeInfo.oldHolder);
                            final int i10 = 0;
                            duration.alpha(0.0f).setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.base.customizer.OplusItemAnimator.8
                                private final void onAnimationStart$com$oplus$systemui$qs$base$customizer$OplusItemAnimator$8(Animator animator) {
                                }

                                private final void onAnimationStart$com$oplus$systemui$qs$base$customizer$OplusItemAnimator$9(Animator animator) {
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    switch (i10) {
                                        case 0:
                                            duration.setListener(null);
                                            view2.setAlpha(1.0f);
                                            view2.setTranslationX(0.0f);
                                            view2.setTranslationY(0.0f);
                                            oplusItemAnimator2.dispatchAnimationFinished(changeInfo.oldHolder);
                                            oplusItemAnimator2.mChangeAnimations.remove(changeInfo.oldHolder);
                                            oplusItemAnimator2.dispatchFinishedWhenDone();
                                            break;
                                        default:
                                            duration.setListener(null);
                                            view2.setAlpha(1.0f);
                                            view2.setTranslationX(0.0f);
                                            view2.setTranslationY(0.0f);
                                            oplusItemAnimator2.dispatchAnimationFinished(changeInfo.newHolder);
                                            oplusItemAnimator2.mChangeAnimations.remove(changeInfo.newHolder);
                                            oplusItemAnimator2.dispatchFinishedWhenDone();
                                            break;
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    int i11 = i10;
                                }
                            }).start();
                        }
                        if (view3 != null) {
                            final ViewPropertyAnimator viewPropertyAnimatorAnimate2 = view3.animate();
                            oplusItemAnimator2.mChangeAnimations.add(changeInfo.newHolder);
                            final int i11 = 1;
                            viewPropertyAnimatorAnimate2.translationX(0.0f).translationY(0.0f).setDuration(oplusItemAnimator2.getChangeDuration()).alpha(1.0f).setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.base.customizer.OplusItemAnimator.8
                                private final void onAnimationStart$com$oplus$systemui$qs$base$customizer$OplusItemAnimator$8(Animator animator) {
                                }

                                private final void onAnimationStart$com$oplus$systemui$qs$base$customizer$OplusItemAnimator$9(Animator animator) {
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationEnd(Animator animator) {
                                    switch (i11) {
                                        case 0:
                                            viewPropertyAnimatorAnimate2.setListener(null);
                                            view3.setAlpha(1.0f);
                                            view3.setTranslationX(0.0f);
                                            view3.setTranslationY(0.0f);
                                            oplusItemAnimator2.dispatchAnimationFinished(changeInfo.oldHolder);
                                            oplusItemAnimator2.mChangeAnimations.remove(changeInfo.oldHolder);
                                            oplusItemAnimator2.dispatchFinishedWhenDone();
                                            break;
                                        default:
                                            viewPropertyAnimatorAnimate2.setListener(null);
                                            view3.setAlpha(1.0f);
                                            view3.setTranslationX(0.0f);
                                            view3.setTranslationY(0.0f);
                                            oplusItemAnimator2.dispatchAnimationFinished(changeInfo.newHolder);
                                            oplusItemAnimator2.mChangeAnimations.remove(changeInfo.newHolder);
                                            oplusItemAnimator2.dispatchFinishedWhenDone();
                                            break;
                                    }
                                }

                                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                                public final void onAnimationStart(Animator animator) {
                                    int i112 = i11;
                                }
                            }).start();
                        }
                    }
                    this.val$moves.clear();
                    this.this$0.mChangesList.remove(this.val$moves);
                    break;
                default:
                    ArrayList arrayList3 = this.val$moves;
                    int size3 = arrayList3.size();
                    while (i < size3) {
                        Object obj3 = arrayList3.get(i);
                        i++;
                        RecyclerView.ViewHolder viewHolder4 = (RecyclerView.ViewHolder) obj3;
                        OplusItemAnimator oplusItemAnimator3 = this.this$0;
                        View view4 = viewHolder4.itemView;
                        ViewPropertyAnimator viewPropertyAnimatorAnimate3 = view4.animate();
                        oplusItemAnimator3.mAddAnimations.add(viewHolder4);
                        viewPropertyAnimatorAnimate3.alpha(1.0f).setDuration(250L).setInterpolator(OplusItemAnimator.ADD_REMOVE_INTERPOLATOR).setListener(new AnonymousClass4(oplusItemAnimator3, viewHolder4, view4, viewPropertyAnimatorAnimate3, 1)).start();
                    }
                    this.val$moves.clear();
                    this.this$0.mAdditionsList.remove(this.val$moves);
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.systemui.qs.base.customizer.OplusItemAnimator$4, reason: invalid class name */
    /* loaded from: classes8.dex */
    public final class AnonymousClass4 extends AnimatorListenerAdapter {
        public final /* synthetic */ int $r8$classId;
        public final /* synthetic */ OplusItemAnimator this$0;
        public final /* synthetic */ ViewPropertyAnimator val$animation;
        public final /* synthetic */ RecyclerView.ViewHolder val$holder;
        public final /* synthetic */ View val$view;

        public /* synthetic */ AnonymousClass4(OplusItemAnimator oplusItemAnimator, RecyclerView.ViewHolder viewHolder, View view, ViewPropertyAnimator viewPropertyAnimator, int i) {
            this.$r8$classId = i;
            this.this$0 = oplusItemAnimator;
            this.val$holder = viewHolder;
            this.val$view = view;
            this.val$animation = viewPropertyAnimator;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationCancel(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    OplusItemAnimator oplusItemAnimator = this.this$0;
                    View view = this.val$view;
                    ViewPropertyAnimator viewPropertyAnimator = this.val$animation;
                    RecyclerView.ViewHolder viewHolder = this.val$holder;
                    view.setAlpha(1.0f);
                    viewPropertyAnimator.setListener(null);
                    oplusItemAnimator.dispatchAnimationFinished(viewHolder);
                    oplusItemAnimator.mRemoveAnimations.remove(viewHolder);
                    oplusItemAnimator.dispatchFinishedWhenDone();
                    break;
                default:
                    OplusItemAnimator oplusItemAnimator2 = this.this$0;
                    View view2 = this.val$view;
                    ViewPropertyAnimator viewPropertyAnimator2 = this.val$animation;
                    RecyclerView.ViewHolder viewHolder2 = this.val$holder;
                    view2.setAlpha(1.0f);
                    viewPropertyAnimator2.setListener(null);
                    oplusItemAnimator2.dispatchAnimationFinished(viewHolder2);
                    oplusItemAnimator2.mAddAnimations.remove(viewHolder2);
                    oplusItemAnimator2.dispatchFinishedWhenDone();
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationEnd(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    OplusItemAnimator oplusItemAnimator = this.this$0;
                    View view = this.val$view;
                    ViewPropertyAnimator viewPropertyAnimator = this.val$animation;
                    RecyclerView.ViewHolder viewHolder = this.val$holder;
                    view.setAlpha(1.0f);
                    viewPropertyAnimator.setListener(null);
                    oplusItemAnimator.dispatchAnimationFinished(viewHolder);
                    oplusItemAnimator.mRemoveAnimations.remove(viewHolder);
                    oplusItemAnimator.dispatchFinishedWhenDone();
                    break;
                default:
                    OplusItemAnimator oplusItemAnimator2 = this.this$0;
                    View view2 = this.val$view;
                    ViewPropertyAnimator viewPropertyAnimator2 = this.val$animation;
                    RecyclerView.ViewHolder viewHolder2 = this.val$holder;
                    view2.setAlpha(1.0f);
                    viewPropertyAnimator2.setListener(null);
                    oplusItemAnimator2.dispatchAnimationFinished(viewHolder2);
                    oplusItemAnimator2.mAddAnimations.remove(viewHolder2);
                    oplusItemAnimator2.dispatchFinishedWhenDone();
                    break;
            }
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public final void onAnimationStart(Animator animator) {
            switch (this.$r8$classId) {
                case 0:
                    View view = this.val$holder.itemView;
                    if ((view instanceof FrameLayout) && (((FrameLayout) view).getChildAt(0) instanceof OplusQSTileBaseView)) {
                        OplusItemAnimator.m10402$$Nest$maddRemoveAnimation(this.this$0, ((OplusQSTileBaseView) ((FrameLayout) this.val$holder.itemView).getChildAt(0)).getIconWithBackground().getChildAt(2), 1.0f, 1.0f, 0.0f, 0.0f);
                        break;
                    }
                    break;
                default:
                    View view2 = this.val$holder.itemView;
                    if ((view2 instanceof FrameLayout) && (((FrameLayout) view2).getChildAt(0) instanceof OplusQSTileBaseView)) {
                        OplusItemAnimator.m10402$$Nest$maddRemoveAnimation(this.this$0, ((OplusQSTileBaseView) ((FrameLayout) this.val$holder.itemView).getChildAt(0)).getIconWithBackground().getChildAt(2), 0.0f, 0.0f, 1.0f, 1.0f);
                        break;
                    }
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class ChangeInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.ViewHolder newHolder;
        public RecyclerView.ViewHolder oldHolder;
        public int toX;
        public int toY;

        public final String toString() {
            StringBuilder sb = new StringBuilder("ChangeInfo{oldHolder=");
            sb.append(this.oldHolder);
            sb.append(", newHolder=");
            sb.append(this.newHolder);
            sb.append(", fromX=");
            sb.append(this.fromX);
            sb.append(", fromY=");
            sb.append(this.fromY);
            sb.append(", toX=");
            sb.append(this.toX);
            sb.append(", toY=");
            return FloatList$$ExternalSyntheticOutline0.m(sb, this.toY, '}');
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes8.dex */
    public final class MoveInfo {
        public int fromX;
        public int fromY;
        public RecyclerView.ViewHolder holder;
        public int toX;
        public int toY;
    }

    /* renamed from: -$$Nest$maddRemoveAnimation, reason: not valid java name */
    public static void m10402$$Nest$maddRemoveAnimation(OplusItemAnimator oplusItemAnimator, final View view, float f, float f2, float f3, float f4) {
        if (view == null) {
            return;
        }
        view.animate().cancel();
        view.setScaleX(f);
        view.setScaleY(f2);
        view.animate().scaleX(f3).scaleY(f4).setDuration(417L).setInterpolator(SCALE_INTERPOLATOR).setListener(new AnimatorListenerAdapter() { // from class: com.oplus.systemui.qs.base.customizer.OplusItemAnimator.5
            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                View view2 = view;
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                view2.animate().setListener(null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                View view2 = view;
                view2.setScaleX(1.0f);
                view2.setScaleY(1.0f);
                view2.animate().setListener(null);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }
        }).start();
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateAdd(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        viewHolder.itemView.setAlpha(0.0f);
        this.mPendingAdditions.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateChange(RecyclerView.ViewHolder viewHolder, RecyclerView.ViewHolder viewHolder2, int i, int i2, int i3, int i4) {
        resetAnimation(viewHolder);
        resetAnimation(viewHolder2);
        viewHolder2.itemView.setAlpha(0.0f);
        ArrayList arrayList = this.mPendingChanges;
        ChangeInfo changeInfo = new ChangeInfo();
        changeInfo.oldHolder = viewHolder;
        changeInfo.newHolder = viewHolder2;
        changeInfo.fromX = i;
        changeInfo.fromY = i2;
        changeInfo.toX = i3;
        changeInfo.toY = i4;
        arrayList.add(changeInfo);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateMove(RecyclerView.ViewHolder viewHolder, int i, int i2, int i3, int i4) {
        View view = viewHolder.itemView;
        int translationX = i + ((int) view.getTranslationX());
        int translationY = i2 + ((int) viewHolder.itemView.getTranslationY());
        resetAnimation(viewHolder);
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
        ArrayList arrayList = this.mPendingMoves;
        MoveInfo moveInfo = new MoveInfo();
        moveInfo.holder = viewHolder;
        moveInfo.fromX = translationX;
        moveInfo.fromY = translationY;
        moveInfo.toX = i3;
        moveInfo.toY = i4;
        arrayList.add(moveInfo);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.SimpleItemAnimator
    public final boolean animateRemove(RecyclerView.ViewHolder viewHolder) {
        resetAnimation(viewHolder);
        this.mPendingRemovals.add(viewHolder);
        return true;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean canReuseUpdatedViewHolder(RecyclerView.ViewHolder viewHolder, List list) {
        return !list.isEmpty() || super.canReuseUpdatedViewHolder(viewHolder, list);
    }

    public final void cancelAll(List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ((RecyclerView.ViewHolder) list.get(size)).itemView.animate().cancel();
        }
    }

    public final void dispatchFinishedWhenDone() {
        if (isRunning()) {
            return;
        }
        dispatchAnimationsFinished();
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimation(RecyclerView.ViewHolder viewHolder) {
        View view = viewHolder.itemView;
        view.animate().cancel();
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            if (((MoveInfo) this.mPendingMoves.get(size)).holder == viewHolder) {
                view.setTranslationY(0.0f);
                view.setTranslationX(0.0f);
                dispatchAnimationFinished(viewHolder);
                this.mPendingMoves.remove(size);
            }
        }
        endChangeAnimation(viewHolder, this.mPendingChanges);
        if (this.mPendingRemovals.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
        }
        if (this.mPendingAdditions.remove(viewHolder)) {
            view.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
        }
        for (int size2 = this.mChangesList.size() - 1; size2 >= 0; size2--) {
            ArrayList arrayList = (ArrayList) this.mChangesList.get(size2);
            endChangeAnimation(viewHolder, arrayList);
            if (arrayList.isEmpty()) {
                this.mChangesList.remove(size2);
            }
        }
        for (int size3 = this.mMovesList.size() - 1; size3 >= 0; size3--) {
            ArrayList arrayList2 = (ArrayList) this.mMovesList.get(size3);
            int size4 = arrayList2.size() - 1;
            while (true) {
                if (size4 < 0) {
                    break;
                }
                if (((MoveInfo) arrayList2.get(size4)).holder == viewHolder) {
                    view.setTranslationY(0.0f);
                    view.setTranslationX(0.0f);
                    dispatchAnimationFinished(viewHolder);
                    arrayList2.remove(size4);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(size3);
                    }
                } else {
                    size4--;
                }
            }
        }
        for (int size5 = this.mAdditionsList.size() - 1; size5 >= 0; size5--) {
            ArrayList arrayList3 = (ArrayList) this.mAdditionsList.get(size5);
            if (arrayList3.remove(viewHolder)) {
                view.setAlpha(1.0f);
                dispatchAnimationFinished(viewHolder);
                if (arrayList3.isEmpty()) {
                    this.mAdditionsList.remove(size5);
                }
            }
        }
        this.mRemoveAnimations.remove(viewHolder);
        this.mAddAnimations.remove(viewHolder);
        this.mChangeAnimations.remove(viewHolder);
        this.mMoveAnimations.remove(viewHolder);
        dispatchFinishedWhenDone();
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void endAnimations() {
        ArrayList arrayList;
        int size = this.mPendingMoves.size();
        while (true) {
            size--;
            if (size < 0) {
                break;
            }
            MoveInfo moveInfo = (MoveInfo) this.mPendingMoves.get(size);
            View view = moveInfo.holder.itemView;
            view.setTranslationY(0.0f);
            view.setTranslationX(0.0f);
            dispatchAnimationFinished(moveInfo.holder);
            this.mPendingMoves.remove(size);
        }
        for (int size2 = this.mPendingRemovals.size() - 1; size2 >= 0; size2--) {
            dispatchAnimationFinished((RecyclerView.ViewHolder) this.mPendingRemovals.get(size2));
            this.mPendingRemovals.remove(size2);
        }
        int size3 = this.mPendingAdditions.size();
        while (true) {
            size3--;
            if (size3 < 0) {
                break;
            }
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) this.mPendingAdditions.get(size3);
            viewHolder.itemView.setAlpha(1.0f);
            dispatchAnimationFinished(viewHolder);
            this.mPendingAdditions.remove(size3);
        }
        int size4 = this.mPendingChanges.size();
        while (true) {
            size4--;
            arrayList = this.mPendingChanges;
            if (size4 < 0) {
                break;
            }
            ChangeInfo changeInfo = (ChangeInfo) arrayList.get(size4);
            RecyclerView.ViewHolder viewHolder2 = changeInfo.oldHolder;
            if (viewHolder2 != null) {
                endChangeAnimationIfNecessary(changeInfo, viewHolder2);
            }
            RecyclerView.ViewHolder viewHolder3 = changeInfo.newHolder;
            if (viewHolder3 != null) {
                endChangeAnimationIfNecessary(changeInfo, viewHolder3);
            }
        }
        arrayList.clear();
        if (isRunning()) {
            for (int size5 = this.mMovesList.size() - 1; size5 >= 0; size5--) {
                ArrayList arrayList2 = (ArrayList) this.mMovesList.get(size5);
                for (int size6 = arrayList2.size() - 1; size6 >= 0; size6--) {
                    MoveInfo moveInfo2 = (MoveInfo) arrayList2.get(size6);
                    View view2 = moveInfo2.holder.itemView;
                    view2.setTranslationY(0.0f);
                    view2.setTranslationX(0.0f);
                    dispatchAnimationFinished(moveInfo2.holder);
                    arrayList2.remove(size6);
                    if (arrayList2.isEmpty()) {
                        this.mMovesList.remove(arrayList2);
                    }
                }
            }
            for (int size7 = this.mAdditionsList.size() - 1; size7 >= 0; size7--) {
                ArrayList arrayList3 = (ArrayList) this.mAdditionsList.get(size7);
                for (int size8 = arrayList3.size() - 1; size8 >= 0; size8--) {
                    RecyclerView.ViewHolder viewHolder4 = (RecyclerView.ViewHolder) arrayList3.get(size8);
                    viewHolder4.itemView.setAlpha(1.0f);
                    dispatchAnimationFinished(viewHolder4);
                    arrayList3.remove(size8);
                    if (arrayList3.isEmpty()) {
                        this.mAdditionsList.remove(arrayList3);
                    }
                }
            }
            for (int size9 = this.mChangesList.size() - 1; size9 >= 0; size9--) {
                ArrayList arrayList4 = (ArrayList) this.mChangesList.get(size9);
                for (int size10 = arrayList4.size() - 1; size10 >= 0; size10--) {
                    ChangeInfo changeInfo2 = (ChangeInfo) arrayList4.get(size10);
                    RecyclerView.ViewHolder viewHolder5 = changeInfo2.oldHolder;
                    if (viewHolder5 != null) {
                        endChangeAnimationIfNecessary(changeInfo2, viewHolder5);
                    }
                    RecyclerView.ViewHolder viewHolder6 = changeInfo2.newHolder;
                    if (viewHolder6 != null) {
                        endChangeAnimationIfNecessary(changeInfo2, viewHolder6);
                    }
                    if (arrayList4.isEmpty()) {
                        this.mChangesList.remove(arrayList4);
                    }
                }
            }
            cancelAll(this.mRemoveAnimations);
            cancelAll(this.mMoveAnimations);
            cancelAll(this.mAddAnimations);
            cancelAll(this.mChangeAnimations);
            dispatchAnimationsFinished();
        }
    }

    public final void endChangeAnimation(RecyclerView.ViewHolder viewHolder, List list) {
        for (int size = list.size() - 1; size >= 0; size--) {
            ChangeInfo changeInfo = (ChangeInfo) list.get(size);
            if (endChangeAnimationIfNecessary(changeInfo, viewHolder) && changeInfo.oldHolder == null && changeInfo.newHolder == null) {
                list.remove(changeInfo);
            }
        }
    }

    public final boolean endChangeAnimationIfNecessary(ChangeInfo changeInfo, RecyclerView.ViewHolder viewHolder) {
        if (changeInfo.newHolder == viewHolder) {
            changeInfo.newHolder = null;
        } else {
            if (changeInfo.oldHolder != viewHolder) {
                return false;
            }
            changeInfo.oldHolder = null;
        }
        viewHolder.itemView.setAlpha(1.0f);
        viewHolder.itemView.setTranslationX(0.0f);
        viewHolder.itemView.setTranslationY(0.0f);
        dispatchAnimationFinished(viewHolder);
        return true;
    }

    public long getAlphaInDuration() {
        return this.mAlphaInDuration;
    }

    public long getAlphaOutDuration() {
        return this.mAlphaOutDuration;
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final boolean isRunning() {
        return (this.mPendingAdditions.isEmpty() && this.mPendingChanges.isEmpty() && this.mPendingMoves.isEmpty() && this.mPendingRemovals.isEmpty() && this.mMoveAnimations.isEmpty() && this.mRemoveAnimations.isEmpty() && this.mAddAnimations.isEmpty() && this.mChangeAnimations.isEmpty() && this.mMovesList.isEmpty() && this.mAdditionsList.isEmpty() && this.mChangesList.isEmpty()) ? false : true;
    }

    public final void resetAnimation(RecyclerView.ViewHolder viewHolder) {
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        viewHolder.itemView.animate().setInterpolator(sDefaultInterpolator);
        endAnimation(viewHolder);
    }

    @Override // androidx.recyclerview.widget.DefaultItemAnimator, androidx.recyclerview.widget.RecyclerView.ItemAnimator
    public final void runPendingAnimations() {
        boolean zIsEmpty = this.mPendingRemovals.isEmpty();
        boolean zIsEmpty2 = this.mPendingMoves.isEmpty();
        boolean zIsEmpty3 = this.mPendingChanges.isEmpty();
        boolean zIsEmpty4 = this.mPendingAdditions.isEmpty();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty4 && zIsEmpty3) {
            return;
        }
        ArrayList arrayList = this.mPendingRemovals;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            RecyclerView.ViewHolder viewHolder = (RecyclerView.ViewHolder) obj;
            View view = viewHolder.itemView;
            ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
            this.mRemoveAnimations.add(viewHolder);
            OplusItemAnimator oplusItemAnimator = this;
            viewPropertyAnimatorAnimate.setDuration(250L).setInterpolator(ADD_REMOVE_INTERPOLATOR).alpha(0.0f).setListener(new AnonymousClass4(oplusItemAnimator, viewHolder, view, viewPropertyAnimatorAnimate, 0)).start();
            this = oplusItemAnimator;
        }
        OplusItemAnimator oplusItemAnimator2 = this;
        oplusItemAnimator2.mPendingRemovals.clear();
        if (!zIsEmpty2) {
            ArrayList arrayList2 = new ArrayList();
            arrayList2.addAll(oplusItemAnimator2.mPendingMoves);
            oplusItemAnimator2.mMovesList.add(arrayList2);
            oplusItemAnimator2.mPendingMoves.clear();
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(i);
            anonymousClass1.this$0 = oplusItemAnimator2;
            anonymousClass1.val$moves = arrayList2;
            VarHandle.storeStoreFence();
            if (zIsEmpty) {
                anonymousClass1.run();
            } else {
                View view2 = ((MoveInfo) arrayList2.get(0)).holder.itemView;
                long removeDuration = oplusItemAnimator2.getRemoveDuration();
                WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                view2.postOnAnimationDelayed(anonymousClass1, removeDuration);
            }
        }
        if (!zIsEmpty3) {
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(oplusItemAnimator2.mPendingChanges);
            oplusItemAnimator2.mChangesList.add(arrayList3);
            oplusItemAnimator2.mPendingChanges.clear();
            AnonymousClass1 anonymousClass12 = new AnonymousClass1(1);
            anonymousClass12.this$0 = oplusItemAnimator2;
            anonymousClass12.val$moves = arrayList3;
            VarHandle.storeStoreFence();
            if (zIsEmpty) {
                anonymousClass12.run();
            } else {
                View view3 = ((ChangeInfo) arrayList3.get(0)).oldHolder.itemView;
                long removeDuration2 = oplusItemAnimator2.getRemoveDuration();
                WeakHashMap weakHashMap2 = ViewCompat.sViewPropertyAnimatorMap;
                view3.postOnAnimationDelayed(anonymousClass12, removeDuration2);
            }
        }
        if (zIsEmpty4) {
            return;
        }
        ArrayList arrayList4 = new ArrayList();
        arrayList4.addAll(oplusItemAnimator2.mPendingAdditions);
        oplusItemAnimator2.mAdditionsList.add(arrayList4);
        oplusItemAnimator2.mPendingAdditions.clear();
        AnonymousClass1 anonymousClass13 = new AnonymousClass1(2);
        anonymousClass13.this$0 = oplusItemAnimator2;
        anonymousClass13.val$moves = arrayList4;
        VarHandle.storeStoreFence();
        if (zIsEmpty && zIsEmpty2 && zIsEmpty3) {
            anonymousClass13.run();
            return;
        }
        long jMax = Math.max(!zIsEmpty2 ? oplusItemAnimator2.getMoveDuration() : 0L, zIsEmpty3 ? 0L : oplusItemAnimator2.getChangeDuration()) + (!zIsEmpty ? oplusItemAnimator2.getRemoveDuration() : 0L);
        View view4 = ((RecyclerView.ViewHolder) arrayList4.get(0)).itemView;
        WeakHashMap weakHashMap3 = ViewCompat.sViewPropertyAnimatorMap;
        view4.postOnAnimationDelayed(anonymousClass13, jMax);
    }

    public void setAlphaInDuration(long j) {
        this.mAlphaInDuration = j;
    }

    public void setAlphaOutDuration(long j) {
        this.mAlphaOutDuration = j;
    }

    public void setMaxInPageTranslation(int i) {
        this.mMaxInPageTranslation = i;
    }
}
