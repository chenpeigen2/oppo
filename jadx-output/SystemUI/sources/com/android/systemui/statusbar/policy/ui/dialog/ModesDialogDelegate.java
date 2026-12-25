package com.android.systemui.statusbar.policy.ui.dialog;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.Log;
import android.view.MotionEvent;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.android.internal.annotations.VisibleForTesting;
import com.android.settingslib.notification.modes.EnableDndDialogFactory;
import com.android.systemui.R;
import com.android.systemui.animation.ActivityTransitionAnimator;
import com.android.systemui.animation.DialogCuj;
import com.android.systemui.animation.DialogTransitionAnimator;
import com.android.systemui.animation.Expandable;
import com.android.systemui.animation.TransitionAnimator;
import com.android.systemui.animation.back.BackAnimationSpec;
import com.android.systemui.plugins.ActivityStarter;
import com.android.systemui.qs.tiles.dialog.QSEnableDndDialogMetricsLogger;
import com.android.systemui.shade.domain.interactor.ShadeDialogContextInteractor;
import com.android.systemui.statusbar.phone.ComponentSystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.statusbar.phone.SystemUIDialogFactory;
import com.android.systemui.statusbar.phone.SystemUIDialogFactoryExtKt;
import com.android.systemui.statusbar.policy.ui.dialog.composable.ModeTileGridKt;
import com.android.systemui.statusbar.policy.ui.dialog.viewmodel.ModesDialogViewModel;
import com.android.systemui.util.Assert;
import java.lang.invoke.VarHandle;
import javax.inject.Provider;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ModesDialogDelegate implements SystemUIDialog.Delegate {
    private static final String INTERACTION_JANK_TAG = "configure_priority_modes";
    private static final String TAG = "ModesDialogDelegate";
    private final ActivityStarter activityStarter;
    private final CoroutineScope applicationCoroutineScope;
    private final CoroutineContext bgContext;
    private final Context context;
    private ComponentSystemUIDialog currentDialog;
    private final ModesDialogEventLogger dialogEventLogger;
    private final DialogTransitionAnimator dialogTransitionAnimator;
    private final Lazy dndDurationDialogLogger$delegate;
    private final CoroutineContext mainCoroutineContext;
    private final ShadeDialogContextInteractor shadeDisplayContextRepository;
    private final SystemUIDialogFactory sysuiDialogFactory;
    private final Provider viewModel;
    public static final Companion Companion = new Companion();
    private static final Intent ZEN_MODE_SETTINGS_INTENT = new Intent("android.settings.ZEN_MODE_SETTINGS");

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$createDialog$2, reason: invalid class name */
    /* loaded from: classes4.dex */
    public final class AnonymousClass2 implements DefaultLifecycleObserver {
        public /* synthetic */ ModesDialogDelegate this$0;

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
            this.this$0.setCurrentDialog(null);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$launchFromDialog$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ Intent $intent;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$launchFromDialog$1$1, reason: invalid class name and collision with other inner class name */
        final class C05711 extends SuspendLambda implements Function2 {
            final /* synthetic */ Intent $intent;
            int label;
            final /* synthetic */ ModesDialogDelegate this$0;

            /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
            /* renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$launchFromDialog$1$1$1, reason: invalid class name and collision with other inner class name */
            final class C05721 extends SuspendLambda implements Function2 {
                final /* synthetic */ Intent $intent;
                int label;
                final /* synthetic */ ModesDialogDelegate this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C05721(ModesDialogDelegate modesDialogDelegate, Intent intent, Continuation continuation) {
                    super(2, continuation);
                    this.this$0 = modesDialogDelegate;
                    this.$intent = intent;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Continuation create(Object obj, Continuation continuation) {
                    return new C05721(this.this$0, this.$intent, continuation);
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ((C05721) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object obj) {
                    IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    if (this.label != 0) {
                        Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ResultKt.throwOnFailure(obj);
                    ModesDialogDelegate.access$actualLaunchFromDialog(this.this$0, this.$intent);
                    return Unit.INSTANCE;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05711(ModesDialogDelegate modesDialogDelegate, Intent intent, Continuation continuation) {
                super(2, continuation);
                this.this$0 = modesDialogDelegate;
                this.$intent = intent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                return new C05711(this.this$0, this.$intent, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05711) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    CoroutineContext coroutineContext = this.this$0.mainCoroutineContext;
                    C05721 c05721 = new C05721(this.this$0, this.$intent, null);
                    this.label = 1;
                    if (BuildersKt.withContext(coroutineContext, c05721, this) == coroutine_suspended) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Intent intent, Continuation continuation) {
            super(2, continuation);
            this.$intent = intent;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDialogDelegate.this.new AnonymousClass1(this.$intent, continuation);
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
                CoroutineContext coroutineContext = ModesDialogDelegate.this.bgContext;
                C05711 c05711 = new C05711(ModesDialogDelegate.this, this.$intent, null);
                this.label = 1;
                if (BuildersKt.withContext(coroutineContext, c05711, this) == coroutine_suspended) {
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

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1, reason: invalid class name and case insensitive filesystem */
    final class C16701 extends ContinuationImpl {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public C16701(Continuation continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return ModesDialogDelegate.this.showDialog(null, this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$2, reason: invalid class name and case insensitive filesystem */
    final class C16712 extends SuspendLambda implements Function2 {
        final /* synthetic */ Expandable $expandable;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C16712(Expandable expandable, Continuation continuation) {
            super(2, continuation);
            this.$expandable = expandable;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return ModesDialogDelegate.this.new C16712(this.$expandable, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((C16712) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            if (ModesDialogDelegate.this.getCurrentDialog() == null) {
                ModesDialogDelegate.this.createDialog();
            }
            Expandable expandable = this.$expandable;
            if (expandable == null || (controllerDialogTransitionController = expandable.dialogTransitionController(new DialogCuj(58, ModesDialogDelegate.INTERACTION_JANK_TAG))) == null) {
                ComponentSystemUIDialog currentDialog = ModesDialogDelegate.this.getCurrentDialog();
                currentDialog.getClass();
                currentDialog.show();
                return Unit.INSTANCE;
            }
            ModesDialogDelegate modesDialogDelegate = ModesDialogDelegate.this;
            TransitionAnimator.Companion.getClass();
            DialogTransitionAnimator dialogTransitionAnimator = modesDialogDelegate.dialogTransitionAnimator;
            ComponentSystemUIDialog currentDialog2 = modesDialogDelegate.getCurrentDialog();
            currentDialog2.getClass();
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            return Boxing.boxBoolean(dialogTransitionAnimator.show((Dialog) currentDialog2, controllerDialogTransitionController, false));
        }
    }

    /* renamed from: $r8$lambda$q-eeaDJOdcKl_xUPvyjuxI-K71o, reason: not valid java name */
    public static Unit m6866$r8$lambda$qeeaDJOdcKl_xUPvyjuxIK71o(ModesDialogDelegate modesDialogDelegate, Composer composer, int i) {
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(129621693, i, -1, "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent.<anonymous> (ModesDialogDelegate.kt:125)");
            }
            ModeTileGridKt.ModeTileGrid((ModesDialogViewModel) modesDialogDelegate.viewModel.get(), null, false, composer, 0, 6);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    public static QSEnableDndDialogMetricsLogger $r8$lambda$u72MmJZiklQZ5OJS3AnjVGK_IGQ(ModesDialogDelegate modesDialogDelegate) {
        return new QSEnableDndDialogMetricsLogger(modesDialogDelegate.context);
    }

    public ModesDialogDelegate(Context context, SystemUIDialogFactory systemUIDialogFactory, DialogTransitionAnimator dialogTransitionAnimator, ActivityStarter activityStarter, Provider provider, ModesDialogEventLogger modesDialogEventLogger, CoroutineScope coroutineScope, CoroutineContext coroutineContext, CoroutineContext coroutineContext2, ShadeDialogContextInteractor shadeDialogContextInteractor) {
        this.context = context;
        this.sysuiDialogFactory = systemUIDialogFactory;
        this.dialogTransitionAnimator = dialogTransitionAnimator;
        this.activityStarter = activityStarter;
        this.viewModel = provider;
        this.dialogEventLogger = modesDialogEventLogger;
        this.applicationCoroutineScope = coroutineScope;
        this.mainCoroutineContext = coroutineContext;
        this.bgContext = coroutineContext2;
        this.shadeDisplayContextRepository = shadeDialogContextInteractor;
        ModesDialogDelegate$$ExternalSyntheticLambda0 modesDialogDelegate$$ExternalSyntheticLambda0 = new ModesDialogDelegate$$ExternalSyntheticLambda0(0);
        modesDialogDelegate$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.dndDurationDialogLogger$delegate = LazyKt__LazyJVMKt.lazy(modesDialogDelegate$$ExternalSyntheticLambda0);
    }

    public static final void access$actualLaunchFromDialog(ModesDialogDelegate modesDialogDelegate, Intent intent) {
        ComponentSystemUIDialog componentSystemUIDialog;
        modesDialogDelegate.getClass();
        Assert.isMainThread();
        if (modesDialogDelegate.currentDialog == null) {
            Log.w(TAG, "Cannot launch from dialog, the dialog is not present. Will launch activity without animating.");
        }
        ComponentSystemUIDialog componentSystemUIDialog2 = modesDialogDelegate.currentDialog;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = null;
        if (componentSystemUIDialog2 != null) {
            DialogTransitionAnimator dialogTransitionAnimator = modesDialogDelegate.dialogTransitionAnimator;
            DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
            controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(componentSystemUIDialog2, (Integer) null);
        }
        if (controllerCreateActivityTransitionController == null && (componentSystemUIDialog = modesDialogDelegate.currentDialog) != null) {
            componentSystemUIDialog.dismiss();
        }
        modesDialogDelegate.activityStarter.startActivity(intent, true, controllerCreateActivityTransitionController);
    }

    @VisibleForTesting
    public static /* synthetic */ void getCurrentDialog$annotations() {
    }

    private final QSEnableDndDialogMetricsLogger getDndDurationDialogLogger() {
        return (QSEnableDndDialogMetricsLogger) this.dndDurationDialogLogger$delegate.getValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ModesDialogContent(com.android.systemui.statusbar.phone.SystemUIDialog r17, androidx.compose.runtime.Composer r18, int r19) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = -134546816(0xfffffffff7fafa80, float:-1.0180898E34)
            r4 = r18
            androidx.compose.runtime.Composer r13 = r4.startRestartGroup(r3)
            r4 = r2 & 6
            if (r4 != 0) goto L1e
            boolean r4 = r13.changedInstance(r1)
            if (r4 == 0) goto L1b
            r4 = 4
            goto L1c
        L1b:
            r4 = 2
        L1c:
            r4 = r4 | r2
            goto L1f
        L1e:
            r4 = r2
        L1f:
            r5 = r2 & 48
            if (r5 != 0) goto L2f
            boolean r5 = r13.changedInstance(r0)
            if (r5 == 0) goto L2c
            r5 = 32
            goto L2e
        L2c:
            r5 = 16
        L2e:
            r4 = r4 | r5
        L2f:
            r5 = r4 & 19
            r6 = 18
            r7 = 0
            r8 = 1
            if (r5 == r6) goto L39
            r5 = r8
            goto L3a
        L39:
            r5 = r7
        L3a:
            r6 = r4 & 1
            boolean r5 = r13.shouldExecute(r5, r6)
            if (r5 == 0) goto Lc9
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L4e
            r5 = -1
            java.lang.String r6 = "com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent (ModesDialogDelegate.kt:112)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r4, r5, r6)
        L4e:
            androidx.compose.ui.Modifier$Companion r3 = androidx.compose.ui.Modifier.Companion
            boolean r4 = r13.changedInstance(r1)
            java.lang.Object r5 = r13.rememberedValue()
            if (r4 != 0) goto L62
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r5 != r4) goto L6f
        L62:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda2 r5 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda2
            r5.<init>()
            r5.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r13.updateRememberedValue(r5)
        L6f:
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            androidx.compose.ui.Modifier r6 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics(r3, r7, r5)
            com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt r3 = com.android.systemui.statusbar.policy.ui.dialog.ComposableSingletons$ModesDialogDelegateKt.INSTANCE
            kotlin.jvm.functions.Function2 r4 = r3.getLambda$544948510$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core()
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda3 r3 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda3
            r3.<init>(r7)
            r3.f$0 = r0
            java.lang.invoke.VarHandle.storeStoreFence()
            r5 = 129621693(0x7b9debd, float:2.796662E-34)
            r7 = 54
            androidx.compose.runtime.internal.ComposableLambda r5 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r5, r8, r3, r13, r7)
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda3 r3 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda3
            r3.<init>(r8)
            r3.f$0 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r9 = -1116358758(0xffffffffbd75b79a, float:-0.05998955)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r9, r8, r3, r13, r7)
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda5 r9 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda5
            r9.<init>()
            r9.f$0 = r0
            r9.f$1 = r1
            java.lang.invoke.VarHandle.storeStoreFence()
            r10 = -1947012392(0xffffffff8bf2f2d8, float:-9.35804E-32)
            androidx.compose.runtime.internal.ComposableLambda r10 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r10, r8, r9, r13, r7)
            r14 = 1597494(0x186036, float:2.238566E-39)
            r15 = 424(0x1a8, float:5.94E-43)
            r7 = 0
            r9 = 0
            r11 = 0
            r12 = 0
            r8 = r3
            com.android.compose.dialog.AlertDialogContentKt.m4933AlertDialogContentHXNGIdc(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            boolean r3 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r3 == 0) goto Lcc
            androidx.compose.runtime.ComposerKt.traceEventEnd()
            goto Lcc
        Lc9:
            r13.skipToGroupEnd()
        Lcc:
            androidx.compose.runtime.ScopeUpdateScope r3 = r13.endRestartGroup()
            if (r3 == 0) goto Le3
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda6 r4 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$$ExternalSyntheticLambda6
            r4.<init>()
            r4.f$0 = r0
            r4.f$1 = r1
            r4.f$2 = r2
            java.lang.invoke.VarHandle.storeStoreFence()
            r3.updateScope(r4)
        Le3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.ModesDialogContent(com.android.systemui.statusbar.phone.SystemUIDialog, androidx.compose.runtime.Composer, int):void");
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
            Log.w(TAG, "Dialog is already open, dismissing it and creating a new one.");
            ComponentSystemUIDialog componentSystemUIDialog = this.currentDialog;
            if (componentSystemUIDialog != null) {
                componentSystemUIDialog.dismiss();
            }
        }
        SystemUIDialogFactory systemUIDialogFactory = this.sysuiDialogFactory;
        Context context = this.shadeDisplayContextRepository.getContext();
        ModesDialogDelegate$$ExternalSyntheticLambda1 modesDialogDelegate$$ExternalSyntheticLambda1 = new ModesDialogDelegate$$ExternalSyntheticLambda1();
        modesDialogDelegate$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        ComponentSystemUIDialog componentSystemUIDialogCreate$default = SystemUIDialogFactoryExtKt.create$default(systemUIDialogFactory, context, 0, false, null, null, false, ComposableLambdaKt.composableLambdaInstance(-256186960, true, modesDialogDelegate$$ExternalSyntheticLambda1), 126);
        this.currentDialog = componentSystemUIDialogCreate$default;
        if (componentSystemUIDialogCreate$default != null && (lifecycle = componentSystemUIDialogCreate$default.getLifecycle()) != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            lifecycle.addObserver(anonymousClass2);
        }
        ComponentSystemUIDialog componentSystemUIDialog2 = this.currentDialog;
        componentSystemUIDialog2.getClass();
        return componentSystemUIDialog2;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ boolean dispatchTouchEvent(Dialog dialog, MotionEvent motionEvent) {
        return super.dispatchTouchEvent(dialog, motionEvent);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ BackAnimationSpec getBackAnimationSpec(Function0 function0) {
        return super.getBackAnimationSpec(function0);
    }

    public final Context getContext() {
        return this.context;
    }

    public final ComponentSystemUIDialog getCurrentDialog() {
        return this.currentDialog;
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getHeight(Dialog dialog) {
        return super.getHeight(dialog);
    }

    @Override // com.android.systemui.statusbar.phone.SystemUIDialog.Delegate, com.android.systemui.statusbar.phone.DialogDelegate
    public /* bridge */ /* synthetic */ int getWidth(Dialog dialog) {
        return super.getWidth(dialog);
    }

    public final void launchFromDialog(Intent intent) {
        BuildersKt.launch$default(this.applicationCoroutineScope, null, null, new AnonymousClass1(intent, null), 3);
    }

    public final Dialog makeDndDurationDialog() {
        AlertDialog alertDialogCreateDialog = new EnableDndDialogFactory(this.context, R.style.Theme_SystemUI_Dialog, true, getDndDurationDialogLogger()).createDialog();
        SystemUIDialog.applyFlags(alertDialogCreateDialog, true);
        SystemUIDialog.setShowForAllUsers(alertDialogCreateDialog, true);
        SystemUIDialog.registerDismissListener(alertDialogCreateDialog, null);
        SystemUIDialog.setDialogSize(alertDialogCreateDialog);
        return alertDialogCreateDialog;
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

    @VisibleForTesting
    public final void openSettings(SystemUIDialog systemUIDialog) {
        this.dialogEventLogger.logDialogSettings();
        DialogTransitionAnimator dialogTransitionAnimator = this.dialogTransitionAnimator;
        DialogTransitionAnimator.Companion companion = DialogTransitionAnimator.Companion;
        ActivityTransitionAnimator.Controller controllerCreateActivityTransitionController = dialogTransitionAnimator.createActivityTransitionController(systemUIDialog, (Integer) null);
        if (controllerCreateActivityTransitionController == null) {
            systemUIDialog.dismiss();
        }
        this.activityStarter.startActivity(ZEN_MODE_SETTINGS_INTENT, true, controllerCreateActivityTransitionController);
    }

    public final void setCurrentDialog(ComponentSystemUIDialog componentSystemUIDialog) {
        this.currentDialog = componentSystemUIDialog;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object showDialog(com.android.systemui.animation.Expandable r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.C16701
            if (r0 == 0) goto L13
            r0 = r7
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1 r0 = (com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.C16701) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1 r0 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$1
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
            com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$2 r2 = new com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate$showDialog$2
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
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.statusbar.policy.ui.dialog.ModesDialogDelegate.showDialog(com.android.systemui.animation.Expandable, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
