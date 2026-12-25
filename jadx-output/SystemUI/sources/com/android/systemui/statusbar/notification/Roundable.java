package com.android.systemui.statusbar.notification;

import androidx.collection.ArrayMap;
import androidx.compose.foundation.ClickableElement$$ExternalSyntheticOutline0;
import com.oplusos.systemui.common.util.collection.ArrayMapExtKt;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.ranges.IntRange;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface Roundable {
    default void applyRoundnessAndInvalidate() {
        getRoundableState().getTargetView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().invalidate();
    }

    default float getBottomCornerRadius() {
        return isUseZoomRadius() ? zoomBottomRadius() : getRoundableState().getBottomCornerRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    default float getBottomRoundness() {
        return getRoundableState().getBottomRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    default Set<SourceType> getBottomRoundnessSources() {
        ArrayMap bottomRoundnessMap = getRoundableState().getBottomRoundnessMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : bottomRoundnessMap.entrySet()) {
            if (((Number) entry.getValue()).floatValue() >= 0.5d) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }

    int getClipHeight();

    default float getMaxRadius() {
        return getRoundableState().getMaxRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    RoundableState getRoundableState();

    default float getTopCornerRadius() {
        return isUseZoomRadius() ? zoomTopRadius() : getRoundableState().getTopCornerRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    default float getTopRoundness() {
        return getRoundableState().getTopRoundness$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    default Set<SourceType> getTopRoundnessSources() {
        ArrayMap topRoundnessMap = getRoundableState().getTopRoundnessMap();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : topRoundnessMap.entrySet()) {
            if (((Number) entry.getValue()).floatValue() >= 0.5d) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap.keySet();
    }

    default float[] getUpdatedRadii() {
        float[] radiiBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core = getRoundableState().getRadiiBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
        updateRadii(getTopCornerRadius(), getBottomCornerRadius(), radiiBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core);
        return radiiBuffer$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core;
    }

    default boolean hasRoundedCorner() {
        return getTopRoundness() > 0.5f || getBottomRoundness() > 0.5f;
    }

    default boolean isUseZoomRadius() {
        return false;
    }

    default boolean requestBottomRoundness(float f, SourceType sourceType, boolean z) {
        ArrayMap bottomRoundnessMap = getRoundableState().getBottomRoundnessMap();
        Float f2 = (Float) ArrayMapExtKt.maxOrNull(bottomRoundnessMap);
        float fFloatValue = f2 != null ? f2.floatValue() : 0.0f;
        if (f == 0.0f) {
            bottomRoundnessMap.remove(sourceType);
        } else {
            bottomRoundnessMap.put(sourceType, Float.valueOf(f));
        }
        Float f3 = (Float) ArrayMapExtKt.maxOrNull(bottomRoundnessMap);
        float fFloatValue2 = f3 != null ? f3.floatValue() : 0.0f;
        if (fFloatValue == fFloatValue2) {
            return false;
        }
        getRoundableState().setBottomRoundness(fFloatValue2, (getRoundableState().isBottomAnimating() && (Math.abs(fFloatValue2 - fFloatValue) > 0.5f ? 1 : (Math.abs(fFloatValue2 - fFloatValue) == 0.5f ? 0 : -1)) > 0) || z);
        return true;
    }

    default boolean requestRoundness(float f, float f2, SourceType sourceType, boolean z) {
        if (f == f2) {
            ArrayMap topRoundnessMap = getRoundableState().getTopRoundnessMap();
            if (f == 0.0f) {
                topRoundnessMap.remove(sourceType);
            } else {
                topRoundnessMap.put(sourceType, Float.valueOf(f));
            }
            Float f3 = (Float) ArrayMapExtKt.maxOrNull(topRoundnessMap);
            float fFloatValue = f3 != null ? f3.floatValue() : 0.0f;
            ArrayMap bottomRoundnessMap = getRoundableState().getBottomRoundnessMap();
            if (f2 == 0.0f) {
                bottomRoundnessMap.remove(sourceType);
            } else {
                bottomRoundnessMap.put(sourceType, Float.valueOf(f2));
            }
            Float f4 = (Float) ArrayMapExtKt.maxOrNull(bottomRoundnessMap);
            if (fFloatValue == (f4 != null ? f4.floatValue() : 0.0f)) {
                getRoundableState().setRoundness(fFloatValue, (getRoundableState().isTopAnimating() || getRoundableState().isBottomAnimating() || getRoundableState().isRoundnessAnimating()) || z);
                return true;
            }
        }
        return requestTopRoundness(f, sourceType, z) || requestBottomRoundness(f2, sourceType, z);
    }

    default void requestRoundnessReset(SourceType sourceType) {
        requestRoundnessReset(sourceType, getRoundableState().getTargetView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isShown());
    }

    default boolean requestTopRoundness(float f, SourceType sourceType, boolean z) {
        ArrayMap topRoundnessMap = getRoundableState().getTopRoundnessMap();
        Float fM10855maxOrNull = CollectionsKt___CollectionsKt.m10855maxOrNull((Iterable<Float>) topRoundnessMap.values());
        float fFloatValue = fM10855maxOrNull != null ? fM10855maxOrNull.floatValue() : 0.0f;
        if (f == 0.0f) {
            topRoundnessMap.remove(sourceType);
        } else {
            topRoundnessMap.put(sourceType, Float.valueOf(f));
        }
        Float fM10855maxOrNull2 = CollectionsKt___CollectionsKt.m10855maxOrNull((Iterable<Float>) topRoundnessMap.values());
        float fFloatValue2 = fM10855maxOrNull2 != null ? fM10855maxOrNull2.floatValue() : 0.0f;
        if (fFloatValue == fFloatValue2) {
            return false;
        }
        getRoundableState().setTopRoundness(fFloatValue2, (getRoundableState().isTopAnimating() && (Math.abs(fFloatValue2 - fFloatValue) > 0.5f ? 1 : (Math.abs(fFloatValue2 - fFloatValue) == 0.5f ? 0 : -1)) > 0) || z);
        return true;
    }

    default void updateRadii(float f, float f2, float[] fArr) {
        if (fArr.length != 8) {
            Path$$ExternalSyntheticBUOutline0.m$1(ClickableElement$$ExternalSyntheticOutline0.m(fArr.length, "Unexpected radiiBuffer size "));
            return;
        }
        if (fArr[0] == f && fArr[4] == f2) {
            return;
        }
        Iterator it = new IntRange(0, 3, 1).iterator();
        while (it.hasNext()) {
            fArr[((IntIterator) it).nextInt()] = f;
        }
        Iterator it2 = new IntRange(4, 7, 1).iterator();
        while (it2.hasNext()) {
            fArr[((IntIterator) it2).nextInt()] = f2;
        }
    }

    default float zoomBottomRadius() {
        return getRoundableState().getBottomCornerRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    default float zoomTopRadius() {
        return getRoundableState().getTopCornerRadius$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core();
    }

    default void requestRoundnessReset(SourceType sourceType, boolean z) {
        requestRoundness(0.0f, 0.0f, sourceType, z);
    }

    default boolean requestBottomRoundness(float f, SourceType sourceType) {
        return requestBottomRoundness(f, sourceType, getRoundableState().getTargetView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isShown());
    }

    default boolean requestTopRoundness(float f, SourceType sourceType) {
        return requestTopRoundness(f, sourceType, getRoundableState().getTargetView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isShown());
    }

    default boolean requestRoundness(float f, float f2, SourceType sourceType) {
        return requestRoundness(f, f2, sourceType, getRoundableState().getTargetView$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core().isShown());
    }
}
