package androidx.compose.ui.semantics;

import androidx.collection.MutableObjectList;
import androidx.compose.ui.node.LayoutNode;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class SemanticsInfoKt {
    public static final SemanticsInfo findMergingSemanticsParent(SemanticsInfo semanticsInfo) {
        SemanticsInfo parentInfo = ((LayoutNode) semanticsInfo).getParentInfo();
        while (parentInfo != null) {
            LayoutNode layoutNode = (LayoutNode) parentInfo;
            SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
            if (semanticsConfiguration != null && semanticsConfiguration.isMergingSemanticsOfDescendants) {
                return parentInfo;
            }
            parentInfo = layoutNode.getParentInfo();
        }
        return null;
    }

    public static final SemanticsConfiguration mergedSemanticsConfiguration(SemanticsInfo semanticsInfo) {
        LayoutNode layoutNode = (LayoutNode) semanticsInfo;
        SemanticsConfiguration semanticsConfiguration = layoutNode.getSemanticsConfiguration();
        if (semanticsConfiguration != null && semanticsConfiguration.isMergingSemanticsOfDescendants && !semanticsConfiguration.isClearingSemantics) {
            semanticsConfiguration = semanticsConfiguration.copy();
            MutableObjectList mutableObjectList = new MutableObjectList(layoutNode.getChildrenInfo().size());
            mutableObjectList.addAll((List<Object>) layoutNode.getChildrenInfo());
            while (mutableObjectList.isNotEmpty()) {
                LayoutNode layoutNode2 = (LayoutNode) ((SemanticsInfo) mutableObjectList.removeAt(mutableObjectList._size - 1));
                SemanticsConfiguration semanticsConfiguration2 = layoutNode2.getSemanticsConfiguration();
                if (semanticsConfiguration2 != null && !semanticsConfiguration2.isMergingSemanticsOfDescendants) {
                    semanticsConfiguration.mergeChild$ui(semanticsConfiguration2);
                    if (!semanticsConfiguration2.isClearingSemantics) {
                        mutableObjectList.addAll((List<Object>) layoutNode2.getChildrenInfo());
                    }
                }
            }
        }
        return semanticsConfiguration;
    }

    public static final SemanticsInfo nearestParentThatHasSemantics(SemanticsInfo semanticsInfo) {
        SemanticsInfo parentInfo = ((LayoutNode) semanticsInfo).getParentInfo();
        while (parentInfo != null) {
            LayoutNode layoutNode = (LayoutNode) parentInfo;
            if (layoutNode.getSemanticsConfiguration() != null) {
                return parentInfo;
            }
            parentInfo = layoutNode.getParentInfo();
        }
        return null;
    }
}
