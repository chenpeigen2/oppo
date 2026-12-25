package com.android.systemui.media.remedia.ui.compose;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.State;
import androidx.compose.ui.input.pointer.AwaitPointerEventScope;
import androidx.compose.ui.input.pointer.PointerInputEventHandler;
import androidx.compose.ui.input.pointer.PointerInputScope;
import androidx.compose.ui.input.pointer.util.VelocityTracker;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.RestrictedSuspendLambda;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class MediaKt$Navigation$1$1$2$1 implements PointerInputEventHandler {
    public /* synthetic */ State $currentProgress$delegate;
    public /* synthetic */ MutableState $isDrag$delegate;
    public /* synthetic */ MutableState $isDragStartedOnThumb$delegate;
    public /* synthetic */ MediaKt$Navigation$1$1$sliderDragDelta$1$1 $sliderDragDelta;
    public /* synthetic */ VelocityTracker $velocityTracker;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.media.remedia.ui.compose.MediaKt$Navigation$1$1$2$1$1, reason: invalid class name */
    final class AnonymousClass1 extends RestrictedSuspendLambda implements Function2 {
        final /* synthetic */ State $currentProgress$delegate;
        final /* synthetic */ MutableState $isDrag$delegate;
        final /* synthetic */ MutableState $isDragStartedOnThumb$delegate;
        final /* synthetic */ MediaKt$Navigation$1$1$sliderDragDelta$1$1 $sliderDragDelta;
        final /* synthetic */ VelocityTracker $velocityTracker;
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(MediaKt$Navigation$1$1$sliderDragDelta$1$1 mediaKt$Navigation$1$1$sliderDragDelta$1$1, VelocityTracker velocityTracker, MutableState mutableState, State state, MutableState mutableState2, Continuation continuation) {
            super(2, continuation);
            this.$sliderDragDelta = mediaKt$Navigation$1$1$sliderDragDelta$1$1;
            this.$velocityTracker = velocityTracker;
            this.$isDrag$delegate = mutableState;
            this.$currentProgress$delegate = state;
            this.$isDragStartedOnThumb$delegate = mutableState2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$sliderDragDelta, this.$velocityTracker, this.$isDrag$delegate, this.$currentProgress$delegate, this.$isDragStartedOnThumb$delegate, continuation);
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
        /* JADX WARN: Removed duplicated region for block: B:11:0x0030 A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x0045 A[LOOP:0: B:13:0x003f->B:15:0x0045, LOOP_END] */
        /* JADX WARN: Removed duplicated region for block: B:18:0x0063  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0076  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x002e -> B:12:0x0031). Please report as a decompilation issue!!! */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r13) {
            /*
                Method dump skipped, instructions count: 277
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.media.remedia.ui.compose.MediaKt$Navigation$1$1$2$1.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    @Override // androidx.compose.ui.input.pointer.PointerInputEventHandler
    public final Object invoke(PointerInputScope pointerInputScope, Continuation continuation) {
        Object objAwaitPointerEventScope = pointerInputScope.awaitPointerEventScope(new AnonymousClass1(this.$sliderDragDelta, this.$velocityTracker, this.$isDrag$delegate, this.$currentProgress$delegate, this.$isDragStartedOnThumb$delegate, null), continuation);
        return objAwaitPointerEventScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objAwaitPointerEventScope : Unit.INSTANCE;
    }
}
