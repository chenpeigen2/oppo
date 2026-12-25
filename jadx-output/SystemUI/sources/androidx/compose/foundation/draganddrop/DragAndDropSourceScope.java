package androidx.compose.foundation.draganddrop;

import androidx.compose.ui.draganddrop.DragAndDropTransferData;
import androidx.compose.ui.geometry.Rect;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.platform.ViewConfiguration;
import androidx.compose.ui.unit.DpRect;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface DragAndDropSourceScope extends PointerInputScope {
    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* synthetic */ Object awaitPointerEventScope(Function2 function2, Continuation continuation);

    @Override // androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density
    /* synthetic */ float getDensity();

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* renamed from: getExtendedTouchPadding-NH-jbRc, reason: not valid java name */
    /* bridge */ /* synthetic */ default long mo229getExtendedTouchPaddingNHjbRc() {
        return super.mo229getExtendedTouchPaddingNHjbRc();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density, androidx.compose.ui.unit.FontScaling
    /* synthetic */ float getFontScale();

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* bridge */ /* synthetic */ default boolean getInterceptOutOfBoundsChildEvents() {
        return super.getInterceptOutOfBoundsChildEvents();
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* renamed from: getSize-YbymL2g, reason: not valid java name */
    /* synthetic */ long mo230getSizeYbymL2g();

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* synthetic */ ViewConfiguration getViewConfiguration();

    @Override // androidx.compose.ui.input.pointer.PointerInputScope
    /* bridge */ /* synthetic */ default void setInterceptOutOfBoundsChildEvents(boolean z) {
        super.setInterceptOutOfBoundsChildEvents(z);
    }

    void startTransfer(DragAndDropTransferData dragAndDropTransferData);

    @Override // androidx.compose.ui.input.pointer.PointerInputScope, androidx.compose.ui.unit.Density
    /* bridge */ /* synthetic */ default Rect toRect(DpRect dpRect) {
        return super.toRect(dpRect);
    }
}
