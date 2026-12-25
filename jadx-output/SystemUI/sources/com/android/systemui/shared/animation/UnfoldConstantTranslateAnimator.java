package com.android.systemui.shared.animation;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.systemui.unfold.UnfoldTransitionProgressProvider;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class UnfoldConstantTranslateAnimator implements UnfoldTransitionProgressProvider.TransitionProgressListener {
    private final UnfoldTransitionProgressProvider progressProvider;
    public ViewGroup rootView;
    public float translationMax;
    private final Set<ViewIdToTranslate> viewsIdToTranslate;
    private List<ViewToTranslate> viewsToTranslate = CollectionsKt__CollectionsKt.emptyList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Direction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Direction[] $VALUES;
        public static final Direction END;
        public static final Direction START;
        private final float multiplier;

        static {
            Direction direction = new Direction("START", 0, -1.0f);
            START = direction;
            Direction direction2 = new Direction("END", 1, 1.0f);
            END = direction2;
            Direction[] directionArr = {direction, direction2};
            $VALUES = directionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(directionArr);
        }

        public Direction(String str, int i, float f) {
            this.multiplier = f;
        }

        public static EnumEntries getEntries() {
            return $ENTRIES;
        }

        public static Direction valueOf(String str) {
            return (Direction) Enum.valueOf(Direction.class, str);
        }

        public static Direction[] values() {
            return (Direction[]) $VALUES.clone();
        }

        public final float getMultiplier() {
            return this.multiplier;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewToTranslate {
        private final Direction direction;
        private final Function2 translateFunc;
        private final WeakReference<View> view;

        public ViewToTranslate(WeakReference<View> weakReference, Direction direction, Function2 function2) {
            this.view = weakReference;
            this.direction = direction;
            this.translateFunc = function2;
        }

        public final WeakReference<View> component1() {
            return this.view;
        }

        public final Direction component2() {
            return this.direction;
        }

        public final Function2 component3() {
            return this.translateFunc;
        }

        public final ViewToTranslate copy(WeakReference<View> weakReference, Direction direction, Function2 function2) {
            return new ViewToTranslate(weakReference, direction, function2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewToTranslate)) {
                return false;
            }
            ViewToTranslate viewToTranslate = (ViewToTranslate) obj;
            return Intrinsics.areEqual(this.view, viewToTranslate.view) && this.direction == viewToTranslate.direction && Intrinsics.areEqual(this.translateFunc, viewToTranslate.translateFunc);
        }

        public final Direction getDirection() {
            return this.direction;
        }

        public final Function2 getTranslateFunc() {
            return this.translateFunc;
        }

        public final WeakReference<View> getView() {
            return this.view;
        }

        public final int hashCode() {
            return this.translateFunc.hashCode() + ((this.direction.hashCode() + (this.view.hashCode() * 31)) * 31);
        }

        public String toString() {
            return "ViewToTranslate(view=" + this.view + ", direction=" + this.direction + ", translateFunc=" + this.translateFunc + ")";
        }
    }

    public UnfoldConstantTranslateAnimator(Set<ViewIdToTranslate> set, UnfoldTransitionProgressProvider unfoldTransitionProgressProvider) {
        this.viewsIdToTranslate = set;
        this.progressProvider = unfoldTransitionProgressProvider;
    }

    public final void init(ViewGroup viewGroup, float f) {
        if (this.rootView == null) {
            this.progressProvider.addCallback(this);
        }
        this.rootView = viewGroup;
        this.translationMax = f;
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionFinished() {
        translateViews(1.0f);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionProgress(float f) {
        translateViews(f);
    }

    @Override // com.android.systemui.unfold.UnfoldTransitionProgressProvider.TransitionProgressListener
    public final void onTransitionStarted() {
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            viewGroup = null;
        }
        Sequence sequenceFilter = SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence(this.viewsIdToTranslate), new UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda0());
        UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda1 unfoldConstantTranslateAnimator$$ExternalSyntheticLambda1 = new UnfoldConstantTranslateAnimator$$ExternalSyntheticLambda1();
        unfoldConstantTranslateAnimator$$ExternalSyntheticLambda1.f$0 = viewGroup;
        VarHandle.storeStoreFence();
        this.viewsToTranslate = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.mapNotNull(sequenceFilter, unfoldConstantTranslateAnimator$$ExternalSyntheticLambda1));
    }

    public final void translateViews(float f) {
        float f2 = (f - 1.0f) * this.translationMax;
        ViewGroup viewGroup = this.rootView;
        if (viewGroup == null) {
            viewGroup = null;
        }
        int i = viewGroup.getLayoutDirection() == 1 ? -1 : 1;
        for (ViewToTranslate viewToTranslate : this.viewsToTranslate) {
            WeakReference<View> weakReferenceComponent1 = viewToTranslate.component1();
            Direction directionComponent2 = viewToTranslate.component2();
            Function2 function2Component3 = viewToTranslate.component3();
            View view = weakReferenceComponent1.get();
            if (view != null) {
                function2Component3.invoke(view, Float.valueOf(directionComponent2.getMultiplier() * f2 * i));
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ViewIdToTranslate {
        private final Direction direction;
        private final Function0 shouldBeAnimated;
        private final Function2 translateFunc;
        public final int viewId;

        public ViewIdToTranslate(int i, Direction direction, Function0 function0, Function2 function2) {
            this.viewId = i;
            this.direction = direction;
            this.shouldBeAnimated = function0;
            this.translateFunc = function2;
        }

        public final Direction component2() {
            return this.direction;
        }

        public final Function0 component3() {
            return this.shouldBeAnimated;
        }

        public final Function2 component4() {
            return this.translateFunc;
        }

        public final ViewIdToTranslate copy(int i, Direction direction, Function0 function0, Function2 function2) {
            return new ViewIdToTranslate(i, direction, function0, function2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ViewIdToTranslate)) {
                return false;
            }
            ViewIdToTranslate viewIdToTranslate = (ViewIdToTranslate) obj;
            return this.viewId == viewIdToTranslate.viewId && this.direction == viewIdToTranslate.direction && Intrinsics.areEqual(this.shouldBeAnimated, viewIdToTranslate.shouldBeAnimated) && Intrinsics.areEqual(this.translateFunc, viewIdToTranslate.translateFunc);
        }

        public final Direction getDirection() {
            return this.direction;
        }

        public final Function0 getShouldBeAnimated() {
            return this.shouldBeAnimated;
        }

        public final Function2 getTranslateFunc() {
            return this.translateFunc;
        }

        public final int getViewId() {
            return this.viewId;
        }

        public final int hashCode() {
            return this.translateFunc.hashCode() + ChangeSize$$ExternalSyntheticOutline0.m((this.direction.hashCode() + (Integer.hashCode(this.viewId) * 31)) * 31, 31, this.shouldBeAnimated);
        }

        public String toString() {
            return "ViewIdToTranslate(viewId=" + this.viewId + ", direction=" + this.direction + ", shouldBeAnimated=" + this.shouldBeAnimated + ", translateFunc=" + this.translateFunc + ")";
        }

        public /* synthetic */ ViewIdToTranslate(int i, Direction direction, Function0 function0) {
            this(i, direction, function0, new UnfoldConstantTranslateAnimator$ViewIdToTranslate$$ExternalSyntheticLambda0());
        }
    }
}
