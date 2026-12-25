package androidx.compose.ui.platform;

import android.view.KeyEvent;
import android.view.View;
import androidx.compose.ui.input.indirect.IndirectPointerEvent;
import androidx.compose.ui.node.RootForTest;
import androidx.compose.ui.semantics.SemanticsOwner;
import androidx.compose.ui.text.input.TextInputService;
import androidx.compose.ui.unit.Density;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface ViewRootForTest extends RootForTest {
    public static final Companion Companion = Companion.$$INSTANCE;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes2.dex */
    public final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();
        private static Function1 onViewCreatedCallback;

        public static /* synthetic */ void getOnViewCreatedCallback$annotations() {
        }

        public final Function1 getOnViewCreatedCallback() {
            return onViewCreatedCallback;
        }

        public final void setOnViewCreatedCallback(Function1 function1) {
            onViewCreatedCallback = function1;
        }
    }

    /* bridge */ /* synthetic */ default void forceAccessibilityForTesting(boolean z) {
    }

    @Override // androidx.compose.ui.node.RootForTest
    /* synthetic */ Density getDensity();

    boolean getHasPendingMeasureOrLayout();

    @Override // androidx.compose.ui.node.RootForTest
    /* synthetic */ SemanticsOwner getSemanticsOwner();

    @Override // androidx.compose.ui.node.RootForTest
    /* synthetic */ TextInputService getTextInputService();

    View getView();

    void invalidateDescendants();

    boolean isLifecycleInResumedState();

    /* bridge */ /* synthetic */ default void measureAndLayoutForTest() {
    }

    @Override // androidx.compose.ui.node.RootForTest
    /* bridge */ /* synthetic */ default boolean sendIndirectPointerEvent(IndirectPointerEvent indirectPointerEvent) {
        return super.sendIndirectPointerEvent(indirectPointerEvent);
    }

    @Override // androidx.compose.ui.node.RootForTest
    /* renamed from: sendKeyEvent-ZmokQxo */
    /* synthetic */ boolean mo3998sendKeyEventZmokQxo(KeyEvent keyEvent);

    @Override // androidx.compose.ui.node.RootForTest
    /* bridge */ /* synthetic */ default void setAccessibilityEventBatchIntervalMillis(long j) {
        super.setAccessibilityEventBatchIntervalMillis(j);
    }

    @Override // androidx.compose.ui.node.RootForTest
    /* bridge */ /* synthetic */ default void setUncaughtExceptionHandler(RootForTest.UncaughtExceptionHandler uncaughtExceptionHandler) {
        super.setUncaughtExceptionHandler(uncaughtExceptionHandler);
    }
}
