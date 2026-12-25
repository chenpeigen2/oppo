package com.android.systemui.statusbar.notification;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlin.jvm.internal.markers.KMutableSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ViewGroupFadeHelper {
    public static final Companion Companion = new Companion();
    private static final Function1 visibilityIncluder = new ViewGroupFadeHelper$$ExternalSyntheticLambda0();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public final void fadeOutAllChildrenExcept(ViewGroup viewGroup, View view, long j, final Runnable runnable) {
            Function1 function1 = ViewGroupFadeHelper.visibilityIncluder;
            LinkedHashSet<View> linkedHashSet = new LinkedHashSet();
            ViewParent parent = view.getParent();
            View view2 = view;
            while (true) {
                ViewGroup viewGroup2 = (ViewGroup) parent;
                View view3 = view2;
                ViewGroup viewGroup3 = viewGroup2;
                if (viewGroup3 == null) {
                    break;
                }
                int childCount = viewGroup3.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup3.getChildAt(i);
                    childAt.getClass();
                    if (((Boolean) function1.invoke(childAt)).booleanValue() && !view3.equals(childAt)) {
                        linkedHashSet.add(childAt);
                    }
                }
                if (viewGroup3.equals(viewGroup)) {
                    break;
                }
                parent = viewGroup3.getParent();
                view2 = viewGroup3;
            }
            for (View view4 : linkedHashSet) {
                if (view4.getHasOverlappingRendering() && view4.getLayerType() == 0) {
                    view4.setLayerType(2, null);
                    view4.setTag(R.id.view_group_fade_helper_hardware_layer, Boolean.TRUE);
                }
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.setDuration(j);
            valueAnimatorOfFloat.setInterpolator(Interpolators.ALPHA_OUT);
            ViewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1 viewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1 = new ViewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1();
            viewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1.$root = viewGroup;
            viewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1.$viewsToFadeOut = linkedHashSet;
            VarHandle.storeStoreFence();
            valueAnimatorOfFloat.addUpdateListener(viewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$1);
            valueAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.statusbar.notification.ViewGroupFadeHelper$Companion$fadeOutAllChildrenExcept$animator$1$2
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }
            });
            valueAnimatorOfFloat.start();
            viewGroup.setTag(R.id.view_group_fade_helper_modified_views, linkedHashSet);
            viewGroup.setTag(R.id.view_group_fade_helper_animator, valueAnimatorOfFloat);
        }

        public final void reset(ViewGroup viewGroup) {
            Object tag = viewGroup.getTag(R.id.view_group_fade_helper_modified_views);
            if ((tag instanceof KMappedMarker) && !(tag instanceof KMutableSet)) {
                TypeIntrinsics.throwCce(tag, "kotlin.collections.MutableSet");
                throw null;
            }
            try {
                Set<View> set = (Set) tag;
                Animator animator = (Animator) viewGroup.getTag(R.id.view_group_fade_helper_animator);
                if (set == null || animator == null) {
                    return;
                }
                animator.cancel();
                Float f = (Float) viewGroup.getTag(R.id.view_group_fade_helper_previous_value_tag);
                for (View view : set) {
                    Float f2 = (Float) view.getTag(R.id.view_group_fade_helper_restore_tag);
                    if (f2 != null) {
                        if (Intrinsics.areEqual(f, view.getAlpha())) {
                            view.setAlpha(f2.floatValue());
                        }
                        if (Intrinsics.areEqual((Boolean) view.getTag(R.id.view_group_fade_helper_hardware_layer), Boolean.TRUE)) {
                            view.setLayerType(0, null);
                            view.setTag(R.id.view_group_fade_helper_hardware_layer, null);
                        }
                        view.setTag(R.id.view_group_fade_helper_restore_tag, null);
                    }
                }
                viewGroup.setTag(R.id.view_group_fade_helper_modified_views, null);
                viewGroup.setTag(R.id.view_group_fade_helper_previous_value_tag, null);
                viewGroup.setTag(R.id.view_group_fade_helper_animator, null);
            } catch (ClassCastException e) {
                Intrinsics.sanitizeStackTrace(TypeIntrinsics.class.getName(), e);
                throw e;
            }
        }
    }

    public static final void fadeOutAllChildrenExcept(ViewGroup viewGroup, View view, long j, Runnable runnable) {
        Companion.fadeOutAllChildrenExcept(viewGroup, view, j, runnable);
    }

    public static final void reset(ViewGroup viewGroup) {
        Companion.reset(viewGroup);
    }
}
