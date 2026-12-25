package com.android.systemui.animation;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.util.IntProperty;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import androidx.car.app.model.TimerSpan$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import com.android.app.animation.Interpolators;
import com.android.systemui.R;
import com.android.systemui.animation.ViewHierarchyAnimator;
import java.lang.invoke.VarHandle;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ViewHierarchyAnimator {
    private static final Map<Bound, IntProperty<View>> PROPERTIES;
    public static final Companion Companion = new Companion();
    public static final Interpolator DEFAULT_INTERPOLATOR = Interpolators.STANDARD;
    public static final Interpolator DEFAULT_ADDITION_INTERPOLATOR = Interpolators.STANDARD_DECELERATE;
    public static final Interpolator DEFAULT_REMOVAL_INTERPOLATOR = Interpolators.STANDARD_ACCELERATE;
    public static final Interpolator DEFAULT_FADE_IN_INTERPOLATOR = Interpolators.ALPHA_IN;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    abstract class Bound {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Bound[] $VALUES;
        public static final BOTTOM BOTTOM;
        public static final LEFT LEFT;
        public static final RIGHT RIGHT;
        public static final TOP TOP;
        private final String label;
        private final int overrideTag;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class BOTTOM extends Bound {
            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public int getValue(View view) {
                return view.getBottom();
            }

            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public void setValue(View view, int i) {
                view.setBottom(i);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class LEFT extends Bound {
            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public int getValue(View view) {
                return view.getLeft();
            }

            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public void setValue(View view, int i) {
                view.setLeft(i);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class RIGHT extends Bound {
            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public int getValue(View view) {
                return view.getRight();
            }

            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public void setValue(View view, int i) {
                view.setRight(i);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        final class TOP extends Bound {
            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public int getValue(View view) {
                return view.getTop();
            }

            @Override // com.android.systemui.animation.ViewHierarchyAnimator.Bound
            public void setValue(View view, int i) {
                view.setTop(i);
            }
        }

        static {
            LEFT left = new LEFT("LEFT", 0, "left", R.id.tag_override_left);
            LEFT = left;
            TOP top = new TOP("TOP", 1, "top", R.id.tag_override_top);
            TOP = top;
            RIGHT right = new RIGHT("RIGHT", 2, "right", R.id.tag_override_right);
            RIGHT = right;
            BOTTOM bottom = new BOTTOM("BOTTOM", 3, "bottom", R.id.tag_override_bottom);
            BOTTOM = bottom;
            Bound[] boundArr = {left, top, right, bottom};
            $VALUES = boundArr;
            $ENTRIES = EnumEntriesKt.enumEntries(boundArr);
        }

        public Bound(String str, int i, String str2, int i2) {
            this.label = str2;
            this.overrideTag = i2;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Bound valueOf(String str) {
            return (Bound) Enum.valueOf(Bound.class, str);
        }

        public static Bound[] values() {
            return (Bound[]) $VALUES.clone();
        }

        public final String getLabel() {
            return this.label;
        }

        public final int getOverrideTag() {
            return this.overrideTag;
        }

        public abstract int getValue(View view);

        public abstract void setValue(View view, int i);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DimenHolder {
        public final int bottom;
        public final int left;
        public final int right;
        public final int top;

        public DimenHolder(int i, int i2, int i3, int i4) {
            this.left = i;
            this.top = i2;
            this.right = i3;
            this.bottom = i4;
        }

        public final DimenHolder copy(int i, int i2, int i3, int i4) {
            return new DimenHolder(i, i2, i3, i4);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DimenHolder)) {
                return false;
            }
            DimenHolder dimenHolder = (DimenHolder) obj;
            return this.left == dimenHolder.left && this.top == dimenHolder.top && this.right == dimenHolder.right && this.bottom == dimenHolder.bottom;
        }

        public final int getBottom() {
            return this.bottom;
        }

        public final int getLeft() {
            return this.left;
        }

        public final int getRight() {
            return this.right;
        }

        public final int getTop() {
            return this.top;
        }

        public final int hashCode() {
            return Integer.hashCode(this.bottom) + MonoSpline$$ExternalSyntheticOutline0.m(this.right, MonoSpline$$ExternalSyntheticOutline0.m(this.top, Integer.hashCode(this.left) * 31, 31), 31);
        }

        public String toString() {
            return TimerSpan$$ExternalSyntheticOutline0.m(this.right, this.bottom, ", bottom=", ")", FloatList$$ExternalSyntheticOutline0.m("DimenHolder(left=", this.left, this.top, ", top=", ", right="));
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Hotspot {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Hotspot[] $VALUES;
        public static final Hotspot CENTER;
        public static final Hotspot TOP;

        static {
            Hotspot hotspot = new Hotspot("CENTER", 0);
            CENTER = hotspot;
            Hotspot hotspot2 = new Hotspot("LEFT", 1);
            Hotspot hotspot3 = new Hotspot("TOP_LEFT", 2);
            Hotspot hotspot4 = new Hotspot("TOP", 3);
            TOP = hotspot4;
            Hotspot[] hotspotArr = {hotspot, hotspot2, hotspot3, hotspot4, new Hotspot("TOP_RIGHT", 4), new Hotspot("RIGHT", 5), new Hotspot("BOTTOM_RIGHT", 6), new Hotspot("BOTTOM", 7), new Hotspot("BOTTOM_LEFT", 8)};
            $VALUES = hotspotArr;
            $ENTRIES = EnumEntriesKt.enumEntries(hotspotArr);
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Hotspot valueOf(String str) {
            return (Hotspot) Enum.valueOf(Hotspot.class, str);
        }

        public static Hotspot[] values() {
            return (Hotspot[]) $VALUES.clone();
        }
    }

    static {
        final Bound.LEFT left = Bound.LEFT;
        final String label = left.getLabel();
        Pair pair = TuplesKt.to(left, new IntProperty(label) { // from class: com.android.systemui.animation.ViewHierarchyAnimator$Companion$createViewProperty$1
            @Override // android.util.Property
            public final Integer get(Object obj) {
                View view = (View) obj;
                Integer numAccess$getBound = ViewHierarchyAnimator.Companion.access$getBound(ViewHierarchyAnimator.Companion, view, left);
                return Integer.valueOf(numAccess$getBound != null ? numAccess$getBound.intValue() : left.getValue(view));
            }

            @Override // android.util.IntProperty
            public final void setValue(Object obj, int i) {
                ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
                ViewHierarchyAnimator.Bound bound = left;
                companion.getClass();
                ViewHierarchyAnimator.Companion.setBound((View) obj, bound, i);
            }
        });
        final Bound.TOP top = Bound.TOP;
        final String label2 = top.getLabel();
        Pair pair2 = TuplesKt.to(top, new IntProperty(label2) { // from class: com.android.systemui.animation.ViewHierarchyAnimator$Companion$createViewProperty$1
            @Override // android.util.Property
            public final Integer get(Object obj) {
                View view = (View) obj;
                Integer numAccess$getBound = ViewHierarchyAnimator.Companion.access$getBound(ViewHierarchyAnimator.Companion, view, top);
                return Integer.valueOf(numAccess$getBound != null ? numAccess$getBound.intValue() : top.getValue(view));
            }

            @Override // android.util.IntProperty
            public final void setValue(Object obj, int i) {
                ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
                ViewHierarchyAnimator.Bound bound = top;
                companion.getClass();
                ViewHierarchyAnimator.Companion.setBound((View) obj, bound, i);
            }
        });
        final Bound.RIGHT right = Bound.RIGHT;
        final String label3 = right.getLabel();
        Pair pair3 = TuplesKt.to(right, new IntProperty(label3) { // from class: com.android.systemui.animation.ViewHierarchyAnimator$Companion$createViewProperty$1
            @Override // android.util.Property
            public final Integer get(Object obj) {
                View view = (View) obj;
                Integer numAccess$getBound = ViewHierarchyAnimator.Companion.access$getBound(ViewHierarchyAnimator.Companion, view, right);
                return Integer.valueOf(numAccess$getBound != null ? numAccess$getBound.intValue() : right.getValue(view));
            }

            @Override // android.util.IntProperty
            public final void setValue(Object obj, int i) {
                ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
                ViewHierarchyAnimator.Bound bound = right;
                companion.getClass();
                ViewHierarchyAnimator.Companion.setBound((View) obj, bound, i);
            }
        });
        final Bound.BOTTOM bottom = Bound.BOTTOM;
        final String label4 = bottom.getLabel();
        PROPERTIES = MapsKt__MapsKt.mapOf(pair, pair2, pair3, TuplesKt.to(bottom, new IntProperty(label4) { // from class: com.android.systemui.animation.ViewHierarchyAnimator$Companion$createViewProperty$1
            @Override // android.util.Property
            public final Integer get(Object obj) {
                View view = (View) obj;
                Integer numAccess$getBound = ViewHierarchyAnimator.Companion.access$getBound(ViewHierarchyAnimator.Companion, view, bottom);
                return Integer.valueOf(numAccess$getBound != null ? numAccess$getBound.intValue() : bottom.getValue(view));
            }

            @Override // android.util.IntProperty
            public final void setValue(Object obj, int i) {
                ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
                ViewHierarchyAnimator.Bound bound = bottom;
                companion.getClass();
                ViewHierarchyAnimator.Companion.setBound((View) obj, bound, i);
            }
        }));
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public static final Integer access$getBound(Companion companion, View view, Bound bound) {
            companion.getClass();
            Object tag = view.getTag(bound.getOverrideTag());
            if (tag instanceof Integer) {
                return (Integer) tag;
            }
            return null;
        }

        public static void addListener(View view, ViewHierarchyAnimator$Companion$createListener$1 viewHierarchyAnimator$Companion$createListener$1, boolean z, boolean z2, Set set) {
            if (set.contains(view)) {
                return;
            }
            Object tag = view.getTag(R.id.tag_layout_listener);
            if (tag != null && (tag instanceof View.OnLayoutChangeListener)) {
                view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) tag);
            }
            view.addOnLayoutChangeListener(viewHierarchyAnimator$Companion$createListener$1);
            view.setTag(R.id.tag_layout_listener, viewHierarchyAnimator$Companion$createListener$1);
            if (z2 && (view instanceof ViewGroup) && z) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    addListener(viewGroup.getChildAt(i), viewHierarchyAnimator$Companion$createListener$1, true, z2, set);
                }
            }
        }

        public static /* synthetic */ void addListener$default(View view, ViewHierarchyAnimator$Companion$createListener$1 viewHierarchyAnimator$Companion$createListener$1, boolean z) {
            addListener(view, viewHierarchyAnimator$Companion$createListener$1, z, true, SetsKt__SetsKt.emptySet());
        }

        public static boolean animate(View view, Interpolator interpolator, long j, boolean z, boolean z2, Set set) {
            if (!occupiesSpace(view.getVisibility(), view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return false;
            }
            ViewHierarchyAnimator$Companion$createListener$1 viewHierarchyAnimator$Companion$createListener$1 = new ViewHierarchyAnimator$Companion$createListener$1();
            viewHierarchyAnimator$Companion$createListener$1.$origin = null;
            viewHierarchyAnimator$Companion$createListener$1.$ignorePreviousValues = false;
            viewHierarchyAnimator$Companion$createListener$1.$interpolator = interpolator;
            viewHierarchyAnimator$Companion$createListener$1.$duration = j;
            viewHierarchyAnimator$Companion$createListener$1.$ephemeral = z;
            viewHierarchyAnimator$Companion$createListener$1.$onAnimationEnd = null;
            VarHandle.storeStoreFence();
            addListener(view, viewHierarchyAnimator$Companion$createListener$1, true, z2, set);
            return true;
        }

        public static /* synthetic */ boolean animate$default(Companion companion, View view, Interpolator interpolator, long j, boolean z, int i) {
            if ((i & 2) != 0) {
                interpolator = ViewHierarchyAnimator.DEFAULT_INTERPOLATOR;
            }
            Interpolator interpolator2 = interpolator;
            if ((i & 4) != 0) {
                j = 500;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.animate(view, interpolator2, j2, z, SetsKt__SetsKt.emptySet());
        }

        public static /* synthetic */ boolean animateAddition$default(Companion companion, View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z, boolean z2, Interpolator interpolator2, Runnable runnable, int i) {
            if ((i & 2) != 0) {
                hotspot = Hotspot.CENTER;
            }
            Hotspot hotspot2 = hotspot;
            if ((i & 4) != 0) {
                interpolator = ViewHierarchyAnimator.DEFAULT_ADDITION_INTERPOLATOR;
            }
            return companion.animateAddition(view, hotspot2, interpolator, (i & 8) != 0 ? 500L : j, (i & 16) != 0 ? false : z, (i & 32) != 0 ? false : z2, (i & 64) != 0 ? ViewHierarchyAnimator.DEFAULT_FADE_IN_INTERPOLATOR : interpolator2, (i & 128) != 0 ? null : runnable);
        }

        public static /* synthetic */ boolean animateNextUpdate$default(Companion companion, View view, Interpolator interpolator, long j, boolean z, int i) {
            if ((i & 2) != 0) {
                interpolator = ViewHierarchyAnimator.DEFAULT_INTERPOLATOR;
            }
            Interpolator interpolator2 = interpolator;
            if ((i & 4) != 0) {
                j = 500;
            }
            long j2 = j;
            if ((i & 8) != 0) {
                z = true;
            }
            return companion.animateNextUpdate(view, interpolator2, j2, z, SetsKt__SetsKt.emptySet());
        }

        public static /* synthetic */ boolean animateRemoval$default(Companion companion, View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z, int i) {
            if ((i & 2) != 0) {
                hotspot = Hotspot.CENTER;
            }
            Hotspot hotspot2 = hotspot;
            if ((i & 4) != 0) {
                interpolator = ViewHierarchyAnimator.DEFAULT_REMOVAL_INTERPOLATOR;
            }
            Interpolator interpolator2 = interpolator;
            if ((i & 8) != 0) {
                j = 500;
            }
            long j2 = j;
            if ((i & 16) != 0) {
                z = false;
            }
            return companion.animateRemoval(view, hotspot2, interpolator2, j2, z, null);
        }

        public static void createAndStartFadeInAnimator(final View view, long j, long j2, Interpolator interpolator) {
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f);
            objectAnimatorOfFloat.setStartDelay(j2);
            objectAnimatorOfFloat.setDuration(j);
            objectAnimatorOfFloat.setInterpolator(interpolator);
            objectAnimatorOfFloat.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.ViewHierarchyAnimator$Companion$createAndStartFadeInAnimator$1
                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    view.setTag(R.id.tag_alpha_animator, null);
                }
            });
            Object tag = view.getTag(R.id.tag_alpha_animator);
            ObjectAnimator objectAnimator = tag instanceof ObjectAnimator ? (ObjectAnimator) tag : null;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            view.setTag(R.id.tag_alpha_animator, objectAnimatorOfFloat);
            objectAnimatorOfFloat.start();
        }

        public static boolean occupiesSpace(int i, int i2, int i3, int i4, int i5) {
            return (i == 8 || i2 == i4 || i3 == i5) ? false : true;
        }

        public static void recursivelyRemoveListener(View view) {
            Object tag = view.getTag(R.id.tag_layout_listener);
            if (tag != null && (tag instanceof View.OnLayoutChangeListener)) {
                view.setTag(R.id.tag_layout_listener, null);
                view.removeOnLayoutChangeListener((View.OnLayoutChangeListener) tag);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    recursivelyRemoveListener(viewGroup.getChildAt(i));
                }
            }
        }

        public static void setBound(View view, Bound bound, int i) {
            view.setTag(bound.getOverrideTag(), Integer.valueOf(i));
            bound.setValue(view, i);
        }

        public static void startAnimation(final View view, final Set set, Map map, Map map2, Interpolator interpolator, long j, final boolean z, final Runnable runnable) {
            List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                Bound bound = (Bound) it.next();
                listCreateListBuilder.add(PropertyValuesHolder.ofInt((Property<?, Integer>) ViewHierarchyAnimator.PROPERTIES.get(bound), ((Number) MapsKt__MapsKt.getValue(map, bound)).intValue(), ((Number) MapsKt__MapsKt.getValue(map2, bound)).intValue()));
            }
            PropertyValuesHolder[] propertyValuesHolderArr = (PropertyValuesHolder[]) CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder).toArray(new PropertyValuesHolder[0]);
            Object tag = view.getTag(R.id.tag_animator);
            ObjectAnimator objectAnimator = tag instanceof ObjectAnimator ? (ObjectAnimator) tag : null;
            if (objectAnimator != null) {
                objectAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(view, (PropertyValuesHolder[]) Arrays.copyOf(propertyValuesHolderArr, propertyValuesHolderArr.length));
            objectAnimatorOfPropertyValuesHolder.setInterpolator(interpolator);
            objectAnimatorOfPropertyValuesHolder.setDuration(j);
            objectAnimatorOfPropertyValuesHolder.addListener(new AnimatorListenerAdapter() { // from class: com.android.systemui.animation.ViewHierarchyAnimator$Companion$startAnimation$1
                public boolean cancelled;

                public final boolean getCancelled() {
                    return this.cancelled;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animator) {
                    this.cancelled = true;
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    view.setTag(R.id.tag_animator, null);
                    Set set2 = set;
                    View view2 = view;
                    Iterator it2 = set2.iterator();
                    while (it2.hasNext()) {
                        view2.setTag(((ViewHierarchyAnimator.Bound) it2.next()).getOverrideTag(), null);
                    }
                    if (z && !this.cancelled) {
                        ViewHierarchyAnimator.Companion companion = ViewHierarchyAnimator.Companion;
                        View view3 = view;
                        companion.getClass();
                        ViewHierarchyAnimator.Companion.recursivelyRemoveListener(view3);
                    }
                    Runnable runnable2 = runnable;
                    if (runnable2 != null) {
                        runnable2.run();
                    }
                }

                public final void setCancelled(boolean z2) {
                    this.cancelled = z2;
                }
            });
            Iterator it2 = set.iterator();
            while (it2.hasNext()) {
                Bound bound2 = (Bound) it2.next();
                Companion companion = ViewHierarchyAnimator.Companion;
                int iIntValue = ((Number) MapsKt__MapsKt.getValue(map, bound2)).intValue();
                companion.getClass();
                setBound(view, bound2, iIntValue);
            }
            view.setTag(R.id.tag_animator, objectAnimatorOfPropertyValuesHolder);
            objectAnimatorOfPropertyValuesHolder.start();
        }

        public final boolean animateAddition(View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z, boolean z2, Interpolator interpolator2, Runnable runnable) {
            if (occupiesSpace(view.getVisibility(), view.getLeft(), view.getTop(), view.getRight(), view.getBottom())) {
                return false;
            }
            ViewHierarchyAnimator$Companion$createListener$1 viewHierarchyAnimator$Companion$createListener$1 = new ViewHierarchyAnimator$Companion$createListener$1();
            viewHierarchyAnimator$Companion$createListener$1.$origin = hotspot;
            viewHierarchyAnimator$Companion$createListener$1.$ignorePreviousValues = !z;
            viewHierarchyAnimator$Companion$createListener$1.$interpolator = interpolator;
            viewHierarchyAnimator$Companion$createListener$1.$duration = j;
            viewHierarchyAnimator$Companion$createListener$1.$ephemeral = true;
            viewHierarchyAnimator$Companion$createListener$1.$onAnimationEnd = runnable;
            VarHandle.storeStoreFence();
            addListener$default(view, viewHierarchyAnimator$Companion$createListener$1, true);
            if (z2) {
                if (!(view instanceof ViewGroup)) {
                    createAndStartFadeInAnimator(view, j / 2, 0L, interpolator2);
                    return true;
                }
                long j2 = j / 6;
                createAndStartFadeInAnimator(view, j2, 0L, interpolator2);
                long j3 = j / 3;
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    childAt.getClass();
                    long j4 = j2;
                    createAndStartFadeInAnimator(childAt, j3, j4, interpolator2);
                    j2 = j4;
                }
            }
            return true;
        }

        public final boolean animateNextUpdate(View view) {
            return animateNextUpdate$default(this, view, null, 0L, false, 30);
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        /* JADX WARN: Removed duplicated region for block: B:103:0x03da A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:108:0x046a A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:74:0x03df  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x03e4  */
        /* JADX WARN: Removed duplicated region for block: B:77:0x03e8  */
        /* JADX WARN: Removed duplicated region for block: B:78:0x03eb  */
        /* JADX WARN: Removed duplicated region for block: B:81:0x042e  */
        /* JADX WARN: Removed duplicated region for block: B:84:0x0441  */
        /* JADX WARN: Removed duplicated region for block: B:87:0x0454  */
        /* JADX WARN: Removed duplicated region for block: B:90:0x0467  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final boolean animateRemoval(final android.view.View r23, com.android.systemui.animation.ViewHierarchyAnimator.Hotspot r24, android.view.animation.Interpolator r25, final long r26, boolean r28, java.lang.Runnable r29) {
            /*
                Method dump skipped, instructions count: 1384
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.animation.ViewHierarchyAnimator.Companion.animateRemoval(android.view.View, com.android.systemui.animation.ViewHierarchyAnimator$Hotspot, android.view.animation.Interpolator, long, boolean, java.lang.Runnable):boolean");
        }

        public final void stopAnimating(View view) {
            recursivelyRemoveListener(view);
        }

        public final boolean animateNextUpdate(View view, Interpolator interpolator) {
            return animateNextUpdate$default(this, view, interpolator, 0L, false, 28);
        }

        public final boolean animateNextUpdate(View view, Interpolator interpolator, long j) {
            return animateNextUpdate$default(this, view, interpolator, j, false, 24);
        }

        public final boolean animateNextUpdate(View view, Interpolator interpolator, long j, boolean z) {
            return animateNextUpdate$default(this, view, interpolator, j, z, 16);
        }

        public final boolean animateNextUpdate(View view, Interpolator interpolator, long j, boolean z, Set<? extends View> set) {
            return animate(view, interpolator, j, true, z, set);
        }

        public final boolean animate(View view, Interpolator interpolator) {
            return animate$default(this, view, interpolator, 0L, false, 28);
        }

        public final boolean animate(View view, Interpolator interpolator, long j) {
            return animate$default(this, view, interpolator, j, false, 24);
        }

        public final boolean animate(View view, Interpolator interpolator, long j, boolean z) {
            return animate$default(this, view, interpolator, j, z, 16);
        }

        public final boolean animate(View view, Interpolator interpolator, long j, boolean z, Set<? extends View> set) {
            return animate(view, interpolator, j, false, z, set);
        }

        public final boolean animate(View view) {
            return animate$default(this, view, null, 0L, false, 30);
        }

        public final boolean animateAddition(View view, Hotspot hotspot) {
            return animateAddition$default(this, view, hotspot, null, 0L, false, false, null, null, 252);
        }

        public final boolean animateAddition(View view, Hotspot hotspot, Interpolator interpolator) {
            return animateAddition$default(this, view, hotspot, interpolator, 0L, false, false, null, null, 248);
        }

        public final boolean animateAddition(View view, Hotspot hotspot, Interpolator interpolator, long j) {
            return animateAddition$default(this, view, hotspot, interpolator, j, false, false, null, null, 240);
        }

        public final boolean animateAddition(View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z) {
            return animateAddition$default(this, view, hotspot, interpolator, j, z, false, null, null, 224);
        }

        public final boolean animateAddition(View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z, boolean z2) {
            return animateAddition$default(this, view, hotspot, interpolator, j, z, z2, null, null, 192);
        }

        public final boolean animateAddition(View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z, boolean z2, Interpolator interpolator2) {
            return animateAddition$default(this, view, hotspot, interpolator, j, z, z2, interpolator2, null, 128);
        }

        public final boolean animateAddition(View view) {
            return animateAddition$default(this, view, null, null, 0L, false, false, null, null, 254);
        }

        public final boolean animateRemoval(View view, Hotspot hotspot) {
            return animateRemoval$default(this, view, hotspot, null, 0L, false, 60);
        }

        public final boolean animateRemoval(View view, Hotspot hotspot, Interpolator interpolator) {
            return animateRemoval$default(this, view, hotspot, interpolator, 0L, false, 56);
        }

        public final boolean animateRemoval(View view, Hotspot hotspot, Interpolator interpolator, long j) {
            return animateRemoval$default(this, view, hotspot, interpolator, j, false, 48);
        }

        public final boolean animateRemoval(View view, Hotspot hotspot, Interpolator interpolator, long j, boolean z) {
            return animateRemoval$default(this, view, hotspot, interpolator, j, z, 32);
        }

        public final boolean animateRemoval(View view) {
            return animateRemoval$default(this, view, null, null, 0L, false, 62);
        }
    }
}
