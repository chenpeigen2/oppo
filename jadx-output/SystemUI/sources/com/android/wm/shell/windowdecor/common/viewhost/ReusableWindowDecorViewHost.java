package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.View;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.tracing.Trace;
import com.android.app.tracing.TraceUtilsKt;
import com.android.internal.annotations.VisibleForTesting;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.android.wm.shell.windowdecor.extension.AnyKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.HexExtensionsKt;
import kotlin.text.HexFormat;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ReusableWindowDecorViewHost implements WindowDecorViewHost, Warmable {
    public static final Companion Companion = new Companion(null);
    private static final String TAG = "ReusableWindowDecorViewHost";
    private final Context context;
    private Job currentUpdateJob;
    private final WindowManager.LayoutParams defaultLayoutParams;
    private final Display display;
    private final int id;
    private final CoroutineScope mainScope;
    private final FrameLayout rootView;
    private final SurfaceControlViewHostAdapter viewHostAdapter;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.wm.shell.windowdecor.common.viewhost.ReusableWindowDecorViewHost$updateViewAsync$1, reason: invalid class name */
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
            return ReusableWindowDecorViewHost.this.new AnonymousClass1(this.$view, this.$attrs, this.$configuration, this.$touchableRegion, continuation);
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
            ReusableWindowDecorViewHost.this.updateViewHost(this.$view, this.$attrs, this.$configuration, this.$touchableRegion, null);
            return Unit.INSTANCE;
        }
    }

    public ReusableWindowDecorViewHost(Context context, @ShellMainThread CoroutineScope coroutineScope, Display display, int i, @VisibleForTesting SurfaceControlViewHostAdapter surfaceControlViewHostAdapter, FrameLayout frameLayout) {
        this.context = context;
        this.mainScope = coroutineScope;
        this.display = display;
        this.id = i;
        this.viewHostAdapter = surfaceControlViewHostAdapter;
        this.rootView = frameLayout;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 1006, 8, -2);
        layoutParams.setTitle("View root of ReusableWindowDecorViewHost#" + i);
        layoutParams.setTrustedOverlay();
        this.defaultLayoutParams = layoutParams;
    }

    private final void clearCurrentUpdateJob() {
        Job job = this.currentUpdateJob;
        if (job != null) {
            Job.Key key = Job.Key;
            job.cancel(null);
        }
        this.currentUpdateJob = null;
    }

    @VisibleForTesting
    public static /* synthetic */ void getDefaultLayoutParams$annotations() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void updateViewHost(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction) {
        Trace.beginSection("ReusableWindowDecorViewHost#updateViewHost");
        this.rootView.setLayoutDirection(configuration.getLayoutDirection());
        this.viewHostAdapter.prepareViewHost(configuration, region);
        if (transaction != null) {
            this.viewHostAdapter.applyTransactionOnDraw(transaction);
        }
        if (view == null) {
            this.rootView.removeAllViews();
        } else if (!Intrinsics.areEqual(view.getParent(), this.rootView)) {
            this.rootView.removeAllViews();
            this.rootView.addView(view);
        }
        this.viewHostAdapter.updateView(this.rootView, layoutParams);
        android.os.Trace.endSection();
    }

    public final WindowManager.LayoutParams getDefaultLayoutParams() {
        return this.defaultLayoutParams;
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public int getDisplayId() {
        return this.display.getDisplayId();
    }

    public final int getId() {
        return this.id;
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
        String str = android.os.Trace.isTagEnabled(32L) ? "ReusableWindowDecorViewHost#reset" : null;
        boolean z = str != null;
        if (z) {
            TraceUtilsKt.beginSlice(32L, str);
        }
        try {
            clearCurrentUpdateJob();
            updateViewHost(null, this.defaultLayoutParams, this.context.getResources().getConfiguration(), null, null);
            if (z) {
                android.os.Trace.traceEnd(32L);
            }
        } finally {
        }
    }

    public String toString() {
        return Bundler$$ExternalSyntheticOutline0.m("ReusableWindowDecorViewHost(rootView=", HexExtensionsKt.toHexString(AnyKt.getIdentityHashCode(this.rootView), HexFormat.Companion.getDefault()), ")");
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public void updateView(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region, SurfaceControl.Transaction transaction) {
        Trace.beginSection("ReusableWindowDecorViewHost#updateView");
        clearCurrentUpdateJob();
        updateViewHost(view, layoutParams, configuration, region, transaction);
        android.os.Trace.endSection();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.WindowDecorViewHost
    public void updateViewAsync(View view, WindowManager.LayoutParams layoutParams, Configuration configuration, Region region) {
        Trace.beginSection("ReusableWindowDecorViewHost#updateViewAsync");
        clearCurrentUpdateJob();
        this.currentUpdateJob = BuildersKt.launch$default(this.mainScope, null, null, new AnonymousClass1(view, layoutParams, configuration, region, null), 3);
        android.os.Trace.endSection();
    }

    @Override // com.android.wm.shell.windowdecor.common.viewhost.Warmable
    public void warmUp() {
        if (this.viewHostAdapter.isInitialized()) {
            return;
        }
        reset();
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }

    public /* synthetic */ ReusableWindowDecorViewHost(Context context, CoroutineScope coroutineScope, Display display, int i, SurfaceControlViewHostAdapter surfaceControlViewHostAdapter, FrameLayout frameLayout, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, coroutineScope, display, i, (i2 & 16) != 0 ? new SurfaceControlViewHostAdapter(context, display, null, 4, null) : surfaceControlViewHostAdapter, (i2 & 32) != 0 ? new FrameLayout(context) : frameLayout);
    }
}
