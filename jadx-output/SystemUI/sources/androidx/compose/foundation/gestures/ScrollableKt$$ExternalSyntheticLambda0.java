package androidx.compose.foundation.gestures;

import androidx.compose.ui.input.pointer.PointerType;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final /* synthetic */ class ScrollableKt$$ExternalSyntheticLambda0 implements Function1 {
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        PointerType pointerType = (PointerType) obj;
        int iM3799getMouseT8wyACA = PointerType.Companion.m3799getMouseT8wyACA();
        boolean z = false;
        if (pointerType != null && pointerType.value == iM3799getMouseT8wyACA) {
            z = true;
        }
        return Boolean.valueOf(!z);
    }
}
