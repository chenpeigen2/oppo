package com.android.systemui.scene.ui.viewmodel;

import androidx.compose.ui.unit.LayoutDirection;
import com.android.compose.animation.scene.SwipeSource;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class SceneContainerArea implements SwipeSource {
    private final Function1 resolveArea;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class BottomEdge extends SceneContainerArea {
        public static final BottomEdge INSTANCE = new BottomEdge(new SceneContainerArea$BottomEdge$$ExternalSyntheticLambda0(0));

        @Override // com.android.compose.animation.scene.SwipeSource
        public boolean equals(Object obj) {
            return this == obj || (obj instanceof BottomEdge);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return -43641199;
        }

        public String toString() {
            return "BottomEdge";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Resolved extends SwipeSource.Resolved {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class BottomEdge implements Resolved {
            public static final BottomEdge INSTANCE = new BottomEdge();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof BottomEdge);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 357717109;
            }

            public String toString() {
                return "BottomEdge";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class LeftEdge implements Resolved {
            public static final LeftEdge INSTANCE = new LeftEdge();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof LeftEdge);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 1836295057;
            }

            public String toString() {
                return "LeftEdge";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class LeftHalf implements Resolved {
            public static final LeftHalf INSTANCE = new LeftHalf();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof LeftHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 1836381703;
            }

            public String toString() {
                return "LeftHalf";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class RightEdge implements Resolved {
            public static final RightEdge INSTANCE = new RightEdge();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RightEdge);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 2098486892;
            }

            public String toString() {
                return "RightEdge";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class RightHalf implements Resolved {
            public static final RightHalf INSTANCE = new RightHalf();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof RightHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 2098573538;
            }

            public String toString() {
                return "RightHalf";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TopEdgeLeftHalf implements Resolved {
            public static final TopEdgeLeftHalf INSTANCE = new TopEdgeLeftHalf();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TopEdgeLeftHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return 79675871;
            }

            public String toString() {
                return "TopEdgeLeftHalf";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TopEdgeRightHalf implements Resolved {
            public static final TopEdgeRightHalf INSTANCE = new TopEdgeRightHalf();

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public boolean equals(Object obj) {
                return this == obj || (obj instanceof TopEdgeRightHalf);
            }

            @Override // com.android.compose.animation.scene.SwipeSource.Resolved
            public final int hashCode() {
                return -819699702;
            }

            public String toString() {
                return "TopEdgeRightHalf";
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopEdgeEndHalf extends SceneContainerArea {
        public static final TopEdgeEndHalf INSTANCE = new TopEdgeEndHalf(new SceneContainerArea$BottomEdge$$ExternalSyntheticLambda0(1));

        @Override // com.android.compose.animation.scene.SwipeSource
        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TopEdgeEndHalf);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return 750988837;
        }

        public String toString() {
            return "TopEdgeEndHalf";
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class TopEdgeStartHalf extends SceneContainerArea {
        public static final TopEdgeStartHalf INSTANCE = new TopEdgeStartHalf(new SceneContainerArea$BottomEdge$$ExternalSyntheticLambda0(2));

        @Override // com.android.compose.animation.scene.SwipeSource
        public boolean equals(Object obj) {
            return this == obj || (obj instanceof TopEdgeStartHalf);
        }

        @Override // com.android.compose.animation.scene.SwipeSource
        public final int hashCode() {
            return 1034521708;
        }

        public String toString() {
            return "TopEdgeStartHalf";
        }
    }

    public SceneContainerArea(Function1 function1) {
        this.resolveArea = function1;
    }

    @Override // com.android.compose.animation.scene.SwipeSource
    public Resolved resolve(LayoutDirection layoutDirection) {
        return (Resolved) this.resolveArea.invoke(layoutDirection);
    }
}
