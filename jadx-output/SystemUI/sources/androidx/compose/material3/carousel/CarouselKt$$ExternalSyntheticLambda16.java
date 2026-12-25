package androidx.compose.material3.carousel;

import androidx.compose.material3.carousel.Strategy;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.graphics.GraphicsLayerScope;
import androidx.compose.ui.graphics.ReusableGraphicsLayerScope;
import androidx.compose.ui.graphics.Shape;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class CarouselKt$$ExternalSyntheticLambda16 implements Function1 {
    public /* synthetic */ CarouselState f$0;
    public /* synthetic */ Strategy f$1;
    public /* synthetic */ int f$2;
    public /* synthetic */ boolean f$3;
    public /* synthetic */ CarouselItemDrawInfoImpl f$4;
    public /* synthetic */ Shape f$5;
    public /* synthetic */ boolean f$6;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        float f;
        float itemMainAxisSize;
        char c;
        float size;
        long j;
        float fIntBitsToFloat;
        CarouselState carouselState = this.f$0;
        Strategy strategy = this.f$1;
        int i = this.f$2;
        boolean z = this.f$3;
        CarouselItemDrawInfoImpl carouselItemDrawInfoImpl = this.f$4;
        Shape shape = this.f$5;
        boolean z2 = this.f$6;
        GraphicsLayerScope graphicsLayerScope = (GraphicsLayerScope) obj;
        float fCalculateCurrentScrollOffset = CarouselKt.calculateCurrentScrollOffset(carouselState, strategy);
        float fCalculateMaxScrollOffset = CarouselKt.calculateMaxScrollOffset(carouselState, strategy);
        Strategy.Companion companion = Strategy.Companion;
        KeylineList keylineListForScrollOffset$material3 = strategy.getKeylineListForScrollOffset$material3(fCalculateCurrentScrollOffset, fCalculateMaxScrollOffset, false);
        KeylineList keylineListForScrollOffset$material32 = strategy.getKeylineListForScrollOffset$material3(fCalculateCurrentScrollOffset, fCalculateMaxScrollOffset, true);
        float itemMainAxisSize2 = ((strategy.getItemMainAxisSize() / 2.0f) + (i * (strategy.getItemSpacing() + strategy.getItemMainAxisSize()))) - fCalculateCurrentScrollOffset;
        Keyline keylineBefore = keylineListForScrollOffset$material3.getKeylineBefore(itemMainAxisSize2);
        Keyline keylineAfter = keylineListForScrollOffset$material3.getKeylineAfter(itemMainAxisSize2);
        Keyline keylineLerp = KeylineListKt.lerp(keylineBefore, keylineAfter, Intrinsics.areEqual(keylineBefore, keylineAfter) ? 1.0f : (itemMainAxisSize2 - keylineBefore.getUnadjustedOffset()) / (keylineAfter.getUnadjustedOffset() - keylineBefore.getUnadjustedOffset()));
        boolean zAreEqual = Intrinsics.areEqual(keylineBefore, keylineAfter);
        if (z) {
            f = itemMainAxisSize2;
            itemMainAxisSize = Float.intBitsToFloat((int) (((ReusableGraphicsLayerScope) graphicsLayerScope).mo3070getSizeNHjbRc() & 4294967295L));
        } else {
            f = itemMainAxisSize2;
            itemMainAxisSize = strategy.getItemMainAxisSize();
        }
        float f2 = itemMainAxisSize / 2.0f;
        float itemMainAxisSize3 = (z ? strategy.getItemMainAxisSize() : Float.intBitsToFloat((int) (((ReusableGraphicsLayerScope) graphicsLayerScope).mo3070getSizeNHjbRc() & 4294967295L))) / 2.0f;
        if (z) {
            c = ' ';
            size = Float.intBitsToFloat((int) (((ReusableGraphicsLayerScope) graphicsLayerScope).mo3070getSizeNHjbRc() >> 32));
        } else {
            c = ' ';
            size = keylineLerp.getSize();
        }
        float f3 = size / 2.0f;
        if (z) {
            fIntBitsToFloat = keylineLerp.getSize() / 2.0f;
            j = 4294967295L;
        } else {
            j = 4294967295L;
            fIntBitsToFloat = Float.intBitsToFloat((int) (((ReusableGraphicsLayerScope) graphicsLayerScope).mo3070getSizeNHjbRc() & 4294967295L)) / 2.0f;
        }
        Rect rect = new Rect(f2 - f3, itemMainAxisSize3 - fIntBitsToFloat, f2 + f3, itemMainAxisSize3 + fIntBitsToFloat);
        carouselItemDrawInfoImpl.setSizeState(keylineLerp.getSize());
        Iterator<E> it = keylineListForScrollOffset$material32.iterator();
        if (!it.hasNext()) {
            Regex$$ExternalSyntheticBUOutline0.m();
            return null;
        }
        Object next = it.next();
        if (it.hasNext()) {
            float size2 = ((Keyline) next).getSize();
            do {
                Object next2 = it.next();
                float size3 = ((Keyline) next2).getSize();
                if (Float.compare(size2, size3) > 0) {
                    next = next2;
                    size2 = size3;
                }
            } while (it.hasNext());
        }
        carouselItemDrawInfoImpl.setMinSizeState(((Keyline) next).getSize());
        carouselItemDrawInfoImpl.setMaxSizeState(keylineListForScrollOffset$material32.getFirstFocal().getSize());
        carouselItemDrawInfoImpl.setMaskRectState(rect);
        ReusableGraphicsLayerScope reusableGraphicsLayerScope = (ReusableGraphicsLayerScope) graphicsLayerScope;
        reusableGraphicsLayerScope.setClip(!rect.equals(new Rect(0.0f, 0.0f, Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() >> c)), Float.intBitsToFloat((int) (reusableGraphicsLayerScope.mo3070getSizeNHjbRc() & j)))));
        reusableGraphicsLayerScope.setShape(shape);
        float offset = keylineLerp.getOffset() - f;
        if (zAreEqual) {
            offset += (f - keylineLerp.getUnadjustedOffset()) / keylineLerp.getSize();
        }
        if (z) {
            reusableGraphicsLayerScope.setTranslationY(offset);
        } else {
            if (z2) {
                offset = -offset;
            }
            reusableGraphicsLayerScope.setTranslationX(offset);
        }
        return Unit.INSTANCE;
    }
}
