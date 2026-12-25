package com.android.wm.shell.draganddrop.anim;

import android.graphics.Rect;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.android.mechanics.effects.VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0;
import com.android.wm.shell.draganddrop.SplitDragPolicy;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class HoverAnimProps {
    private Rect hoverRect;
    private final float scaleX;
    private final float scaleY;
    private SplitDragPolicy.Target target;
    private final float transX;
    private final float transY;

    public HoverAnimProps(SplitDragPolicy.Target target, float f, float f2, float f3, float f4, Rect rect) {
        this.target = target;
        this.transX = f;
        this.transY = f2;
        this.scaleX = f3;
        this.scaleY = f4;
        this.hoverRect = rect;
    }

    public static /* synthetic */ HoverAnimProps copy$default(HoverAnimProps hoverAnimProps, SplitDragPolicy.Target target, float f, float f2, float f3, float f4, Rect rect, int i, Object obj) {
        if ((i & 1) != 0) {
            target = hoverAnimProps.target;
        }
        if ((i & 2) != 0) {
            f = hoverAnimProps.transX;
        }
        if ((i & 4) != 0) {
            f2 = hoverAnimProps.transY;
        }
        if ((i & 8) != 0) {
            f3 = hoverAnimProps.scaleX;
        }
        if ((i & 16) != 0) {
            f4 = hoverAnimProps.scaleY;
        }
        if ((i & 32) != 0) {
            rect = hoverAnimProps.hoverRect;
        }
        float f5 = f4;
        Rect rect2 = rect;
        return hoverAnimProps.copy(target, f, f2, f3, f5, rect2);
    }

    public final SplitDragPolicy.Target component1() {
        return this.target;
    }

    public final float component2() {
        return this.transX;
    }

    public final float component3() {
        return this.transY;
    }

    public final float component4() {
        return this.scaleX;
    }

    public final float component5() {
        return this.scaleY;
    }

    public final Rect component6() {
        return this.hoverRect;
    }

    public final HoverAnimProps copy(SplitDragPolicy.Target target, float f, float f2, float f3, float f4, Rect rect) {
        return new HoverAnimProps(target, f, f2, f3, f4, rect);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HoverAnimProps)) {
            return false;
        }
        HoverAnimProps hoverAnimProps = (HoverAnimProps) obj;
        return Intrinsics.areEqual(this.target, hoverAnimProps.target) && Float.compare(this.transX, hoverAnimProps.transX) == 0 && Float.compare(this.transY, hoverAnimProps.transY) == 0 && Float.compare(this.scaleX, hoverAnimProps.scaleX) == 0 && Float.compare(this.scaleY, hoverAnimProps.scaleY) == 0 && Intrinsics.areEqual(this.hoverRect, hoverAnimProps.hoverRect);
    }

    public final Rect getHoverRect() {
        return this.hoverRect;
    }

    public final float getScaleX() {
        return this.scaleX;
    }

    public final float getScaleY() {
        return this.scaleY;
    }

    public final SplitDragPolicy.Target getTarget() {
        return this.target;
    }

    public final float getTransX() {
        return this.transX;
    }

    public final float getTransY() {
        return this.transY;
    }

    public int hashCode() {
        int iM = ChangeSize$$ExternalSyntheticOutline0.m(this.scaleY, ChangeSize$$ExternalSyntheticOutline0.m(this.scaleX, ChangeSize$$ExternalSyntheticOutline0.m(this.transY, ChangeSize$$ExternalSyntheticOutline0.m(this.transX, this.target.hashCode() * 31, 31), 31), 31), 31);
        Rect rect = this.hoverRect;
        return iM + (rect == null ? 0 : rect.hashCode());
    }

    public final void setHoverRect(Rect rect) {
        this.hoverRect = rect;
    }

    public final void setTarget(SplitDragPolicy.Target target) {
        this.target = target;
    }

    public String toString() {
        SplitDragPolicy.Target target = this.target;
        float f = this.transX;
        float f2 = this.transY;
        float f3 = this.scaleX;
        float f4 = this.scaleY;
        Rect rect = this.hoverRect;
        StringBuilder sb = new StringBuilder("targetId: ");
        sb.append(target);
        sb.append(" translationX: ");
        sb.append(f);
        sb.append(" translationY: ");
        VerticalTactileSurfaceRevealEffect$$ExternalSyntheticOutline0.m(sb, f2, " scaleX: ", f3, " scaleY: ");
        sb.append(f4);
        sb.append(" hoverRect: ");
        sb.append(rect);
        return sb.toString();
    }
}
