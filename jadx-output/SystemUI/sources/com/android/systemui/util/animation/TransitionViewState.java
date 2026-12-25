package com.android.systemui.util.animation;

import android.graphics.PointF;
import android.view.View;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class TransitionViewState {
    public int height;
    public int measureHeight;
    public int measureWidth;
    public int width;
    private Map<Integer, WidgetState> widgetStates = new LinkedHashMap();
    public float alpha = 1.0f;
    private final PointF translation = new PointF();
    private final PointF contentTranslation = new PointF();

    public final TransitionViewState copy(TransitionViewState transitionViewState) {
        if (transitionViewState == null) {
            transitionViewState = new TransitionViewState();
        }
        transitionViewState.width = this.width;
        transitionViewState.height = this.height;
        transitionViewState.measureHeight = this.measureHeight;
        transitionViewState.measureWidth = this.measureWidth;
        transitionViewState.alpha = this.alpha;
        PointF pointF = transitionViewState.translation;
        PointF pointF2 = this.translation;
        pointF.set(pointF2.x, pointF2.y);
        PointF pointF3 = transitionViewState.contentTranslation;
        PointF pointF4 = this.contentTranslation;
        pointF3.set(pointF4.x, pointF4.y);
        for (Map.Entry<Integer, WidgetState> entry : this.widgetStates.entrySet()) {
            Map<Integer, WidgetState> map = transitionViewState.widgetStates;
            Integer key = entry.getKey();
            WidgetState value = entry.getValue();
            map.put(key, value.copy(value.x, value.y, value.width, value.height, value.measureWidth, value.measureHeight, value.alpha, value.scale, value.gone));
        }
        return transitionViewState;
    }

    public final float getAlpha() {
        return this.alpha;
    }

    public final PointF getContentTranslation() {
        return this.contentTranslation;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getMeasureHeight() {
        return this.measureHeight;
    }

    public final int getMeasureWidth() {
        return this.measureWidth;
    }

    public final PointF getTranslation() {
        return this.translation;
    }

    public final Map<Integer, WidgetState> getWidgetStates() {
        return this.widgetStates;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void initFromLayout(TransitionLayout transitionLayout) {
        int childCount = transitionLayout.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = transitionLayout.getChildAt(i);
            Map<Integer, WidgetState> map = this.widgetStates;
            Integer numValueOf = Integer.valueOf(childAt.getId());
            WidgetState widgetState = map.get(numValueOf);
            if (widgetState == null) {
                widgetState = new WidgetState(384);
                map.put(numValueOf, widgetState);
            }
            widgetState.initFromLayout(childAt);
        }
        this.width = transitionLayout.getMeasuredWidth();
        int measuredHeight = transitionLayout.getMeasuredHeight();
        this.height = measuredHeight;
        this.measureWidth = this.width;
        this.measureHeight = measuredHeight;
        this.translation.set(0.0f, 0.0f);
        this.contentTranslation.set(0.0f, 0.0f);
        this.alpha = 1.0f;
    }

    public final void setAlpha(float f) {
        this.alpha = f;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setMeasureHeight(int i) {
        this.measureHeight = i;
    }

    public final void setMeasureWidth(int i) {
        this.measureWidth = i;
    }

    public final void setWidgetStates(Map<Integer, WidgetState> map) {
        this.widgetStates = map;
    }

    public final void setWidth(int i) {
        this.width = i;
    }
}
