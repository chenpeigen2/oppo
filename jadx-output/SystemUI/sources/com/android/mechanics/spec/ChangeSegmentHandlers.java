package com.android.mechanics.spec;

import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ChangeSegmentHandlers {
    private static final Function4 DirectionChangePreservesCurrentValue;
    public static final ChangeSegmentHandlers INSTANCE = new ChangeSegmentHandlers();
    private static final Function4 PreventDirectionChangeWithinCurrentSegment;

    static {
        final int i = 0;
        PreventDirectionChangeWithinCurrentSegment = new Function4() { // from class: com.android.mechanics.spec.ChangeSegmentHandlers$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                MotionSpec motionSpec = (MotionSpec) obj;
                SegmentData segmentData = (SegmentData) obj2;
                Float f = (Float) obj3;
                switch (i) {
                    case 0:
                        f.floatValue();
                        if (((InputDirection) obj4) == segmentData.getDirection() || !segmentData.getRange().contains(f)) {
                            return null;
                        }
                        return segmentData;
                    default:
                        float fFloatValue = f.floatValue();
                        InputDirection inputDirection = (InputDirection) obj4;
                        SegmentData segmentDataSegmentAtInput = motionSpec.segmentAtInput(fFloatValue, inputDirection);
                        float position = segmentDataSegmentAtInput.getMinBreakpoint().getPosition();
                        float position2 = segmentDataSegmentAtInput.getMaxBreakpoint().getPosition();
                        return segmentData.getDirection() != inputDirection ? (position == fFloatValue && fFloatValue == position2) ? segmentDataSegmentAtInput : segmentDataSegmentAtInput.copy(segmentDataSegmentAtInput.spec, segmentDataSegmentAtInput.minBreakpoint, segmentDataSegmentAtInput.maxBreakpoint, segmentDataSegmentAtInput.direction, LinearMappings.INSTANCE.linearMappingWithPivot(position, segmentDataSegmentAtInput.getMapping().map(position), fFloatValue, segmentData.getMapping().map(fFloatValue), position2, segmentDataSegmentAtInput.getMapping().map(position2)), segmentDataSegmentAtInput.haptics) : segmentDataSegmentAtInput;
                }
            }
        };
        final int i2 = 1;
        DirectionChangePreservesCurrentValue = new Function4() { // from class: com.android.mechanics.spec.ChangeSegmentHandlers$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                MotionSpec motionSpec = (MotionSpec) obj;
                SegmentData segmentData = (SegmentData) obj2;
                Float f = (Float) obj3;
                switch (i2) {
                    case 0:
                        f.floatValue();
                        if (((InputDirection) obj4) == segmentData.getDirection() || !segmentData.getRange().contains(f)) {
                            return null;
                        }
                        return segmentData;
                    default:
                        float fFloatValue = f.floatValue();
                        InputDirection inputDirection = (InputDirection) obj4;
                        SegmentData segmentDataSegmentAtInput = motionSpec.segmentAtInput(fFloatValue, inputDirection);
                        float position = segmentDataSegmentAtInput.getMinBreakpoint().getPosition();
                        float position2 = segmentDataSegmentAtInput.getMaxBreakpoint().getPosition();
                        return segmentData.getDirection() != inputDirection ? (position == fFloatValue && fFloatValue == position2) ? segmentDataSegmentAtInput : segmentDataSegmentAtInput.copy(segmentDataSegmentAtInput.spec, segmentDataSegmentAtInput.minBreakpoint, segmentDataSegmentAtInput.maxBreakpoint, segmentDataSegmentAtInput.direction, LinearMappings.INSTANCE.linearMappingWithPivot(position, segmentDataSegmentAtInput.getMapping().map(position), fFloatValue, segmentData.getMapping().map(fFloatValue), position2, segmentDataSegmentAtInput.getMapping().map(position2)), segmentDataSegmentAtInput.haptics) : segmentDataSegmentAtInput;
                }
            }
        };
    }

    public final Function4 getDirectionChangePreservesCurrentValue() {
        return DirectionChangePreservesCurrentValue;
    }

    public final Function4 getPreventDirectionChangeWithinCurrentSegment() {
        return PreventDirectionChangeWithinCurrentSegment;
    }
}
