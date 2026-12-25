package com.android.systemui.screencapture.record.largescreen.ui.compose;

import androidx.compose.foundation.gestures.TapGestureDetectorKt;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel;
import java.lang.invoke.VarHandle;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class PreCaptureUIKt$PreCaptureUI$4$7$1 implements PointerInputEventHandler {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ PreCaptureViewModel $viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureUIKt$PreCaptureUI$4$7$1$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ PreCaptureViewModel $viewModel;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(PreCaptureViewModel preCaptureViewModel, Continuation continuation) {
            super(2, continuation);
            this.$viewModel = preCaptureViewModel;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$viewModel, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((AwaitPointerEventScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        /* JADX WARN: Removed duplicated region for block: B:11:0x0029 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0038  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0027 -> B:12:0x002a). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                java.lang.Object r0 = r9.L$0
                androidx.compose.ui.input.pointer.AwaitPointerEventScope r0 = (androidx.compose.ui.input.pointer.AwaitPointerEventScope) r0
                java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r2 = r9.label
                r3 = 1
                if (r2 == 0) goto L1a
                if (r2 != r3) goto L13
                kotlin.ResultKt.throwOnFailure(r10)
                goto L2a
            L13:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                okio.Path$$ExternalSyntheticBUOutline0.m$1(r9)
                r9 = 0
                return r9
            L1a:
                kotlin.ResultKt.throwOnFailure(r10)
            L1d:
                r9.L$0 = r0
                r9.label = r3
                androidx.compose.ui.input.pointer.PointerEventPass r10 = androidx.compose.ui.input.pointer.PointerEventPass.Main
                java.lang.Object r10 = r0.awaitPointerEvent(r10, r9)
                if (r10 != r1) goto L2a
                return r1
            L2a:
                androidx.compose.ui.input.pointer.PointerEvent r10 = (androidx.compose.ui.input.pointer.PointerEvent) r10
                int r2 = r10.m3745getType7fucELk()
                androidx.compose.ui.input.pointer.PointerEventType$Companion r4 = androidx.compose.ui.input.pointer.PointerEventType.Companion
                int r4 = r4.m3752getMove7fucELk()
                if (r2 != r4) goto L1d
                java.util.List r10 = r10.getChanges()
                java.lang.Object r10 = kotlin.collections.CollectionsKt___CollectionsKt.first(r10)
                androidx.compose.ui.input.pointer.PointerInputChange r10 = (androidx.compose.ui.input.pointer.PointerInputChange) r10
                long r4 = r10.m3776getPositionF1C5BW0()
                com.android.systemui.screencapture.record.largescreen.ui.viewmodel.PreCaptureViewModel r10 = r9.$viewModel
                android.graphics.Point r2 = new android.graphics.Point
                r6 = 32
                long r6 = r4 >> r6
                int r6 = (int) r6
                float r6 = java.lang.Float.intBitsToFloat(r6)
                int r6 = (int) r6
                r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
                long r4 = r4 & r7
                int r4 = (int) r4
                float r4 = java.lang.Float.intBitsToFloat(r4)
                int r4 = (int) r4
                r2.<init>(r6, r4)
                r10.updateTaskSelectionFromHover(r2)
                goto L1d
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.screencapture.record.largescreen.ui.compose.PreCaptureUIKt$PreCaptureUI$4$7$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ PreCaptureUIKt$PreCaptureUI$4$7$1(int i) {
        this.$r8$classId = i;
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        switch (this.$r8$classId) {
            case 0:
                Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(this.$viewModel, null), continuation);
                if (objAwaitPointerEventScope != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            case 1:
                PreCaptureViewModel preCaptureViewModel = this.$viewModel;
                PreCaptureUIKt$$ExternalSyntheticLambda4 preCaptureUIKt$$ExternalSyntheticLambda4 = new PreCaptureUIKt$$ExternalSyntheticLambda4(2);
                preCaptureUIKt$$ExternalSyntheticLambda4.f$0 = preCaptureViewModel;
                VarHandle.storeStoreFence();
                Object objDetectTapGestures$default = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, preCaptureUIKt$$ExternalSyntheticLambda4, continuation, 7);
                if (objDetectTapGestures$default != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
            default:
                PreCaptureViewModel preCaptureViewModel2 = this.$viewModel;
                PreCaptureUIKt$$ExternalSyntheticLambda4 preCaptureUIKt$$ExternalSyntheticLambda42 = new PreCaptureUIKt$$ExternalSyntheticLambda4(3);
                preCaptureUIKt$$ExternalSyntheticLambda42.f$0 = preCaptureViewModel2;
                VarHandle.storeStoreFence();
                Object objDetectTapGestures$default2 = TapGestureDetectorKt.detectTapGestures$default(pointerInputScope, null, null, null, preCaptureUIKt$$ExternalSyntheticLambda42, continuation, 7);
                if (objDetectTapGestures$default2 != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                    break;
                }
                break;
        }
        return Unit.INSTANCE;
    }
}
