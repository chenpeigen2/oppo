package com.android.systemui.statusbar.phone;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.Window;
import android.view.WindowManager;
import androidx.activity.ComponentDialog;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import com.android.app.tracing.coroutines.CoroutineTracingKt;
import com.android.systemui.common.domain.interactor.SysUIStateDisplaysInteractor;
import com.android.systemui.model.StateChange;
import com.android.systemui.statusbar.policy.ConfigurationController;
import com.android.systemui.statusbar.policy.ConfigurationControllerExtKt;
import com.oplus.flexibletask.utils.FlexibleUtils;
import dagger.Lazy;
import java.lang.invoke.VarHandle;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SystemUIBottomSheetDialog extends ComponentDialog {
    private final ConfigurationController configurationController;
    private final CoroutineScope coroutineScope;
    private final DialogDelegate delegate;
    private final SystemUIDialogManager dialogManager;
    private Job job;
    private final SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor;
    private final WindowLayout windowLayout;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Factory {
        private final ConfigurationController configurationController;
        private final Context context;
        private final CoroutineScope coroutineScope;
        private final Lazy defaultWindowLayout;
        private final SystemUIDialogManager dialogManager;
        private final SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor;

        public Factory(Context context, CoroutineScope coroutineScope, Lazy lazy, ConfigurationController configurationController, SystemUIDialogManager systemUIDialogManager, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor) {
            this.context = context;
            this.coroutineScope = coroutineScope;
            this.defaultWindowLayout = lazy;
            this.configurationController = configurationController;
            this.dialogManager = systemUIDialogManager;
            this.sysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
        }

        public final SystemUIBottomSheetDialog create(DialogDelegate dialogDelegate, WindowLayout windowLayout, int i) {
            return new SystemUIBottomSheetDialog(this.context, this.coroutineScope, this.configurationController, dialogDelegate, windowLayout, i, this.dialogManager, this.sysUIStateDisplaysInteractor);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface WindowLayout {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ExternalDisplayDialogWindowLayout implements WindowLayout {
            private final ConfigurationController configurationController;
            private final Context context;

            public ExternalDisplayDialogWindowLayout(Context context, ConfigurationController configurationController) {
                this.context = context;
                this.configurationController = configurationController;
            }

            @Override // com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog.WindowLayout
            public Flow calculate() {
                Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(this.configurationController), new SystemUIBottomSheetDialog$WindowLayout$ExternalDisplayDialogWindowLayout$calculate$1(this, null));
                SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 = new SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1(1);
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.this$0 = this;
                VarHandle.storeStoreFence();
                return systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class Layout {
            public final int height;
            public final int width;

            public Layout(int i, int i2) {
                this.width = i;
                this.height = i2;
            }

            public final Layout copy(int i, int i2) {
                return new Layout(i, i2);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof Layout)) {
                    return false;
                }
                Layout layout = (Layout) obj;
                return this.width == layout.width && this.height == layout.height;
            }

            public final int getHeight() {
                return this.height;
            }

            public final int getWidth() {
                return this.width;
            }

            public final int hashCode() {
                return Integer.hashCode(this.height) + (Integer.hashCode(this.width) * 31);
            }

            public String toString() {
                return MutableVectorKt$$ExternalSyntheticOutline0.m("Layout(width=", this.width, this.height, ", height=", ")");
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* loaded from: classes7.dex */
        public final class LimitedEdgeToEdge implements WindowLayout {
            private final ConfigurationController configurationController;
            private final Context context;

            public LimitedEdgeToEdge(Context context, ConfigurationController configurationController) {
                this.context = context;
                this.configurationController = configurationController;
            }

            @Override // com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog.WindowLayout
            public Flow calculate() {
                Flow flowOnStart = FlowKt.onStart(ConfigurationControllerExtKt.getOnConfigChanged(this.configurationController), new SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$1(this, null));
                SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1 = new SystemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1(0);
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.$this_unsafeTransform$inlined = flowOnStart;
                systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1.this$0 = this;
                VarHandle.storeStoreFence();
                return systemUIBottomSheetDialog$WindowLayout$LimitedEdgeToEdge$calculate$$inlined$map$1;
            }
        }

        Flow calculate();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$onStart$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$onStart$1$1, reason: invalid class name and collision with other inner class name */
        final class C05031 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SystemUIBottomSheetDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C05031(SystemUIBottomSheetDialog systemUIBottomSheetDialog, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemUIBottomSheetDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                C05031 c05031 = new C05031(this.this$0, continuation);
                c05031.L$0 = obj;
                return c05031;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((C05031) create((WindowLayout.Layout) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                WindowLayout.Layout layout = (WindowLayout.Layout) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                Window window = this.this$0.getWindow();
                if (window != null) {
                    window.setLayout(layout.getWidth(), layout.getHeight());
                }
                return Unit.INSTANCE;
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        /* renamed from: com.android.systemui.statusbar.phone.SystemUIBottomSheetDialog$onStart$1$2, reason: invalid class name */
        final class AnonymousClass2 extends SuspendLambda implements Function2 {
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ SystemUIBottomSheetDialog this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(SystemUIBottomSheetDialog systemUIBottomSheetDialog, Continuation continuation) {
                super(2, continuation);
                this.this$0 = systemUIBottomSheetDialog;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation create(Object obj, Continuation continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, continuation);
                anonymousClass2.L$0 = obj;
                return anonymousClass2;
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return ((AnonymousClass2) create((Configuration) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Configuration configuration = (Configuration) this.L$0;
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ResultKt.throwOnFailure(obj);
                this.this$0.delegate.onConfigurationChanged(this.this$0, configuration);
                return Unit.INSTANCE;
            }
        }

        public AnonymousClass1(Continuation continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            AnonymousClass1 anonymousClass1 = SystemUIBottomSheetDialog.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ((AnonymousClass1) create((CoroutineScope) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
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
            FlowKt.launchIn(FlowKt.onEach(SystemUIBottomSheetDialog.this.windowLayout.calculate(), new C05031(SystemUIBottomSheetDialog.this, null)), coroutineScope);
            FlowKt.launchIn(FlowKt.onEach(ConfigurationControllerExtKt.getOnConfigChanged(SystemUIBottomSheetDialog.this.configurationController), new AnonymousClass2(SystemUIBottomSheetDialog.this, null)), coroutineScope);
            return Unit.INSTANCE;
        }
    }

    public SystemUIBottomSheetDialog(Context context, CoroutineScope coroutineScope, ConfigurationController configurationController, DialogDelegate dialogDelegate, WindowLayout windowLayout, int i, SystemUIDialogManager systemUIDialogManager, SysUIStateDisplaysInteractor sysUIStateDisplaysInteractor) {
        super(context, i);
        this.coroutineScope = coroutineScope;
        this.configurationController = configurationController;
        this.delegate = dialogDelegate;
        this.windowLayout = windowLayout;
        this.dialogManager = systemUIDialogManager;
        this.sysUIStateDisplaysInteractor = sysUIStateDisplaysInteractor;
    }

    private final void setDialogShowingFlag(boolean z) {
        this.sysUIStateDisplaysInteractor.setFlags(getContext().getDisplayId(), new StateChange().setFlag(32768L, z));
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        this.delegate.beforeCreate(this, bundle);
        super.onCreate(bundle);
        Window window = getWindow();
        if (window != null) {
            window.setType(FlexibleUtils.FLEXIBLE_TASK_EXIT_ALL_FOR_THERMAL_EVENT);
            window.addPrivateFlags(80);
            window.setBackgroundDrawable(new ColorDrawable(0));
            window.setGravity(81);
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            attributes.setFitInsetsSides(0);
            attributes.horizontalMargin = 0.0f;
            window.setAttributes(attributes);
        }
        setCanceledOnTouchOutside(true);
        this.delegate.onCreate(this, bundle);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStart() {
        super.onStart();
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.job = CoroutineTracingKt.launchTraced$default(this.coroutineScope, null, null, null, new AnonymousClass1(null), 7);
        this.delegate.onStart(this);
        this.dialogManager.setShowing(this, true);
        setDialogShowingFlag(true);
    }

    @Override // androidx.activity.ComponentDialog, android.app.Dialog
    public final void onStop() {
        Job job = this.job;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.delegate.onStop(this);
        this.dialogManager.setShowing(this, false);
        setDialogShowingFlag(false);
        super.onStop();
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        this.delegate.onWindowFocusChanged(this, z);
    }
}
