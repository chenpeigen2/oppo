package com.android.systemui.biometrics.udfps;

import androidx.car.app.hardware.common.CarZone$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PreprocessedTouch {
    private final List<NormalizedTouchData> data;
    private final List<Integer> pointersOnSensor;
    public final int previousPointerOnSensorId;

    public PreprocessedTouch(List<NormalizedTouchData> list, int i, List<Integer> list2) {
        this.data = list;
        this.previousPointerOnSensorId = i;
        this.pointersOnSensor = list2;
    }

    public final List<NormalizedTouchData> component1() {
        return this.data;
    }

    public final List<Integer> component3() {
        return this.pointersOnSensor;
    }

    public final PreprocessedTouch copy(List<NormalizedTouchData> list, int i, List<Integer> list2) {
        return new PreprocessedTouch(list, i, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PreprocessedTouch)) {
            return false;
        }
        PreprocessedTouch preprocessedTouch = (PreprocessedTouch) obj;
        return Intrinsics.areEqual(this.data, preprocessedTouch.data) && this.previousPointerOnSensorId == preprocessedTouch.previousPointerOnSensorId && Intrinsics.areEqual(this.pointersOnSensor, preprocessedTouch.pointersOnSensor);
    }

    public final List<NormalizedTouchData> getData() {
        return this.data;
    }

    public final List<Integer> getPointersOnSensor() {
        return this.pointersOnSensor;
    }

    public final int getPreviousPointerOnSensorId() {
        return this.previousPointerOnSensorId;
    }

    public final int hashCode() {
        return this.pointersOnSensor.hashCode() + MonoSpline$$ExternalSyntheticOutline0.m(this.previousPointerOnSensorId, this.data.hashCode() * 31, 31);
    }

    public String toString() {
        List<NormalizedTouchData> list = this.data;
        List<Integer> list2 = this.pointersOnSensor;
        StringBuilder sb = new StringBuilder("PreprocessedTouch(data=");
        sb.append(list);
        sb.append(", previousPointerOnSensorId=");
        sb.append(this.previousPointerOnSensorId);
        sb.append(", pointersOnSensor=");
        return CarZone$$ExternalSyntheticOutline0.m(sb, list2, ")");
    }
}
