package androidx.constraintlayout.core.widgets.analyzer;

import androidx.compose.material3.internal.colorUtil.Cam$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ChainRun extends WidgetRun {
    public int mChainStyle;
    public final ArrayList mWidgets;

    public ChainRun(ConstraintWidget constraintWidget, int i) {
        ConstraintWidget constraintWidget2;
        ArrayList arrayList;
        super(constraintWidget);
        this.mWidgets = new ArrayList();
        this.orientation = i;
        ConstraintWidget constraintWidget3 = this.mWidget;
        ConstraintWidget previousChainMember = constraintWidget3.getPreviousChainMember(i);
        while (true) {
            ConstraintWidget constraintWidget4 = previousChainMember;
            constraintWidget2 = constraintWidget3;
            constraintWidget3 = constraintWidget4;
            if (constraintWidget3 == null) {
                break;
            } else {
                previousChainMember = constraintWidget3.getPreviousChainMember(this.orientation);
            }
        }
        this.mWidget = constraintWidget2;
        ArrayList arrayList2 = this.mWidgets;
        int i2 = this.orientation;
        arrayList2.add(i2 == 0 ? constraintWidget2.mHorizontalRun : i2 == 1 ? constraintWidget2.mVerticalRun : null);
        ConstraintWidget nextChainMember = constraintWidget2.getNextChainMember(this.orientation);
        while (true) {
            arrayList = this.mWidgets;
            if (nextChainMember == null) {
                break;
            }
            int i3 = this.orientation;
            arrayList.add(i3 == 0 ? nextChainMember.mHorizontalRun : i3 == 1 ? nextChainMember.mVerticalRun : null);
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            WidgetRun widgetRun = (WidgetRun) obj;
            int i5 = this.orientation;
            if (i5 == 0) {
                widgetRun.mWidget.horizontalChainRun = this;
            } else if (i5 == 1) {
                widgetRun.mWidget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.mWidget.getParent()).mIsRtl && this.mWidgets.size() > 1) {
            this.mWidget = ((WidgetRun) OpaqueKey$$ExternalSyntheticOutline0.m(this.mWidgets, 1)).mWidget;
        }
        int i6 = this.orientation;
        ConstraintWidget constraintWidget5 = this.mWidget;
        this.mChainStyle = i6 == 0 ? constraintWidget5.getHorizontalChainStyle() : constraintWidget5.getVerticalChainStyle();
    }

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i = 0; i < this.mWidgets.size(); i++) {
            WidgetRun widgetRun = (WidgetRun) this.mWidgets.get(i);
            if (widgetRun.mWidget.getVisibility() != 8) {
                return widgetRun.mWidget;
            }
        }
        return null;
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.mWidgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = (WidgetRun) this.mWidgets.get(size);
            if (widgetRun.mWidget.getVisibility() != 8) {
                return widgetRun.mWidget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void apply() {
        ArrayList arrayList = this.mWidgets;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((WidgetRun) obj).apply();
        }
        int size2 = this.mWidgets.size();
        if (size2 < 1) {
            return;
        }
        ConstraintWidget constraintWidget = ((WidgetRun) this.mWidgets.get(0)).mWidget;
        ConstraintWidget constraintWidget2 = ((WidgetRun) this.mWidgets.get(size2 - 1)).mWidget;
        int i2 = this.orientation;
        DependencyNode dependencyNode = this.end;
        DependencyNode dependencyNode2 = this.start;
        if (i2 == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = WidgetRun.getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                WidgetRun.addTarget(dependencyNode2, target, margin);
            }
            DependencyNode target2 = WidgetRun.getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                WidgetRun.addTarget(dependencyNode, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = WidgetRun.getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                WidgetRun.addTarget(dependencyNode2, target3, margin3);
            }
            DependencyNode target4 = WidgetRun.getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                WidgetRun.addTarget(dependencyNode, target4, -margin4);
            }
        }
        dependencyNode2.updateDelegate = this;
        dependencyNode.updateDelegate = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void applyToWidget() {
        for (int i = 0; i < this.mWidgets.size(); i++) {
            ((WidgetRun) this.mWidgets.get(i)).applyToWidget();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final void clear() {
        this.mRunGroup = null;
        ArrayList arrayList = this.mWidgets;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((WidgetRun) obj).clear();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long getWrapDimension() {
        int size = this.mWidgets.size();
        long wrapDimension = 0;
        for (int i = 0; i < size; i++) {
            wrapDimension = r4.end.mMargin + ((WidgetRun) this.mWidgets.get(i)).getWrapDimension() + wrapDimension + r4.start.mMargin;
        }
        return wrapDimension;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public final boolean supportsWrapComputation() {
        int size = this.mWidgets.size();
        for (int i = 0; i < size; i++) {
            if (!((WidgetRun) this.mWidgets.get(i)).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        ArrayList arrayList = this.mWidgets;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            sb.append("<");
            sb.append((WidgetRun) obj);
            sb.append("> ");
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.Dependency
    public final void update(Dependency dependency) {
        int i;
        int i2;
        ConstraintWidget.DimensionBehaviour dimensionBehaviour;
        boolean z;
        float f;
        float f2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        float f3;
        int i9;
        int i10;
        float f4;
        int i11;
        int i12;
        float f5;
        boolean z2;
        boolean z3;
        int i13;
        DependencyNode dependencyNode = this.start;
        if (dependencyNode.resolved) {
            DependencyNode dependencyNode2 = this.end;
            if (dependencyNode2.resolved) {
                ConstraintWidget parent = this.mWidget.getParent();
                boolean z4 = parent instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) parent).mIsRtl : false;
                int i14 = dependencyNode2.value - dependencyNode.value;
                int size = this.mWidgets.size();
                int i15 = 0;
                while (true) {
                    i = -1;
                    i2 = 8;
                    if (i15 >= size) {
                        i15 = -1;
                        break;
                    } else if (((WidgetRun) this.mWidgets.get(i15)).mWidget.getVisibility() != 8) {
                        break;
                    } else {
                        i15++;
                    }
                }
                int i16 = size - 1;
                int i17 = i16;
                while (true) {
                    if (i17 < 0) {
                        break;
                    }
                    if (((WidgetRun) this.mWidgets.get(i17)).mWidget.getVisibility() != 8) {
                        i = i17;
                        break;
                    }
                    i17--;
                }
                int i18 = 0;
                while (true) {
                    dimensionBehaviour = ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                    if (i18 >= 2) {
                        z = z4;
                        f = 0.0f;
                        f2 = 0.0f;
                        i3 = 0;
                        i4 = 0;
                        i5 = 0;
                        break;
                    }
                    f = 0.0f;
                    i4 = 0;
                    int i19 = 0;
                    i11 = 0;
                    i12 = 0;
                    f5 = 0.0f;
                    while (i19 < size) {
                        WidgetRun widgetRun = (WidgetRun) this.mWidgets.get(i19);
                        if (widgetRun.mWidget.getVisibility() == i2) {
                            z2 = z4;
                        } else {
                            i12++;
                            if (i19 > 0 && i19 >= i15) {
                                i4 += widgetRun.start.mMargin;
                            }
                            DimensionDependency dimensionDependency = widgetRun.mDimension;
                            int i20 = dimensionDependency.value;
                            z2 = z4;
                            boolean z5 = widgetRun.mDimensionBehavior != dimensionBehaviour;
                            if (z5) {
                                int i21 = this.orientation;
                                z3 = z5;
                                if (i21 == 0 && !widgetRun.mWidget.mHorizontalRun.mDimension.resolved) {
                                    return;
                                }
                                if (i21 == 1 && !widgetRun.mWidget.mVerticalRun.mDimension.resolved) {
                                    return;
                                } else {
                                    i13 = i4;
                                }
                            } else {
                                z3 = z5;
                                i13 = i4;
                                if (widgetRun.matchConstraintsType == 1 && i18 == 0) {
                                    i20 = dimensionDependency.wrapValue;
                                    i11++;
                                } else if (dimensionDependency.resolved) {
                                }
                                z3 = true;
                            }
                            if (z3) {
                                i4 = i13 + i20;
                            } else {
                                i11++;
                                float f6 = widgetRun.mWidget.mWeight[this.orientation];
                                if (f6 >= 0.0f) {
                                    f5 += f6;
                                }
                                i4 = i13;
                            }
                            if (i19 < i16 && i19 < i) {
                                i4 += -widgetRun.end.mMargin;
                            }
                        }
                        i19++;
                        z4 = z2;
                        i2 = 8;
                    }
                    z = z4;
                    if (i4 < i14 || i11 == 0) {
                        break;
                    }
                    i18++;
                    z4 = z;
                    i2 = 8;
                }
                i3 = i11;
                i5 = i12;
                f2 = f5;
                int i22 = dependencyNode.value;
                if (z) {
                    i22 = dependencyNode2.value;
                }
                if (i4 > i14) {
                    i22 = z ? i22 + ((int) (((i4 - i14) / 2.0f) + 0.5f)) : i22 - ((int) (((i4 - i14) / 2.0f) + 0.5f));
                }
                if (i3 > 0) {
                    float f7 = i14 - i4;
                    int i23 = (int) ((f7 / i3) + 0.5f);
                    int i24 = 0;
                    int i25 = 0;
                    while (i24 < size) {
                        WidgetRun widgetRun2 = (WidgetRun) this.mWidgets.get(i24);
                        int i26 = i22;
                        ConstraintWidget constraintWidget = widgetRun2.mWidget;
                        DimensionDependency dimensionDependency2 = widgetRun2.mDimension;
                        int i27 = i3;
                        int i28 = i4;
                        if (constraintWidget.getVisibility() == 8 || widgetRun2.mDimensionBehavior != dimensionBehaviour || dimensionDependency2.resolved) {
                            f3 = f2;
                            f4 = f7;
                        } else {
                            int iM$1 = f2 > f ? (int) Cam$$ExternalSyntheticOutline0.m$1(widgetRun2.mWidget.mWeight[this.orientation], f7, f2, 0.5f) : i23;
                            int i29 = this.orientation;
                            ConstraintWidget constraintWidget2 = widgetRun2.mWidget;
                            if (i29 == 0) {
                                f3 = f2;
                                i9 = constraintWidget2.mMatchConstraintMaxWidth;
                                i10 = constraintWidget2.mMatchConstraintMinWidth;
                            } else {
                                f3 = f2;
                                i9 = constraintWidget2.mMatchConstraintMaxHeight;
                                i10 = constraintWidget2.mMatchConstraintMinHeight;
                            }
                            f4 = f7;
                            int iMax = Math.max(i10, widgetRun2.matchConstraintsType == 1 ? Math.min(iM$1, dimensionDependency2.wrapValue) : iM$1);
                            if (i9 > 0) {
                                iMax = Math.min(i9, iMax);
                            }
                            if (iMax != iM$1) {
                                i25++;
                                iM$1 = iMax;
                            }
                            dimensionDependency2.resolve(iM$1);
                        }
                        i24++;
                        i22 = i26;
                        i4 = i28;
                        i3 = i27;
                        f2 = f3;
                        f7 = f4;
                    }
                    i6 = i22;
                    int i30 = i3;
                    int i31 = i4;
                    if (i25 > 0) {
                        i3 = i30 - i25;
                        i4 = 0;
                        for (int i32 = 0; i32 < size; i32++) {
                            WidgetRun widgetRun3 = (WidgetRun) this.mWidgets.get(i32);
                            if (widgetRun3.mWidget.getVisibility() != 8) {
                                if (i32 > 0 && i32 >= i15) {
                                    i4 += widgetRun3.start.mMargin;
                                }
                                i4 += widgetRun3.mDimension.value;
                                if (i32 < i16 && i32 < i) {
                                    i4 += -widgetRun3.end.mMargin;
                                }
                            }
                        }
                    } else {
                        i4 = i31;
                        i3 = i30;
                    }
                    i8 = 2;
                    if (this.mChainStyle == 2 && i25 == 0) {
                        i7 = 0;
                        this.mChainStyle = 0;
                    } else {
                        i7 = 0;
                    }
                } else {
                    i6 = i22;
                    i7 = 0;
                    i8 = 2;
                }
                if (i4 > i14) {
                    this.mChainStyle = i8;
                }
                if (i5 > 0 && i3 == 0 && i15 == i) {
                    this.mChainStyle = i8;
                }
                int i33 = this.mChainStyle;
                if (i33 == 1) {
                    int i34 = i5 > 1 ? (i14 - i4) / (i5 - 1) : i5 == 1 ? (i14 - i4) / 2 : i7;
                    if (i3 > 0) {
                        i34 = i7;
                    }
                    int i35 = i6;
                    for (int i36 = i7; i36 < size; i36++) {
                        WidgetRun widgetRun4 = (WidgetRun) this.mWidgets.get(z ? size - (i36 + 1) : i36);
                        ConstraintWidget constraintWidget3 = widgetRun4.mWidget;
                        DependencyNode dependencyNode3 = widgetRun4.end;
                        DependencyNode dependencyNode4 = widgetRun4.start;
                        if (constraintWidget3.getVisibility() == 8) {
                            dependencyNode4.resolve(i35);
                            dependencyNode3.resolve(i35);
                        } else {
                            if (i36 > 0) {
                                i35 = z ? i35 - i34 : i35 + i34;
                            }
                            if (i36 > 0 && i36 >= i15) {
                                i35 = z ? i35 - dependencyNode4.mMargin : i35 + dependencyNode4.mMargin;
                            }
                            if (z) {
                                dependencyNode3.resolve(i35);
                            } else {
                                dependencyNode4.resolve(i35);
                            }
                            DimensionDependency dimensionDependency3 = widgetRun4.mDimension;
                            int i37 = dimensionDependency3.value;
                            if (widgetRun4.mDimensionBehavior == dimensionBehaviour && widgetRun4.matchConstraintsType == 1) {
                                i37 = dimensionDependency3.wrapValue;
                            }
                            i35 = z ? i35 - i37 : i35 + i37;
                            if (z) {
                                dependencyNode4.resolve(i35);
                            } else {
                                dependencyNode3.resolve(i35);
                            }
                            widgetRun4.mResolved = true;
                            if (i36 < i16 && i36 < i) {
                                i35 = z ? i35 - (-dependencyNode3.mMargin) : i35 + (-dependencyNode3.mMargin);
                            }
                        }
                    }
                    return;
                }
                if (i33 == 0) {
                    int i38 = (i14 - i4) / (i5 + 1);
                    if (i3 > 0) {
                        i38 = i7;
                    }
                    int i39 = i6;
                    for (int i40 = i7; i40 < size; i40++) {
                        WidgetRun widgetRun5 = (WidgetRun) this.mWidgets.get(z ? size - (i40 + 1) : i40);
                        ConstraintWidget constraintWidget4 = widgetRun5.mWidget;
                        DependencyNode dependencyNode5 = widgetRun5.end;
                        DependencyNode dependencyNode6 = widgetRun5.start;
                        if (constraintWidget4.getVisibility() == 8) {
                            dependencyNode6.resolve(i39);
                            dependencyNode5.resolve(i39);
                        } else {
                            int i41 = z ? i39 - i38 : i39 + i38;
                            if (i40 > 0 && i40 >= i15) {
                                i41 = z ? i41 - dependencyNode6.mMargin : i41 + dependencyNode6.mMargin;
                            }
                            if (z) {
                                dependencyNode5.resolve(i41);
                            } else {
                                dependencyNode6.resolve(i41);
                            }
                            DimensionDependency dimensionDependency4 = widgetRun5.mDimension;
                            int iMin = dimensionDependency4.value;
                            if (widgetRun5.mDimensionBehavior == dimensionBehaviour && widgetRun5.matchConstraintsType == 1) {
                                iMin = Math.min(iMin, dimensionDependency4.wrapValue);
                            }
                            i39 = z ? i41 - iMin : i41 + iMin;
                            if (z) {
                                dependencyNode6.resolve(i39);
                            } else {
                                dependencyNode5.resolve(i39);
                            }
                            if (i40 < i16 && i40 < i) {
                                i39 = z ? i39 - (-dependencyNode5.mMargin) : i39 + (-dependencyNode5.mMargin);
                            }
                        }
                    }
                    return;
                }
                if (i33 == 2) {
                    int i42 = this.orientation;
                    ConstraintWidget constraintWidget5 = this.mWidget;
                    float horizontalBiasPercent = i42 == 0 ? constraintWidget5.getHorizontalBiasPercent() : constraintWidget5.getVerticalBiasPercent();
                    if (z) {
                        horizontalBiasPercent = 1.0f - horizontalBiasPercent;
                    }
                    int i43 = (int) (((i14 - i4) * horizontalBiasPercent) + 0.5f);
                    if (i43 < 0 || i3 > 0) {
                        i43 = i7;
                    }
                    int i44 = z ? i6 - i43 : i6 + i43;
                    for (int i45 = i7; i45 < size; i45++) {
                        WidgetRun widgetRun6 = (WidgetRun) this.mWidgets.get(z ? size - (i45 + 1) : i45);
                        ConstraintWidget constraintWidget6 = widgetRun6.mWidget;
                        DependencyNode dependencyNode7 = widgetRun6.end;
                        DependencyNode dependencyNode8 = widgetRun6.start;
                        if (constraintWidget6.getVisibility() == 8) {
                            dependencyNode8.resolve(i44);
                            dependencyNode7.resolve(i44);
                        } else {
                            if (i45 > 0 && i45 >= i15) {
                                i44 = z ? i44 - dependencyNode8.mMargin : i44 + dependencyNode8.mMargin;
                            }
                            if (z) {
                                dependencyNode7.resolve(i44);
                            } else {
                                dependencyNode8.resolve(i44);
                            }
                            DimensionDependency dimensionDependency5 = widgetRun6.mDimension;
                            int i46 = dimensionDependency5.value;
                            if (widgetRun6.mDimensionBehavior == dimensionBehaviour && widgetRun6.matchConstraintsType == 1) {
                                i46 = dimensionDependency5.wrapValue;
                            }
                            i44 = z ? i44 - i46 : i44 + i46;
                            if (z) {
                                dependencyNode8.resolve(i44);
                            } else {
                                dependencyNode7.resolve(i44);
                            }
                            if (i45 < i16 && i45 < i) {
                                i44 = z ? i44 - (-dependencyNode7.mMargin) : i44 + (-dependencyNode7.mMargin);
                            }
                        }
                    }
                }
            }
        }
    }
}
