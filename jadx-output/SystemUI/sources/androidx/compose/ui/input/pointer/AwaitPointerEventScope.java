package androidx.compose.ui.input.pointer;

import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.Density;
import androidx.compose.ui.unit.DpRect;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface AwaitPointerEventScope extends Density {
    Object awaitPointerEvent(PointerEventPass pointerEventPass, Continuation continuation);

    PointerEvent getCurrentEvent();

    @Override // androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    /* renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
    default long mo3731getExtendedTouchPaddingNHjbRc() {
        return Size.Companion.m2879getZeroNHjbRc();
    }

    @Override // androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    /* renamed from: getSize-YbymL2g, reason: not valid java name */
    long mo3732getSizeYbymL2g();

    ViewConfiguration getViewConfiguration();

    @Override // androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }

    default <T> Object withTimeout(long j, Function2 function2, Continuation continuation) {
        return function2.invoke(this, continuation);
    }

    default <T> Object withTimeoutOrNull(long j, Function2 function2, Continuation continuation) {
        return function2.invoke(this, continuation);
    }
}
