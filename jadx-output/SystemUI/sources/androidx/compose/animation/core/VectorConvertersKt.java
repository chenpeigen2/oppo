package androidx.compose.animation.core;

import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.DpOffset;
import androidx.compose.ui.unit.IntOffset;
import androidx.compose.ui.unit.IntSize;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FloatCompanionObject;
import kotlin.jvm.internal.IntCompanionObject;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class VectorConvertersKt {
    private static final TwoWayConverter DpOffsetToVector;
    private static final TwoWayConverter DpToVector;
    private static final TwoWayConverter FloatToVector;
    private static final TwoWayConverter IntOffsetToVector;
    private static final TwoWayConverter IntSizeToVector;
    private static final TwoWayConverter IntToVector;
    private static final TwoWayConverter OffsetToVector;
    private static final TwoWayConverter RectToVector;
    private static final TwoWayConverter SizeToVector;

    static {
        final int i = 0;
        final int i2 = 17;
        FloatToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i2) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i3 = 1;
        final int i4 = 2;
        IntToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i3) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i4) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i5 = 3;
        final int i6 = 4;
        DpToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i5) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i6) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i7 = 5;
        final int i8 = 6;
        DpOffsetToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i7) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i8) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i9 = 7;
        final int i10 = 8;
        SizeToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i9) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i10) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i11 = 9;
        final int i12 = 10;
        OffsetToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i11) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i12) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i13 = 11;
        final int i14 = 12;
        IntOffsetToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i13) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i14) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i15 = 13;
        final int i16 = 14;
        IntSizeToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i15) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i16) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
        final int i17 = 15;
        final int i18 = 16;
        RectToVector = TwoWayConverter(new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i17) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        }, new Function1() { // from class: androidx.compose.animation.core.VectorConvertersKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                switch (i18) {
                    case 0:
                        return new AnimationVector1D(((Float) obj).floatValue());
                    case 1:
                        return new AnimationVector1D(((Integer) obj).intValue());
                    case 2:
                        return Integer.valueOf((int) ((AnimationVector1D) obj).getValue());
                    case 3:
                        return new AnimationVector1D(((Dp) obj).value);
                    case 4:
                        return Dp.m4512boximpl(Dp.m4514constructorimpl(((AnimationVector1D) obj).getValue()));
                    case 5:
                        DpOffset dpOffset = (DpOffset) obj;
                        return new AnimationVector2D(DpOffset.m4528getXD9Ej5fM(dpOffset.packedValue), DpOffset.m4530getYD9Ej5fM(dpOffset.packedValue));
                    case 6:
                        AnimationVector2D animationVector2D = (AnimationVector2D) obj;
                        float fM4514constructorimpl = Dp.m4514constructorimpl(animationVector2D.getV1());
                        float fM4514constructorimpl2 = Dp.m4514constructorimpl(animationVector2D.getV2());
                        long jFloatToRawIntBits = Float.floatToRawIntBits(fM4514constructorimpl);
                        DpOffset dpOffset2 = new DpOffset();
                        dpOffset2.packedValue = (Float.floatToRawIntBits(fM4514constructorimpl2) & 4294967295L) | (jFloatToRawIntBits << 32);
                        VarHandle.storeStoreFence();
                        return dpOffset2;
                    case 7:
                        Size size = (Size) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (size.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & size.packedValue)));
                    case 8:
                        float v1 = ((AnimationVector2D) obj).getV1();
                        return Size.m2871boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v1) << 32));
                    case 9:
                        Offset offset = (Offset) obj;
                        return new AnimationVector2D(Float.intBitsToFloat((int) (offset.packedValue >> 32)), Float.intBitsToFloat((int) (4294967295L & offset.packedValue)));
                    case 10:
                        float v12 = ((AnimationVector2D) obj).getV1();
                        return Offset.m2828boximpl((Float.floatToRawIntBits(r8.getV2()) & 4294967295L) | (Float.floatToRawIntBits(v12) << 32));
                    case 11:
                        long j = ((IntOffset) obj).packedValue;
                        return new AnimationVector2D((int) (j >> 32), (int) (4294967295L & j));
                    case 12:
                        AnimationVector2D animationVector2D2 = (AnimationVector2D) obj;
                        return IntOffset.m4547boximpl((Math.round(animationVector2D2.getV2()) & 4294967295L) | (Math.round(animationVector2D2.getV1()) << 32));
                    case 13:
                        long j2 = ((IntSize) obj).packedValue;
                        return new AnimationVector2D((int) (j2 >> 32), (int) (4294967295L & j2));
                    case 14:
                        AnimationVector2D animationVector2D3 = (AnimationVector2D) obj;
                        int iRound = Math.round(animationVector2D3.getV1());
                        if (iRound < 0) {
                            iRound = 0;
                        }
                        return IntSize.m4573boximpl((iRound << 32) | (4294967295L & (Math.round(animationVector2D3.getV2()) >= 0 ? r8 : 0)));
                    case 15:
                        Rect rect = (Rect) obj;
                        return new AnimationVector4D(rect.getLeft(), rect.getTop(), rect.getRight(), rect.getBottom());
                    case 16:
                        AnimationVector4D animationVector4D = (AnimationVector4D) obj;
                        return new Rect(animationVector4D.getV1(), animationVector4D.getV2(), animationVector4D.getV3(), animationVector4D.getV4());
                    default:
                        return Float.valueOf(((AnimationVector1D) obj).getValue());
                }
            }
        });
    }

    public static final <T, V extends AnimationVector> TwoWayConverter TwoWayConverter(Function1 function1, Function1 function12) {
        return new TwoWayConverterImpl(function1, function12);
    }

    public static final TwoWayConverter getVectorConverter(FloatCompanionObject floatCompanionObject) {
        return FloatToVector;
    }

    public static final TwoWayConverter getVectorConverter(IntCompanionObject intCompanionObject) {
        return IntToVector;
    }

    public static final TwoWayConverter getVectorConverter(Rect.Companion companion) {
        return RectToVector;
    }

    public static final TwoWayConverter getVectorConverter(Dp.Companion companion) {
        return DpToVector;
    }

    public static final TwoWayConverter getVectorConverter(DpOffset.Companion companion) {
        return DpOffsetToVector;
    }

    public static final TwoWayConverter getVectorConverter(Size.Companion companion) {
        return SizeToVector;
    }

    public static final TwoWayConverter getVectorConverter(Offset.Companion companion) {
        return OffsetToVector;
    }

    public static final TwoWayConverter getVectorConverter(IntOffset.Companion companion) {
        return IntOffsetToVector;
    }

    public static final TwoWayConverter getVectorConverter(IntSize.Companion companion) {
        return IntSizeToVector;
    }
}
