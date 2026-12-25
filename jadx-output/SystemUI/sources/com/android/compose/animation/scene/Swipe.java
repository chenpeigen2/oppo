package com.android.compose.animation.scene;

import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.ui.input.pointer.PointerType;
import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.SwipeDirection;
import com.android.compose.animation.scene.SwipeSource;
import com.android.compose.animation.scene.UserAction;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Swipe extends UserAction {
    private final SwipeDirection direction;
    private final SwipeSource fromSource;
    public final int pointerCount;
    private final PointerType pointerType;
    public static final Companion Companion = new Companion();
    private static final Swipe Left = new Swipe(SwipeDirection.Left);
    private static final Swipe Up = new Swipe(SwipeDirection.Up);
    private static final Swipe Right = new Swipe(SwipeDirection.Right);
    private static final Swipe Down = new Swipe(SwipeDirection.Down);
    private static final Swipe Start = new Swipe(SwipeDirection.Start);
    private static final Swipe End = new Swipe(SwipeDirection.End);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        /* renamed from: Down-loWS4t8$default, reason: not valid java name */
        public static /* synthetic */ Swipe m4914DownloWS4t8$default(Companion companion, int i, PointerType pointerType, SwipeSource swipeSource, int i2) {
            if ((i2 & 1) != 0) {
                i = 1;
            }
            if ((i2 & 2) != 0) {
                pointerType = null;
            }
            if ((i2 & 4) != 0) {
                swipeSource = null;
            }
            return companion.m4915DownloWS4t8(i, pointerType, swipeSource);
        }

        /* renamed from: Down-loWS4t8, reason: not valid java name */
        public final Swipe m4915DownloWS4t8(int i, PointerType pointerType, SwipeSource swipeSource) {
            return new Swipe(SwipeDirection.Down, i, pointerType, swipeSource);
        }

        /* renamed from: End-loWS4t8, reason: not valid java name */
        public final Swipe m4916EndloWS4t8(int i, PointerType pointerType, SwipeSource swipeSource) {
            return new Swipe(SwipeDirection.End, i, pointerType, swipeSource);
        }

        /* renamed from: Left-loWS4t8, reason: not valid java name */
        public final Swipe m4917LeftloWS4t8(int i, PointerType pointerType, SwipeSource swipeSource) {
            return new Swipe(SwipeDirection.Left, i, pointerType, swipeSource);
        }

        /* renamed from: Right-loWS4t8, reason: not valid java name */
        public final Swipe m4918RightloWS4t8(int i, PointerType pointerType, SwipeSource swipeSource) {
            return new Swipe(SwipeDirection.Right, i, pointerType, swipeSource);
        }

        /* renamed from: Start-loWS4t8, reason: not valid java name */
        public final Swipe m4919StartloWS4t8(int i, PointerType pointerType, SwipeSource swipeSource) {
            return new Swipe(SwipeDirection.Start, i, pointerType, swipeSource);
        }

        /* renamed from: Up-loWS4t8, reason: not valid java name */
        public final Swipe m4920UploWS4t8(int i, PointerType pointerType, SwipeSource swipeSource) {
            return new Swipe(SwipeDirection.Up, i, pointerType, swipeSource);
        }

        public final Swipe getDown() {
            return Swipe.Down;
        }

        public final Swipe getEnd() {
            return Swipe.End;
        }

        public final Swipe getLeft() {
            return Swipe.Left;
        }

        public final Swipe getRight() {
            return Swipe.Right;
        }

        public final Swipe getStart() {
            return Swipe.Start;
        }

        public final Swipe getUp() {
            return Swipe.Up;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Resolved extends UserAction.Resolved {
        private final SwipeDirection.Resolved direction;
        private final SwipeSource.Resolved fromSource;
        public final int pointerCount;
        private final PointerType pointerType;

        public Resolved(SwipeDirection.Resolved resolved, int i, SwipeSource.Resolved resolved2, PointerType pointerType) {
            this.direction = resolved;
            this.pointerCount = i;
            this.fromSource = resolved2;
            this.pointerType = pointerType;
        }

        public final SwipeDirection.Resolved component1() {
            return this.direction;
        }

        public final SwipeSource.Resolved component3() {
            return this.fromSource;
        }

        /* renamed from: component4-vkoc7tQ, reason: not valid java name */
        public final PointerType m4921component4vkoc7tQ() {
            return this.pointerType;
        }

        /* renamed from: copy-rH_Jtug, reason: not valid java name */
        public final Resolved m4922copyrH_Jtug(SwipeDirection.Resolved resolved, int i, SwipeSource.Resolved resolved2, PointerType pointerType) {
            return new Resolved(resolved, i, resolved2, pointerType);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Resolved)) {
                return false;
            }
            Resolved resolved = (Resolved) obj;
            return this.direction == resolved.direction && this.pointerCount == resolved.pointerCount && Intrinsics.areEqual(this.fromSource, resolved.fromSource) && Intrinsics.areEqual(this.pointerType, resolved.pointerType);
        }

        public final SwipeDirection.Resolved getDirection() {
            return this.direction;
        }

        public final SwipeSource.Resolved getFromSource() {
            return this.fromSource;
        }

        public final int getPointerCount() {
            return this.pointerCount;
        }

        /* renamed from: getPointerType-vkoc7tQ, reason: not valid java name */
        public final PointerType m4923getPointerTypevkoc7tQ() {
            return this.pointerType;
        }

        public final int hashCode() {
            int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.pointerCount, this.direction.hashCode() * 31, 31);
            SwipeSource.Resolved resolved = this.fromSource;
            int iHashCode = (iM + (resolved == null ? 0 : resolved.hashCode())) * 31;
            PointerType pointerType = this.pointerType;
            return iHashCode + (pointerType != null ? Integer.hashCode(pointerType.value) : 0);
        }

        public String toString() {
            return "Resolved(direction=" + this.direction + ", pointerCount=" + this.pointerCount + ", fromSource=" + this.fromSource + ", pointerType=" + this.pointerType + ")";
        }
    }

    public Swipe(SwipeDirection swipeDirection, int i, PointerType pointerType, SwipeSource swipeSource) {
        this.direction = swipeDirection;
        this.pointerCount = i;
        this.pointerType = pointerType;
        this.fromSource = swipeSource;
    }

    public final SwipeDirection component1() {
        return this.direction;
    }

    /* renamed from: component3-vkoc7tQ, reason: not valid java name */
    public final PointerType m4912component3vkoc7tQ() {
        return this.pointerType;
    }

    public final SwipeSource component4() {
        return this.fromSource;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Swipe)) {
            return false;
        }
        Swipe swipe = (Swipe) obj;
        return this.direction == swipe.direction && this.pointerCount == swipe.pointerCount && Intrinsics.areEqual(this.pointerType, swipe.pointerType) && Intrinsics.areEqual(this.fromSource, swipe.fromSource);
    }

    public final SwipeDirection getDirection() {
        return this.direction;
    }

    public final SwipeSource getFromSource() {
        return this.fromSource;
    }

    public final int getPointerCount() {
        return this.pointerCount;
    }

    /* renamed from: getPointerType-vkoc7tQ, reason: not valid java name */
    public final PointerType m4913getPointerTypevkoc7tQ() {
        return this.pointerType;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.pointerCount, this.direction.hashCode() * 31, 31);
        PointerType pointerType = this.pointerType;
        int iHashCode = (iM + (pointerType == null ? 0 : Integer.hashCode(pointerType.value))) * 31;
        SwipeSource swipeSource = this.fromSource;
        return iHashCode + (swipeSource != null ? swipeSource.hashCode() : 0);
    }

    @Override // com.android.compose.animation.scene.UserAction
    public UserAction.Resolved resolve$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout(LayoutDirection layoutDirection) {
        SwipeDirection.Resolved resolved = (SwipeDirection.Resolved) this.direction.getResolve$vendor__oplus__packages__apps__systemui__compose__scene__android_common__PlatformComposeSceneTransitionLayout().invoke(layoutDirection);
        PointerType pointerType = this.pointerType;
        SwipeSource swipeSource = this.fromSource;
        return new Resolved(resolved, this.pointerCount, swipeSource != null ? swipeSource.resolve(layoutDirection) : null, pointerType);
    }

    public String toString() {
        return "Swipe(direction=" + this.direction + ", pointerCount=" + this.pointerCount + ", pointerType=" + this.pointerType + ", fromSource=" + this.fromSource + ")";
    }

    public /* synthetic */ Swipe(SwipeDirection swipeDirection) {
        this(swipeDirection, 1, null, null);
    }
}
