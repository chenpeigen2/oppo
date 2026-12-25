package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.HelperWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class VerticalWidgetRun extends WidgetRun {
    public final DependencyNode baseline;
    public BaselineDimensionDependency mBaselineDimension;

    public VerticalWidgetRun(ConstraintWidget constraintWidget) {
        super(constraintWidget);
        DependencyNode dependencyNode = new DependencyNode(this);
        this.baseline = dependencyNode;
        this.mBaselineDimension = null;
        this.start.mType = DependencyNode.Type.TOP;
        this.end.mType = DependencyNode.Type.BOTTOM;
        dependencyNode.mType = DependencyNode.Type.BASELINE;
        this.orientation = 1;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void apply() {
        ConstraintWidget parent;
        ConstraintWidget parent2;
        ConstraintWidget constraintWidget = this.mWidget;
        boolean z = constraintWidget.measured;
        DimensionDependency dimensionDependency = this.mDimension;
        if (z) {
            dimensionDependency.resolve(constraintWidget.getHeight());
        }
        boolean z2 = dimensionDependency.resolved;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_PARENT;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour2 = ConstraintWidget.DimensionBehaviour.FIXED;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour3 = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        DependencyNode dependencyNode = this.end;
        DependencyNode dependencyNode2 = this.start;
        if (!z2) {
            this.mDimensionBehavior = this.mWidget.getVerticalDimensionBehaviour();
            if (this.mWidget.mHasBaseline) {
                this.mBaselineDimension = new BaselineDimensionDependency(this);
            }
            ConstraintWidget.DimensionBehaviour dimensionBehaviour4 = this.mDimensionBehavior;
            if (dimensionBehaviour4 != dimensionBehaviour3) {
                if (dimensionBehaviour4 == dimensionBehaviour && (parent2 = this.mWidget.getParent()) != null && parent2.getVerticalDimensionBehaviour() == dimensionBehaviour2) {
                    int height = (parent2.getHeight() - this.mWidget.mTop.getMargin()) - this.mWidget.mBottom.getMargin();
                    WidgetRun.addTarget(dependencyNode2, parent2.mVerticalRun.start, this.mWidget.mTop.getMargin());
                    WidgetRun.addTarget(dependencyNode, parent2.mVerticalRun.end, -this.mWidget.mBottom.getMargin());
                    dimensionDependency.resolve(height);
                    return;
                }
                if (this.mDimensionBehavior == dimensionBehaviour2) {
                    dimensionDependency.resolve(this.mWidget.getHeight());
                }
            }
        } else if (this.mDimensionBehavior == dimensionBehaviour && (parent = this.mWidget.getParent()) != null && parent.getVerticalDimensionBehaviour() == dimensionBehaviour2) {
            WidgetRun.addTarget(dependencyNode2, parent.mVerticalRun.start, this.mWidget.mTop.getMargin());
            WidgetRun.addTarget(dependencyNode, parent.mVerticalRun.end, -this.mWidget.mBottom.getMargin());
            return;
        }
        boolean z3 = dimensionDependency.resolved;
        DependencyNode dependencyNode3 = this.baseline;
        if (z3) {
            ConstraintWidget constraintWidget2 = this.mWidget;
            if (constraintWidget2.measured) {
                ConstraintAnchor[] constraintAnchorArr = constraintWidget2.mListAnchors;
                ConstraintAnchor constraintAnchor = constraintAnchorArr[2];
                ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
                if (constraintAnchor2 != null && constraintAnchorArr[3].mTarget != null) {
                    boolean zIsInVerticalChain = constraintWidget2.isInVerticalChain();
                    ConstraintWidget constraintWidget3 = this.mWidget;
                    if (zIsInVerticalChain) {
                        dependencyNode2.mMargin = constraintWidget3.mListAnchors[2].getMargin();
                        dependencyNode.mMargin = -this.mWidget.mListAnchors[3].getMargin();
                    } else {
                        DependencyNode target = WidgetRun.getTarget(constraintWidget3.mListAnchors[2]);
                        if (target != null) {
                            WidgetRun.addTarget(dependencyNode2, target, this.mWidget.mListAnchors[2].getMargin());
                        }
                        DependencyNode target2 = WidgetRun.getTarget(this.mWidget.mListAnchors[3]);
                        if (target2 != null) {
                            WidgetRun.addTarget(dependencyNode, target2, -this.mWidget.mListAnchors[3].getMargin());
                        }
                        dependencyNode2.delegateToWidgetRun = true;
                        dependencyNode.delegateToWidgetRun = true;
                    }
                    ConstraintWidget constraintWidget4 = this.mWidget;
                    if (constraintWidget4.mHasBaseline) {
                        WidgetRun.addTarget(dependencyNode3, dependencyNode2, constraintWidget4.getBaselineDistance());
                        return;
                    }
                    return;
                }
                if (constraintAnchor2 != null) {
                    DependencyNode target3 = WidgetRun.getTarget(constraintAnchor);
                    if (target3 != null) {
                        WidgetRun.addTarget(dependencyNode2, target3, this.mWidget.mListAnchors[2].getMargin());
                        WidgetRun.addTarget(dependencyNode, dependencyNode2, dimensionDependency.value);
                        ConstraintWidget constraintWidget5 = this.mWidget;
                        if (constraintWidget5.mHasBaseline) {
                            WidgetRun.addTarget(dependencyNode3, dependencyNode2, constraintWidget5.getBaselineDistance());
                            return;
                        }
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor3 = constraintAnchorArr[3];
                if (constraintAnchor3.mTarget != null) {
                    DependencyNode target4 = WidgetRun.getTarget(constraintAnchor3);
                    if (target4 != null) {
                        WidgetRun.addTarget(dependencyNode, target4, -this.mWidget.mListAnchors[3].getMargin());
                        WidgetRun.addTarget(dependencyNode2, dependencyNode, -dimensionDependency.value);
                    }
                    ConstraintWidget constraintWidget6 = this.mWidget;
                    if (constraintWidget6.mHasBaseline) {
                        WidgetRun.addTarget(dependencyNode3, dependencyNode2, constraintWidget6.getBaselineDistance());
                        return;
                    }
                    return;
                }
                ConstraintAnchor constraintAnchor4 = constraintAnchorArr[4];
                if (constraintAnchor4.mTarget != null) {
                    DependencyNode target5 = WidgetRun.getTarget(constraintAnchor4);
                    if (target5 != null) {
                        WidgetRun.addTarget(dependencyNode3, target5, 0);
                        WidgetRun.addTarget(dependencyNode2, dependencyNode3, -this.mWidget.getBaselineDistance());
                        WidgetRun.addTarget(dependencyNode, dependencyNode2, dimensionDependency.value);
                        return;
                    }
                    return;
                }
                if ((constraintWidget2 instanceof HelperWidget) || constraintWidget2.getParent() == null || this.mWidget.getAnchor(ConstraintAnchor.Type.CENTER).mTarget != null) {
                    return;
                }
                WidgetRun.addTarget(dependencyNode2, this.mWidget.getParent().mVerticalRun.start, this.mWidget.getY());
                WidgetRun.addTarget(dependencyNode, dependencyNode2, dimensionDependency.value);
                ConstraintWidget constraintWidget7 = this.mWidget;
                if (constraintWidget7.mHasBaseline) {
                    WidgetRun.addTarget(dependencyNode3, dependencyNode2, constraintWidget7.getBaselineDistance());
                    return;
                }
                return;
            }
        }
        if (z3 || this.mDimensionBehavior != dimensionBehaviour3) {
            dimensionDependency.addDependency(this);
        } else {
            ConstraintWidget constraintWidget8 = this.mWidget;
            int i = constraintWidget8.mMatchConstraintDefaultHeight;
            if (i == 2) {
                ConstraintWidget parent3 = constraintWidget8.getParent();
                if (parent3 != null) {
                    DimensionDependency dimensionDependency2 = parent3.mVerticalRun.mDimension;
                    dimensionDependency.mTargets.add(dimensionDependency2);
                    dimensionDependency2.mDependencies.add(dimensionDependency);
                    dimensionDependency.delegateToWidgetRun = true;
                    dimensionDependency.mDependencies.add(dependencyNode2);
                    dimensionDependency.mDependencies.add(dependencyNode);
                }
            } else if (i == 3 && !constraintWidget8.isInVerticalChain()) {
                ConstraintWidget constraintWidget9 = this.mWidget;
                if (constraintWidget9.mMatchConstraintDefaultWidth != 3) {
                    DimensionDependency dimensionDependency3 = constraintWidget9.mHorizontalRun.mDimension;
                    dimensionDependency.mTargets.add(dimensionDependency3);
                    dimensionDependency3.mDependencies.add(dimensionDependency);
                    dimensionDependency.delegateToWidgetRun = true;
                    dimensionDependency.mDependencies.add(dependencyNode2);
                    dimensionDependency.mDependencies.add(dependencyNode);
                }
            }
        }
        ConstraintWidget constraintWidget10 = this.mWidget;
        ConstraintAnchor[] constraintAnchorArr2 = constraintWidget10.mListAnchors;
        ConstraintAnchor constraintAnchor5 = constraintAnchorArr2[2];
        ConstraintAnchor constraintAnchor6 = constraintAnchor5.mTarget;
        if (constraintAnchor6 != null && constraintAnchorArr2[3].mTarget != null) {
            boolean zIsInVerticalChain2 = constraintWidget10.isInVerticalChain();
            ConstraintWidget constraintWidget11 = this.mWidget;
            if (zIsInVerticalChain2) {
                dependencyNode2.mMargin = constraintWidget11.mListAnchors[2].getMargin();
                dependencyNode.mMargin = -this.mWidget.mListAnchors[3].getMargin();
            } else {
                DependencyNode target6 = WidgetRun.getTarget(constraintWidget11.mListAnchors[2]);
                DependencyNode target7 = WidgetRun.getTarget(this.mWidget.mListAnchors[3]);
                if (target6 != null) {
                    target6.addDependency(this);
                }
                if (target7 != null) {
                    target7.addDependency(this);
                }
                this.mRunType = WidgetRun.RunType.CENTER;
            }
            if (this.mWidget.mHasBaseline) {
                addTarget(dependencyNode3, dependencyNode2, 1, this.mBaselineDimension);
            }
        } else if (constraintAnchor6 != null) {
            DependencyNode target8 = WidgetRun.getTarget(constraintAnchor5);
            if (target8 != null) {
                WidgetRun.addTarget(dependencyNode2, target8, this.mWidget.mListAnchors[2].getMargin());
                addTarget(dependencyNode, dependencyNode2, 1, dimensionDependency);
                if (this.mWidget.mHasBaseline) {
                    addTarget(dependencyNode3, dependencyNode2, 1, this.mBaselineDimension);
                }
                if (this.mDimensionBehavior == dimensionBehaviour3 && this.mWidget.getDimensionRatio() > 0.0f) {
                    HorizontalWidgetRun horizontalWidgetRun = this.mWidget.mHorizontalRun;
                    if (horizontalWidgetRun.mDimensionBehavior == dimensionBehaviour3) {
                        horizontalWidgetRun.mDimension.mDependencies.add(dimensionDependency);
                        dimensionDependency.mTargets.add(this.mWidget.mHorizontalRun.mDimension);
                        dimensionDependency.updateDelegate = this;
                    }
                }
            }
        } else {
            ConstraintAnchor constraintAnchor7 = constraintAnchorArr2[3];
            if (constraintAnchor7.mTarget != null) {
                DependencyNode target9 = WidgetRun.getTarget(constraintAnchor7);
                if (target9 != null) {
                    WidgetRun.addTarget(dependencyNode, target9, -this.mWidget.mListAnchors[3].getMargin());
                    addTarget(dependencyNode2, dependencyNode, -1, dimensionDependency);
                    if (this.mWidget.mHasBaseline) {
                        addTarget(dependencyNode3, dependencyNode2, 1, this.mBaselineDimension);
                    }
                }
            } else {
                ConstraintAnchor constraintAnchor8 = constraintAnchorArr2[4];
                if (constraintAnchor8.mTarget != null) {
                    DependencyNode target10 = WidgetRun.getTarget(constraintAnchor8);
                    if (target10 != null) {
                        WidgetRun.addTarget(dependencyNode3, target10, 0);
                        addTarget(dependencyNode2, dependencyNode3, -1, this.mBaselineDimension);
                        addTarget(dependencyNode, dependencyNode2, 1, dimensionDependency);
                    }
                } else if (!(constraintWidget10 instanceof HelperWidget) && constraintWidget10.getParent() != null) {
                    WidgetRun.addTarget(dependencyNode2, this.mWidget.getParent().mVerticalRun.start, this.mWidget.getY());
                    addTarget(dependencyNode, dependencyNode2, 1, dimensionDependency);
                    if (this.mWidget.mHasBaseline) {
                        addTarget(dependencyNode3, dependencyNode2, 1, this.mBaselineDimension);
                    }
                    if (this.mDimensionBehavior == dimensionBehaviour3 && this.mWidget.getDimensionRatio() > 0.0f) {
                        HorizontalWidgetRun horizontalWidgetRun2 = this.mWidget.mHorizontalRun;
                        if (horizontalWidgetRun2.mDimensionBehavior == dimensionBehaviour3) {
                            horizontalWidgetRun2.mDimension.mDependencies.add(dimensionDependency);
                            dimensionDependency.mTargets.add(this.mWidget.mHorizontalRun.mDimension);
                            dimensionDependency.updateDelegate = this;
                        }
                    }
                }
            }
        }
        if (((ArrayList) dimensionDependency.mTargets).size() == 0) {
            dimensionDependency.readyToSolve = true;
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void applyToWidget() {
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            this.mWidget.setY(dependencyNode.value);
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void clear() {
        this.mRunGroup = null;
        this.start.clear();
        this.end.clear();
        this.baseline.clear();
        this.mDimension.clear();
        this.mResolved = false;
    }

    public final void reset() {
        this.mResolved = false;
        DependencyNode dependencyNode = this.start;
        dependencyNode.clear();
        dependencyNode.resolved = false;
        DependencyNode dependencyNode2 = this.end;
        dependencyNode2.clear();
        dependencyNode2.resolved = false;
        DependencyNode dependencyNode3 = this.baseline;
        dependencyNode3.clear();
        dependencyNode3.resolved = false;
        this.mDimension.resolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean supportsWrapComputation() {
        return this.mDimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT || this.mWidget.mMatchConstraintDefaultHeight == 0;
    }

    public final String toString() {
        return "VerticalRun " + this.mWidget.getDebugName();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public final void update(Dependency dependency) {
        float f;
        float dimensionRatio;
        int dimensionRatio2;
        if (this.mRunType.ordinal() == 3) {
            ConstraintWidget constraintWidget = this.mWidget;
            updateRunCenter(constraintWidget.mTop, constraintWidget.mBottom, 1);
            return;
        }
        DimensionDependency dimensionDependency = this.mDimension;
        boolean z = dimensionDependency.readyToSolve;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
        if (z && !dimensionDependency.resolved && this.mDimensionBehavior == dimensionBehaviour) {
            ConstraintWidget constraintWidget2 = this.mWidget;
            int i = constraintWidget2.mMatchConstraintDefaultHeight;
            if (i == 2) {
                ConstraintWidget parent = constraintWidget2.getParent();
                if (parent != null) {
                    if (parent.mVerticalRun.mDimension.resolved) {
                        dimensionDependency.resolve((int) ((r1.value * this.mWidget.mMatchConstraintPercentHeight) + 0.5f));
                    }
                }
            } else if (i == 3 && constraintWidget2.mHorizontalRun.mDimension.resolved) {
                int dimensionRatioSide = constraintWidget2.getDimensionRatioSide();
                if (dimensionRatioSide != -1) {
                    if (dimensionRatioSide == 0) {
                        dimensionRatio2 = (int) ((this.mWidget.getDimensionRatio() * r1.mHorizontalRun.mDimension.value) + 0.5f);
                    } else if (dimensionRatioSide != 1) {
                        dimensionRatio2 = 0;
                    } else {
                        ConstraintWidget constraintWidget3 = this.mWidget;
                        f = constraintWidget3.mHorizontalRun.mDimension.value;
                        dimensionRatio = constraintWidget3.getDimensionRatio();
                    }
                    dimensionDependency.resolve(dimensionRatio2);
                } else {
                    ConstraintWidget constraintWidget4 = this.mWidget;
                    f = constraintWidget4.mHorizontalRun.mDimension.value;
                    dimensionRatio = constraintWidget4.getDimensionRatio();
                }
                dimensionRatio2 = (int) ((f / dimensionRatio) + 0.5f);
                dimensionDependency.resolve(dimensionRatio2);
            }
        }
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.readyToSolve) {
            DependencyNode dependencyNode2 = this.end;
            if (dependencyNode2.readyToSolve) {
                if (dependencyNode.resolved && dependencyNode2.resolved && dimensionDependency.resolved) {
                    return;
                }
                if (!dimensionDependency.resolved && this.mDimensionBehavior == dimensionBehaviour) {
                    ConstraintWidget constraintWidget5 = this.mWidget;
                    if (constraintWidget5.mMatchConstraintDefaultWidth == 0 && !constraintWidget5.isInVerticalChain()) {
                        DependencyNode dependencyNode3 = (DependencyNode) ((ArrayList) dependencyNode.mTargets).get(0);
                        DependencyNode dependencyNode4 = (DependencyNode) ((ArrayList) dependencyNode2.mTargets).get(0);
                        int i2 = dependencyNode3.value + dependencyNode.mMargin;
                        int i3 = dependencyNode4.value + dependencyNode2.mMargin;
                        dependencyNode.resolve(i2);
                        dependencyNode2.resolve(i3);
                        dimensionDependency.resolve(i3 - i2);
                        return;
                    }
                }
                if (!dimensionDependency.resolved && this.mDimensionBehavior == dimensionBehaviour && this.matchConstraintsType == 1 && ((ArrayList) dependencyNode.mTargets).size() > 0 && ((ArrayList) dependencyNode2.mTargets).size() > 0) {
                    DependencyNode dependencyNode5 = (DependencyNode) ((ArrayList) dependencyNode.mTargets).get(0);
                    int i4 = (((DependencyNode) ((ArrayList) dependencyNode2.mTargets).get(0)).value + dependencyNode2.mMargin) - (dependencyNode5.value + dependencyNode.mMargin);
                    int i5 = dimensionDependency.wrapValue;
                    if (i4 < i5) {
                        dimensionDependency.resolve(i4);
                    } else {
                        dimensionDependency.resolve(i5);
                    }
                }
                if (dimensionDependency.resolved && ((ArrayList) dependencyNode.mTargets).size() > 0 && ((ArrayList) dependencyNode2.mTargets).size() > 0) {
                    DependencyNode dependencyNode6 = (DependencyNode) ((ArrayList) dependencyNode.mTargets).get(0);
                    DependencyNode dependencyNode7 = (DependencyNode) ((ArrayList) dependencyNode2.mTargets).get(0);
                    int i6 = dependencyNode6.value + dependencyNode.mMargin;
                    int i7 = dependencyNode7.value + dependencyNode2.mMargin;
                    float verticalBiasPercent = this.mWidget.getVerticalBiasPercent();
                    if (dependencyNode6 == dependencyNode7) {
                        i6 = dependencyNode6.value;
                        i7 = dependencyNode7.value;
                        verticalBiasPercent = 0.5f;
                    }
                    dependencyNode.resolve((int) ((((i7 - i6) - dimensionDependency.value) * verticalBiasPercent) + i6 + 0.5f));
                    dependencyNode2.resolve(dependencyNode.value + dimensionDependency.value);
                }
            }
        }
    }
}
