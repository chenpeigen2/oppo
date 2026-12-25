package com.oplus.zoom.zoommenu;

import android.content.ComponentName;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.net.Uri;
import android.os.Binder;
import android.os.Handler;
import android.provider.Settings;
import android.util.Log;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.View;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.android.wm.shell.ShellMainThread;
import com.android.wm.shell.common.SyncTransactionQueue;
import com.oplus.zoom.common.ZoomPackageListManager;
import com.oplus.zoom.common.ZoomSettingDispatcher;
import com.oplus.zoom.common.ZoomSettingsObserver;
import com.oplus.zoom.pointerhandler.ZoomDecorPointerHelper;
import com.oplus.zoom.zoomstate.ZoomStateManager;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class ZoomDecorManager extends WindowlessWindowManager {
    public static final int HIDE_HANDLE_BACKGROUND = 10;
    public static final int HIDE_SCALE_BOUND = 6;
    public static final int HIDE_ZOOM_TIPS = 8;
    public static final int SHOW_HANDLE_BACKGROUND = 9;
    public static final int SHOW_SCALE_BOUND = 5;
    public static final int SHOW_ZOOM_TIPS = 7;
    public static final int SWITCH_TO_DEFAULT = 3;
    public static final int SWITCH_TO_MINI = 1;
    public static final int SWITCH_TO_SIMPLE = 4;
    public static final int SWITCH_TO_SUPER_MINI = 11;
    public static final int SWITCH_TO_ZOOM = 0;
    private static final String TAG = "ZoomDecor";
    private SurfaceControl mDecorLeash;
    private ZoomDecorView mDecorView;
    private SurfaceControl mHostLeash;
    private WindowManager.LayoutParams mLayoutParams;
    ZoomSettingDispatcher.CallbackListener mSettingObserver;
    private SimpleModeControlViewManager mSimpleModeManager;
    private SyncTransactionQueue mSyncQueue;
    private ComponentName mTopActivity;
    private SurfaceControlViewHost mViewHost;
    private ZoomDecorPointerHelper mZoomDecorPointerHelper;
    private ZoomStateManager mZoomStateManager;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.zoom.zoommenu.ZoomDecorManager$1, reason: invalid class name */
    class AnonymousClass1 implements ZoomSettingDispatcher.CallbackListener {
        private Uri simpleModeSettings = Settings.System.getUriFor("setting_zoom_simple_mode");

        public AnonymousClass1() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onSettingChanged$0() {
            boolean simpleModeEnable = ZoomSettingsObserver.getInstance().getSimpleModeEnable();
            ZoomDecorManager zoomDecorManager = ZoomDecorManager.this;
            if (simpleModeEnable) {
                zoomDecorManager.notifyDecorationChange(4);
            } else {
                zoomDecorManager.notifyDecorationChange(3);
            }
        }

        @Override // com.oplus.zoom.common.ZoomSettingDispatcher.CallbackListener
        public void onSettingChanged(boolean z, Uri uri, int i) {
            Handler handler;
            if (uri.equals(this.simpleModeSettings) && (handler = ShellMainThread.getHandler()) != null) {
                ZoomDecorManager$1$$ExternalSyntheticLambda0 zoomDecorManager$1$$ExternalSyntheticLambda0 = new ZoomDecorManager$1$$ExternalSyntheticLambda0();
                zoomDecorManager$1$$ExternalSyntheticLambda0.f$0 = this;
                VarHandle.storeStoreFence();
                handler.post(zoomDecorManager$1$$ExternalSyntheticLambda0);
            }
        }
    }

    public ZoomDecorManager(ZoomStateManager zoomStateManager, SyncTransactionQueue syncTransactionQueue, ZoomDecorPointerHelper zoomDecorPointerHelper, Context context) {
        super(context.getResources().getConfiguration(), (SurfaceControl) null, (InputTransferToken) null);
        this.mSettingObserver = new AnonymousClass1();
        this.mZoomDecorPointerHelper = zoomDecorPointerHelper;
        this.mSyncQueue = syncTransactionQueue;
        this.mZoomStateManager = zoomStateManager;
    }

    private WindowManager.LayoutParams buildLayoutParams(Rect rect) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 40, -3);
        layoutParams.width = rect.width();
        layoutParams.height = rect.height();
        layoutParams.token = new Binder();
        layoutParams.setTitle("ZoomDecor");
        layoutParams.privateFlags |= 536870976;
        return layoutParams;
    }

    private void runInSync(SyncTransactionQueue.TransactionRunnable transactionRunnable) {
        this.mSyncQueue.runInSync(transactionRunnable);
    }

    public void attachToNewParent(SurfaceControl surfaceControl, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl2 = this.mDecorLeash;
        if (surfaceControl2 == null || surfaceControl == null || this.mHostLeash == surfaceControl) {
            return;
        }
        transaction.reparent(surfaceControl2, surfaceControl);
        this.mHostLeash = surfaceControl;
        Log.d("ZoomDecor", "attachToNewParent parent = " + surfaceControl);
    }

    public void createZoomDecorView(Context context, SurfaceControl surfaceControl, Rect rect, ComponentName componentName, SurfaceControl.Transaction transaction) {
        SurfaceControlViewHost surfaceControlViewHost;
        if (this.mDecorLeash != null && (surfaceControlViewHost = this.mViewHost) != null) {
            surfaceControlViewHost.relayout(buildLayoutParams(rect));
            return;
        }
        Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
        this.mHostLeash = surfaceControl;
        this.mViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "ZoomDecorManager");
        this.mTopActivity = componentName;
        this.mSimpleModeManager = new SimpleModeControlViewManager(this.mZoomStateManager);
        this.mDecorView = new ZoomDecorView(contextCreateWindowContext, this.mZoomDecorPointerHelper, ZoomSettingsObserver.getInstance().getSimpleModeEnable(), this);
        WindowManager.LayoutParams layoutParamsBuildLayoutParams = buildLayoutParams(rect);
        this.mLayoutParams = layoutParamsBuildLayoutParams;
        this.mViewHost.setView(this.mDecorView, layoutParamsBuildLayoutParams);
        this.mZoomStateManager.setInputToken(this.mViewHost.getWindowToken().asBinder());
        ZoomSettingDispatcher.getInstance().addCallbackListener(this.mSettingObserver);
        SurfaceControl surfaceControl2 = this.mDecorLeash;
        if (surfaceControl2 != null) {
            transaction.setLayer(surfaceControl2, 2147483644).apply();
        }
        Log.d("ZoomDecor", "createZoomDecorView success rootBounds = " + rect);
    }

    public View getDecorView() {
        return this.mDecorView;
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(new SurfaceSession()).setContainerLayer().setName("ZoomDecor").setHidden(true).setParent(this.mHostLeash).setCallsite("ZoomDecorManager#attachToParentSurface").build();
        this.mDecorLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public SimpleModeControlViewManager getSimpleModeManager() {
        return this.mSimpleModeManager;
    }

    public void hideZoomDecorView(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mDecorLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.hide(this.mDecorLeash);
    }

    public boolean isTopActivitySupportZoomMenu() {
        if (!ZoomPackageListManager.isUnSupportZoomMenu(this.mTopActivity)) {
            return true;
        }
        Log.d("ZoomDecor", "package not support show mTopActivity = " + this.mTopActivity);
        return false;
    }

    public void notifyDecorationChange(int i) {
        ZoomDecorView zoomDecorView = this.mDecorView;
        if (zoomDecorView != null && this.mViewHost != null) {
            zoomDecorView.processDecorationChange(i);
            this.mViewHost.relayout(this.mLayoutParams);
        }
        ExifInterface$$ExternalSyntheticOutline1.m(i, "notifyDecorationChange flag =", "ZoomDecor");
    }

    public void onConfigChanged(Configuration configuration) {
        ZoomDecorView zoomDecorView = this.mDecorView;
        if (zoomDecorView != null) {
            zoomDecorView.updateThreeButtonView(configuration);
        }
    }

    public void onDisplayConfigChanged(Configuration configuration) {
        if (this.mViewHost == null || this.mDecorView == null) {
            return;
        }
        setConfiguration(configuration);
        this.mViewHost.relayout(this.mLayoutParams);
    }

    public void onFocusChanged(boolean z) {
        ZoomDecorView zoomDecorView;
        if (this.mViewHost == null || (zoomDecorView = this.mDecorView) == null) {
            return;
        }
        zoomDecorView.onFocusChanged(z);
    }

    public void onTopActivityChanged(ComponentName componentName) {
        ZoomDecorView zoomDecorView;
        this.mTopActivity = componentName;
        if (this.mViewHost == null || (zoomDecorView = this.mDecorView) == null) {
            return;
        }
        zoomDecorView.onTopActivityChanged();
    }

    public void onZoomStateChanged() {
        SimpleModeControlViewManager simpleModeControlViewManager = this.mSimpleModeManager;
        if (simpleModeControlViewManager != null) {
            simpleModeControlViewManager.removeSimpleModeControlView(false, false);
        }
    }

    public void removeControlButtonIfNeed() {
        SimpleModeControlViewManager simpleModeControlViewManager = this.mSimpleModeManager;
        if (simpleModeControlViewManager != null) {
            simpleModeControlViewManager.removeSimpleModeControlView(true, false);
        }
    }

    public void removeZoomDecorView(SurfaceControl.Transaction transaction) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
        }
        SurfaceControl surfaceControl = this.mDecorLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            transaction.remove(this.mDecorLeash).apply();
        }
        this.mHostLeash = null;
        this.mDecorLeash = null;
        ZoomSettingDispatcher.getInstance().removeCallbackListener(this.mSettingObserver);
        Log.d("ZoomDecor", "removeZoomDecorView success");
    }

    public void resizeZoomDecorView(Rect rect) {
        if (this.mViewHost != null && this.mDecorView != null) {
            WindowManager.LayoutParams layoutParamsBuildLayoutParams = buildLayoutParams(rect);
            this.mLayoutParams = layoutParamsBuildLayoutParams;
            this.mViewHost.relayout(layoutParamsBuildLayoutParams);
        }
        this.mSimpleModeManager.removeSimpleModeControlView(true, false);
    }

    public void resizeZoomDecorViewHeight(int i) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost == null || this.mDecorView == null) {
            return;
        }
        WindowManager.LayoutParams layoutParams = this.mLayoutParams;
        layoutParams.height = i;
        surfaceControlViewHost.relayout(layoutParams);
    }

    public void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
    }

    public void setTouchRegion(Region region) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost == null || this.mDecorView == null) {
            return;
        }
        setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), region);
    }

    public void showZoomDecorView(SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl = this.mDecorLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.show(this.mDecorLeash);
    }
}
