package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import androidx.tracing.Trace;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class DefaultWindowDecorViewHost implements WindowDecorViewHost {
    private Job currentUpdateJob;
    private final Display display;
    private final CoroutineScope mainScope;
    private final SurfaceControlViewHostAdapter viewHostAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.viewhost.DefaultWindowDecorViewHost$updateViewAsync$1, reason: invalid class name */
    final class AnonymousClass1 extends SuspendLambda implements Function2 {
        final /* synthetic */ WindowManager.LayoutParams $attrs;
        final /* synthetic */ Configuration $configuration;
        final /* synthetic */ Region $touchableRegion;
        final /* synthetic */ View $view;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, Continuation continuation) {
            super(2, continuation);
            this.$view = view;
            this.$attrs = layoutParams;
            this.$configuration = configuration;
            this.$touchableRegion = region;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation create(Object obj, Continuation continuation) {
            return DefaultWindowDecorViewHost.this.new AnonymousClass1(this.$view, this.$attrs, this.$configuration, this.$touchableRegion, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                Path$$ExternalSyntheticBUOutline0.m$1("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResultKt.throwOnFailure(obj);
            DefaultWindowDecorViewHost.this.updateViewHost(this.$view, this.$attrs, this.$configuration, this.$touchableRegion, null);
            return Unit.INSTANCE;
        }
    }

    public /* synthetic */ DefaultWindowDecorViewHost(Context context, CoroutineScope coroutineScope, Display display, SurfaceControlViewHostAdapter surfaceControlViewHostAdapter, int i, DefaultConstructorMarker defaultConstructorMarker) {
        Context context2;
        Display display2;
        if ((i & 8) != 0) {
            context2 = context;
            display2 = display;
            surfaceControlViewHostAdapter = new SurfaceControlViewHostAdapter(context2, display2, null, 4, null);
        } else {
            context2 = context;
            display2 = display;
        }
        this(context2, coroutineScope, display2, surfaceControlViewHostAdapter);
    }

    private final void clearCurrentUpdateJob() {
        Job job = this.currentUpdateJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.currentUpdateJob = null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewHost(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction) {
        Trace.beginSection("DefaultWindowDecorViewHost#updateViewHost");
        view.setLayoutDirection(configuration.getLayoutDirection());
        this.viewHostAdapter.prepareViewHost(configuration, region);
        if (transaction != null) {
            this.viewHostAdapter.applyTransactionOnDraw(transaction);
        }
        this.viewHostAdapter.updateView(view, layoutParams);
        android.os.Trace.endSection();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public int getDisplayId() {
        return this.display.getDisplayId();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public SurfaceControl getSurfaceControl() {
        return this.viewHostAdapter.getRootSurface();
    }

    public final SurfaceControlViewHostAdapter getViewHostAdapter() {
        return this.viewHostAdapter;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public void release(SurfaceControl.Transaction transaction) {
        clearCurrentUpdateJob();
        this.viewHostAdapter.release(transaction);
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public void reset() {
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public void updateView(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction) {
        Trace.beginSection("DefaultWindowDecorViewHost#updateView");
        clearCurrentUpdateJob();
        updateViewHost(view, layoutParams, configuration, region, transaction);
        android.os.Trace.endSection();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public void updateViewAsync(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region) {
        Trace.beginSection("DefaultWindowDecorViewHost#updateViewAsync");
        clearCurrentUpdateJob();
        this.currentUpdateJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(view, layoutParams, configuration, region, null), 3);
        android.os.Trace.endSection();
    }

    public DefaultWindowDecorViewHost(Context context, @ShellMainThread CoroutineScope coroutineScope, Display display, @VisibleForTesting SurfaceControlViewHostAdapter surfaceControlViewHostAdapter) {
        this.mainScope = coroutineScope;
        this.display = display;
        this.viewHostAdapter = surfaceControlViewHostAdapter;
    }
}
