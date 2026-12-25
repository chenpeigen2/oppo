package com.android.wm.shell.hierarchy.experimental.testsplit;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;
import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class DividerView extends FrameLayout implements View.OnTouchListener {
    public static final int DIVIDER_SIZE_DP = 30;
    public static final int TYPE_HORIZONTAL = 1;
    public static final int TYPE_VERTICAL = 0;
    private View mDividerBar;
    private int mDividerType;
    boolean mIsLeftRight;
    private int mLastTouchPos;
    private SplitWindowManager mSplitWindowManager;

    public DividerView(Context context, SplitWindowManager splitWindowManager, int i) {
        super(context);
        this.mIsLeftRight = true;
        this.mSplitWindowManager = splitWindowManager;
        this.mDividerType = i;
        View view = new View(context);
        this.mDividerBar = view;
        view.setBackgroundColor(-16777216);
        int i2 = (int) (context.getResources().getDisplayMetrics().density * 30.0f);
        boolean z = this.mIsLeftRight;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(z ? i2 : -1, z ? -1 : i2);
        layoutParams.gravity = 17;
        addView(this.mDividerBar, layoutParams);
        setOnTouchListener(this);
    }

    public int getDividerType() {
        return this.mDividerType;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        int rawX = (int) (this.mIsLeftRight ? motionEvent.getRawX() : motionEvent.getRawY());
        int action = motionEvent.getAction();
        if (action == 0) {
            this.mLastTouchPos = rawX;
            if (this.mSplitWindowManager != null) {
                Fragment$5$$ExternalSyntheticOutline0.m(this.mDividerType, "DividerView", new StringBuilder("ACTION_DOWN type="));
            }
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                int i = rawX - this.mLastTouchPos;
                this.mLastTouchPos = rawX;
                SplitWindowManager splitWindowManager = this.mSplitWindowManager;
                if (splitWindowManager != null) {
                    splitWindowManager.onDrag(i, false);
                }
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        SplitWindowManager splitWindowManager2 = this.mSplitWindowManager;
        if (splitWindowManager2 != null) {
            splitWindowManager2.onDrag(0, true);
        }
        return true;
    }

    public void setIsLeftRight(boolean z) {
        if (this.mIsLeftRight == z) {
            return;
        }
        BluetoothUtils$$ExternalSyntheticOutline0.m("setIsLeftRight: ", "DividerView", z);
        this.mIsLeftRight = z;
        int i = (int) (getContext().getResources().getDisplayMetrics().density * 30.0f);
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) this.mDividerBar.getLayoutParams();
        if (layoutParams != null) {
            boolean z2 = this.mIsLeftRight;
            layoutParams.width = z2 ? i : -1;
            if (z2) {
                i = -1;
            }
            layoutParams.height = i;
            layoutParams.gravity = 17;
            this.mDividerBar.setLayoutParams(layoutParams);
        }
    }
}
