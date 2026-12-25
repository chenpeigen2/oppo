package com.android.systemui.reardisplay;

import android.content.Context;
import android.hardware.devicestate.DeviceStateManager;
import android.os.Handler;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityManager;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.keyguard.KeyguardUpdateMonitorCallback;
import com.android.systemui.CoreStartable;
import com.android.systemui.display.domain.interactor.RearDisplayStateInteractor;
import com.android.systemui.log.LogBuffer;
import com.android.systemui.log.core.LogLevel;
import com.android.systemui.reardisplay.RearDisplayInnerDialogDelegate;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import java.lang.invoke.VarHandle;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref$ObjectRef;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlow;
import kotlinx.coroutines.flow.StateFlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class RearDisplayCoreStartable implements CoreStartable, AutoCloseable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "RearDisplayCoreStartable";
    private final AccessibilityManager accessibilityManager;
    private final LogBuffer buffer;
    private final Context context;
    private final DeviceStateManager deviceStateManager;
    private final Handler handler;
    private final KeyguardUpdateMonitorCallback keyguardCallback;
    private final KeyguardUpdateMonitor keyguardUpdateMonitor;
    private final MutableStateFlow keyguardVisible;
    private final StateFlow keyguardVisibleFlow;
    private final RearDisplayInnerDialogDelegate.Factory rearDisplayInnerDialogDelegateFactory;
    private final RearDisplayStateInteractor rearDisplayStateInteractor;
    private final CoroutineScope scope;
    private Job stateChangeListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$1, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final class AnonymousClass1 implements AccessibilityManager.TouchExplorationStateChangeListener {
        public /* synthetic */ Ref$ObjectRef $touchExplorationEnabled;

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.accessibility.AccessibilityManager.TouchExplorationStateChangeListener
        public final void onTouchExplorationStateChanged(boolean z) {
            ((AtomicBoolean) this.$touchExplorationEnabled.element).set(z);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$2, reason: invalid class name */
    /* loaded from: classes3.dex */
    final class AnonymousClass2 extends SuspendLambda implements Function2 {
        final /* synthetic */ Ref$ObjectRef<SystemUIDialog> $dialog;
        final /* synthetic */ Ref$ObjectRef<AtomicBoolean> $touchExplorationEnabled;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$2$1, reason: invalid class name */
        /* loaded from: classes2.dex */
        final class AnonymousClass1 extends SuspendLambda implements Function3 {
            /* synthetic */ Object L$0;
            /* synthetic */ boolean Z$0;
            int label;

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                boolean zBooleanValue = ((Boolean) obj2).booleanValue();
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(3, (Continuation) obj3);
                anonymousClass1.L$0 = (RearDisplayStateInteractor.State) obj;
                anonymousClass1.Z$0 = zBooleanValue;
                return anonymousClass1.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                RearDisplayStateInteractor.State state = (RearDisplayStateInteractor.State) this.L$0;
                boolean z = this.Z$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    return new Pair(state, Boxing.boxBoolean(z));
                }
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.reardisplay.RearDisplayCoreStartable$start$2$2, reason: invalid class name and collision with other inner class name */
        /* loaded from: classes.dex */
        final class C03792 extends SuspendLambda implements Function2 {
            final /* synthetic */ Ref$ObjectRef<SystemUIDialog> $dialog;
            final /* synthetic */ Ref$ObjectRef<AtomicBoolean> $touchExplorationEnabled;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RearDisplayCoreStartable this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03792(RearDisplayCoreStartable rearDisplayCoreStartable, Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
                super(2, continuation);
                this.this$0 = rearDisplayCoreStartable;
                this.$touchExplorationEnabled = ref$ObjectRef;
                this.$dialog = ref$ObjectRef2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C03792 c03792 = new C03792(this.this$0, this.$touchExplorationEnabled, this.$dialog, continuation);
                c03792.L$0 = obj;
                return c03792;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C03792) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Type inference failed for: r4v12, types: [T, android.app.AlertDialog, com.android.systemui.statusbar.phone.SystemUIDialog] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Pair pair = (Pair) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                RearDisplayStateInteractor.State state = (RearDisplayStateInteractor.State) pair.component1();
                boolean zBooleanValue = ((Boolean) pair.component2()).booleanValue();
                if (state instanceof RearDisplayStateInteractor.State.Enabled) {
                    if (!zBooleanValue) {
                        Context contextCreateDisplayContext = this.this$0.context.createDisplayContext(((RearDisplayStateInteractor.State.Enabled) state).getInnerDisplay());
                        RearDisplayInnerDialogDelegate.Factory factory = this.this$0.rearDisplayInnerDialogDelegateFactory;
                        contextCreateDisplayContext.getClass();
                        DeviceStateManager deviceStateManager = this.this$0.deviceStateManager;
                        RearDisplayCoreStartable$start$2$2$delegate$1 rearDisplayCoreStartable$start$2$2$delegate$1 = new RearDisplayCoreStartable$start$2$2$delegate$1();
                        rearDisplayCoreStartable$start$2$2$delegate$1.$tmp0 = deviceStateManager;
                        VarHandle.storeStoreFence();
                        RearDisplayInnerDialogDelegate rearDisplayInnerDialogDelegateCreate = factory.create(contextCreateDisplayContext, rearDisplayCoreStartable$start$2$2$delegate$1, this.$touchExplorationEnabled.element.get());
                        try {
                            Ref$ObjectRef<SystemUIDialog> ref$ObjectRef = this.$dialog;
                            ?? CreateDialog = rearDisplayInnerDialogDelegateCreate.createDialog();
                            CreateDialog.show();
                            ref$ObjectRef.element = CreateDialog;
                        } catch (WindowManager.InvalidDisplayException e) {
                            this.this$0.buffer.log(RearDisplayCoreStartable.TAG, LogLevel.ERROR, "Rear display provided was unavailable", e);
                        }
                    }
                } else {
                    if (!(state instanceof RearDisplayStateInteractor.State.Disabled)) {
                        LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                        return null;
                    }
                    SystemUIDialog systemUIDialog = this.$dialog.element;
                    if (systemUIDialog != null) {
                        systemUIDialog.dismiss();
                    }
                    this.$dialog.element = null;
                }
                return Unit.INSTANCE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(Ref$ObjectRef ref$ObjectRef, Ref$ObjectRef ref$ObjectRef2, Continuation continuation) {
            super(2, continuation);
            this.$touchExplorationEnabled = ref$ObjectRef;
            this.$dialog = ref$ObjectRef2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return RearDisplayCoreStartable.this.new AnonymousClass2(this.$touchExplorationEnabled, this.$dialog, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass2) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                Flow flowCombine = FlowKt.combine(RearDisplayCoreStartable.this.rearDisplayStateInteractor.getState(), RearDisplayCoreStartable.this.keyguardVisibleFlow, new AnonymousClass1(3, null));
                C03792 c03792 = new C03792(RearDisplayCoreStartable.this, this.$touchExplorationEnabled, this.$dialog, null);
                this.label = 1;
                if (FlowKt.collectLatest(flowCombine, c03792, this) == coroutine_suspended) {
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

    public RearDisplayCoreStartable(Context context, DeviceStateManager deviceStateManager, RearDisplayStateInteractor rearDisplayStateInteractor, RearDisplayInnerDialogDelegate.Factory factory, CoroutineScope coroutineScope, KeyguardUpdateMonitor keyguardUpdateMonitor, AccessibilityManager accessibilityManager, Handler handler, LogBuffer logBuffer) {
        this.context = context;
        this.deviceStateManager = deviceStateManager;
        this.rearDisplayStateInteractor = rearDisplayStateInteractor;
        this.rearDisplayInnerDialogDelegateFactory = factory;
        this.scope = coroutineScope;
        this.keyguardUpdateMonitor = keyguardUpdateMonitor;
        this.accessibilityManager = accessibilityManager;
        this.handler = handler;
        this.buffer = logBuffer;
        MutableStateFlow MutableStateFlow = StateFlowKt.MutableStateFlow(Boolean.FALSE);
        this.keyguardVisible = MutableStateFlow;
        this.keyguardVisibleFlow = FlowKt.asStateFlow(MutableStateFlow);
        RearDisplayCoreStartable$keyguardCallback$1 rearDisplayCoreStartable$keyguardCallback$1 = new RearDisplayCoreStartable$keyguardCallback$1();
        rearDisplayCoreStartable$keyguardCallback$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.keyguardCallback = rearDisplayCoreStartable$keyguardCallback$1;
    }

    public static /* synthetic */ void getKeyguardCallback$annotations() {
    }

    public static /* synthetic */ void getStateChangeListener$annotations() {
    }

    @Override // java.lang.AutoCloseable
    public final void close() {
        Job job = this.stateChangeListener;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
    }

    public final KeyguardUpdateMonitorCallback getKeyguardCallback() {
        return this.keyguardCallback;
    }

    public final Job getStateChangeListener() {
        return this.stateChangeListener;
    }

    public final void setStateChangeListener(Job job) {
        this.stateChangeListener = job;
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [T, java.util.concurrent.atomic.AtomicBoolean] */
    @Override // com.android.systemui.CoreStartable
    public final void start() {
        Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
        Ref$ObjectRef ref$ObjectRef2 = new Ref$ObjectRef();
        ref$ObjectRef2.element = new AtomicBoolean(false);
        AccessibilityManager accessibilityManager = this.accessibilityManager;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$touchExplorationEnabled = ref$ObjectRef2;
        VarHandle.storeStoreFence();
        accessibilityManager.addTouchExplorationStateChangeListener(anonymousClass1, this.handler);
        this.keyguardUpdateMonitor.registerCallback(this.keyguardCallback);
        this.stateChangeListener = BuildersKt.launch$default(this.scope, null, null, new AnonymousClass2(ref$ObjectRef2, ref$ObjectRef, null), 3);
    }
}
