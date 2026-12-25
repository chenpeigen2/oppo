package androidx.compose.animation;

import androidx.compose.animation.ExitTransition;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.animation.core.Transition;
import androidx.compose.ui.Alignment;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AnimatedContentTransitionScope extends Transition.Segment {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public abstract class SlideDirection {
        public static final Companion Companion = new Companion();

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Companion {
            /* renamed from: getDown-DKzdypw, reason: not valid java name */
            public final int m37getDownDKzdypw() {
                return 3;
            }

            /* renamed from: getEnd-DKzdypw, reason: not valid java name */
            public final int m38getEndDKzdypw() {
                return 5;
            }

            /* renamed from: getLeft-DKzdypw, reason: not valid java name */
            public final int m39getLeftDKzdypw() {
                return 0;
            }

            /* renamed from: getRight-DKzdypw, reason: not valid java name */
            public final int m40getRightDKzdypw() {
                return 1;
            }

            /* renamed from: getStart-DKzdypw, reason: not valid java name */
            public final int m41getStartDKzdypw() {
                return 4;
            }

            /* renamed from: getUp-DKzdypw, reason: not valid java name */
            public final int m42getUpDKzdypw() {
                return 2;
            }
        }

        /* renamed from: toString-impl, reason: not valid java name */
        public static String m36toStringimpl(int i) {
            return i == 0 ? "Left" : i == 1 ? "Right" : i == 2 ? "Up" : i == 3 ? "Down" : i == 4 ? "Start" : i == 5 ? "End" : "Invalid";
        }
    }

    Alignment getContentAlignment();

    @Override // androidx.compose.animation.core.Transition.Segment
    /* synthetic */ Object getInitialState();

    default ExitTransition getKeepUntilTransitionsFinished(ExitTransition.Companion companion) {
        return companion.getKeepUntilTransitionsFinished$animation();
    }

    @Override // androidx.compose.animation.core.Transition.Segment
    /* synthetic */ Object getTargetState();

    /* renamed from: slideIntoContainer-mOhB8PU, reason: not valid java name */
    EnterTransition mo34slideIntoContainermOhB8PU(int i, FiniteAnimationSpec finiteAnimationSpec, Function1 function1);

    /* renamed from: slideOutOfContainer-mOhB8PU, reason: not valid java name */
    ExitTransition mo35slideOutOfContainermOhB8PU(int i, FiniteAnimationSpec finiteAnimationSpec, Function1 function1);

    ContentTransform using(ContentTransform contentTransform, SizeTransform sizeTransform);
}
