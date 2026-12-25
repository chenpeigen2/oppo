package com.android.systemui.accessibility.extradim;

import android.content.DialogInterface;
import android.widget.Toast;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class ExtraDimDialogDelegate$onClickListener$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ ExtraDimDialogDelegate this$0;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.accessibility.extradim.ExtraDimDialogDelegate$onClickListener$1$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ DialogInterface $dialog;
        int label;
        final /* synthetic */ ExtraDimDialogDelegate this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DialogInterface dialogInterface, ExtraDimDialogDelegate extraDimDialogDelegate, Continuation continuation) {
            super(2, continuation);
            this.$dialog = dialogInterface;
            this.this$0 = extraDimDialogDelegate;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return new AnonymousClass1(this.$dialog, this.this$0, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.$dialog.dismiss();
                ExtraDimDialogDelegate extraDimDialogDelegate = this.this$0;
                this.label = 1;
                if (ExtraDimDialogDelegate.access$onRemoveExtraDimShortcutButtonClicked(extraDimDialogDelegate, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            Toast.makeText(this.this$0.context, this.this$0.context.getText(R.string.accessibility_deprecate_extra_dim_dialog_toast), 1).show();
            return Unit.INSTANCE;
        }
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        CoroutineTracingKt.launchTraced$default(this.this$0.applicationScope, null, null, null, new AnonymousClass1(dialogInterface, this.this$0, null), 7);
    }
}
