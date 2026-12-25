package com.android.systemui.bouncer.ui.composable;

import androidx.compose.animation.core.AnimationSpecKt;
import androidx.compose.animation.core.TweenSpec;
import com.android.compose.animation.Easings;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShapeAnimations {
    private final TweenSpec clearAllShapeSizeAnimationSpec;
    private final TweenSpec deleteShapeSizeAnimationSpec;
    public final long dismissStaggerDelay;
    private final LoadableAnimation dotToCircle;
    private final TweenSpec inputShiftAnimationSpec;
    public final float shapeSize;
    private final List<LoadableAnimation> shapesToDot;

    public ShapeAnimations(float f, LoadableAnimation loadableAnimation, List list) {
        this.shapeSize = f;
        this.dotToCircle = loadableAnimation;
        this.shapesToDot = list;
        Duration.Companion companion = Duration.Companion;
        this.dismissStaggerDelay = DurationKt.toDuration(33, DurationUnit.MILLISECONDS);
        Easings easings = Easings.INSTANCE;
        this.inputShiftAnimationSpec = AnimationSpecKt.tween$default(250, 0, easings.getStandard(), 2);
        this.deleteShapeSizeAnimationSpec = AnimationSpecKt.tween$default(200, 0, easings.getStandardDecelerate(), 2);
        this.clearAllShapeSizeAnimationSpec = AnimationSpecKt.tween$default(450, 0, easings.getLegacy(), 2);
    }

    public final TweenSpec getClearAllShapeSizeAnimationSpec() {
        return this.clearAllShapeSizeAnimationSpec;
    }

    public final TweenSpec getDeleteShapeSizeAnimationSpec() {
        return this.deleteShapeSizeAnimationSpec;
    }

    /* renamed from: getDismissStaggerDelay-UwyO8pc, reason: not valid java name */
    public final long m5509getDismissStaggerDelayUwyO8pc() {
        return this.dismissStaggerDelay;
    }

    public final LoadableAnimation getDotToCircle() {
        return this.dotToCircle;
    }

    public final TweenSpec getInputShiftAnimationSpec() {
        return this.inputShiftAnimationSpec;
    }

    /* renamed from: getShapeSize-D9Ej5fM, reason: not valid java name */
    public final float m5510getShapeSizeD9Ej5fM() {
        return this.shapeSize;
    }

    public final LoadableAnimation getShapeToDot(int i) {
        List<LoadableAnimation> list = this.shapesToDot;
        int size = list.size();
        int i2 = i % size;
        return list.get(i2 + (size & (((i2 ^ size) & ((-i2) | i2)) >> 31)));
    }

    public final boolean isDotShape(LoadableAnimation loadableAnimation) {
        return !Intrinsics.areEqual(loadableAnimation, this.dotToCircle);
    }
}
