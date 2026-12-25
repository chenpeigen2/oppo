package com.android.systemui.biometrics.udfps;

import android.support.v4.content.FileProvider$$ExternalSyntheticOutline0;
import android.view.MotionEvent;
import com.android.systemui.biometrics.shared.model.UdfpsOverlayParams;
import com.android.systemui.biometrics.udfps.TouchProcessorResult;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class SinglePointerTouchProcessor implements TouchProcessor {
    private final OverlapDetector overlapDetector;

    public SinglePointerTouchProcessor(OverlapDetector overlapDetector) {
        this.overlapDetector = overlapDetector;
    }

    public static final PreprocessedTouch processTouch$preprocess(MotionEvent motionEvent, int i, UdfpsOverlayParams udfpsOverlayParams, SinglePointerTouchProcessor singlePointerTouchProcessor) {
        int pointerCount = motionEvent.getPointerCount();
        ArrayList arrayList = new ArrayList(pointerCount);
        int i2 = 0;
        for (int i3 = 0; i3 < pointerCount; i3++) {
            arrayList.add(SinglePointerTouchProcessorKt.access$normalize(motionEvent, i3, udfpsOverlayParams));
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (singlePointerTouchProcessor.overlapDetector.isGoodOverlap((NormalizedTouchData) obj, udfpsOverlayParams.getNativeSensorBounds(), udfpsOverlayParams.getNativeOverlayBounds())) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
        int size2 = arrayList2.size();
        while (i2 < size2) {
            Object obj2 = arrayList2.get(i2);
            i2++;
            arrayList3.add(Integer.valueOf(((NormalizedTouchData) obj2).getPointerId()));
        }
        return new PreprocessedTouch(arrayList, i, arrayList3);
    }

    public final OverlapDetector getOverlapDetector() {
        return this.overlapDetector;
    }

    @Override // com.android.systemui.biometrics.udfps.TouchProcessor
    public TouchProcessorResult processTouch(MotionEvent motionEvent, int i, UdfpsOverlayParams udfpsOverlayParams) {
        Object next;
        Object obj = null;
        switch (motionEvent.getActionMasked()) {
            case 0:
            case 2:
            case 5:
            case 7:
            case 9:
                PreprocessedTouch preprocessedTouchProcessTouch$preprocess = processTouch$preprocess(motionEvent, i, udfpsOverlayParams, this);
                int i2 = SinglePointerTouchProcessorKt.$r8$clinit;
                boolean z = preprocessedTouchProcessTouch$preprocess.getPreviousPointerOnSensorId() != -1;
                boolean zIsEmpty = preprocessedTouchProcessTouch$preprocess.getPointersOnSensor().isEmpty();
                Integer num = (Integer) CollectionsKt___CollectionsKt.firstOrNull((List) preprocessedTouchProcessTouch$preprocess.getPointersOnSensor());
                int iIntValue = num != null ? num.intValue() : -1;
                if (!z && !zIsEmpty) {
                    Iterator<T> it = preprocessedTouchProcessTouch$preprocess.getData().iterator();
                    while (true) {
                        if (it.hasNext()) {
                            Object next2 = it.next();
                            if (((NormalizedTouchData) next2).getPointerId() == iIntValue) {
                                obj = next2;
                            }
                        }
                    }
                    NormalizedTouchData normalizedTouchData = (NormalizedTouchData) obj;
                    if (normalizedTouchData == null) {
                        normalizedTouchData = new NormalizedTouchData();
                    }
                    return new TouchProcessorResult.ProcessedTouch(InteractionEvent.DOWN, normalizedTouchData.getPointerId(), normalizedTouchData);
                }
                if (z && zIsEmpty) {
                    Iterator<T> it2 = preprocessedTouchProcessTouch$preprocess.getData().iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            Object next3 = it2.next();
                            if (((NormalizedTouchData) next3).getPointerId() == preprocessedTouchProcessTouch$preprocess.getPreviousPointerOnSensorId()) {
                                obj = next3;
                            }
                        }
                    }
                    NormalizedTouchData normalizedTouchData2 = (NormalizedTouchData) obj;
                    if (normalizedTouchData2 == null) {
                        normalizedTouchData2 = new NormalizedTouchData();
                    }
                    return new TouchProcessorResult.ProcessedTouch(InteractionEvent.UP, -1, normalizedTouchData2);
                }
                Iterator<T> it3 = preprocessedTouchProcessTouch$preprocess.getData().iterator();
                while (true) {
                    if (it3.hasNext()) {
                        Object next4 = it3.next();
                        if (((NormalizedTouchData) next4).getPointerId() == iIntValue) {
                            obj = next4;
                        }
                    }
                }
                NormalizedTouchData normalizedTouchData3 = (NormalizedTouchData) obj;
                if (normalizedTouchData3 == null && (normalizedTouchData3 = (NormalizedTouchData) CollectionsKt___CollectionsKt.firstOrNull((List) preprocessedTouchProcessTouch$preprocess.getData())) == null) {
                    normalizedTouchData3 = new NormalizedTouchData();
                }
                return new TouchProcessorResult.ProcessedTouch(InteractionEvent.UNCHANGED, iIntValue, normalizedTouchData3);
            case 1:
            case 6:
            case 10:
                PreprocessedTouch preprocessedTouchProcessTouch$preprocess2 = processTouch$preprocess(motionEvent, i, udfpsOverlayParams, this);
                int pointerId = motionEvent.getPointerId(motionEvent.getActionIndex());
                int i3 = SinglePointerTouchProcessorKt.$r8$clinit;
                if (preprocessedTouchProcessTouch$preprocess2.getPointersOnSensor().size() == 1 && preprocessedTouchProcessTouch$preprocess2.getPointersOnSensor().contains(Integer.valueOf(pointerId))) {
                    Iterator<T> it4 = preprocessedTouchProcessTouch$preprocess2.getData().iterator();
                    while (true) {
                        if (it4.hasNext()) {
                            Object next5 = it4.next();
                            if (((NormalizedTouchData) next5).getPointerId() == pointerId) {
                                obj = next5;
                            }
                        }
                    }
                    NormalizedTouchData normalizedTouchData4 = (NormalizedTouchData) obj;
                    if (normalizedTouchData4 == null) {
                        normalizedTouchData4 = new NormalizedTouchData();
                    }
                    return new TouchProcessorResult.ProcessedTouch(InteractionEvent.UP, -1, normalizedTouchData4);
                }
                Iterator<T> it5 = preprocessedTouchProcessTouch$preprocess2.getPointersOnSensor().iterator();
                while (true) {
                    if (it5.hasNext()) {
                        next = it5.next();
                        if (((Number) next).intValue() != pointerId) {
                        }
                    } else {
                        next = null;
                    }
                }
                Integer num2 = (Integer) next;
                int iIntValue2 = num2 != null ? num2.intValue() : -1;
                Iterator<T> it6 = preprocessedTouchProcessTouch$preprocess2.getData().iterator();
                while (true) {
                    if (it6.hasNext()) {
                        Object next6 = it6.next();
                        if (((NormalizedTouchData) next6).getPointerId() == iIntValue2) {
                            obj = next6;
                        }
                    }
                }
                NormalizedTouchData normalizedTouchData5 = (NormalizedTouchData) obj;
                if (normalizedTouchData5 == null && (normalizedTouchData5 = (NormalizedTouchData) CollectionsKt___CollectionsKt.firstOrNull((List) preprocessedTouchProcessTouch$preprocess2.getData())) == null) {
                    normalizedTouchData5 = new NormalizedTouchData();
                }
                return new TouchProcessorResult.ProcessedTouch(InteractionEvent.UNCHANGED, iIntValue2, normalizedTouchData5);
            case 3:
                NormalizedTouchData normalizedTouchData6 = new NormalizedTouchData();
                int i4 = SinglePointerTouchProcessorKt.$r8$clinit;
                return new TouchProcessorResult.ProcessedTouch(InteractionEvent.CANCEL, -1, normalizedTouchData6);
            case 4:
            case 8:
            default:
                return new TouchProcessorResult.Failure(FileProvider$$ExternalSyntheticOutline0.m("Unsupported MotionEvent.", MotionEvent.actionToString(motionEvent.getActionMasked())));
        }
    }
}
