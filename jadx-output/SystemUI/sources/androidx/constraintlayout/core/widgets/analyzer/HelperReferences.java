package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class HelperReferences extends WidgetRun {
    public final void addDependency$1(DependencyNode dependencyNode) {
        DependencyNode dependencyNode2 = this.start;
        dependencyNode2.mDependencies.add(dependencyNode);
        dependencyNode.mTargets.add(dependencyNode2);
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void apply() {
        ConstraintWidget constraintWidget = this.mWidget;
        if (constraintWidget instanceof Barrier) {
            DependencyNode dependencyNode = this.start;
            dependencyNode.delegateToWidgetRun = true;
            Barrier barrier = (Barrier) constraintWidget;
            int barrierType = barrier.getBarrierType();
            boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
            int i = 0;
            if (barrierType == 0) {
                dependencyNode.mType = DependencyNode.Type.LEFT;
                while (i < barrier.mWidgetsCount) {
                    ConstraintWidget constraintWidget2 = barrier.mWidgets[i];
                    if (allowsGoneWidget || constraintWidget2.getVisibility() != 8) {
                        DependencyNode dependencyNode2 = constraintWidget2.mHorizontalRun.start;
                        dependencyNode2.mDependencies.add(dependencyNode);
                        dependencyNode.mTargets.add(dependencyNode2);
                    }
                    i++;
                }
                addDependency$1(this.mWidget.mHorizontalRun.start);
                addDependency$1(this.mWidget.mHorizontalRun.end);
                return;
            }
            if (barrierType == 1) {
                dependencyNode.mType = DependencyNode.Type.RIGHT;
                while (i < barrier.mWidgetsCount) {
                    ConstraintWidget constraintWidget3 = barrier.mWidgets[i];
                    if (allowsGoneWidget || constraintWidget3.getVisibility() != 8) {
                        DependencyNode dependencyNode3 = constraintWidget3.mHorizontalRun.end;
                        dependencyNode3.mDependencies.add(dependencyNode);
                        dependencyNode.mTargets.add(dependencyNode3);
                    }
                    i++;
                }
                addDependency$1(this.mWidget.mHorizontalRun.start);
                addDependency$1(this.mWidget.mHorizontalRun.end);
                return;
            }
            if (barrierType == 2) {
                dependencyNode.mType = DependencyNode.Type.TOP;
                while (i < barrier.mWidgetsCount) {
                    ConstraintWidget constraintWidget4 = barrier.mWidgets[i];
                    if (allowsGoneWidget || constraintWidget4.getVisibility() != 8) {
                        DependencyNode dependencyNode4 = constraintWidget4.mVerticalRun.start;
                        dependencyNode4.mDependencies.add(dependencyNode);
                        dependencyNode.mTargets.add(dependencyNode4);
                    }
                    i++;
                }
                addDependency$1(this.mWidget.mVerticalRun.start);
                addDependency$1(this.mWidget.mVerticalRun.end);
                return;
            }
            if (barrierType != 3) {
                return;
            }
            dependencyNode.mType = DependencyNode.Type.BOTTOM;
            while (i < barrier.mWidgetsCount) {
                ConstraintWidget constraintWidget5 = barrier.mWidgets[i];
                if (allowsGoneWidget || constraintWidget5.getVisibility() != 8) {
                    DependencyNode dependencyNode5 = constraintWidget5.mVerticalRun.end;
                    dependencyNode5.mDependencies.add(dependencyNode);
                    dependencyNode.mTargets.add(dependencyNode5);
                }
                i++;
            }
            addDependency$1(this.mWidget.mVerticalRun.start);
            addDependency$1(this.mWidget.mVerticalRun.end);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void applyToWidget() {
        ConstraintWidget constraintWidget = this.mWidget;
        if (constraintWidget instanceof Barrier) {
            int barrierType = ((Barrier) constraintWidget).getBarrierType();
            DependencyNode dependencyNode = this.start;
            if (barrierType == 0 || barrierType == 1) {
                this.mWidget.setX(dependencyNode.value);
            } else {
                this.mWidget.setY(dependencyNode.value);
            }
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void clear() {
        this.mRunGroup = null;
        this.start.clear();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean supportsWrapComputation() {
        return false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public final void update(Dependency dependency) {
        Barrier barrier = (Barrier) this.mWidget;
        int barrierType = barrier.getBarrierType();
        DependencyNode dependencyNode = this.start;
        Iterator it = dependencyNode.mTargets.iterator();
        int i = 0;
        int i2 = -1;
        while (it.hasNext()) {
            int i3 = ((DependencyNode) it.next()).value;
            if (i2 == -1 || i3 < i2) {
                i2 = i3;
            }
            if (i < i3) {
                i = i3;
            }
        }
        if (barrierType == 0 || barrierType == 2) {
            dependencyNode.resolve(barrier.getMargin() + i2);
        } else {
            dependencyNode.resolve(barrier.getMargin() + i);
        }
    }
}
