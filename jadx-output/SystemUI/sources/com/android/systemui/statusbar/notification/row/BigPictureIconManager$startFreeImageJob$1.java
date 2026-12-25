package com.android.systemui.statusbar.notification.row;

import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.util.Size;
import com.android.systemui.statusbar.notification.row.BigPictureIconManager;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
final class BigPictureIconManager$startFreeImageJob$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Size $drawableSize;
    final /* synthetic */ Icon $icon;
    Object L$0;
    int label;
    final /* synthetic */ BigPictureIconManager this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Pair<Drawable, BigPictureIconManager.DrawableState> $drawableAndState;
        int label;
        final /* synthetic */ BigPictureIconManager this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(BigPictureIconManager bigPictureIconManager, Pair pair, Continuation continuation) {
            super(2, continuation);
            this.this$0 = bigPictureIconManager;
            this.$drawableAndState = pair;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, this.$drawableAndState, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BigPictureIconManager.access$applyDrawableAndState(this.this$0, this.$drawableAndState);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BigPictureIconManager$startFreeImageJob$1(BigPictureIconManager bigPictureIconManager, Icon icon, Size size, Continuation continuation) {
        super(2, continuation);
        this.this$0 = bigPictureIconManager;
        this.$icon = icon;
        this.$drawableSize = size;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation create(Object obj, Continuation continuation) {
        return new BigPictureIconManager$startFreeImageJob$1(this.this$0, this.$icon, this.$drawableSize, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((BigPictureIconManager$startFreeImageJob$1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0075, code lost:
    
        if (kotlinx.coroutines.BuildersKt.withContext(r9, r4, r8) == r0) goto L15;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r8.label
            r2 = 0
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L21
            if (r1 == r4) goto L1d
            if (r1 != r3) goto L17
            java.lang.Object r0 = r8.L$0
            kotlin.Pair r0 = (kotlin.Pair) r0
            kotlin.ResultKt.throwOnFailure(r9)
            goto L78
        L17:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r8)
            return r2
        L1d:
            kotlin.ResultKt.throwOnFailure(r9)
            goto L2f
        L21:
            kotlin.ResultKt.throwOnFailure(r9)
            r8.label = r4
            r4 = 3000(0xbb8, double:1.482E-320)
            java.lang.Object r9 = kotlinx.coroutines.DelayKt.delay(r4, r8)
            if (r9 != r0) goto L2f
            goto L77
        L2f:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r9 = r8.this$0
            android.graphics.drawable.Icon r1 = r8.$icon
            android.util.Size r4 = r8.$drawableSize
            r9.getClass()
            com.android.systemui.statusbar.notification.row.PlaceHolderDrawable r9 = new com.android.systemui.statusbar.notification.row.PlaceHolderDrawable
            int r5 = r4.getWidth()
            int r4 = r4.getHeight()
            r9.<init>(r5, r4)
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$DrawableState$PlaceHolder r4 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$DrawableState$PlaceHolder
            android.util.Size r5 = new android.util.Size
            int r6 = r9.getIntrinsicWidth()
            int r7 = r9.getIntrinsicHeight()
            r5.<init>(r6, r7)
            r4.<init>(r1, r5)
            kotlin.Pair r1 = new kotlin.Pair
            r1.<init>(r9, r4)
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r9 = r8.this$0
            kotlinx.coroutines.CoroutineDispatcher r9 = com.android.systemui.statusbar.notification.row.BigPictureIconManager.access$getMainDispatcher$p(r9)
            com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1$1 r4 = new com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1$1
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r5 = r8.this$0
            r4.<init>(r5, r1, r2)
            java.lang.Object r1 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)
            r8.L$0 = r1
            r8.label = r3
            java.lang.Object r9 = kotlinx.coroutines.BuildersKt.withContext(r9, r4, r8)
            if (r9 != r0) goto L78
        L77:
            return r0
        L78:
            com.android.systemui.statusbar.notification.row.BigPictureIconManager r8 = r8.this$0
            r8.getClass()
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.notification.row.BigPictureIconManager$startFreeImageJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
