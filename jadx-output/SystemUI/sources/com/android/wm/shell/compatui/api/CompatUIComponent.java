package com.android.wm.shell.compatui.api;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.os.Binder;
import android.util.Size;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import com.android.wm.shell.ShellTaskOrganizer;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.SyncTransactionQueue;
import kotlin.jvm.functions.Function4;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class CompatUIComponent extends WindowlessWindowManager {
    private CompatUIInfo compatUIInfo;
    private final CompatUIComponentRepository componentUIComponentRepository;
    private Context context;
    private DisplayLayout displayLayout;
    private final String id;
    private View layout;
    private SurfaceControl leash;
    private final CompatUISharedStateRepository sharedStateRepository;
    private final CompatUISpec spec;
    private final SyncTransactionQueue syncQueue;
    private SurfaceControlViewHost viewHost;

    public CompatUIComponent(CompatUISpec compatUISpec, String str, Context context, CompatUISharedStateRepository compatUISharedStateRepository, CompatUIComponentRepository compatUIComponentRepository, CompatUIInfo compatUIInfo, SyncTransactionQueue syncTransactionQueue, DisplayLayout displayLayout) {
        super(compatUIInfo.getTaskInfo().configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.spec = compatUISpec;
        this.id = str;
        this.context = context;
        this.sharedStateRepository = compatUISharedStateRepository;
        this.componentUIComponentRepository = compatUIComponentRepository;
        this.compatUIInfo = compatUIInfo;
        this.syncQueue = syncTransactionQueue;
        this.displayLayout = displayLayout;
    }

    private final CompatUIComponentState getComponentState() {
        UIComponentItem uIComponentItemFind2 = this.componentUIComponentRepository.find(this.id);
        CompatUIComponentState componentState = uIComponentItemFind2 != null ? uIComponentItemFind2.getComponentState() : null;
        if (componentState == null) {
            return null;
        }
        return componentState;
    }

    private final CompatUISharedState getSharedState() {
        return this.sharedStateRepository.find(this.compatUIInfo.getTaskId());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String getTag() {
        return Bundler$$ExternalSyntheticOutline0.m("CompatUI {id = ", this.id, "}");
    }

    private final int getTaskId() {
        return this.compatUIInfo.getTaskId();
    }

    private final void initSurface(final SurfaceControl surfaceControl) {
        this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.compatui.api.CompatUIComponent.initSurface.1
            @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
            public final void runWithTransaction(SurfaceControl.Transaction transaction) {
                SurfaceControl surfaceControl2 = surfaceControl;
                if (surfaceControl2 != null && surfaceControl2.isValid()) {
                    transaction.setLayer(surfaceControl, this.spec.getLayout().getZOrder());
                    return;
                }
                this.spec.getLog().invoke(this.getTag() + " The leash has been released.");
            }
        });
    }

    private final void updateUI() {
        this.spec.getLog().invoke(getTag() + " updating ui");
        setConfiguration(this.compatUIInfo.getTaskInfo().configuration);
        View view = this.layout;
        if (view != null) {
            this.spec.getLog().invoke(getTag() + " viewBinder execution...");
            CompatUISharedState compatUISharedStateFind = this.sharedStateRepository.find(this.compatUIInfo.getTaskId());
            if (compatUISharedStateFind != null) {
                this.spec.getLayout().getViewBinder().invoke(view, this.compatUIInfo, compatUISharedStateFind, getComponentState());
                relayout();
            }
        }
    }

    public final void attachToParentSurface(SurfaceControl.Builder builder) {
        ShellTaskOrganizer.TaskListener listener = this.compatUIInfo.getListener();
        if (listener != null) {
            listener.attachChildSurfaceToTask(this.compatUIInfo.getTaskInfo().taskId, builder);
        }
    }

    public final SurfaceControlViewHost createSurfaceViewHost() {
        Context context = this.context;
        return new SurfaceControlViewHost(context, context.getDisplay(), this, "CompatUIComponent");
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName("CompatUIComponentLeash").setHidden(false).setCallsite("CompatUIComponent#attachToParentSurface");
        callsite.getClass();
        attachToParentSurface(callsite);
        SurfaceControl surfaceControlBuild = callsite.build();
        this.leash = surfaceControlBuild;
        initSurface(surfaceControlBuild);
        return this.leash;
    }

    public final SurfaceControlViewHost getViewHost() {
        return this.viewHost;
    }

    public final WindowManager.LayoutParams getWindowLayoutParams(int i, int i2) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(i, i2, 2038, this.spec.getLayout().getLayoutParamFlags(), -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle("CompatUIComponent" + this.compatUIInfo.getTaskInfo().taskId);
        layoutParams.privateFlags = layoutParams.privateFlags | 536870976;
        this.spec.getLog().invoke(getTag() + " getWindowLayoutParams " + layoutParams);
        return layoutParams;
    }

    public final void initLayout(CompatUIInfo compatUIInfo) {
        this.compatUIInfo = compatUIInfo;
        this.spec.getLog().invoke(getTag() + " updating...");
        if (this.viewHost != null) {
            Path$$ExternalSyntheticBUOutline0.m$1("A UI has already been created with this window manager.");
            return;
        }
        UIComponentItem uIComponentItemFind2 = this.componentUIComponentRepository.find(this.id);
        CompatUIComponentState componentState = uIComponentItemFind2 != null ? uIComponentItemFind2.getComponentState() : null;
        CompatUIComponentState compatUIComponentState = componentState != null ? componentState : null;
        this.spec.getLog().invoke(getTag() + " state: " + compatUIComponentState);
        View view = (View) this.spec.getLayout().getViewBuilder().invoke(this.context, this.compatUIInfo, compatUIComponentState);
        this.layout = view;
        if (view != null) {
            this.spec.getLog().invoke(getTag() + " adding view " + view + " to created host");
            SurfaceControlViewHost surfaceControlViewHostCreateSurfaceViewHost = createSurfaceViewHost();
            surfaceControlViewHostCreateSurfaceViewHost.setView(view, getWindowLayoutParams());
            this.viewHost = surfaceControlViewHostCreateSurfaceViewHost;
            updateSurfacePosition();
        }
    }

    public final void relayout() {
        this.spec.getLog().invoke(getTag() + " relayout... ob viewHost " + this.viewHost);
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.relayout(getWindowLayoutParams());
            updateSurfacePosition();
        }
    }

    public final void release() {
        this.spec.getLog().invoke(getTag() + " releasing.....");
        View view = this.layout;
        if (view != null) {
            view.setVisibility(8);
        }
        this.layout = null;
        this.spec.getLayout().getViewReleaser().invoke();
        this.spec.getLog().invoke(getTag() + " layout releaser invoked!");
        SurfaceControlViewHost surfaceControlViewHost = this.viewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        this.viewHost = null;
        final SurfaceControl surfaceControl = this.leash;
        if (surfaceControl != null) {
            this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.compatui.api.CompatUIComponent$release$1$1
                @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
                public final void runWithTransaction(SurfaceControl.Transaction transaction) {
                    transaction.remove(surfaceControl);
                }
            });
            this.leash = null;
            this.spec.getLog().invoke(getTag() + " leash removed");
        }
        this.spec.getLog().invoke(getTag() + " released");
    }

    public void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
        if (configuration != null) {
            this.context = this.context.createConfigurationContext(configuration);
        }
    }

    public final void setViewHost(SurfaceControlViewHost surfaceControlViewHost) {
        this.viewHost = surfaceControlViewHost;
    }

    public final void update(CompatUIInfo compatUIInfo) {
        this.compatUIInfo = compatUIInfo;
        updateUI();
    }

    public final void updateSurfacePosition() {
        Function4 positionFactory = this.spec.getLayout().getPositionFactory();
        String tag = getTag();
        if (positionFactory == null) {
            this.spec.getLog().invoke(tag + " positionFactory missing for component " + this.spec.getName());
            return;
        }
        if (this.layout == null) {
            this.spec.getLog().invoke(tag + " Layout not available");
            return;
        }
        CompatUISharedState compatUISharedStateFind = this.sharedStateRepository.find(this.compatUIInfo.getTaskId());
        if (compatUISharedStateFind == null) {
            this.spec.getLog().invoke(tag + " SharedState not available for component " + this.spec.getName());
            return;
        }
        View view = this.layout;
        if (view != null) {
            CompatUIInfo compatUIInfo = this.compatUIInfo;
            UIComponentItem uIComponentItemFind2 = this.componentUIComponentRepository.find(this.id);
            CompatUIComponentState componentState = uIComponentItemFind2 != null ? uIComponentItemFind2.getComponentState() : null;
            Point point = (Point) positionFactory.invoke(view, compatUIInfo, compatUISharedStateFind, componentState != null ? componentState : null);
            this.spec.getLog().invoke(tag + " updateSurfacePosition(" + point + ") on layout " + this.layout);
            updateSurfacePosition(point);
        }
    }

    public final WindowManager.LayoutParams getWindowLayoutParams() {
        View view = this.layout;
        if (view != null) {
            CompatUISharedState sharedState = getSharedState();
            if (sharedState != null) {
                Size size = (Size) this.spec.getLayout().getSizeFactory().invoke(view, this.compatUIInfo, sharedState, getComponentState());
                return getWindowLayoutParams(size.getWidth(), size.getHeight());
            }
            return new WindowManager.LayoutParams();
        }
        return new WindowManager.LayoutParams();
    }

    public final void updateSurfacePosition(final Point point) {
        this.spec.getLog().invoke(getTag() + " updateSurfacePosition on leash " + this.leash);
        final SurfaceControl surfaceControl = this.leash;
        if (surfaceControl != null) {
            this.syncQueue.runInSync(new SyncTransactionQueue.TransactionRunnable() { // from class: com.android.wm.shell.compatui.api.CompatUIComponent$updateSurfacePosition$2$1
                @Override // com.android.wm.shell.common.SyncTransactionQueue.TransactionRunnable
                public final void runWithTransaction(SurfaceControl.Transaction transaction) {
                    boolean zIsValid = surfaceControl.isValid();
                    CompatUIComponent compatUIComponent = this;
                    if (!zIsValid) {
                        compatUIComponent.spec.getLog().invoke(this.getTag() + " The leash has been released.");
                        return;
                    }
                    compatUIComponent.spec.getLog().invoke(this.getTag() + " settings position  " + point);
                    SurfaceControl surfaceControl2 = surfaceControl;
                    Point point2 = point;
                    transaction.setPosition(surfaceControl2, (float) point2.x, (float) point2.y);
                }
            });
        }
    }
}
