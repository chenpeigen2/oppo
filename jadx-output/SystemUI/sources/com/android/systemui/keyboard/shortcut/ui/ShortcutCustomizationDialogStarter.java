package com.android.systemui.keyboard.shortcut.ui;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import com.android.systemui.keyboard.shortcut.shared.model.ShortcutCustomizationRequestInfo;
import com.android.systemui.keyboard.shortcut.ui.model.ShortcutCustomizationUiState;
import com.android.systemui.keyboard.shortcut.ui.viewmodel.ShortcutCustomizationViewModel;
import com.android.systemui.lifecycle.ExclusiveActivatable;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import java.lang.invoke.VarHandle;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.text.Regex$$ExternalSyntheticBUOutline0;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.StateFlow;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ShortcutCustomizationDialogStarter extends ExclusiveActivatable {
    private Dialog dialog;
    private final SystemUIDialogFactory dialogFactory;
    private final Context displayContext;
    private final Resources resources;
    private final ShortcutCustomizationViewModel viewModel;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface Factory {
        ShortcutCustomizationDialogStarter create(Context context);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2, reason: invalid class name */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2$1, reason: invalid class name */
        final class AnonymousClass1 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShortcutCustomizationDialogStarter this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2$1$1, reason: invalid class name and collision with other inner class name */
            public final class C02031 implements FlowCollector {
                public /* synthetic */ ShortcutCustomizationDialogStarter this$0;

                @Override // kotlinx.coroutines.flow.FlowCollector
                public final Object emit(Object obj, Continuation continuation) {
                    ShortcutCustomizationUiState shortcutCustomizationUiState = (ShortcutCustomizationUiState) obj;
                    ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter = this.this$0;
                    if ((shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.AddShortcutDialog) || (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.DeleteShortcutDialog) || (shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.ResetShortcutDialog)) {
                        if (shortcutCustomizationDialogStarter.dialog == null) {
                            ComponentSystemUIDialog componentSystemUIDialogAccess$createDialog = ShortcutCustomizationDialogStarter.access$createDialog(shortcutCustomizationDialogStarter);
                            componentSystemUIDialogAccess$createDialog.show();
                            shortcutCustomizationDialogStarter.dialog = componentSystemUIDialogAccess$createDialog;
                        }
                    } else {
                        if (!(shortcutCustomizationUiState instanceof ShortcutCustomizationUiState.Inactive)) {
                            LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                            return null;
                        }
                        Dialog dialog = shortcutCustomizationDialogStarter.dialog;
                        if (dialog != null) {
                            dialog.dismiss();
                        }
                        shortcutCustomizationDialogStarter.dialog = null;
                    }
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass1(ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shortcutCustomizationDialogStarter;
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
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    StateFlow shortcutCustomizationUiState = this.this$0.viewModel.getShortcutCustomizationUiState();
                    ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter = this.this$0;
                    C02031 c02031 = new C02031();
                    c02031.this$0 = shortcutCustomizationDialogStarter;
                    VarHandle.storeStoreFence();
                    this.label = 1;
                    if (shortcutCustomizationUiState.collect(c02031, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter$onActivated$2$2, reason: invalid class name and collision with other inner class name */
        final class C02042 extends SuspendLambda implements Function2 {
            int label;
            final /* synthetic */ ShortcutCustomizationDialogStarter this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C02042(ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter, Continuation continuation) {
                super(2, continuation);
                this.this$0 = shortcutCustomizationDialogStarter;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C02042(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C02042) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    ShortcutCustomizationViewModel shortcutCustomizationViewModel = this.this$0.viewModel;
                    this.label = 1;
                    if (shortcutCustomizationViewModel.activate(this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } else {
                    if (i != 1) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                }
                Regex$$ExternalSyntheticBUOutline0.m$1();
                return null;
            }
        }

        public AnonymousClass2(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass2 anonymousClass2 = ShortcutCustomizationDialogStarter.this.new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            CoroutineScope coroutineScope = (CoroutineScope) this.L$0;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            BuildersKt.launch$default(coroutineScope, null, null, new AnonymousClass1(ShortcutCustomizationDialogStarter.this, null), 3);
            return BuildersKt.launch$default(coroutineScope, null, null, new C02042(ShortcutCustomizationDialogStarter.this, null), 3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x011e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Unit $r8$lambda$f0XDWeRkH6XyEOcf_OuF0dQv0Ps(com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter r11, com.android.systemui.statusbar.phone.SystemUIDialog r12, androidx.compose.runtime.Composer r13, int r14) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 435
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter.$r8$lambda$f0XDWeRkH6XyEOcf_OuF0dQv0Ps(com.android.systemui.keyboard.shortcut.ui.ShortcutCustomizationDialogStarter, com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    public static Unit $r8$lambda$kjmT1qvh3JGWO6DKFj66vkfe5OA(ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter) {
        shortcutCustomizationDialogStarter.viewModel.clearSelectedKeyCombination();
        return Unit.INSTANCE;
    }

    public ShortcutCustomizationDialogStarter(ShortcutCustomizationViewModel.Factory factory, SystemUIDialogFactory systemUIDialogFactory, Context context, Resources resources) {
        this.dialogFactory = systemUIDialogFactory;
        this.displayContext = context;
        this.resources = resources;
        this.viewModel = factory.create();
    }

    public static final ComponentSystemUIDialog access$createDialog(ShortcutCustomizationDialogStarter shortcutCustomizationDialogStarter) {
        SystemUIDialogFactory systemUIDialogFactory = shortcutCustomizationDialogStarter.dialogFactory;
        Context context = shortcutCustomizationDialogStarter.displayContext;
        ShortcutCustomizationDialogDelegate shortcutCustomizationDialogDelegate = new ShortcutCustomizationDialogDelegate();
        ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda0 shortcutCustomizationDialogStarter$$ExternalSyntheticLambda0 = new ShortcutCustomizationDialogStarter$$ExternalSyntheticLambda0();
        shortcutCustomizationDialogStarter$$ExternalSyntheticLambda0.f$0 = shortcutCustomizationDialogStarter;
        VarHandle.storeStoreFence();
        return SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, shortcutCustomizationDialogDelegate, false, ComposableLambdaKt.composableLambdaInstance(-1050161393, true, shortcutCustomizationDialogStarter$$ExternalSyntheticLambda0), 94);
    }

    @Override // com.android.systemui.lifecycle.ExclusiveActivatable
    public Object onActivated(Continuation continuation) {
        Object objCoroutineScope = CoroutineScopeKt.coroutineScope(new AnonymousClass2(null), continuation);
        return objCoroutineScope == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objCoroutineScope : Unit.INSTANCE;
    }

    public final void onShortcutCustomizationRequested(ShortcutCustomizationRequestInfo shortcutCustomizationRequestInfo) {
        this.viewModel.onShortcutCustomizationRequested(shortcutCustomizationRequestInfo);
    }
}
