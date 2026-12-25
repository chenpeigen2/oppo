package com.android.wm.shell.hierarchy.experimental.testsplit;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Binder;
import android.util.Log;
import android.view.IWindow;
import android.view.SurfaceControl;
import android.view.SurfaceControlViewHost;
import android.view.WindowManager;
import android.view.WindowlessWindowManager;
import android.window.InputTransferToken;
import androidx.exifinterface.media.ExifInterface$$ExternalSyntheticOutline1;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final class SplitWindowManager extends WindowlessWindowManager {
    static final int DISMISS_END = 2;
    static final int DISMISS_NONE = 0;
    static final int DISMISS_START = 1;
    private static final String TAG = "SplitWindowManager";
    private Context mContext;
    private float mDividerPosition;
    private DividerView mDividerView;
    private DividerDragListener mDragListener;
    private SurfaceControl mLeash;
    private final ParentContainerCallbacks mParentContainerCallbacks;
    private SplitMode mSplitMode;
    private SurfaceControlViewHost mViewHost;
    private final String mWindowName;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface DividerDragListener {
        void onDividerDragging(int i, int i2, boolean z);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ParentContainerCallbacks {
        void attachToParentSurface(SurfaceControl.Builder builder);
    }

    public SplitWindowManager(String str, Context context, Configuration configuration, ParentContainerCallbacks parentContainerCallbacks) {
        super(configuration, (SurfaceControl) null, (InputTransferToken) null);
        this.mContext = context.createConfigurationContext(configuration);
        this.mParentContainerCallbacks = parentContainerCallbacks;
        this.mWindowName = str;
    }

    public static List<Integer> getIndicesToDismiss(int i, int i2, boolean z, int i3) {
        ArrayList arrayList = new ArrayList();
        if (i != 0) {
            if (i2 == 2) {
                if (i == 1) {
                    arrayList.add(0);
                    return arrayList;
                }
                arrayList.add(1);
                return arrayList;
            }
            if (i2 == 3) {
                if (z) {
                    if (i3 != 0) {
                        if (i == 1) {
                            arrayList.add(0);
                            return arrayList;
                        }
                        arrayList.add(1);
                        return arrayList;
                    }
                    if (i != 1) {
                        arrayList.add(2);
                        return arrayList;
                    }
                    arrayList.add(0);
                    arrayList.add(1);
                    return arrayList;
                }
                if (i3 == 1) {
                    if (i != 1) {
                        arrayList.add(2);
                        return arrayList;
                    }
                    arrayList.add(0);
                    arrayList.add(1);
                    return arrayList;
                }
                if (i == 1) {
                    arrayList.add(0);
                    return arrayList;
                }
                arrayList.add(1);
            }
        }
        return arrayList;
    }

    public static void splitOneHorizontal(Rect rect, int i, RectF[] rectFArr) {
        rectFArr[0].set(rect.left, rect.top, rect.right, r2 + i);
        rectFArr[1].set(rect.left, rect.top + i, rect.right, rect.bottom);
    }

    public static void splitOneVertical(Rect rect, int i, RectF[] rectFArr) {
        rectFArr[0].set(rect.left, rect.top, r1 + i, rect.bottom);
        rectFArr[1].set(rect.left + i, rect.top, rect.right, rect.bottom);
    }

    public static void splitTwoHorizontalOneVertical(Rect rect, int i, int i2, RectF[] rectFArr) {
        rectFArr[0].set(rect.left, rect.top, r1 + i2, r3 + i);
        rectFArr[1].set(rect.left + i2, rect.top, rect.right, r1 + i);
        rectFArr[2].set(rect.left, rect.top + i, rect.right, rect.bottom);
    }

    public static void splitTwoVerticalOneHorizontal(Rect rect, int i, int i2, RectF[] rectFArr) {
        rectFArr[0].set(rect.left, rect.top, r1 + i2, r3 + i);
        rectFArr[1].set(rect.left, rect.top + i, r1 + i2, rect.bottom);
        rectFArr[2].set(rect.left + i2, rect.top, rect.right, rect.bottom);
    }

    public void clampPosition(float f, float f2) {
        if (this.mDividerPosition < f) {
            this.mDividerPosition = f;
        }
        if (this.mDividerPosition > f2) {
            this.mDividerPosition = f2;
        }
    }

    public void ensureVisible(Rect rect, int i, boolean z, boolean z2) {
        DividerView dividerView = this.mDividerView;
        if (!z2) {
            if (dividerView != null) {
                ExifInterface$$ExternalSyntheticOutline1.m(new StringBuilder("ensureVisible: hiding divider "), this.mWindowName, TAG);
            }
            release();
            return;
        }
        if (dividerView != null) {
            dividerView.setIsLeftRight(z);
            return;
        }
        Log.d(TAG, "ensureVisible: showing divider " + this.mWindowName + " bounds=" + rect);
        int i2 = (int) (this.mContext.getResources().getDisplayMetrics().density * 30.0f);
        Rect rect2 = new Rect(rect);
        if (i == 0) {
            int iCenterX = rect.centerX();
            int i3 = i2 / 2;
            rect2.left = iCenterX - i3;
            rect2.right = iCenterX + i3;
        } else {
            int iCenterY = rect.centerY();
            int i4 = i2 / 2;
            rect2.top = iCenterY - i4;
            rect2.bottom = iCenterY + i4;
        }
        init(rect2, i);
        this.mDividerView.setIsLeftRight(z);
    }

    public int getDismissDirection(Rect rect, int i, float f) {
        float f2 = f * 50.0f;
        if (i == 0) {
            float fWidth = rect.width();
            float f3 = this.mDividerPosition;
            if (f3 < f2) {
                return 1;
            }
            return f3 > fWidth - f2 ? 2 : 0;
        }
        float fHeight = rect.height();
        float f4 = this.mDividerPosition;
        if (f4 < f2) {
            return 1;
        }
        return f4 > fHeight - f2 ? 2 : 0;
    }

    public float getDividerPosition() {
        return this.mDividerPosition;
    }

    public SurfaceControl getParentSurface(IWindow iWindow, WindowManager.LayoutParams layoutParams) {
        SurfaceControl.Builder callsite = new SurfaceControl.Builder().setContainerLayer().setName(TAG).setHidden(false).setCallsite("SplitWindowManager#attachToParentSurface");
        this.mParentContainerCallbacks.attachToParentSurface(callsite);
        SurfaceControl surfaceControlBuild = callsite.build();
        this.mLeash = surfaceControlBuild;
        return surfaceControlBuild;
    }

    public void init(Rect rect, int i) {
        if (this.mDividerView != null || this.mViewHost != null) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Try to inflate divider view again without release first");
            return;
        }
        Context context = this.mContext;
        this.mViewHost = new SurfaceControlViewHost(context, context.getDisplay(), this, "SplitWindowManager");
        this.mDividerView = new DividerView(this.mContext, this, i);
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(rect.width(), rect.height(), 2034, 262184, -3);
        layoutParams.token = new Binder();
        layoutParams.setTitle(this.mWindowName);
        layoutParams.privateFlags |= 536870976;
        layoutParams.accessibilityTitle = "Split-Divider";
        this.mViewHost.setView(this.mDividerView, layoutParams);
        if (i == 0) {
            this.mDividerPosition = rect.centerX();
        } else {
            this.mDividerPosition = rect.centerY();
        }
    }

    public void onDrag(int i, boolean z) {
        this.mDividerPosition += i;
        DividerDragListener dividerDragListener = this.mDragListener;
        if (dividerDragListener != null) {
            dividerDragListener.onDividerDragging(this.mDividerView.getDividerType(), i, z);
        }
    }

    public void release() {
        if (this.mDividerView != null) {
            this.mDividerView = null;
        }
        SurfaceControlViewHost surfaceControlViewHost = this.mViewHost;
        if (surfaceControlViewHost != null) {
            surfaceControlViewHost.release();
            this.mViewHost = null;
        }
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl != null && surfaceControl.isValid()) {
            new SurfaceControl.Transaction().remove(this.mLeash).apply();
        }
        this.mLeash = null;
    }

    public void setConfiguration(Configuration configuration) {
        super.setConfiguration(configuration);
        this.mContext = this.mContext.createConfigurationContext(configuration);
    }

    public void setDividerPosition(float f) {
        this.mDividerPosition = f;
    }

    public void setDragListener(DividerDragListener dividerDragListener) {
        this.mDragListener = dividerDragListener;
    }

    public void updateDividerSurface(SurfaceControl.Transaction transaction, Rect rect) {
        float f;
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        int i = (int) (this.mContext.getResources().getDisplayMetrics().density * 30.0f);
        DividerView dividerView = this.mDividerView;
        float f2 = 0.0f;
        if (dividerView == null || dividerView.getDividerType() != 0) {
            f = this.mDividerPosition - (i / 2.0f);
        } else {
            f2 = this.mDividerPosition - (i / 2.0f);
            f = 0.0f;
        }
        updateSurface(transaction, f2, f, rect);
    }

    public void updateLayout(boolean z, Rect rect) {
        DividerView dividerView = this.mDividerView;
        if (dividerView != null) {
            dividerView.setIsLeftRight(z);
        }
        SurfaceControl.Transaction transaction = new SurfaceControl.Transaction();
        updateDividerSurface(transaction, rect);
        transaction.apply();
    }

    public void updateSurface(SurfaceControl.Transaction transaction, float f, float f2, Rect rect) {
        SurfaceControl surfaceControl = this.mLeash;
        if (surfaceControl == null || !surfaceControl.isValid()) {
            return;
        }
        transaction.setPosition(this.mLeash, f, f2);
        transaction.setCrop(this.mLeash, rect);
    }
}
