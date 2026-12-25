package com.android.systemui.shade.ui.composable;

import androidx.compose.foundation.gestures.DragGestureDetectorKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.input.pointer.PointerInputChange;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$4$1$1 implements PointerInputEventHandler {
    public static final SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$4$1$1 INSTANCE = new SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$4$1$1();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$4$1$1$1, reason: invalid class name */
    public final class AnonymousClass1 implements Function1 {
        public static final AnonymousClass1 INSTANCE = new AnonymousClass1();

        @Override // kotlin.jvm.functions.Function1
        public final /* synthetic */ Object invoke(Object obj) {
            long j = ((Offset) obj).packedValue;
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$4$1$1$2, reason: invalid class name */
    public final class AnonymousClass2 implements Function0 {
        public static final AnonymousClass2 INSTANCE = new AnonymousClass2(0);
        public static final AnonymousClass2 INSTANCE$1 = new AnonymousClass2(1);
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AnonymousClass2(int i) {
            this.$r8$classId = i;
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Object invoke() {
            switch (this.$r8$classId) {
            }
            return Unit.INSTANCE;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.shade.ui.composable.SingleShadeNestedScrollLayoutKt$SingleShadeNestedScrollLayout$4$1$1$4, reason: invalid class name */
    public final class AnonymousClass4 implements Function2 {
        public static final AnonymousClass4 INSTANCE = new AnonymousClass4();

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            long j = ((Offset) obj2).packedValue;
            ((PointerInputChange) obj).consume();
            return Unit.INSTANCE;
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objDetectDragGestures = DragGestureDetectorKt.detectDragGestures(pointerInputScope, AnonymousClass1.INSTANCE, AnonymousClass2.INSTANCE, AnonymousClass2.INSTANCE$1, AnonymousClass4.INSTANCE, continuation);
        return objDetectDragGestures == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objDetectDragGestures : Unit.INSTANCE;
    }
}
