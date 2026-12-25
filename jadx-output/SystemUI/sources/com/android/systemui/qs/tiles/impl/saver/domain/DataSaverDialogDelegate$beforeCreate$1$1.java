package com.android.systemui.qs.tiles.impl.saver.domain;

import android.content.DialogInterface;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.coroutines.TracingKt;
import com.android.systemui.qs.tiles.impl.saver.domain.interactor.DataSaverTileUserActionInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class DataSaverDialogDelegate$beforeCreate$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ DataSaverDialogDelegate this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.qs.tiles.impl.saver.domain.DataSaverDialogDelegate$beforeCreate$1$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;
        final /* synthetic */ DataSaverDialogDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DataSaverDialogDelegate dataSaverDialogDelegate, Continuation continuation) {
            super(2, continuation);
            this.this$0 = dataSaverDialogDelegate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.this$0, continuation);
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
            this.this$0.dataSaverController.setDataSaverEnabled(true);
            return Unit.INSTANCE;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        CoroutineTracingKt.launchTraced$default(CoroutineScopeKt.CoroutineScope(this.this$0.backgroundContext.plus(TracingKt.newTracingContext("DataSaverDialogScope"))), null, null, null, new AnonymousClass1(this.this$0, null), 7);
        this.this$0.sharedPreferences.edit().putBoolean(DataSaverTileUserActionInteractor.DIALOG_SHOWN, true).apply();
    }
}
