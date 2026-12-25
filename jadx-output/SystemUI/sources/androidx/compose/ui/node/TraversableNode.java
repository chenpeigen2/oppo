package androidx.compose.ui.node;

import androidx.compose.ui.Modifier;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface TraversableNode extends DelegatableNode {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes5.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class TraverseDescendantsAction {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ TraverseDescendantsAction[] $VALUES;
            public static final TraverseDescendantsAction CancelTraversal;
            public static final TraverseDescendantsAction ContinueTraversal;
            public static final TraverseDescendantsAction SkipSubtreeAndContinueTraversal;

            static {
                TraverseDescendantsAction traverseDescendantsAction = new TraverseDescendantsAction("ContinueTraversal", 0);
                ContinueTraversal = traverseDescendantsAction;
                TraverseDescendantsAction traverseDescendantsAction2 = new TraverseDescendantsAction("SkipSubtreeAndContinueTraversal", 1);
                SkipSubtreeAndContinueTraversal = traverseDescendantsAction2;
                TraverseDescendantsAction traverseDescendantsAction3 = new TraverseDescendantsAction("CancelTraversal", 2);
                CancelTraversal = traverseDescendantsAction3;
                TraverseDescendantsAction[] traverseDescendantsActionArr = {traverseDescendantsAction, traverseDescendantsAction2, traverseDescendantsAction3};
                $VALUES = traverseDescendantsActionArr;
                $ENTRIES = EnumEntriesKt.enumEntries(traverseDescendantsActionArr);
            }

            public static EnumEntries getEntries() {
                return $ENTRIES;
            }

            public static TraverseDescendantsAction valueOf(String str) {
                return (TraverseDescendantsAction) Enum.valueOf(TraverseDescendantsAction.class, str);
            }

            public static TraverseDescendantsAction[] values() {
                return (TraverseDescendantsAction[]) $VALUES.clone();
            }
        }
    }

    @Override // androidx.compose.ui.node.DelegatableNode
    /* synthetic */ Modifier.Node getNode();

    Object getTraverseKey();
}
