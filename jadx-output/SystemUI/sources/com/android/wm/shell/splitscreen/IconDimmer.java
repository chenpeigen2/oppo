package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.window.InputTransferToken;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SurfaceUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class IconDimmer extends WindowlessWindowManager {
    private static final String ICON_BACKGROUND_SURFACE_NAME = "IconDimmerBackground";
    private static final String TAG = "IconDimmer";
    private SurfaceControl mBackgroundLeash;
    private SurfaceControl mHostLeash;
    private Drawable mIcon;
    private SurfaceControl mIconLeash;
    private ImageView mIconView;
    private ActivityManager.RunningTaskInfo mRootTaskInfo;
    private final SurfaceSession mSurfaceSession;
    private SurfaceControlViewHost mViewHost;

    public IconDimmer(Configuration configuration, SurfaceSession surfaceSession) {
        super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.mSurfaceSession = surfaceSession;
    }

    private static float[] getBackgroundColor(ActivityManager.RunningTaskInfo runningTaskInfo) {
        int backgroundColor = runningTaskInfo.taskDescription.getBackgroundColor();
        if (backgroundColor == 0) {
            backgroundColor = -1;
        }
        return Color.valueOf(backgroundColor != -1 ? backgroundColor : -1).getComponents();
    }

    public void create(Context context, SurfaceControl surfaceControl, Rect rect, ActivityManager.RunningTaskInfo runningTaskInfo) {
        this.mRootTaskInfo = runningTaskInfo;
        if (this.mIconLeash == null || this.mViewHost == null) {
            Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
            this.mHostLeash = surfaceControl;
            this.mViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "IconDimmer");
            FrameLayout frameLayout = (FrameLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.oplus_split_decor, (ViewGroup) null);
            this.mIconView = (ImageView) frameLayout.findViewById(R.id.split_resizing_icon);
            WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 24, -3);
            layoutParams.width = rect.width();
            layoutParams.height = rect.height();
            layoutParams.token = new Binder();
            layoutParams.setTitle(TAG);
            layoutParams.privateFlags |= 536870976;
            this.mViewHost.setView(frameLayout, layoutParams);
        }
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName(TAG).setHidden(true).setParent(this.mHostLeash).setCallsite("IconDimmer#attachToParentSurface").build();
        this.mIconLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public void hide(SurfaceControl.Transaction transaction) {
        if (this.mIconView == null) {
            return;
        }
        SurfaceControl surfaceControl = this.mBackgroundLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mBackgroundLeash = null;
        }
        if (this.mIcon != null) {
            this.mIconView.setVisibility(8);
            this.mIconView.setImageDrawable(null);
            transaction.hide(this.mIconLeash);
            this.mIcon = null;
        }
    }

    public void release(SurfaceControl.Transaction transaction) {
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mViewHost = null;
        }
        SurfaceControl surfaceControl = this.mIconLeash;
        if (surfaceControl != null) {
            transaction.remove(surfaceControl);
            this.mIconLeash = null;
        }
        SurfaceControl surfaceControl2 = this.mBackgroundLeash;
        if (surfaceControl2 != null) {
            transaction.remove(surfaceControl2);
            this.mBackgroundLeash = null;
        }
        this.mHostLeash = null;
        this.mIcon = null;
        this.mIconView = null;
    }

    public void setPositionAndAlpha(Rect rect, float f, SurfaceControl.Transaction transaction) {
        if (this.mIconView == null) {
            return;
        }
        ActivityManager.RunningTaskInfo runningTaskInfo = this.mRootTaskInfo;
        if (this.mBackgroundLeash == null && runningTaskInfo != null) {
            SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(this.mHostLeash, ICON_BACKGROUND_SURFACE_NAME);
            this.mBackgroundLeash = surfaceControlMakeColorLayer;
            transaction.setColor(surfaceControlMakeColorLayer, getBackgroundColor(runningTaskInfo)).setLayer(this.mBackgroundLeash, 29999).show(this.mBackgroundLeash);
        }
        if (this.mIcon == null && runningTaskInfo != null && runningTaskInfo.topActivityInfo != null) {
            Drawable applicationIcon = this.mIconView.getContext().getPackageManager().getApplicationIcon(runningTaskInfo.topActivityInfo.applicationInfo);
            this.mIcon = applicationIcon;
            this.mIconView.setImageDrawable(applicationIcon);
            this.mIconView.setVisibility(0);
            WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) this.mViewHost.getView().getLayoutParams();
            layoutParams.width = this.mIcon.getIntrinsicWidth();
            layoutParams.height = this.mIcon.getIntrinsicHeight();
            this.mViewHost.relayout(layoutParams);
            transaction.show(this.mIconLeash).setLayer(this.mIconLeash, 30000);
        }
        if (this.mIcon != null) {
            transaction.setPosition(this.mIconLeash, (rect.width() / 2) - (this.mIcon.getIntrinsicWidth() / 2), (rect.height() / 2) - (this.mIcon.getIntrinsicWidth() / 2));
        }
        transaction.setAlpha(this.mIconLeash, f);
        SurfaceControl surfaceControl = this.mBackgroundLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setAlpha(this.mBackgroundLeash, f);
    }
}
