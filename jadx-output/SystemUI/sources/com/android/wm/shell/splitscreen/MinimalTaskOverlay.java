package com.android.wm.shell.splitscreen;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.res.ColorStateList;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Binder;
import android.os.SystemProperties;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.SurfaceSession;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.window.InputTransferToken;
import com.android.wm.shell.R;
import com.android.wm.shell.common.SurfaceUtils;
import com.android.wm.shell.common.split.SplitLayout;
import com.android.wm.shell.shared.annotations.ShellMainThread;
import com.oplus.splitscreen.DividerUtils;
import com.oplus.splitscreen.observer.DisplayConfigurationObserver;
import com.oplus.splitscreen.util.SplitScreenUtils;
import java.lang.invoke.VarHandle;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class MinimalTaskOverlay extends WindowlessWindowManager {
    private ApplicationInfo mApplicationInfo;
    private boolean mAtTopOrLeft;
    private SurfaceControl mBackgroundLeash;
    private final int mBtnSize;
    private final Context mContext;
    private SurfaceControl mHostLeash;
    private Drawable mIcon;
    private SurfaceControl mIconLeash;
    private final int mIconSize;
    private ImageView mIconView;
    private final Rect mInsets;
    private final Listener mListener;
    private final Rect mRootBounds;
    private final int mRootLayoutPadding;
    private final SurfaceSession mSurfaceSession;
    private ImageView mSwapBtn;
    private final UiModeObserver mUiModeObserver;
    private SurfaceControlViewHost mViewHost;
    private static final String TAG = "MinimalTaskOverlay";
    private static final boolean FEATURE_ENABLE = SystemProperties.getBoolean("persist.sys.minimal_task_overlay_enable", true);

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface Listener {
        void onSwapBtnClick();
    }

    public MinimalTaskOverlay(Context context, Configuration configuration, SurfaceSession surfaceSession, Listener listener) {
        super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.mRootBounds = new Rect();
        this.mInsets = new Rect();
        this.mApplicationInfo = null;
        this.mContext = context;
        this.mSurfaceSession = surfaceSession;
        this.mListener = listener;
        this.mIconSize = context.getResources().getDimensionPixelSize(R.dimen.minimal_task_overlay_icon_size);
        this.mBtnSize = context.getResources().getDimensionPixelSize(R.dimen.minimal_task_overlay_btn_size);
        this.mRootLayoutPadding = DividerUtils.dpToPx(24.0f, context.getResources());
        this.mUiModeObserver = new UiModeObserver(this, 0);
    }

    private static float[] getBackgroundColor(int i) {
        return Color.valueOf(isDarkUiMode(i) ? -13421773 : -328966).getComponents();
    }

    private WindowManager.LayoutParams getWindowLayoutParams(int i, int i2) {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(0, 0, 2038, 40, -3);
        layoutParams.width = i;
        layoutParams.height = i2;
        layoutParams.token = new Binder();
        layoutParams.setTitle(TAG);
        layoutParams.privateFlags |= 536870976;
        return layoutParams;
    }

    private static boolean isDarkUiMode(int i) {
        return (i & 48) == 32;
    }

    public static boolean isDeviceSupport() {
        return false;
    }

    public static boolean isDisplaySupport() {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$inflate$0(View view) {
        Listener listener = this.mListener;
        if (listener != null) {
            listener.onSwapBtnClick();
        }
    }

    private void relayout(Context context, Rect rect, Rect rect2, boolean z) {
        this.mRootBounds.set(rect);
        this.mInsets.set(rect2);
        this.mAtTopOrLeft = z;
        if (this.mIconView == null || this.mSwapBtn == null) {
            return;
        }
        boolean z2 = context.getResources().getConfiguration().orientation == 2;
        boolean zIsLayoutDirectionRtl = SplitScreenUtils.isLayoutDirectionRtl();
        if (z2) {
            float fWidth = (((this.mRootBounds.width() - (z ? rect2.left : rect2.right)) - this.mIconSize) / 2.0f) + (z ? rect2.left : 0);
            float f = this.mRootLayoutPadding;
            float fHeight = (this.mRootBounds.height() - this.mRootLayoutPadding) - this.mBtnSize;
            this.mIconView.setTranslationY(f);
            this.mIconView.setTranslationX(fWidth);
            this.mSwapBtn.setTranslationY(fHeight);
            this.mSwapBtn.setTranslationX((((this.mRootBounds.width() - (z ? rect2.left : rect2.right)) - this.mBtnSize) / 2.0f) + (z ? rect2.left : 0));
            this.mSwapBtn.setRotation(z ? 90.0f : 270.0f);
            return;
        }
        float fWidth2 = this.mRootLayoutPadding;
        float fHeight2 = (((this.mRootBounds.height() - (z ? rect2.top : rect2.bottom)) - this.mIconSize) / 2.0f) + (z ? rect2.top : 0);
        float fWidth3 = (this.mRootBounds.width() - this.mRootLayoutPadding) - this.mBtnSize;
        float fHeight3 = (((this.mRootBounds.height() - (z ? rect2.top : rect2.bottom)) - this.mBtnSize) / 2.0f) + (z ? rect2.top : 0);
        ImageView imageView = this.mIconView;
        if (zIsLayoutDirectionRtl) {
            fWidth2 = (this.mRootBounds.width() - this.mIconSize) - fWidth2;
        }
        imageView.setTranslationX(fWidth2);
        this.mIconView.setTranslationY(fHeight2);
        ImageView imageView2 = this.mSwapBtn;
        if (zIsLayoutDirectionRtl) {
            fWidth3 = (this.mRootBounds.width() - this.mBtnSize) - fWidth3;
        }
        imageView2.setTranslationX(fWidth3);
        this.mSwapBtn.setTranslationY(fHeight3);
        this.mSwapBtn.setRotation(z ? 180.0f : 0.0f);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updateTheme(int i, SurfaceControl.Transaction transaction) {
        SurfaceControl surfaceControl;
        if (this.mSwapBtn == null || (surfaceControl = this.mBackgroundLeash) == null || !surfaceControl.isValid()) {
            return;
        }
        this.mSwapBtn.setImageTintList(ColorStateList.valueOf(isDarkUiMode(i) ? -1 : -16777216));
        if (this.mApplicationInfo != null) {
            Drawable applicationIcon = this.mContext.getPackageManager().getApplicationIcon(this.mApplicationInfo);
            this.mIcon = applicationIcon;
            this.mIconView.setImageDrawable(applicationIcon);
        }
        boolean z = transaction == null;
        if (z) {
            transaction = new SurfaceControl.Transaction();
        }
        transaction.setColor(this.mBackgroundLeash, getBackgroundColor(i));
        if (z) {
            transaction.apply();
        }
    }

    public SurfaceControl getBackgroundLeash() {
        return this.mBackgroundLeash;
    }

    public SurfaceControl getLeash() {
        return this.mIconLeash;
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder(this.mSurfaceSession).setContainerLayer().setName(TAG).setHidden(true).setParent(this.mHostLeash).setCallsite("MinimalTaskOverlay#attachToParentSurface").build();
        this.mIconLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public void inflate(Context context, SurfaceControl surfaceControl, Rect rect, Rect rect2, boolean z, ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl.Transaction transaction) {
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        if (this.mIcon == null && (activityInfo2 = runningTaskInfo.topActivityInfo) != null && this.mIconView != null) {
            this.mApplicationInfo = activityInfo2.applicationInfo;
            Drawable applicationIcon = context.getPackageManager().getApplicationIcon(this.mApplicationInfo);
            this.mIcon = applicationIcon;
            this.mIconView.setImageDrawable(applicationIcon);
        }
        if (this.mIconLeash != null && this.mViewHost != null) {
            boolean zEquals = this.mRootBounds.equals(rect);
            boolean zEquals2 = this.mInsets.equals(rect2);
            if (!zEquals || !zEquals2) {
                relayout(context, rect, rect2, z);
            }
            if (zEquals) {
                return;
            }
            this.mViewHost.relayout(getWindowLayoutParams(rect.width(), rect.height()));
            return;
        }
        Context contextCreateWindowContext = context.createWindowContext(context.getDisplay(), 2038, null);
        this.mHostLeash = surfaceControl;
        this.mViewHost = new SurfaceControlViewHost(contextCreateWindowContext, contextCreateWindowContext.getDisplay(), this, "MinimalTaskOverlay");
        RelativeLayout relativeLayout = (RelativeLayout) LayoutInflater.from(contextCreateWindowContext).inflate(R.layout.minimal_task_overlay, (ViewGroup) null);
        relativeLayout.setLayoutDirection(0);
        this.mIconView = (ImageView) relativeLayout.findViewById(R.id.split_app_icon);
        if (this.mIcon == null && (activityInfo = runningTaskInfo.topActivityInfo) != null) {
            this.mApplicationInfo = activityInfo.applicationInfo;
            Drawable applicationIcon2 = contextCreateWindowContext.getPackageManager().getApplicationIcon(this.mApplicationInfo);
            this.mIcon = applicationIcon2;
            this.mIconView.setImageDrawable(applicationIcon2);
        }
        ImageView imageView = (ImageView) relativeLayout.findViewById(R.id.swap_split_btn);
        this.mSwapBtn = imageView;
        imageView.setImageDrawable(contextCreateWindowContext.getResources().getDrawable(R.drawable.split_screen_minimal_task_overlay_swap, contextCreateWindowContext.getTheme()));
        ImageView imageView2 = this.mSwapBtn;
        MinimalTaskOverlay$$ExternalSyntheticLambda0 minimalTaskOverlay$$ExternalSyntheticLambda0 = new MinimalTaskOverlay$$ExternalSyntheticLambda0();
        minimalTaskOverlay$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageView2.setOnClickListener(minimalTaskOverlay$$ExternalSyntheticLambda0);
        SurfaceControl surfaceControlMakeColorLayer = SurfaceUtils.makeColorLayer(this.mHostLeash, "MinimalTaskOverlayBg");
        this.mBackgroundLeash = surfaceControlMakeColorLayer;
        transaction.setLayer(surfaceControlMakeColorLayer, SplitLayout.RESTING_DIM_LAYER).show(this.mBackgroundLeash);
        relayout(contextCreateWindowContext, rect, rect2, z);
        updateTheme(contextCreateWindowContext.getResources().getConfiguration().uiMode, transaction);
        this.mViewHost.setView(relativeLayout, getWindowLayoutParams(rect.width(), rect.height()));
        transaction.setLayer(this.mIconLeash, Integer.MAX_VALUE);
        transaction.show(this.mIconLeash);
        DisplayConfigurationObserver.getInstance().addListener(this.mUiModeObserver);
    }

    public void reInflateWithLastState(ActivityManager.RunningTaskInfo runningTaskInfo, SurfaceControl surfaceControl) {
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        inflate(this.mContext, surfaceControl, this.mRootBounds, this.mInsets, this.mAtTopOrLeft, runningTaskInfo, transaction);
        transaction.apply();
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
        this.mSwapBtn = null;
        DisplayConfigurationObserver.getInstance().removeListener(this.mUiModeObserver);
        this.mApplicationInfo = null;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    class UiModeObserver implements DisplayConfigurationObserver.OnDisplayConfigChangeListener {
        private final WeakReference<MinimalTaskOverlay> mOuter;

        private UiModeObserver(MinimalTaskOverlay minimalTaskOverlay) {
            this.mOuter = new WeakReference<>(minimalTaskOverlay);
        }

        @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
        @ShellMainThread
        public /* bridge */ /* synthetic */ void onDisplayRotationChange(int i, int i2) {
        }

        @Override // com.oplus.splitscreen.observer.DisplayConfigurationObserver.OnDisplayConfigChangeListener
        @ShellMainThread
        public void onDisplayUiModeChange(int i, int i2) {
            if (this.mOuter.get() == null) {
                return;
            }
            this.mOuter.get().updateTheme(i2, null);
        }

        public /* synthetic */ UiModeObserver(MinimalTaskOverlay minimalTaskOverlay, int i) {
            this(minimalTaskOverlay);
        }
    }
}
