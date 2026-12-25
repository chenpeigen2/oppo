package com.android.wm.shell.shared.bubbles;

import android.graphics.Rect;
import androidx.car.app.SurfaceContainer$$ExternalSyntheticOutline0;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public interface DragZone {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Bounds {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class CircleZone implements Bounds {
            private final int radius;
            private final int x;
            private final int y;

            public CircleZone(int i, int i2, int i3) {
                this.x = i;
                this.y = i2;
                this.radius = i3;
            }

            public static /* synthetic */ CircleZone copy$default(CircleZone circleZone, int i, int i2, int i3, int i4, Object obj) {
                if ((i4 & 1) != 0) {
                    i = circleZone.x;
                }
                if ((i4 & 2) != 0) {
                    i2 = circleZone.y;
                }
                if ((i4 & 4) != 0) {
                    i3 = circleZone.radius;
                }
                return circleZone.copy(i, i2, i3);
            }

            public final int component1() {
                return this.x;
            }

            public final int component2() {
                return this.y;
            }

            public final int component3() {
                return this.radius;
            }

            public final CircleZone copy(int i, int i2, int i3) {
                return new CircleZone(i, i2, i3);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof CircleZone)) {
                    return false;
                }
                CircleZone circleZone = (CircleZone) obj;
                return this.x == circleZone.x && this.y == circleZone.y && this.radius == circleZone.radius;
            }

            public final int getRadius() {
                return this.radius;
            }

            public final int getX() {
                return this.x;
            }

            public final int getY() {
                return this.y;
            }

            public int hashCode() {
                return Integer.hashCode(this.radius) + MonoSpline$$ExternalSyntheticOutline0.m(this.y, Integer.hashCode(this.x) * 31, 31);
            }

            public String toString() {
                return SurfaceContainer$$ExternalSyntheticOutline0.m(this.radius, ")", FloatList$$ExternalSyntheticOutline0.m("CircleZone(x=", this.x, this.y, ", y=", ", radius="));
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class RectZone implements Bounds {
            private final Rect rect;

            public RectZone(Rect rect) {
                this.rect = rect;
            }

            public static /* synthetic */ RectZone copy$default(RectZone rectZone, Rect rect, int i, Object obj) {
                if ((i & 1) != 0) {
                    rect = rectZone.rect;
                }
                return rectZone.copy(rect);
            }

            public final Rect component1() {
                return this.rect;
            }

            public final RectZone copy(Rect rect) {
                return new RectZone(rect);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof RectZone) && Intrinsics.areEqual(this.rect, ((RectZone) obj).rect);
            }

            public final Rect getRect() {
                return this.rect;
            }

            public int hashCode() {
                return this.rect.hashCode();
            }

            public String toString() {
                return "RectZone(rect=" + this.rect + ")";
            }
        }

        default boolean contains(int i, int i2) {
            if (this instanceof RectZone) {
                return ((RectZone) this).getRect().contains(i, i2);
            }
            if (this instanceof CircleZone) {
                CircleZone circleZone = (CircleZone) this;
                return ((float) Math.hypot((double) ((float) (i - circleZone.getX())), (double) ((float) (i2 - circleZone.getY())))) < ((float) circleZone.getRadius());
            }
            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DropTargetRect {
        private final float cornerRadius;
        private final Rect rect;

        public DropTargetRect(Rect rect, float f) {
            this.rect = rect;
            this.cornerRadius = f;
        }

        public static /* synthetic */ DropTargetRect copy$default(DropTargetRect dropTargetRect, Rect rect, float f, int i, Object obj) {
            if ((i & 1) != 0) {
                rect = dropTargetRect.rect;
            }
            if ((i & 2) != 0) {
                f = dropTargetRect.cornerRadius;
            }
            return dropTargetRect.copy(rect, f);
        }

        public final Rect component1() {
            return this.rect;
        }

        public final float component2() {
            return this.cornerRadius;
        }

        public final DropTargetRect copy(Rect rect, float f) {
            return new DropTargetRect(rect, f);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DropTargetRect)) {
                return false;
            }
            DropTargetRect dropTargetRect = (DropTargetRect) obj;
            return Intrinsics.areEqual(this.rect, dropTargetRect.rect) && Float.compare(this.cornerRadius, dropTargetRect.cornerRadius) == 0;
        }

        public final float getCornerRadius() {
            return this.cornerRadius;
        }

        public final Rect getRect() {
            return this.rect;
        }

        public int hashCode() {
            return Float.hashCode(this.cornerRadius) + (this.rect.hashCode() * 31);
        }

        public String toString() {
            return "DropTargetRect(rect=" + this.rect + ", cornerRadius=" + this.cornerRadius + ")";
        }
    }

    default boolean contains(int i, int i2) {
        return getBounds().contains(i, i2);
    }

    Bounds getBounds();

    DropTargetRect getDropTarget();

    DropTargetRect getSecondDropTarget();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Bubble implements DragZone {
        private final Bounds.RectZone bounds;
        private final DropTargetRect dropTarget;

        private Bubble(Bounds.RectZone rectZone, DropTargetRect dropTargetRect) {
            this.bounds = rectZone;
            this.dropTarget = dropTargetRect;
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getDropTarget() {
            return this.dropTarget;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Left extends Bubble {
            private final Bounds.RectZone bounds;
            private final DropTargetRect dropTarget;
            private final DropTargetRect secondDropTarget;

            public Left(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
                super(rectZone, dropTargetRect, null);
                this.bounds = rectZone;
                this.dropTarget = dropTargetRect;
                this.secondDropTarget = dropTargetRect2;
            }

            public static /* synthetic */ Left copy$default(Left left, Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, Object obj) {
                if ((i & 1) != 0) {
                    rectZone = left.bounds;
                }
                if ((i & 2) != 0) {
                    dropTargetRect = left.dropTarget;
                }
                if ((i & 4) != 0) {
                    dropTargetRect2 = left.secondDropTarget;
                }
                return left.copy(rectZone, dropTargetRect, dropTargetRect2);
            }

            public final Bounds.RectZone component1() {
                return this.bounds;
            }

            public final DropTargetRect component2() {
                return this.dropTarget;
            }

            public final DropTargetRect component3() {
                return this.secondDropTarget;
            }

            public final Left copy(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
                return new Left(rectZone, dropTargetRect, dropTargetRect2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Left)) {
                    return false;
                }
                Left left = (Left) obj;
                return Intrinsics.areEqual(this.bounds, left.bounds) && Intrinsics.areEqual(this.dropTarget, left.dropTarget) && Intrinsics.areEqual(this.secondDropTarget, left.secondDropTarget);
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Bubble, com.android.wm.shell.shared.bubbles.DragZone
            public DropTargetRect getDropTarget() {
                return this.dropTarget;
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone
            public DropTargetRect getSecondDropTarget() {
                return this.secondDropTarget;
            }

            public int hashCode() {
                int iHashCode = this.bounds.hashCode() * 31;
                DropTargetRect dropTargetRect = this.dropTarget;
                int iHashCode2 = (iHashCode + (dropTargetRect == null ? 0 : dropTargetRect.hashCode())) * 31;
                DropTargetRect dropTargetRect2 = this.secondDropTarget;
                return iHashCode2 + (dropTargetRect2 != null ? dropTargetRect2.hashCode() : 0);
            }

            public String toString() {
                return "Left(bounds=" + this.bounds + ", dropTarget=" + this.dropTarget + ", secondDropTarget=" + this.secondDropTarget + ")";
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Bubble, com.android.wm.shell.shared.bubbles.DragZone
            public Bounds.RectZone getBounds() {
                return this.bounds;
            }

            public /* synthetic */ Left(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(rectZone, dropTargetRect, (i & 4) != 0 ? null : dropTargetRect2);
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Right extends Bubble {
            private final Bounds.RectZone bounds;
            private final DropTargetRect dropTarget;
            private final DropTargetRect secondDropTarget;

            public Right(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
                super(rectZone, dropTargetRect, null);
                this.bounds = rectZone;
                this.dropTarget = dropTargetRect;
                this.secondDropTarget = dropTargetRect2;
            }

            public static /* synthetic */ Right copy$default(Right right, Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, Object obj) {
                if ((i & 1) != 0) {
                    rectZone = right.bounds;
                }
                if ((i & 2) != 0) {
                    dropTargetRect = right.dropTarget;
                }
                if ((i & 4) != 0) {
                    dropTargetRect2 = right.secondDropTarget;
                }
                return right.copy(rectZone, dropTargetRect, dropTargetRect2);
            }

            public final Bounds.RectZone component1() {
                return this.bounds;
            }

            public final DropTargetRect component2() {
                return this.dropTarget;
            }

            public final DropTargetRect component3() {
                return this.secondDropTarget;
            }

            public final Right copy(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
                return new Right(rectZone, dropTargetRect, dropTargetRect2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Right)) {
                    return false;
                }
                Right right = (Right) obj;
                return Intrinsics.areEqual(this.bounds, right.bounds) && Intrinsics.areEqual(this.dropTarget, right.dropTarget) && Intrinsics.areEqual(this.secondDropTarget, right.secondDropTarget);
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Bubble, com.android.wm.shell.shared.bubbles.DragZone
            public DropTargetRect getDropTarget() {
                return this.dropTarget;
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone
            public DropTargetRect getSecondDropTarget() {
                return this.secondDropTarget;
            }

            public int hashCode() {
                int iHashCode = this.bounds.hashCode() * 31;
                DropTargetRect dropTargetRect = this.dropTarget;
                int iHashCode2 = (iHashCode + (dropTargetRect == null ? 0 : dropTargetRect.hashCode())) * 31;
                DropTargetRect dropTargetRect2 = this.secondDropTarget;
                return iHashCode2 + (dropTargetRect2 != null ? dropTargetRect2.hashCode() : 0);
            }

            public String toString() {
                return "Right(bounds=" + this.bounds + ", dropTarget=" + this.dropTarget + ", secondDropTarget=" + this.secondDropTarget + ")";
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Bubble, com.android.wm.shell.shared.bubbles.DragZone
            public Bounds.RectZone getBounds() {
                return this.bounds;
            }

            public /* synthetic */ Right(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, DefaultConstructorMarker defaultConstructorMarker) {
                this(rectZone, dropTargetRect, (i & 4) != 0 ? null : dropTargetRect2);
            }
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public Bounds.RectZone getBounds() {
            return this.bounds;
        }

        public /* synthetic */ Bubble(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DefaultConstructorMarker defaultConstructorMarker) {
            this(rectZone, dropTargetRect);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Split implements DragZone {
        private final Bounds.RectZone bounds;
        private final DropTargetRect dropTarget;
        private final DropTargetRect secondDropTarget;

        private Split(Bounds.RectZone rectZone) {
            this.bounds = rectZone;
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getDropTarget() {
            return this.dropTarget;
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getSecondDropTarget() {
            return this.secondDropTarget;
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Bottom extends Split {
            private final Bounds.RectZone bounds;

            public Bottom(Bounds.RectZone rectZone) {
                super(rectZone, null);
                this.bounds = rectZone;
            }

            public static /* synthetic */ Bottom copy$default(Bottom bottom, Bounds.RectZone rectZone, int i, Object obj) {
                if ((i & 1) != 0) {
                    rectZone = bottom.bounds;
                }
                return bottom.copy(rectZone);
            }

            public final Bounds.RectZone component1() {
                return this.bounds;
            }

            public final Bottom copy(Bounds.RectZone rectZone) {
                return new Bottom(rectZone);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Bottom) && Intrinsics.areEqual(this.bounds, ((Bottom) obj).bounds);
            }

            public int hashCode() {
                return this.bounds.hashCode();
            }

            public String toString() {
                return "Bottom(bounds=" + this.bounds + ")";
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Split, com.android.wm.shell.shared.bubbles.DragZone
            public Bounds.RectZone getBounds() {
                return this.bounds;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Left extends Split {
            private final Bounds.RectZone bounds;

            public Left(Bounds.RectZone rectZone) {
                super(rectZone, null);
                this.bounds = rectZone;
            }

            public static /* synthetic */ Left copy$default(Left left, Bounds.RectZone rectZone, int i, Object obj) {
                if ((i & 1) != 0) {
                    rectZone = left.bounds;
                }
                return left.copy(rectZone);
            }

            public final Bounds.RectZone component1() {
                return this.bounds;
            }

            public final Left copy(Bounds.RectZone rectZone) {
                return new Left(rectZone);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Left) && Intrinsics.areEqual(this.bounds, ((Left) obj).bounds);
            }

            public int hashCode() {
                return this.bounds.hashCode();
            }

            public String toString() {
                return "Left(bounds=" + this.bounds + ")";
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Split, com.android.wm.shell.shared.bubbles.DragZone
            public Bounds.RectZone getBounds() {
                return this.bounds;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Right extends Split {
            private final Bounds.RectZone bounds;

            public Right(Bounds.RectZone rectZone) {
                super(rectZone, null);
                this.bounds = rectZone;
            }

            public static /* synthetic */ Right copy$default(Right right, Bounds.RectZone rectZone, int i, Object obj) {
                if ((i & 1) != 0) {
                    rectZone = right.bounds;
                }
                return right.copy(rectZone);
            }

            public final Bounds.RectZone component1() {
                return this.bounds;
            }

            public final Right copy(Bounds.RectZone rectZone) {
                return new Right(rectZone);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Right) && Intrinsics.areEqual(this.bounds, ((Right) obj).bounds);
            }

            public int hashCode() {
                return this.bounds.hashCode();
            }

            public String toString() {
                return "Right(bounds=" + this.bounds + ")";
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Split, com.android.wm.shell.shared.bubbles.DragZone
            public Bounds.RectZone getBounds() {
                return this.bounds;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Top extends Split {
            private final Bounds.RectZone bounds;

            public Top(Bounds.RectZone rectZone) {
                super(rectZone, null);
                this.bounds = rectZone;
            }

            public static /* synthetic */ Top copy$default(Top top, Bounds.RectZone rectZone, int i, Object obj) {
                if ((i & 1) != 0) {
                    rectZone = top.bounds;
                }
                return top.copy(rectZone);
            }

            public final Bounds.RectZone component1() {
                return this.bounds;
            }

            public final Top copy(Bounds.RectZone rectZone) {
                return new Top(rectZone);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof Top) && Intrinsics.areEqual(this.bounds, ((Top) obj).bounds);
            }

            public int hashCode() {
                return this.bounds.hashCode();
            }

            public String toString() {
                return "Top(bounds=" + this.bounds + ")";
            }

            @Override // com.android.wm.shell.shared.bubbles.DragZone.Split, com.android.wm.shell.shared.bubbles.DragZone
            public Bounds.RectZone getBounds() {
                return this.bounds;
            }
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public Bounds.RectZone getBounds() {
            return this.bounds;
        }

        public /* synthetic */ Split(Bounds.RectZone rectZone, DefaultConstructorMarker defaultConstructorMarker) {
            this(rectZone);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class DesktopWindow implements DragZone {
        private final Bounds.RectZone bounds;
        private final DropTargetRect dropTarget;
        private final DropTargetRect secondDropTarget;

        public DesktopWindow(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
            this.bounds = rectZone;
            this.dropTarget = dropTargetRect;
            this.secondDropTarget = dropTargetRect2;
        }

        public static /* synthetic */ DesktopWindow copy$default(DesktopWindow desktopWindow, Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, Object obj) {
            if ((i & 1) != 0) {
                rectZone = desktopWindow.bounds;
            }
            if ((i & 2) != 0) {
                dropTargetRect = desktopWindow.dropTarget;
            }
            if ((i & 4) != 0) {
                dropTargetRect2 = desktopWindow.secondDropTarget;
            }
            return desktopWindow.copy(rectZone, dropTargetRect, dropTargetRect2);
        }

        public final Bounds.RectZone component1() {
            return this.bounds;
        }

        public final DropTargetRect component2() {
            return this.dropTarget;
        }

        public final DropTargetRect component3() {
            return this.secondDropTarget;
        }

        public final DesktopWindow copy(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
            return new DesktopWindow(rectZone, dropTargetRect, dropTargetRect2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof DesktopWindow)) {
                return false;
            }
            DesktopWindow desktopWindow = (DesktopWindow) obj;
            return Intrinsics.areEqual(this.bounds, desktopWindow.bounds) && Intrinsics.areEqual(this.dropTarget, desktopWindow.dropTarget) && Intrinsics.areEqual(this.secondDropTarget, desktopWindow.secondDropTarget);
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getDropTarget() {
            return this.dropTarget;
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getSecondDropTarget() {
            return this.secondDropTarget;
        }

        public int hashCode() {
            int iHashCode = (this.dropTarget.hashCode() + (this.bounds.hashCode() * 31)) * 31;
            DropTargetRect dropTargetRect = this.secondDropTarget;
            return iHashCode + (dropTargetRect == null ? 0 : dropTargetRect.hashCode());
        }

        public String toString() {
            return "DesktopWindow(bounds=" + this.bounds + ", dropTarget=" + this.dropTarget + ", secondDropTarget=" + this.secondDropTarget + ")";
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public Bounds.RectZone getBounds() {
            return this.bounds;
        }

        public /* synthetic */ DesktopWindow(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(rectZone, dropTargetRect, (i & 4) != 0 ? null : dropTargetRect2);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Dismiss implements DragZone {
        private final Bounds.CircleZone bounds;
        private final DropTargetRect dropTarget;
        private final DropTargetRect secondDropTarget;

        public Dismiss(Bounds.CircleZone circleZone) {
            this.bounds = circleZone;
        }

        public static /* synthetic */ Dismiss copy$default(Dismiss dismiss, Bounds.CircleZone circleZone, int i, Object obj) {
            if ((i & 1) != 0) {
                circleZone = dismiss.bounds;
            }
            return dismiss.copy(circleZone);
        }

        public final Bounds.CircleZone component1() {
            return this.bounds;
        }

        public final Dismiss copy(Bounds.CircleZone circleZone) {
            return new Dismiss(circleZone);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Dismiss) && Intrinsics.areEqual(this.bounds, ((Dismiss) obj).bounds);
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getDropTarget() {
            return this.dropTarget;
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getSecondDropTarget() {
            return this.secondDropTarget;
        }

        public int hashCode() {
            return this.bounds.hashCode();
        }

        public String toString() {
            return "Dismiss(bounds=" + this.bounds + ")";
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public Bounds.CircleZone getBounds() {
            return this.bounds;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class FullScreen implements DragZone {
        private final Bounds.RectZone bounds;
        private final DropTargetRect dropTarget;
        private final DropTargetRect secondDropTarget;

        public FullScreen(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
            this.bounds = rectZone;
            this.dropTarget = dropTargetRect;
            this.secondDropTarget = dropTargetRect2;
        }

        public static /* synthetic */ FullScreen copy$default(FullScreen fullScreen, Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, Object obj) {
            if ((i & 1) != 0) {
                rectZone = fullScreen.bounds;
            }
            if ((i & 2) != 0) {
                dropTargetRect = fullScreen.dropTarget;
            }
            if ((i & 4) != 0) {
                dropTargetRect2 = fullScreen.secondDropTarget;
            }
            return fullScreen.copy(rectZone, dropTargetRect, dropTargetRect2);
        }

        public final Bounds.RectZone component1() {
            return this.bounds;
        }

        public final DropTargetRect component2() {
            return this.dropTarget;
        }

        public final DropTargetRect component3() {
            return this.secondDropTarget;
        }

        public final FullScreen copy(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2) {
            return new FullScreen(rectZone, dropTargetRect, dropTargetRect2);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof FullScreen)) {
                return false;
            }
            FullScreen fullScreen = (FullScreen) obj;
            return Intrinsics.areEqual(this.bounds, fullScreen.bounds) && Intrinsics.areEqual(this.dropTarget, fullScreen.dropTarget) && Intrinsics.areEqual(this.secondDropTarget, fullScreen.secondDropTarget);
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getDropTarget() {
            return this.dropTarget;
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public DropTargetRect getSecondDropTarget() {
            return this.secondDropTarget;
        }

        public int hashCode() {
            int iHashCode = (this.dropTarget.hashCode() + (this.bounds.hashCode() * 31)) * 31;
            DropTargetRect dropTargetRect = this.secondDropTarget;
            return iHashCode + (dropTargetRect == null ? 0 : dropTargetRect.hashCode());
        }

        public String toString() {
            return "FullScreen(bounds=" + this.bounds + ", dropTarget=" + this.dropTarget + ", secondDropTarget=" + this.secondDropTarget + ")";
        }

        @Override // com.android.wm.shell.shared.bubbles.DragZone
        public Bounds.RectZone getBounds() {
            return this.bounds;
        }

        public /* synthetic */ FullScreen(Bounds.RectZone rectZone, DropTargetRect dropTargetRect, DropTargetRect dropTargetRect2, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this(rectZone, dropTargetRect, (i & 4) != 0 ? null : dropTargetRect2);
        }
    }
}
