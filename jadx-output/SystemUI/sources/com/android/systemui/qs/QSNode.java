package com.android.systemui.qs;

import android.view.View;
import com.android.systemui.Dumpable;
import com.android.systemui.qs.ExpandableNode;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface QSNode extends ExpandableNode, Dumpable {
    default View getAnimatorView() {
        return getView();
    }

    @Override // com.android.systemui.qs.ExpandableNode
    /* synthetic */ int getCollapseHeight();

    @Override // com.android.systemui.qs.ExpandableNode
    /* bridge */ /* synthetic */ default int getExpandHeight() {
        return super.getExpandHeight();
    }

    default int getFloorCount() {
        return 1;
    }

    View getView();

    default void onQsColorStateChanged(int i) {
    }

    default void setContainer(ExpandableNode.OnStateListener onStateListener) {
    }

    default void setCustomizing(boolean z) {
    }

    default void setExpanded(boolean z) {
    }

    default void setExpansion(float f) {
    }

    default void setListening(boolean z) {
    }

    default float setTranslationY(float f, int i, Function1 function1) {
        getView().setTranslationY(f);
        return 0.0f;
    }

    default boolean shouldHideInSplitMode() {
        return false;
    }

    default void updateViewState(float f, float f2) {
        getView().setTransitionAlpha(f);
        getView().setScaleX(f2);
        getView().setScaleY(f2);
    }
}
