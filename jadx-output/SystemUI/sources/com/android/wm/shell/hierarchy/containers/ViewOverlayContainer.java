package com.android.wm.shell.hierarchy.containers;

import android.app.WindowConfiguration;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Binder;
import android.view.Display;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import android.window.WindowContainerToken;
import com.android.internal.protolog.ProtoLog;
import com.android.wm.shell.protolog.ShellProtoLogGroup;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class ViewOverlayContainer extends Container {
    private final Integer overrideHeight;
    private final Integer overrideWidth;
    public View rootView;
    private final Function2 rootViewSupplier;
    private SurfaceControlViewHost viewHost;
    private WindowlessWindowManager windowlessWM;

    public ViewOverlayContainer(WindowContainerToken windowContainerToken, Function2 function2, Integer num, Integer num2) {
        super(windowContainerToken, null, windowContainerToken.asBinder().getInterfaceDescriptor(), 2, null);
        this.rootViewSupplier = function2;
        this.overrideWidth = num;
        this.overrideHeight = num2;
    }

    private final WindowManager.LayoutParams getLayoutParams(Container container) {
        Integer num = this.overrideWidth;
        int iIntValue = num != null ? num.intValue() : (int) container.getProps().getBounds().width();
        Integer num2 = this.overrideHeight;
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(iIntValue, num2 != null ? num2.intValue() : (int) container.getProps().getBounds().height(), 2038, 16777216, -2);
        layoutParams.token = new Binder();
        layoutParams.setTitle(getName());
        layoutParams.privateFlags |= 536870976;
        return layoutParams;
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        return null;
    }

    public final void initialize(Context context) {
        Container parent = getParent();
        parent.getClass();
        setRootView((View) this.rootViewSupplier.invoke(context, this));
        WindowManager.LayoutParams layoutParams = getLayoutParams(parent);
        getRootView().setLayoutParams(layoutParams);
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName(getName()).setCallsite(getName());
        callsite.setParent(parent.getLeash());
        setLeash(callsite.build());
        this.windowlessWM = new WindowlessWindowManager(parent.getProps().getConfig(), getLeash(), (InputTransferToken) null);
        Display display = context.getDisplay();
        WindowlessWindowManager windowlessWindowManager = this.windowlessWM;
        windowlessWindowManager.getClass();
        SurfaceControlViewHost surfaceControlViewHost = new SurfaceControlViewHost(context, display, windowlessWindowManager, getName());
        this.viewHost = surfaceControlViewHost;
        surfaceControlViewHost.setView(getRootView(), layoutParams);
        RectF rectF = new RectF(0.0f, 0.0f, layoutParams.width, layoutParams.height);
        getSurface().updateReferenceFrame(rectF);
        getProps().getConfig().setTo(parent.getProps().getConfig());
        WindowConfiguration windowConfiguration = getProps().getConfig().windowConfiguration;
        Rect rect = new Rect();
        rectF.roundOut(rect);
        windowConfiguration.setBounds(rect);
        updateSurfaceFromPropertyChanges();
    }

    public final void release(SurfaceControl.Transaction transaction) {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.getClass();
            surfaceControlViewHost.release();
        }
        if (Intrinsics.areEqual(getLeash(), ContainerKt.getNULL_SURFACE())) {
            return;
        }
        transaction.remove(getLeash());
        setLeash(ContainerKt.getNULL_SURFACE());
    }

    public final void setRootView(View view) {
        this.rootView = view;
    }

    @Override // com.android.wm.shell.hierarchy.containers.Container
    public void updateConfigurationFromParentIfNeeded(Configuration configuration) {
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost == null || getProps().getConfig().diff(configuration) == 0) {
            return;
        }
        ProtoLog.v(ShellProtoLogGroup.WM_SHELL_MODES, "Updating view overlay from config changes: %s", new Object[]{getName()});
        getProps().getConfig().setTo(configuration);
        WindowlessWindowManager windowlessWindowManager = this.windowlessWM;
        windowlessWindowManager.getClass();
        windowlessWindowManager.setConfiguration(getProps().getConfig());
        Container parent = getParent();
        parent.getClass();
        surfaceControlViewHost.relayout(getLayoutParams(parent));
        updateSurfaceFromPropertyChanges();
    }

    public /* synthetic */ ViewOverlayContainer(WindowContainerToken windowContainerToken, Function2 function2, Integer num, Integer num2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(windowContainerToken, function2, (i & 4) != 0 ? null : num, (i & 8) != 0 ? null : num2);
    }
}
