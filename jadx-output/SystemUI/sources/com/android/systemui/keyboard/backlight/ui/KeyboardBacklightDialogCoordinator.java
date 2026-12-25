package com.android.systemui.keyboard.backlight.ui;

import android.content.Context;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.keyboard.backlight.ui.view.KeyboardBacklightDialog;
import com.android.systemui.keyboard.backlight.ui.viewmodel.BacklightDialogContentViewModel;
import com.android.systemui.keyboard.backlight.ui.viewmodel.BacklightDialogViewModel;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class KeyboardBacklightDialogCoordinator {
    private final CoroutineScope applicationScope;
    private final Function2 createDialog;
    private KeyboardBacklightDialog dialog;
    private final BacklightDialogViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.backlight.ui.KeyboardBacklightDialogCoordinator$startListening$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.backlight.ui.KeyboardBacklightDialogCoordinator$startListening$1$1, reason: invalid class name and collision with other inner class name */
        public final class C02001 implements FlowCollector {
            public /* synthetic */ KeyboardBacklightDialogCoordinator this$0;

            @Override // kotlinx.coroutines.flow.FlowCollector
            public final Object emit(Object obj, Continuation continuation) {
                BacklightDialogContentViewModel backlightDialogContentViewModel = (BacklightDialogContentViewModel) obj;
                KeyboardBacklightDialogCoordinator keyboardBacklightDialogCoordinator = this.this$0;
                if (backlightDialogContentViewModel != null) {
                    KeyboardBacklightDialogCoordinator.access$showDialog(keyboardBacklightDialogCoordinator, backlightDialogContentViewModel);
                } else {
                    KeyboardBacklightDialog dialog = keyboardBacklightDialogCoordinator.getDialog();
                    if (dialog != null) {
                        dialog.dismiss();
                    }
                    keyboardBacklightDialogCoordinator.setDialog(null);
                }
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return KeyboardBacklightDialogCoordinator.this.new AnonymousClass1(continuation);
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
                Flow dialogContent = KeyboardBacklightDialogCoordinator.this.viewModel.getDialogContent();
                KeyboardBacklightDialogCoordinator keyboardBacklightDialogCoordinator = KeyboardBacklightDialogCoordinator.this;
                C02001 c02001 = new C02001();
                c02001.this$0 = keyboardBacklightDialogCoordinator;
                VarHandle.storeStoreFence();
                this.label = 1;
                if (dialogContent.collect(c02001, this) == coroutine_suspended) {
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

    public KeyboardBacklightDialogCoordinator(CoroutineScope coroutineScope, Context context, BacklightDialogViewModel backlightDialogViewModel) {
        KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 keyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0 = new KeyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0();
        keyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0.f$0 = context;
        VarHandle.storeStoreFence();
        this(coroutineScope, backlightDialogViewModel, keyboardBacklightDialogCoordinatorKt$$ExternalSyntheticLambda0);
    }

    public static final void access$showDialog(KeyboardBacklightDialogCoordinator keyboardBacklightDialogCoordinator, BacklightDialogContentViewModel backlightDialogContentViewModel) {
        KeyboardBacklightDialog keyboardBacklightDialog = keyboardBacklightDialogCoordinator.dialog;
        if (keyboardBacklightDialog == null) {
            keyboardBacklightDialogCoordinator.dialog = (KeyboardBacklightDialog) keyboardBacklightDialogCoordinator.createDialog.invoke(Integer.valueOf(backlightDialogContentViewModel.getCurrentValue()), Integer.valueOf(backlightDialogContentViewModel.getMaxValue()));
        } else {
            int currentValue = backlightDialogContentViewModel.getCurrentValue();
            int maxValue = backlightDialogContentViewModel.getMaxValue();
            int i = KeyboardBacklightDialog.$r8$clinit;
            keyboardBacklightDialog.updateState(currentValue, maxValue, false);
        }
        KeyboardBacklightDialog keyboardBacklightDialog2 = keyboardBacklightDialogCoordinator.dialog;
        if (keyboardBacklightDialog2 != null) {
            keyboardBacklightDialog2.show();
        }
    }

    public final KeyboardBacklightDialog getDialog() {
        return this.dialog;
    }

    public final void setDialog(KeyboardBacklightDialog keyboardBacklightDialog) {
        this.dialog = keyboardBacklightDialog;
    }

    public final void startListening() {
        CoroutineTracingKt.launchTraced$default(this.applicationScope, null, null, null, new AnonymousClass1(null), 7);
    }

    public KeyboardBacklightDialogCoordinator(CoroutineScope coroutineScope, BacklightDialogViewModel backlightDialogViewModel, Function2 function2) {
        this.applicationScope = coroutineScope;
        this.viewModel = backlightDialogViewModel;
        this.createDialog = function2;
    }
}
