package com.android.systemui.communal.ui.compose.extensions;

import androidx.compose.ui.Modifier;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.SuspendingPointerInputFilterKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class ModifierExtKt {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.communal.ui.compose.extensions.ModifierExtKt$allowGestures$1, reason: invalid class name */
    public final class AnonymousClass1 implements PointerInputEventHandler {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
        public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
            Object objConsumeAllGestures = PointerInputScopeExtKt.consumeAllGestures(pointerInputScope, continuation);
            return objConsumeAllGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objConsumeAllGestures : Unit.INSTANCE;
        }
    }

    public static final Modifier allowGestures(Modifier modifier, boolean z) {
        return z ? modifier : modifier.then(SuspendingPointerInputFilterKt.pointerInput(modifier, Unit.INSTANCE, AnonymousClass1.INSTANCE));
    }
}
