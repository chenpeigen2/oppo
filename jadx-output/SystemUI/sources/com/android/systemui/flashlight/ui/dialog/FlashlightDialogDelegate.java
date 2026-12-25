package com.android.systemui.flashlight.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.MotionEvent;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.flashlight.shared.logger.FlashlightLogger;
import com.android.systemui.flashlight.ui.viewmodel.FlashlightSliderViewModel;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FlashlightDialogDelegate implements SystemUIDialog.Delegate {
    public static final Companion Companion = new Companion();
    private static final String FLASHLIGHT_DONE_TAG = "flashlight_done";
    private static final String FLASHLIGHT_OFF_TAG = "flashlight_off";
    private static final String FLASHLIGHT_TITLE_TAG = "flashlight_title";
    private static final String INTERACTION_JANK_TAG = "flashlight";
    private ComponentSystemUIDialog currentDialog;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final FlashlightLogger logger;
    private final CoroutineContext mainCoroutineContext;
    private final ShadeDialogContextInteractor shadeDialogContextInteractor;
    private final SystemUIDialogFactory sysuiDialogFactory;
    private final FlashlightSliderViewModel.Factory viewModelFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$createDialog$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass2 implements DefaultLifecycleObserver {
        public /* synthetic */ FlashlightDialogDelegate this$0;

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onCreate(LifecycleOwner lifecycleOwner) {
            super.onCreate(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
            super.onDestroy(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onPause(LifecycleOwner lifecycleOwner) {
            super.onPause(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onResume(LifecycleOwner lifecycleOwner) {
            super.onResume(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public /* bridge */ /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
            super.onStart(lifecycleOwner);
        }

        @Override // androidx.lifecycle.DefaultLifecycleObserver
        public final void onStop(LifecycleOwner lifecycleOwner) {
            Assert.isMainThread();
            this.this$0.currentDialog = null;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$1, reason: invalid class name */
    final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return FlashlightDialogDelegate.this.showDialog(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$2, reason: invalid class name and case insensitive filesystem */
    final class C13312 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C13312(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return FlashlightDialogDelegate.this.new C13312(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C13312) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            DialogTransitionAnimator.Controller controllerDialogTransitionController;
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            FlashlightDialogDelegate flashlightDialogDelegate = FlashlightDialogDelegate.this;
            flashlightDialogDelegate.currentDialog = (ComponentSystemUIDialog) flashlightDialogDelegate.createDialog();
            Expandable expandable = this.$expandable;
            if (expandable == null || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, "flashlight"))) == null) {
                ComponentSystemUIDialog componentSystemUIDialog = FlashlightDialogDelegate.this.currentDialog;
                componentSystemUIDialog.getClass();
                componentSystemUIDialog.show();
                return Unit.INSTANCE;
            }
            FlashlightDialogDelegate flashlightDialogDelegate2 = FlashlightDialogDelegate.this;
            TransitionAnimator.Companion.getClass();
            DialogTransitionAnimator dialogTransitionAnimator = flashlightDialogDelegate2.dialogTransitionAnimator;
            ComponentSystemUIDialog componentSystemUIDialog2 = flashlightDialogDelegate2.currentDialog;
            componentSystemUIDialog2.getClass();
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            return Boxing.boxBoolean(dialogTransitionAnimator.show((Dialog) componentSystemUIDialog2, controllerDialogTransitionController, false));
        }
    }

    public FlashlightDialogDelegate(CoroutineContext coroutineContext, SystemUIDialogFactory systemUIDialogFactory, ShadeDialogContextInteractor shadeDialogContextInteractor, DialogTransitionAnimator dialogTransitionAnimator, FlashlightSliderViewModel.Factory factory, FlashlightLogger flashlightLogger) {
        this.mainCoroutineContext = coroutineContext;
        this.sysuiDialogFactory = systemUIDialogFactory;
        this.shadeDialogContextInteractor = shadeDialogContextInteractor;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.viewModelFactory = factory;
        this.logger = flashlightLogger;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0060  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void FlashlightDialogContent(com.android.systemui.statusbar.phone.SystemUIDialog r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.FlashlightDialogContent(com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):void");
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeCreate(Dialog dialog, Bundle bundle) {
        super.beforeCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void beforeDismiss(Dialog dialog) {
        super.beforeDismiss(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate
    public SystemUIDialog createDialog() {
        Lifecycle lifecycle;
        Assert.isMainThread();
        if (this.currentDialog != null) {
            this.logger.dialogW("Already open when creating, dismissing it and creating a new one");
            ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.dismiss();
            }
            ComponentSystemUIDialog componentSystemUIDialog2 = this.currentDialog;
            componentSystemUIDialog2.getClass();
            return componentSystemUIDialog2;
        }
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        Context context = this.shadeDialogContextInteractor.getContext();
        FlashlightDialogDelegate$$ExternalSyntheticLambda0 flashlightDialogDelegate$$ExternalSyntheticLambda0 = new FlashlightDialogDelegate$$ExternalSyntheticLambda0();
        flashlightDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(2076744315, true, flashlightDialogDelegate$$ExternalSyntheticLambda0), 126);
        this.currentDialog = componentSystemUIDialogCreate$default;
        if (componentSystemUIDialogCreate$default != null && (lifecycle = componentSystemUIDialogCreate$default.getLifecycle()) != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            lifecycle.addObserver(anonymousClass2);
        }
        ComponentSystemUIDialog componentSystemUIDialog3 = this.currentDialog;
        componentSystemUIDialog3.getClass();
        return componentSystemUIDialog3;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onConfigurationChanged(Dialog dialog, Configuration configuration) {
        super.onConfigurationChanged(dialog, configuration);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onCreate(Dialog dialog, Bundle bundle) {
        super.onCreate(dialog, bundle);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStart(Dialog dialog) {
        super.onStart(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onStop(Dialog dialog) {
        super.onStop(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean onTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.onTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ void onWindowFocusChanged(Dialog dialog, boolean z) {
        super.onWindowFocusChanged(dialog, z);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showDialog(com.android.systemui.animation.Expandable r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.AnonymousClass1
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$1 r0 = (com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.AnonymousClass1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$1 r0 = new com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$1
            r0.<init>(r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            if (r2 != r4) goto L2e
            java.lang.Object r6 = r0.L$0
            com.android.systemui.animation.Expandable r6 = (com.android.systemui.animation.Expandable) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L4d
        L2e:
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            okio.Path$$ExternalSyntheticBUOutline0.m$1(r5)
            return r3
        L34:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.coroutines.CoroutineContext r7 = r5.mainCoroutineContext
            com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$2 r2 = new com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate$showDialog$2
            r2.<init>(r6, r3)
            java.lang.Object r6 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r6)
            r0.L$0 = r6
            r0.label = r4
            java.lang.Object r6 = kotlinx.coroutines.BuildersKt.withContext(r7, r2, r0)
            if (r6 != r1) goto L4d
            return r1
        L4d:
            com.android.systemui.statusbar.phone.ComponentSystemUIDialog r5 = r5.currentDialog
            r5.getClass()
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.flashlight.ui.dialog.FlashlightDialogDelegate.showDialog(com.android.systemui.animation.Expandable, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
