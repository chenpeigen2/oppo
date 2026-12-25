package com.android.systemui.volume.dialog;

import android.content.Context;
import android.media.AudioManager;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.plugins.VolumeDialog;
import com.android.systemui.statusbar.phone.SystemUIDialog;
import com.android.systemui.volume.CsdWarningDialogDelegate;
import com.android.systemui.volume.SafetyWarningDialogDelegate;
import com.android.systemui.volume.dialog.dagger.VolumeDialogPluginComponent;
import com.android.systemui.volume.dialog.dagger.factory.VolumeDialogPluginComponentFactory;
import java.lang.invoke.VarHandle;
import java.util.List;
import java.util.Optional;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class VolumeDialogPlugin implements com.android.systemui.plugins.VolumeDialog {
    private final CoroutineScope applicationCoroutineScope;
    private final AudioManager audioManager;
    private final Context context;
    private final CsdWarningDialogDelegate.Factory csdWarningDialogDelegateFactory;
    private Job job;
    private VolumeDialogPluginComponent pluginComponent;
    private final SafetyWarningDialogDelegate.Factory safetyWarningDialogDelegateFactory;
    private final VolumeDialogPluginComponentFactory volumeDialogPluginComponentFactory;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.volume.dialog.VolumeDialogPlugin$init$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        int I$0;
        int I$1;
        Object L$0;
        int label;

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return VolumeDialogPlugin.this.new AnonymousClass1(continuation);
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
                VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1 = new VolumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1(null, "[Volume]plugin", VolumeDialogPlugin.this);
                this.L$0 = SpillingKt.nullOutSpilledVariable("[Volume]plugin");
                this.I$0 = 0;
                this.I$1 = 0;
                this.label = 1;
                if (CoroutineScopeKt.coroutineScope(volumeDialogPlugin$init$1$invokeSuspend$$inlined$coroutineScopeTraced$1, this) == coroutine_suspended) {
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

    public VolumeDialogPlugin(CoroutineScope coroutineScope, Context context, AudioManager audioManager, VolumeDialogPluginComponentFactory volumeDialogPluginComponentFactory, CsdWarningDialogDelegate.Factory factory, SafetyWarningDialogDelegate.Factory factory2) {
        this.applicationCoroutineScope = coroutineScope;
        this.context = context;
        this.audioManager = audioManager;
        this.volumeDialogPluginComponentFactory = volumeDialogPluginComponentFactory;
        this.csdWarningDialogDelegateFactory = factory;
        this.safetyWarningDialogDelegateFactory = factory2;
    }

    public static final Object access$showCsdWarningDialog(VolumeDialogPlugin volumeDialogPlugin, int i, List list, VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0, Continuation continuation) {
        volumeDialogPlugin.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        CsdWarningDialogDelegate.Factory factory = volumeDialogPlugin.csdWarningDialogDelegateFactory;
        VolumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1 volumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1 = new VolumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1();
        volumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1.$onDismissed = volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0;
        volumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreateDialog = factory.create(i, volumeDialogPlugin$showCsdWarningDialog$2$dialogDelegate$1, Optional.of(list)).createDialog();
        systemUIDialogCreateDialog.show();
        VolumeDialogPlugin$showCsdWarningDialog$2$1 volumeDialogPlugin$showCsdWarningDialog$2$1 = new VolumeDialogPlugin$showCsdWarningDialog$2$1(0);
        volumeDialogPlugin$showCsdWarningDialog$2$1.$dialog = systemUIDialogCreateDialog;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(volumeDialogPlugin$showCsdWarningDialog$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    public static final Object access$showSafetyWarningVisibility(VolumeDialogPlugin volumeDialogPlugin, VolumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0 volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0, Continuation continuation) {
        volumeDialogPlugin.getClass();
        CancellableContinuationImpl cancellableContinuationImpl = new CancellableContinuationImpl(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation), 1);
        cancellableContinuationImpl.initCancellability();
        SafetyWarningDialogDelegate.Factory factory = volumeDialogPlugin.safetyWarningDialogDelegateFactory;
        VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1 = new VolumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1();
        volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$onDismissed = volumeDialogPlugin$bindPlugin$1$$ExternalSyntheticLambda0;
        volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1.$continuation = cancellableContinuationImpl;
        VarHandle.storeStoreFence();
        SystemUIDialog systemUIDialogCreateDialog = factory.create(volumeDialogPlugin$showSafetyWarningVisibility$2$dialog$1).createDialog();
        systemUIDialogCreateDialog.show();
        VolumeDialogPlugin$showCsdWarningDialog$2$1 volumeDialogPlugin$showCsdWarningDialog$2$1 = new VolumeDialogPlugin$showCsdWarningDialog$2$1(1);
        volumeDialogPlugin$showCsdWarningDialog$2$1.$dialog = systemUIDialogCreateDialog;
        VarHandle.storeStoreFence();
        cancellableContinuationImpl.invokeOnCancellation(volumeDialogPlugin$showCsdWarningDialog$2$1);
        Object result = cancellableContinuationImpl.getResult();
        if (result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return result == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED() ? result : Unit.INSTANCE;
    }

    @Override // com.android.systemui.plugins.VolumeDialog
    public final void destroy() {
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.pluginComponent = null;
    }

    @Override // com.android.systemui.plugins.VolumeDialog
    public void init(int i, VolumeDialog.Callback callback) {
        this.job = CoroutineTracingKt.launchTraced$default(this.applicationCoroutineScope, null, null, null, new AnonymousClass1(null), 7);
    }
}
