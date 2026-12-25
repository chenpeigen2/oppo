package com.android.wm.shell.common.pip;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Insets;
import android.graphics.Point;
import android.graphics.Rect;
import android.util.RotationUtils;
import android.util.Size;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.android.wm.shell.R;
import com.android.wm.shell.back.BackAnimationController$$ExternalSyntheticOutline0;
import com.android.wm.shell.common.DisplayController;
import com.android.wm.shell.common.DisplayLayout;
import com.android.wm.shell.dagger.WMSingleton;
import com.android.wm.shell.sysui.ShellInit;
import com.oplus.pip.util.LogUtil;
import java.io.PrintWriter;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
@WMSingleton
/* loaded from: classes2.dex */
public class PipDisplayLayoutState {
    private static final String TAG = "PipDisplayLayoutState";
    private final Context mContext;
    private final DisplayController mDisplayController;
    private int mDisplayId;
    private boolean mEnableNavigationBarsInsets;
    private Context mUiContext;
    private Point mScreenEdgeInsets = null;
    private Insets mNavigationBarsInsets = Insets.NONE;
    private final List<DisplayIdListener> mDisplayIdListeners = new ArrayList();
    private DisplayLayout mDisplayLayout = new DisplayLayout();

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface DisplayIdListener {
        default void onDisplayIdChanged(Context context) {
        }
    }

    public PipDisplayLayoutState(Context context, DisplayController displayController, ShellInit shellInit) {
        this.mContext = context;
        this.mUiContext = context;
        this.mDisplayController = displayController;
        PipDisplayLayoutState$$ExternalSyntheticLambda0 pipDisplayLayoutState$$ExternalSyntheticLambda0 = new PipDisplayLayoutState$$ExternalSyntheticLambda0();
        pipDisplayLayoutState$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        shellInit.addInitCallback(pipDisplayLayoutState$$ExternalSyntheticLambda0, this);
    }

    private void reloadResources() throws Resources.NotFoundException {
        Resources resources = this.mUiContext.getResources();
        String string = resources.getString(R.string.config_defaultPictureInPictureScreenEdgeInsets);
        this.mScreenEdgeInsets = (!string.isEmpty() ? Size.parseSize(string) : null) == null ? new Point() : new Point(PipUtils.dpToPx(r1.getWidth(), resources.getDisplayMetrics()), PipUtils.dpToPx(r1.getHeight(), resources.getDisplayMetrics()));
    }

    private void updateUiContext() throws Resources.NotFoundException {
        Context displayContext = this.mDisplayController.getDisplayContext(this.mDisplayId);
        if (displayContext == null) {
            return;
        }
        this.mUiContext = displayContext;
        reloadResources();
        Iterator<DisplayIdListener> it = this.mDisplayIdListeners.iterator();
        while (it.hasNext()) {
            it.next().onDisplayIdChanged(this.mUiContext);
        }
    }

    public void addDisplayIdListener(DisplayIdListener displayIdListener) {
        if (this.mDisplayIdListeners.contains(displayIdListener)) {
            return;
        }
        this.mDisplayIdListeners.add(displayIdListener);
    }

    public Rect adjustDestinationBoundsForRotate(Rect rect, int i) {
        int i2;
        Rect rect2 = new Rect(rect);
        int iHeight = this.mDisplayLayout.height() - rect.bottom;
        if (i == 0 && (i2 = this.mNavigationBarsInsets.bottom) > 0 && iHeight < i2) {
            rect2.bottom -= i2;
            rect2.top -= i2;
            LogUtil.logD(TAG, "adjustDestinationBoundsForRotate rect=" + rect + " outRect=" + rect2);
        }
        return rect2;
    }

    public void dump(PrintWriter printWriter, String str) {
        String strM = Bundler$$ExternalSyntheticOutline0.m(str, "  ");
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        sbM.append(TAG);
        printWriter.println(sbM.toString());
        StringBuilder sb = new StringBuilder();
        sb.append(strM);
        sb.append("mDisplayId=");
        StringBuilder sbM2 = PipBoundsAlgorithm$$ExternalSyntheticOutline0.m(sb, this.mDisplayId, printWriter, strM, "getDisplayBounds=");
        sbM2.append(getDisplayBounds());
        printWriter.println(sbM2.toString());
        printWriter.println(strM + "getDisplayLayout#densityDpi=" + getDisplayLayout().densityDpi());
        printWriter.println(strM + "mScreenEdgeInsets=" + this.mScreenEdgeInsets);
        StringBuilder sb2 = new StringBuilder();
        sb2.append(strM);
        sb2.append("mEnableNavigationBarsInsets=");
        StringBuilder sbM3 = BackAnimationController$$ExternalSyntheticOutline0.m(sb2, this.mEnableNavigationBarsInsets, printWriter, strM, "mNavigationBarsInsets=");
        sbM3.append(this.mNavigationBarsInsets);
        printWriter.println(sbM3.toString());
    }

    public Context getCurrentUiContext() {
        return this.mUiContext;
    }

    public Rect getDisplayBounds() {
        return new Rect(0, 0, this.mDisplayLayout.width(), this.mDisplayLayout.height());
    }

    public int getDisplayId() {
        return this.mDisplayId;
    }

    public DisplayLayout getDisplayLayout() {
        return new DisplayLayout(this.mDisplayLayout);
    }

    public Rect getInsetBounds(DisplayLayout displayLayout) {
        Rect rect = new Rect();
        Rect rectStableInsets = displayLayout.stableInsets();
        Point screenEdgeInsets = getScreenEdgeInsets();
        Insets insets = this.mEnableNavigationBarsInsets ? this.mNavigationBarsInsets : Insets.NONE;
        rect.set(Math.max(rectStableInsets.left, insets.left) + screenEdgeInsets.x, Math.max(rectStableInsets.top, insets.top) + screenEdgeInsets.y, (displayLayout.width() - Math.max(rectStableInsets.right, insets.right)) - screenEdgeInsets.x, (displayLayout.height() - Math.max(rectStableInsets.bottom, insets.bottom)) - screenEdgeInsets.y);
        return rect;
    }

    public int getRotation() {
        return this.mDisplayLayout.rotation();
    }

    public Point getScreenEdgeInsets() {
        return this.mScreenEdgeInsets;
    }

    public void onConfigurationChanged() {
        reloadResources();
    }

    public void onInit() throws Resources.NotFoundException {
        reloadResources();
    }

    public void rotateTo(int i) {
        int rotation = getRotation();
        this.mDisplayLayout.rotateTo(this.mUiContext.getResources(), i);
        int iDeltaRotation = RotationUtils.deltaRotation(rotation, i);
        if (iDeltaRotation != 0) {
            this.mNavigationBarsInsets = RotationUtils.rotateInsets(this.mNavigationBarsInsets, iDeltaRotation);
        }
    }

    public void setDisplayId(int i) {
        if (this.mDisplayId == i) {
            return;
        }
        this.mDisplayId = i;
        updateUiContext();
    }

    public void setDisplayLayout(DisplayLayout displayLayout) {
        this.mDisplayLayout.set(displayLayout);
    }

    public void setEnableNavigationBarsInsets(boolean z) {
        this.mEnableNavigationBarsInsets = z;
    }

    public void setNavigationBarsInsets(Insets insets) {
        this.mNavigationBarsInsets = insets;
    }

    public Rect getInsetBounds() {
        return getInsetBounds(getDisplayLayout());
    }
}
