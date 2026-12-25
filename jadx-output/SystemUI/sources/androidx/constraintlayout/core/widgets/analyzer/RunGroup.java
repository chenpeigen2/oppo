package androidx.constraintlayout.core.widgets.analyzer;

import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class RunGroup {
    public WidgetRun mFirstRun;
    public ArrayList mRuns;

    public static long traverseEnd(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.mRun;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = ((ArrayList) dependencyNode.mDependencies).size();
        long jMin = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) ((ArrayList) dependencyNode.mDependencies).get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.mRun != widgetRun) {
                    jMin = Math.min(jMin, traverseEnd(dependencyNode2, dependencyNode2.mMargin + j));
                }
            }
        }
        DependencyNode dependencyNode3 = widgetRun.end;
        DependencyNode dependencyNode4 = widgetRun.start;
        if (dependencyNode != dependencyNode3) {
            return jMin;
        }
        long wrapDimension = j - widgetRun.getWrapDimension();
        return Math.min(Math.min(jMin, traverseEnd(dependencyNode4, wrapDimension)), wrapDimension - dependencyNode4.mMargin);
    }

    public static long traverseStart(DependencyNode dependencyNode, long j) {
        WidgetRun widgetRun = dependencyNode.mRun;
        if (widgetRun instanceof HelperReferences) {
            return j;
        }
        int size = ((ArrayList) dependencyNode.mDependencies).size();
        long jMax = j;
        for (int i = 0; i < size; i++) {
            Dependency dependency = (Dependency) ((ArrayList) dependencyNode.mDependencies).get(i);
            if (dependency instanceof DependencyNode) {
                DependencyNode dependencyNode2 = (DependencyNode) dependency;
                if (dependencyNode2.mRun != widgetRun) {
                    jMax = Math.max(jMax, traverseStart(dependencyNode2, dependencyNode2.mMargin + j));
                }
            }
        }
        DependencyNode dependencyNode3 = widgetRun.start;
        DependencyNode dependencyNode4 = widgetRun.end;
        if (dependencyNode != dependencyNode3) {
            return jMax;
        }
        long wrapDimension = widgetRun.getWrapDimension() + j;
        return Math.max(Math.max(jMax, traverseStart(dependencyNode4, wrapDimension)), wrapDimension - dependencyNode4.mMargin);
    }
}
