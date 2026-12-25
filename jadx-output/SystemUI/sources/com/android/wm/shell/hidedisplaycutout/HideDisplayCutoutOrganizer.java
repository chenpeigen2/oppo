package com.android.wm.shell.hidedisplaycutout;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Insets;
import android.graphics.Rect;
import android.util.ArrayMap;
import android.util.Log;
import android.util.RotationUtils;
import android.view.Display;
import android.view.DisplayCutout;
import android.view.SurfaceControl;
import android.window.DisplayAreaAppearedInfo;
import android.window.DisplayAreaInfo;
import android.window.DisplayAreaOrganizer;
import android.window.WindowContainerToken;
import android.window.WindowContainerTransaction;
import com.android.internal.policy.SystemBarUtils;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.common.ShellExecutor;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class HideDisplayCutoutOrganizer extends DisplayAreaOrganizer {
    private static final String TAG = "HideDisplayCutoutOrganizer";
    private final Context mContext;
    private Insets mCurrentCutoutInsets;
    final Rect mCurrentDisplayBounds;
    private Insets mDefaultCutoutInsets;
    private final Rect mDefaultDisplayBounds;
    ArrayMap<WindowContainerToken, SurfaceControl> mDisplayAreaMap;
    private final DisplayController mDisplayController;
    private boolean mIsDefaultPortrait;
    private final DisplayController.OnDisplaysChangedListener mListener;
    int mOffsetX;
    int mOffsetY;
    int mRotation;
    private int mStatusBarHeight;

    public HideDisplayCutoutOrganizer(Context context, DisplayController displayController, ShellExecutor shellExecutor) {
        super(shellExecutor);
        this.mDisplayAreaMap = new ArrayMap<>();
        this.mDefaultDisplayBounds = new Rect();
        this.mCurrentDisplayBounds = new Rect();
        Insets insets = Insets.NONE;
        this.mDefaultCutoutInsets = insets;
        this.mCurrentCutoutInsets = insets;
        this.mListener = new DisplayController.OnDisplaysChangedListener() { // from class: com.android.wm.shell.hidedisplaycutout.HideDisplayCutoutOrganizer.1
            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayAdded(int i) {
                HideDisplayCutoutOrganizer.this.onDisplayChanged(i);
            }

            @Override // com.android.wm.shell.common.DisplayController.OnDisplaysChangedListener
            public void onDisplayConfigurationChanged(int i, Configuration configuration) {
                HideDisplayCutoutOrganizer.this.onDisplayChanged(i);
            }
        };
        this.mContext = context;
        this.mDisplayController = displayController;
    }

    private void applyAllBoundsAndOffsets(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        synchronized (this) {
            ArrayMap<WindowContainerToken, SurfaceControl> arrayMap = this.mDisplayAreaMap;
            HideDisplayCutoutOrganizer$$ExternalSyntheticLambda0 hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0 = new HideDisplayCutoutOrganizer$$ExternalSyntheticLambda0();
            hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0.f$0 = this;
            hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0.f$1 = windowContainerTransaction;
            hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0.f$2 = transaction;
            VarHandle.storeStoreFence();
            arrayMap.forEach(hideDisplayCutoutOrganizer$$ExternalSyntheticLambda0);
        }
    }

    private void initDefaultValuesIfNeeded() {
        if (isDisplayBoundsChanged()) {
            this.mDefaultDisplayBounds.set(getDisplayBoundsOfNaturalOrientation());
            this.mDefaultCutoutInsets = getDisplayCutoutInsetsOfNaturalOrientation();
            this.mIsDefaultPortrait = this.mDefaultDisplayBounds.width() < this.mDefaultDisplayBounds.height();
        }
    }

    private boolean isDisplayBoundsChanged() {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(0);
        if (displayLayout == null) {
            return false;
        }
        boolean zIsDisplaySizeFlipped = isDisplaySizeFlipped();
        return (!this.mDefaultDisplayBounds.isEmpty() && this.mDefaultDisplayBounds.width() == (zIsDisplaySizeFlipped ? displayLayout.height() : displayLayout.width()) && this.mDefaultDisplayBounds.height() == (zIsDisplaySizeFlipped ? displayLayout.width() : displayLayout.height())) ? false : true;
    }

    private boolean isDisplaySizeFlipped() {
        int i = this.mRotation;
        return i == 1 || i == 3;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void onDisplayChanged(int i) {
        if (i != 0) {
            return;
        }
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(0);
        if (displayLayout == null) {
            return;
        }
        boolean z = this.mRotation != displayLayout.rotation();
        this.mRotation = displayLayout.rotation();
        if (z || isDisplayBoundsChanged()) {
            updateBoundsAndOffsets(true);
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            applyAllBoundsAndOffsets(windowContainerTransaction, transaction);
            applyTransaction(windowContainerTransaction, transaction);
        }
    }

    private void resetBoundsAndOffsets() {
        this.mCurrentDisplayBounds.setEmpty();
        this.mOffsetX = 0;
        this.mOffsetY = 0;
    }

    private void updateDisplayAreaMap(List<DisplayAreaAppearedInfo> list) {
        for (int i = 0; i < list.size(); i++) {
            addDisplayAreaInfoAndLeashToMap(list.get(i).getDisplayAreaInfo(), list.get(i).getLeash());
        }
    }

    public boolean addDisplayAreaInfoAndLeashToMap(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        synchronized (this) {
            try {
                if (displayAreaInfo.displayId != 0) {
                    return false;
                }
                if (!this.mDisplayAreaMap.containsKey(displayAreaInfo.token)) {
                    this.mDisplayAreaMap.put(displayAreaInfo.token, surfaceControl);
                    return true;
                }
                Log.w(TAG, "Already appeared token: " + displayAreaInfo.token);
                return false;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* renamed from: applyBoundsAndOffsets, reason: merged with bridge method [inline-methods] */
    public void lambda$applyAllBoundsAndOffsets$0(WindowContainerToken windowContainerToken, SurfaceControl surfaceControl, WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        windowContainerTransaction.setBounds(windowContainerToken, this.mCurrentDisplayBounds);
        transaction.setPosition(surfaceControl, this.mOffsetX, this.mOffsetY);
        transaction.setWindowCrop(surfaceControl, this.mCurrentDisplayBounds.width(), this.mCurrentDisplayBounds.height());
    }

    public void applyTransaction(WindowContainerTransaction windowContainerTransaction, SurfaceControl.Transaction transaction) {
        applyTransaction(windowContainerTransaction);
        transaction.apply();
    }

    public void disableHideDisplayCutout() {
        updateBoundsAndOffsets(false);
        this.mDisplayController.removeDisplayWindowListener(this.mListener);
        unregisterOrganizer();
    }

    public void dump(PrintWriter printWriter) {
        printWriter.print(TAG);
        printWriter.println(" states: ");
        synchronized (this) {
            printWriter.print("  ");
            printWriter.print("mDisplayAreaMap=");
            printWriter.println(this.mDisplayAreaMap);
        }
        printWriter.print("  ");
        printWriter.print("getDisplayBoundsOfNaturalOrientation()=");
        printWriter.println(getDisplayBoundsOfNaturalOrientation());
        printWriter.print("  ");
        printWriter.print("mDefaultDisplayBounds=");
        printWriter.println(this.mDefaultDisplayBounds);
        printWriter.print("  ");
        printWriter.print("mCurrentDisplayBounds=");
        printWriter.println(this.mCurrentDisplayBounds);
        printWriter.print("  ");
        printWriter.print("mDefaultCutoutInsets=");
        printWriter.println(this.mDefaultCutoutInsets);
        printWriter.print("  ");
        printWriter.print("mCurrentCutoutInsets=");
        printWriter.println(this.mCurrentCutoutInsets);
        printWriter.print("  ");
        printWriter.print("mRotation=");
        printWriter.println(this.mRotation);
        printWriter.print("  ");
        printWriter.print("mStatusBarHeight=");
        printWriter.println(this.mStatusBarHeight);
        printWriter.print("  ");
        printWriter.print("mOffsetX=");
        printWriter.println(this.mOffsetX);
        printWriter.print("  ");
        printWriter.print("mOffsetY=");
        printWriter.println(this.mOffsetY);
    }

    public void enableHideDisplayCutout() {
        this.mDisplayController.addDisplayWindowListener(this.mListener);
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(0);
        if (displayLayout != null) {
            this.mRotation = displayLayout.rotation();
        }
        updateDisplayAreaMap(registerOrganizer(6));
        updateBoundsAndOffsets(true);
        WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        applyAllBoundsAndOffsets(windowContainerTransaction, transaction);
        applyTransaction(windowContainerTransaction, transaction);
    }

    public Rect getDisplayBoundsOfNaturalOrientation() {
        DisplayLayout displayLayout = this.mDisplayController.getDisplayLayout(0);
        if (displayLayout == null) {
            return new Rect();
        }
        boolean zIsDisplaySizeFlipped = isDisplaySizeFlipped();
        return new Rect(0, 0, zIsDisplaySizeFlipped ? displayLayout.height() : displayLayout.width(), zIsDisplaySizeFlipped ? displayLayout.width() : displayLayout.height());
    }

    public Insets getDisplayCutoutInsetsOfNaturalOrientation() {
        Display display = this.mDisplayController.getDisplay(0);
        if (display == null) {
            return Insets.NONE;
        }
        DisplayCutout cutout = display.getCutout();
        Insets insetsOf = cutout != null ? Insets.of(cutout.getSafeInsets()) : Insets.NONE;
        int i = this.mRotation;
        return i != 0 ? RotationUtils.rotateInsets(insetsOf, 4 - i) : insetsOf;
    }

    public int getStatusBarHeight() {
        return SystemBarUtils.getStatusBarHeight(this.mContext);
    }

    public void onDisplayAreaAppeared(DisplayAreaInfo displayAreaInfo, SurfaceControl surfaceControl) {
        surfaceControl.setUnreleasedWarningCallSite("HideDisplayCutoutOrganizer.onDisplayAreaAppeared");
        if (addDisplayAreaInfoAndLeashToMap(displayAreaInfo, surfaceControl)) {
            WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
            SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
            lambda$applyAllBoundsAndOffsets$0(displayAreaInfo.token, surfaceControl, windowContainerTransaction, transaction);
            applyTransaction(windowContainerTransaction, transaction);
        }
    }

    public void onDisplayAreaVanished(DisplayAreaInfo displayAreaInfo) {
        synchronized (this) {
            try {
                if (!this.mDisplayAreaMap.containsKey(displayAreaInfo.token)) {
                    Log.w(TAG, "Unrecognized token: " + displayAreaInfo.token);
                    return;
                }
                WindowContainerTransaction windowContainerTransaction = new WindowContainerTransaction();
                SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
                SurfaceControl surfaceControl = this.mDisplayAreaMap.get(displayAreaInfo.token);
                lambda$applyAllBoundsAndOffsets$0(displayAreaInfo.token, surfaceControl, windowContainerTransaction, transaction);
                applyTransaction(windowContainerTransaction, transaction);
                surfaceControl.release();
                this.mDisplayAreaMap.remove(displayAreaInfo.token);
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void updateBoundsAndOffsets(boolean z) {
        if (!z) {
            resetBoundsAndOffsets();
            return;
        }
        initDefaultValuesIfNeeded();
        this.mCurrentDisplayBounds.set(this.mDefaultDisplayBounds);
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mCurrentCutoutInsets = RotationUtils.rotateInsets(this.mDefaultCutoutInsets, this.mRotation);
        if (isDisplaySizeFlipped()) {
            Rect rect = this.mCurrentDisplayBounds;
            rect.set(rect.top, rect.left, rect.bottom, rect.right);
        }
        this.mCurrentDisplayBounds.inset(this.mCurrentCutoutInsets);
        int statusBarHeight = getStatusBarHeight();
        this.mStatusBarHeight = statusBarHeight;
        int i = this.mCurrentCutoutInsets.top;
        if (i != 0) {
            this.mCurrentDisplayBounds.top = Math.max(statusBarHeight, i);
        }
        Rect rect2 = this.mCurrentDisplayBounds;
        this.mOffsetX = rect2.left;
        this.mOffsetY = rect2.top;
    }
}
