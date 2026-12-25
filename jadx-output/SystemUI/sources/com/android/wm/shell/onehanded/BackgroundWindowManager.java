package com.android.wm.shell.onehanded;

import android.R;
import android.app.OplusActivityTaskManager;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Binder;
import android.os.RemoteException;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.IWindow;
import android.view.LayoutInflater;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.onehanded.OneHandedSurfaceTransactionHelper;
import com.oplus.app.OplusAppInfo;
import com.oplus.onehanded.OneHandedBackgroundPanelEx;
import com.oplus.util.OplusTrackProxyUtil;
import java.io.PrintWriter;
import java.util.HashMap;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BackgroundWindowManager extends WindowlessWindowManager {
    static final String ONEHANDED_MODE_APPID = "20126";
    static final String ONEHANDED_MODE_TAG = "20126";
    private static final String TAG = "BackgroundWindowManager";
    private static final int THEME_COLOR_OFFSET = 10;
    private View mBackgroundView;
    private Context mContext;
    private int mCurrentState;
    private Rect mDisplayBounds;
    private SurfaceControl mLeash;
    private OneHandedBackgroundPanelEx mOneHandedBackgroundEx;
    private final OneHandedSurfaceTransactionHelper.SurfaceControlTransactionFactory mTransactionFactory;
    private SurfaceControlViewHost mViewHost;

    public BackgroundWindowManager(Context context) {
        super(context.getResources().getConfiguration(), (SurfaceControl) null, (InputTransferToken) null);
        this.mOneHandedBackgroundEx = null;
        this.mContext = context;
        this.mTransactionFactory = new BackgroundWindowManager$$ExternalSyntheticLambda0();
        this.mOneHandedBackgroundEx = new OneHandedBackgroundPanelEx(context, this);
    }

    private float adjustColor(int i) {
        return Math.max(i - 10, 0) / 255.0f;
    }

    private int getThemeColor() {
        return new ContextThemeWrapper(this.mContext, R.style.Theme.DeviceDefault.DayNight).getColor(com.android.wm.shell.R.color.one_handed_tutorial_background_color);
    }

    private String getTopActivityName() {
        List allTopAppInfos;
        OplusActivityTaskManager oplusActivityTaskManager = OplusActivityTaskManager.getInstance();
        if (oplusActivityTaskManager == null) {
            Slog.e(TAG, "atms init fail");
            return null;
        }
        try {
            allTopAppInfos = oplusActivityTaskManager.getAllTopAppInfos();
        } catch (RemoteException e) {
            e.printStackTrace();
            allTopAppInfos = null;
        }
        if (allTopAppInfos != null) {
            return ((OplusAppInfo) allTopAppInfos.get(0)).topActivity.toString();
        }
        Slog.e(TAG, "topAppInfos is null!");
        return null;
    }

    private void updateThemeOnly() {
        if (this.mOneHandedBackgroundEx != null) {
            return;
        }
        View view = this.mBackgroundView;
        if (view == null || this.mViewHost == null || this.mLeash == null) {
            Slog.w(TAG, "Background view or SurfaceControl does not exist when trying to update theme only!");
            return;
        }
        WindowManager.LayoutParams layoutParams = (WindowManager.LayoutParams) view.getLayoutParams();
        this.mBackgroundView.setBackgroundColor(getThemeColorForBackground());
        this.mViewHost.setView(this.mBackgroundView, layoutParams);
    }

    private void uploadStats() {
        HashMap map = new HashMap();
        String str = TAG;
        Slog.d(str, "oneHandedModeStarted");
        String topActivityName = getTopActivityName();
        map.put("activated", "1");
        map.put("top_activity", topActivityName);
        Slog.d(str, "oneHandedModeStarted when top activity is " + topActivityName);
        OplusTrackProxyUtil.onCommonWindowManager(this.mContext, "20126", "20126", "one_handed_mode_activated", map);
        Slog.d(str, "oneHandedModeStarted -X");
    }

    public void dump(PrintWriter printWriter) {
        printWriter.println(TAG);
        printWriter.print("  mDisplayBounds=");
        printWriter.println(this.mDisplayBounds);
        printWriter.print("  mViewHost=");
        printWriter.println(this.mViewHost);
        printWriter.print("  mLeash=");
        printWriter.println(this.mLeash);
        printWriter.print("  mBackgroundView=");
        printWriter.println(this.mBackgroundView);
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl surfaceControlBuild = new SurfaceControl.Builder().setColorLayer().setBufferSize(this.mDisplayBounds.width(), this.mDisplayBounds.height()).setFormat(3).setOpaque(true).setName(TAG).setCallsite("BackgroundWindowManager#attachToParentSurface").build();
        this.mLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public SurfaceControl getSurfaceControl(IWindow iWindow) {
        return super.getSurfaceControl(iWindow);
    }

    public int getThemeColorForBackground() {
        return Color.argb(Color.alpha(getThemeColor()), Color.red(r3) - 10, Color.green(r3) - 10, Color.blue(r3) - 10);
    }

    public boolean initView() {
        if (this.mBackgroundView != null || this.mViewHost != null) {
            return false;
        }
        Context context = this.mContext;
        this.mViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "BackgroundWindowManager");
        this.mBackgroundView = LayoutInflater.from(this.mContext).inflate(com.android.wm.shell.R.layout.background_panel, (ViewGroup) null);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(this.mDisplayBounds.width(), this.mDisplayBounds.height(), 0, 537133096, -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle("background-panel");
        layoutParams.privateFlags |= 536870976;
        this.mBackgroundView.setBackgroundColor(getThemeColorForBackground());
        if (this.mOneHandedBackgroundEx != null) {
            Slog.d(TAG, "Init mOneHandedBackgroundEx.getBackgroundView()");
            this.mOneHandedBackgroundEx.setCustomBackgroundDrawable(this.mBackgroundView, this.mDisplayBounds);
        }
        this.mViewHost.setView(this.mBackgroundView, layoutParams);
        return true;
    }

    public void onConfigurationChanged() {
        int i = this.mCurrentState;
        if (i == 1 || i == 2) {
            updateThemeOnly();
        }
    }

    public void onDisplayChanged(DisplayLayout displayLayout) {
        this.mDisplayBounds = new Rect(0, 0, displayLayout.width(), displayLayout.height());
    }

    public void onStateChanged(int i) {
        this.mCurrentState = i;
    }

    public void removeBackgroundLayer() {
        if (this.mBackgroundView != null) {
            this.mBackgroundView = null;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mViewHost = null;
        }
        if (this.mLeash != null) {
            this.mTransactionFactory.getTransaction().remove(this.mLeash).apply();
            this.mLeash = null;
        }
    }

    public void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
        this.mContext = this.mContext.createConfigurationContext(configuration);
    }

    public void showBackgroundLayer() {
        uploadStats();
        if (!initView()) {
            updateThemeOnly();
        } else if (this.mLeash == null) {
            Slog.w(TAG, "SurfaceControl mLeash is null, can't show One-handed mode background panel!");
        } else {
            this.mTransactionFactory.getTransaction().setAlpha(this.mLeash, 1.0f).setLayer(this.mLeash, -1).show(this.mLeash).apply();
        }
    }

    public SurfaceControl getSurfaceControl() {
        return this.mLeash;
    }
}
