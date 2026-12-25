package com.android.systemui.volume.dialog;

import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.ComponentDialog;
import com.android.systemui.R;
import com.android.systemui.lifecycle.RepeatWhenAttachedKt;
import com.android.systemui.volume.dialog.dagger.factory.VolumeDialogComponentFactory;
import com.android.systemui.volume.dialog.domain.interactor.VolumeDialogVisibilityInteractor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.CoroutineScopeKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialog extends ComponentDialog {
    private final VolumeDialogComponentFactory componentFactory;
    public final boolean isVolumeDialogVertical;
    private final VolumeDialogVisibilityInteractor visibilityInteractor;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Factory {
        VolumeDialog create(boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.VolumeDialog$onCreate$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function3 {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(3, continuation);
        }

        @Override // kotlin.jvm.functions.Function3
        public final Object invoke(Object obj, Object obj2, Object obj3) {
            return VolumeDialog.this.new AnonymousClass1((Continuation) obj3).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                VolumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1 volumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1 = new VolumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1(null, "[Volume]dialog", VolumeDialog.this);
                this.L$0 = SpillingKt.nullOutSpilledVariable("[Volume]dialog");
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(volumeDialog$onCreate$1$invokeSuspend$$inlined$coroutineScopeTraced$1, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }
    }

    public VolumeDialog(Context context, VolumeDialogComponentFactory volumeDialogComponentFactory, VolumeDialogVisibilityInteractor volumeDialogVisibilityInteractor, boolean z) {
        super(context, R.style.Theme_SystemUI_Dialog_Volume);
        this.componentFactory = volumeDialogComponentFactory;
        this.visibilityInteractor = volumeDialogVisibilityInteractor;
        this.isVolumeDialogVertical = z;
        Window window = getWindow();
        window.getClass();
        window.addFlags(android.R.string.config_systemAutomotiveCluster);
        window.addPrivateFlags(536870912);
        window.setType(2020);
        window.setWindowAnimations(-1);
        WindowManager.LayoutParams attributes = window.getAttributes();
        attributes.setTitle("VolumeDialog");
        window.setAttributes(attributes);
        if (z) {
            window.setLayout(-2, -1);
            window.setGravity(8388613);
        } else {
            window.setLayout(-1, -2);
            window.setGravity(8388661);
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.isVolumeDialogVertical) {
            setContentView(R.layout.volume_dialog);
        } else {
            setContentView(R.layout.volume_dialog_horizontal);
        }
        RepeatWhenAttachedKt.repeatWhenAttached$default(requireViewById(R.id.volume_dialog), null, new AnonymousClass1(null), 3);
    }

    @Override // android.app.Dialog
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (!isShowing() || motionEvent.getAction() != 4) {
            return false;
        }
        this.visibilityInteractor.dismissDialog(1);
        return true;
    }
}
