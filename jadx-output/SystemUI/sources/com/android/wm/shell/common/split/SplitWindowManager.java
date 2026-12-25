package com.android.wm.shell.common.split;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.Region;
import android.os.Binder;
import android.view.IWindow;
import android.view.InsetsState;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import com.android.wm.shell.R;
import com.android.wm.shell.shared.desktopmode.DesktopState;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class SplitWindowManager extends WindowlessWindowManager {
    private static final String TAG = "SplitWindowManager";
    private Context mContext;
    private DividerView mDividerView;
    private boolean mLastDividerHandleHidden;
    private boolean mLastDividerInteractive;
    private SurfaceControl mLeash;
    private final ParentContainerCallbacks mParentContainerCallbacks;
    private SurfaceControl.Transaction mSyncTransaction;
    private SurfaceControlViewHost mViewHost;
    private int mWindowExpansionPx;
    private final String mWindowName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ParentContainerCallbacks {
        void attachToParentSurface(SurfaceControl.Builder builder);

        void inflateOnStageRoot(OffscreenTouchZone offscreenTouchZone);

        void onLeashReady(SurfaceControl surfaceControl);

        void onSplitLayoutAnimating(boolean z);
    }

    public SplitWindowManager(String str, Context context, Configuration configuration, ParentContainerCallbacks parentContainerCallbacks) {
        super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.mWindowExpansionPx = 0;
        this.mSyncTransaction = null;
        this.mLastDividerInteractive = true;
        this.mContext = context.createConfigurationContext(configuration);
        this.mParentContainerCallbacks = parentContainerCallbacks;
        this.mWindowName = str;
    }

    public DividerView getDividerView() {
        return this.mDividerView;
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName(TAG).setHidden(true).setCallsite("SplitWindowManager#attachToParentSurface");
        this.mParentContainerCallbacks.attachToParentSurface(callsite);
        SurfaceControl surfaceControlBuild = callsite.build();
        this.mLeash = surfaceControlBuild;
        this.mParentContainerCallbacks.onLeashReady(surfaceControlBuild);
        return this.mLeash;
    }

    public SurfaceControl getSurfaceControl(IWindow iWindow) {
        return super.getSurfaceControl(iWindow);
    }

    public int getWindowExpansion() {
        return this.mWindowExpansionPx;
    }

    public void init(SplitLayout splitLayout, InsetsState insetsState, boolean z, DesktopState desktopState) {
        if (this.mDividerView != null || this.mViewHost != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Try to inflate divider view again without release first");
            return;
        }
        Context context = this.mContext;
        this.mViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "SplitWindowManager");
        this.mDividerView = (DividerView) LayoutInflater.from(this.mContext).inflate(R.layout.split_divider, (ViewGroup) null);
        Rect dividerBounds = splitLayout.getDividerBounds();
        this.mWindowExpansionPx = Math.max(0, (((this.mContext.getResources().getDimensionPixelSize(R.dimen.split_divider_button_size) + this.mContext.getResources().getDimensionPixelSize(R.dimen.split_divider_button_margin)) * 2) + this.mContext.getResources().getDimensionPixelSize(splitLayout.isLeftRightSplit() ? R.dimen.split_divider_handle_height : R.dimen.split_divider_handle_width)) - (splitLayout.isLeftRightSplit() ? dividerBounds.width() : dividerBounds.height()));
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(dividerBounds.width() + (splitLayout.isLeftRightSplit() ? this.mWindowExpansionPx : 0), dividerBounds.height() + (splitLayout.isLeftRightSplit() ? 0 : this.mWindowExpansionPx), 2034, 262696, -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle(this.mWindowName);
        layoutParams.privateFlags |= 536870976;
        layoutParams.accessibilityTitle = this.mContext.getResources().getString(R.string.accessibility_divider);
        this.mViewHost.setView(this.mDividerView, layoutParams);
        this.mDividerView.setup(splitLayout, this, this.mViewHost, insetsState, desktopState);
        if (z) {
            this.mDividerView.setInteractive(this.mLastDividerInteractive, this.mLastDividerHandleHidden, "restore_setup");
        }
    }

    public void onInsetsChanged(InsetsState insetsState) {
        DividerView dividerView = this.mDividerView;
        if (dividerView != null) {
            dividerView.onInsetsChanged(insetsState, true);
        }
    }

    public void release(SurfaceControl.Transaction transaction) {
        DividerView dividerView = this.mDividerView;
        if (dividerView != null) {
            this.mLastDividerInteractive = dividerView.isInteractive();
            this.mLastDividerHandleHidden = this.mDividerView.isHandleHidden();
            this.mDividerView = null;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            this.mSyncTransaction = transaction;
            surfaceControlViewHost.release();
            this.mSyncTransaction = null;
            this.mViewHost = null;
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            if (transaction == null) {
                new SurfaceControl.Transaction().remove(this.mLeash).apply();
            } else {
                transaction.remove(this.mLeash);
            }
        }
        this.mLeash = null;
    }

    public void removeSurface(SurfaceControl surfaceControl) {
        SurfaceControl.Transaction transaction = this.mSyncTransaction;
        if (transaction != null) {
            transaction.remove(surfaceControl);
        } else {
            super.removeSurface(surfaceControl);
        }
    }

    public void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
        this.mContext = this.mContext.createConfigurationContext(configuration);
    }

    public void setInteractive(boolean z, boolean z2, String str) {
        DividerView dividerView = this.mDividerView;
        if (dividerView == null) {
            return;
        }
        dividerView.setInteractive(z, z2, str);
    }

    public void setTouchRegion(Rect rect) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            setTouchRegion(surfaceControlViewHost.getWindowToken().asBinder(), new Region(rect));
        }
    }

    public void updateDisplayContext(Context context) {
        if (context.getDisplayId() != this.mContext.getDisplayId()) {
            this.mContext = context;
            release(null);
        }
    }

    public SurfaceControl getSurfaceControl() {
        return this.mLeash;
    }
}
