package com.android.wm.shell.windowdecor.common.viewhost;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Region;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import androidx.tracing.Trace;
import com.android.internal.annotations.VisibleForTesting;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class SurfaceControlViewHostAdapter {
    private final Context context;
    private final Display display;
    private final SurfaceControl rootSurface;
    private final Function4 surfaceControlViewHostFactory;
    private SurfaceControlViewHost viewHost;
    private WindowDecorWindowlessWindowManager wwm;

    public SurfaceControlViewHostAdapter(Context context, Display display, Function4 function4) {
        this.context = context;
        this.display = display;
        this.surfaceControlViewHostFactory = function4;
        this.rootSurface = new SurfaceControl.Builder().setName("SurfaceControlViewHostAdapter surface").setContainerLayer().setCallsite("SurfaceControlViewHostAdapter#init").build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SurfaceControlViewHost _init_$lambda$0(Context context, Display display, WindowlessWindowManager windowlessWindowManager, String str) {
        return new SurfaceControlViewHost(context, display, windowlessWindowManager, str);
    }

    @VisibleForTesting
    public static /* synthetic */ void getViewHost$annotations() {
    }

    private final SurfaceControlViewHost requireViewHost() {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            return surfaceControlViewHost;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null view host");
        return null;
    }

    private final WindowDecorWindowlessWindowManager requireWindowlessWindowManager() {
        WindowDecorWindowlessWindowManager windowDecorWindowlessWindowManager = this.wwm;
        if (windowDecorWindowlessWindowManager != null) {
            return windowDecorWindowlessWindowManager;
        }
        Path$$ExternalSyntheticBUOutline0.m$1("Expected non-null windowless window manager");
        return null;
    }

    public final void applyTransactionOnDraw(SurfaceControl.Transaction transaction) {
        requireViewHost().getRootSurfaceControl().applyTransactionOnDraw(transaction);
    }

    public final SurfaceControl getRootSurface() {
        return this.rootSurface;
    }

    public final SurfaceControlViewHost getViewHost() {
        return this.viewHost;
    }

    public final boolean isInitialized() {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        return (surfaceControlViewHost != null ? surfaceControlViewHost.getView() : null) != null;
    }

    public final void prepareViewHost(Configuration configuration, Region region) {
        if (this.wwm == null) {
            this.wwm = new WindowDecorWindowlessWindowManager(configuration, this.rootSurface);
        }
        if (this.viewHost == null) {
            this.viewHost = (SurfaceControlViewHost) this.surfaceControlViewHostFactory.invoke(this.context, this.display, requireWindowlessWindowManager(), "SurfaceControlViewHostAdapter#prepareViewHost");
        }
        requireWindowlessWindowManager().setConfiguration(configuration);
        requireWindowlessWindowManager().setTouchRegion(requireViewHost(), region);
    }

    public final void release(SurfaceControl.Transaction transaction) {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        transaction.remove(this.rootSurface);
    }

    public final void setViewHost(SurfaceControlViewHost surfaceControlViewHost) {
        this.viewHost = surfaceControlViewHost;
    }

    public void updateView(View view, WindowManager.LayoutParams layoutParams) {
        if (requireViewHost().getView() == null) {
            Trace.beginSection("SurfaceControlViewHostAdapter#updateView-setView");
            requireViewHost().setView(view, layoutParams);
            android.os.Trace.endSection();
        } else {
            if (!Intrinsics.areEqual(requireViewHost().getView(), view)) {
                Path$$ExternalSyntheticBUOutline0.m$1("Changing view is not allowed");
                return;
            }
            Trace.beginSection("SurfaceControlViewHostAdapter#updateView-relayout");
            requireViewHost().relayout(layoutParams);
            android.os.Trace.endSection();
        }
    }

    public /* synthetic */ SurfaceControlViewHostAdapter(Context context, Display display, Function4 function4, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, display, (i & 4) != 0 ? new SurfaceControlViewHostAdapter$$ExternalSyntheticLambda0() : function4);
    }
}
