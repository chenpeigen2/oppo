package com.android.mechanics.behavior;

import androidx.compose.material3.MotionScheme;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.Dp;
import com.android.mechanics.haptics.SegmentHaptics;
import com.android.mechanics.spec.Breakpoint;
import com.android.mechanics.spec.BreakpointKey;
import com.android.mechanics.spec.DirectionalMotionSpec;
import com.android.mechanics.spec.InputDirection;
import com.android.mechanics.spec.Mapping;
import com.android.mechanics.spec.MotionSpec;
import com.android.mechanics.spec.SegmentData;
import com.android.mechanics.spec.SegmentKey;
import com.android.mechanics.spec.builder.DirectionalSpecBuilderKt;
import com.android.mechanics.spring.MaterialSpringParametersKt;
import com.android.mechanics.spring.SpringParametersKt;
import java.lang.invoke.VarHandle;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function4;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class VerticalExpandContainerSpec {
    public static final Companion Companion = new Companion();
    public float attachHeight;
    public long attachSpring;
    public float detachHeight;
    public long detachSpring;
    public boolean isFloating;
    public float minRadius;
    public long opacitySpring;
    public float preDetachRatio;
    public float radius;
    public float visibleHeight;
    public float widthOffset;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Breakpoints {
            public static final Breakpoints INSTANCE = new Breakpoints();
            private static final BreakpointKey Attach = new BreakpointKey("EdgeContainerExpansion::Attach", 2);
            private static final BreakpointKey Detach = new BreakpointKey("EdgeContainerExpansion::Detach", 2);

            public final BreakpointKey getAttach() {
                return Attach;
            }

            public final BreakpointKey getDetach() {
                return Detach;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class Defaults {
            public static final Defaults INSTANCE = new Defaults();
            public static final float VisibleHeight = Dp.m4514constructorimpl(24.0f);
            public static final float PreDetachRatio = 0.25f;
            public static final float DetachHeight = Dp.m4514constructorimpl(80.0f);
            public static final float AttachHeight = Dp.m4514constructorimpl(40.0f);
            public static final float WidthOffset = Dp.m4514constructorimpl(28.0f);
            public static final float MinRadius = Dp.m4514constructorimpl(28.0f);
            public static final float Radius = Dp.m4514constructorimpl(46.0f);
            public static final long AttachSpring = SpringParametersKt.SpringParameters(380.0f, 0.9f);
            public static final long DetachSpring = SpringParametersKt.SpringParameters(380.0f, 0.9f);
            public static final long OpacitySpring = SpringParametersKt.SpringParameters(1200.0f, 0.99f);

            /* renamed from: getAttachHeight-D9Ej5fM, reason: not valid java name */
            public final float m5166getAttachHeightD9Ej5fM() {
                return AttachHeight;
            }

            /* renamed from: getAttachSpring-Xm82nJY, reason: not valid java name */
            public final long m5167getAttachSpringXm82nJY() {
                return AttachSpring;
            }

            /* renamed from: getDetachHeight-D9Ej5fM, reason: not valid java name */
            public final float m5168getDetachHeightD9Ej5fM() {
                return DetachHeight;
            }

            /* renamed from: getDetachSpring-Xm82nJY, reason: not valid java name */
            public final long m5169getDetachSpringXm82nJY() {
                return DetachSpring;
            }

            /* renamed from: getMinRadius-D9Ej5fM, reason: not valid java name */
            public final float m5170getMinRadiusD9Ej5fM() {
                return MinRadius;
            }

            /* renamed from: getOpacitySpring-Xm82nJY, reason: not valid java name */
            public final long m5171getOpacitySpringXm82nJY() {
                return OpacitySpring;
            }

            public final float getPreDetachRatio() {
                return PreDetachRatio;
            }

            /* renamed from: getRadius-D9Ej5fM, reason: not valid java name */
            public final float m5172getRadiusD9Ej5fM() {
                return Radius;
            }

            /* renamed from: getVisibleHeight-D9Ej5fM, reason: not valid java name */
            public final float m5173getVisibleHeightD9Ej5fM() {
                return VisibleHeight;
            }

            /* renamed from: getWidthOffset-D9Ej5fM, reason: not valid java name */
            public final float m5174getWidthOffsetD9Ej5fM() {
                return WidthOffset;
            }
        }
    }

    public final MotionSpec createAlphaSpec(MotionScheme motionScheme, Density density) {
        long j = this.opacitySpring;
        Mapping.Fixed zero = Mapping.Companion.getZero();
        VerticalExpandContainerSpec$$ExternalSyntheticLambda0 verticalExpandContainerSpec$$ExternalSyntheticLambda0 = new VerticalExpandContainerSpec$$ExternalSyntheticLambda0(0);
        verticalExpandContainerSpec$$ExternalSyntheticLambda0.f$0 = density;
        verticalExpandContainerSpec$$ExternalSyntheticLambda0.f$1 = this;
        VarHandle.storeStoreFence();
        return new MotionSpec(DirectionalSpecBuilderKt.m5239directionalMotionSpecI2IhCTw(j, zero, CollectionsKt__CollectionsKt.emptyList(), verticalExpandContainerSpec$$ExternalSyntheticLambda0), null, 0L, null, null, 30);
    }

    public final MotionSpec createHeightSpec(MotionScheme motionScheme, Density density) {
        long jSpringParameters = MaterialSpringParametersKt.SpringParameters(motionScheme.defaultSpatialSpec());
        Mapping.Companion companion = Mapping.Companion;
        Mapping.Fixed zero = companion.getZero();
        final int i = 1;
        VerticalExpandContainerSpec$$ExternalSyntheticLambda0 verticalExpandContainerSpec$$ExternalSyntheticLambda0 = new VerticalExpandContainerSpec$$ExternalSyntheticLambda0(1);
        verticalExpandContainerSpec$$ExternalSyntheticLambda0.f$1 = this;
        verticalExpandContainerSpec$$ExternalSyntheticLambda0.f$0 = density;
        VarHandle.storeStoreFence();
        DirectionalMotionSpec directionalMotionSpecM5239directionalMotionSpecI2IhCTw = DirectionalSpecBuilderKt.m5239directionalMotionSpecI2IhCTw(jSpringParameters, zero, CollectionsKt__CollectionsKt.emptyList(), verticalExpandContainerSpec$$ExternalSyntheticLambda0);
        Mapping.Fixed zero2 = companion.getZero();
        VerticalExpandContainerSpec$$ExternalSyntheticLambda0 verticalExpandContainerSpec$$ExternalSyntheticLambda02 = new VerticalExpandContainerSpec$$ExternalSyntheticLambda0(2);
        verticalExpandContainerSpec$$ExternalSyntheticLambda02.f$0 = density;
        verticalExpandContainerSpec$$ExternalSyntheticLambda02.f$1 = this;
        VarHandle.storeStoreFence();
        DirectionalMotionSpec directionalMotionSpecM5239directionalMotionSpecI2IhCTw2 = DirectionalSpecBuilderKt.m5239directionalMotionSpecI2IhCTw(jSpringParameters, zero2, CollectionsKt__CollectionsKt.emptyList(), verticalExpandContainerSpec$$ExternalSyntheticLambda02);
        Companion.Breakpoints breakpoints = Companion.Breakpoints.INSTANCE;
        final int i2 = 0;
        return new MotionSpec(directionalMotionSpecM5239directionalMotionSpecI2IhCTw, directionalMotionSpecM5239directionalMotionSpecI2IhCTw2, 0L, MapsKt__MapsKt.mapOf(TuplesKt.to(new SegmentKey(breakpoints.getDetach(), Breakpoint.Companion.getMaxLimit().getKey(), InputDirection.Min), new Function4() { // from class: com.android.mechanics.behavior.VerticalExpandContainerSpec$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                SegmentData segmentData = (SegmentData) obj2;
                Float f = (Float) obj3;
                switch (i2) {
                    case 0:
                        f.floatValue();
                        if (((InputDirection) obj4) != segmentData.getDirection()) {
                            break;
                        }
                        break;
                    default:
                        float fFloatValue = f.floatValue();
                        if (((InputDirection) obj4) != segmentData.getDirection() && fFloatValue >= 0.0f) {
                            break;
                        }
                        break;
                }
                return segmentData;
            }
        }), TuplesKt.to(new SegmentKey(breakpoints.getAttach(), breakpoints.getDetach(), InputDirection.Max), new Function4() { // from class: com.android.mechanics.behavior.VerticalExpandContainerSpec$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function4
            public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
                SegmentData segmentData = (SegmentData) obj2;
                Float f = (Float) obj3;
                switch (i) {
                    case 0:
                        f.floatValue();
                        if (((InputDirection) obj4) != segmentData.getDirection()) {
                            break;
                        }
                        break;
                    default:
                        float fFloatValue = f.floatValue();
                        if (((InputDirection) obj4) != segmentData.getDirection() && fFloatValue >= 0.0f) {
                            break;
                        }
                        break;
                }
                return segmentData;
            }
        })), null, 20);
    }

    public final MotionSpec createWidthSpec(float f, MotionScheme motionScheme, Density density) {
        if (this.isFloating) {
            return new MotionSpec(DirectionalSpecBuilderKt.directionalMotionSpec(new Mapping.Fixed(f), SegmentHaptics.None.INSTANCE, CollectionsKt__CollectionsKt.emptyList()), null, 0L, null, null, 30);
        }
        VerticalExpandContainerSpec$createWidthSpec$1$1 verticalExpandContainerSpec$createWidthSpec$1$1 = new VerticalExpandContainerSpec$createWidthSpec$1$1();
        verticalExpandContainerSpec$createWidthSpec$1$1.$this_with = density;
        verticalExpandContainerSpec$createWidthSpec$1$1.this$0 = this;
        verticalExpandContainerSpec$createWidthSpec$1$1.$intrinsicWidth = f;
        VarHandle.storeStoreFence();
        return new MotionSpec(DirectionalSpecBuilderKt.directionalMotionSpec(verticalExpandContainerSpec$createWidthSpec$1$1, SegmentHaptics.None.INSTANCE, CollectionsKt__CollectionsKt.emptyList()), null, 0L, null, null, 30);
    }

    /* renamed from: getAttachHeight-D9Ej5fM, reason: not valid java name */
    public final float m5157getAttachHeightD9Ej5fM() {
        return this.attachHeight;
    }

    /* renamed from: getAttachSpring-Xm82nJY, reason: not valid java name */
    public final long m5158getAttachSpringXm82nJY() {
        return this.attachSpring;
    }

    /* renamed from: getDetachHeight-D9Ej5fM, reason: not valid java name */
    public final float m5159getDetachHeightD9Ej5fM() {
        return this.detachHeight;
    }

    /* renamed from: getDetachSpring-Xm82nJY, reason: not valid java name */
    public final long m5160getDetachSpringXm82nJY() {
        return this.detachSpring;
    }

    /* renamed from: getMinRadius-D9Ej5fM, reason: not valid java name */
    public final float m5161getMinRadiusD9Ej5fM() {
        return this.minRadius;
    }

    /* renamed from: getOpacitySpring-Xm82nJY, reason: not valid java name */
    public final long m5162getOpacitySpringXm82nJY() {
        return this.opacitySpring;
    }

    public final float getPreDetachRatio() {
        return this.preDetachRatio;
    }

    /* renamed from: getRadius-D9Ej5fM, reason: not valid java name */
    public final float m5163getRadiusD9Ej5fM() {
        return this.radius;
    }

    /* renamed from: getVisibleHeight-D9Ej5fM, reason: not valid java name */
    public final float m5164getVisibleHeightD9Ej5fM() {
        return this.visibleHeight;
    }

    /* renamed from: getWidthOffset-D9Ej5fM, reason: not valid java name */
    public final float m5165getWidthOffsetD9Ej5fM() {
        return this.widthOffset;
    }
}
