package com.android.compose.animation;

import android.view.View;
import android.view.ViewGroupOverlay;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.node.DrawModifierNode;
import androidx.compose.ui.unit.Density;
import com.android.systemui.animation.ComposableControllerFactory;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.TransitionSource;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface ExpandableController {
    TransitionAnimator.State getAnimatorState();

    BorderStroke getBorderStroke();

    Rect getBoundsInComposeViewRoot();

    Function0 getColor();

    View getComposeViewRoot();

    /* renamed from: getContentColor-0d7_KjU, reason: not valid java name */
    long mo4847getContentColor0d7_KjU();

    View getCurrentComposeViewInOverlay();

    DrawModifierNode getCurrentNodeInOverlay();

    Density getDensity();

    ViewGroupOverlay getOverlay();

    Shape getShape();

    ComposableControllerFactory getTransitionControllerFactory();

    TransitionSource getTransitionSource();

    void setAnimatorState(TransitionAnimator.State state);

    void setBoundsInComposeViewRoot(Rect rect);

    void setCurrentComposeViewInOverlay(View view);

    void setCurrentNodeInOverlay(DrawModifierNode drawModifierNode);

    void setDialogShowing(boolean z);

    void setOverlay(ViewGroupOverlay viewGroupOverlay);
}
