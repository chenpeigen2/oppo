package com.vfxvulkan.chargingeffects;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment$5$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class VFXChargingFrameLayout extends FrameLayout implements IChargingEngineControl {
    private static final String TAG = "VFXChargingFrameLayout";
    private int mChargingType;
    private boolean mIsSurfaceView;
    private int mVFXChargingFormat;
    public IChargingView mVFXChargingView;

    public VFXChargingFrameLayout(Context context) {
        super(context);
        this.mVFXChargingView = null;
        initChargingFrameLayout();
    }

    public boolean createVFXChargingView(Context context, int i) {
        if (this.mVFXChargingView != null) {
            Log.i(TAG, "The chargingView already exists and does not need to be created");
            return false;
        }
        this.mVFXChargingFormat = i;
        Fragment$5$$ExternalSyntheticOutline0.m(this.mVFXChargingFormat, TAG, new StringBuilder(" createChargingView ChargingForm:"));
        if (this.mIsSurfaceView) {
            this.mVFXChargingView = new VFXPTSChargingSurfaceView(context, this.mVFXChargingFormat);
        } else {
            this.mVFXChargingView = new VFXPTSChargingTextureView(context, this.mVFXChargingFormat);
        }
        ChargingEngine.addEngineControlListener(this);
        addView((View) this.mVFXChargingView);
        this.mChargingType = 0;
        return true;
    }

    public void enableSurfaceView() {
        this.mIsSurfaceView = true;
    }

    public int getChargingFormat() {
        return this.mVFXChargingFormat;
    }

    public void initChargingFrameLayout() {
        this.mVFXChargingFormat = 12;
        this.mIsSurfaceView = false;
    }

    @Override // com.vfxvulkan.chargingeffects.IChargingEngineControl
    public void onFlashAnimationFinishedCallBack() {
    }

    @Override // com.vfxvulkan.chargingeffects.IChargingEngineControl
    public void onStartToShow() {
    }

    public boolean pause() {
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView != null) {
            iChargingView.pause();
            return true;
        }
        Log.i(TAG, "pause: VFXChargingView is null");
        return false;
    }

    public boolean removeChargingView() {
        if (this.mVFXChargingView == null) {
            Log.i(TAG, "removeChargingView: VFXChargingView is null");
            return false;
        }
        Log.d(TAG, "removeChargingView");
        try {
            removeView((View) this.mVFXChargingView);
            this.mVFXChargingView = null;
            return true;
        } catch (Exception e) {
            Log.e(TAG, "removeChargingViewException: ", e);
            return false;
        }
    }

    public boolean resume() {
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView == null) {
            Log.i(TAG, "resume: VFXChargingView is null");
            return false;
        }
        iChargingView.resume();
        return true;
    }

    public void runInLoopStatus(boolean z) {
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView != null) {
            iChargingView.runInLoopStatus(z);
        } else {
            Log.i(TAG, "runInLoopStatus: VFXChargingView is null");
        }
    }

    public void setBindCoreId(int i) {
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView != null) {
            iChargingView.setBindCoreId(i);
        }
    }

    public void setChargingType(int i) {
        this.mChargingType = i;
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView != null) {
            iChargingView.setChargingType(i);
        } else {
            Log.i(TAG, "setChargingType: VFXChargingView is null");
        }
    }

    public boolean setDensityScale(float f) {
        VFXPTSChargeRenderer render = this.mVFXChargingView.getRender();
        if (render == null) {
            return false;
        }
        render.setDensityScale(f);
        return true;
    }

    public void setFrameInterval(long j) {
        VFXPTSChargeRenderer render;
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView == null || (render = iChargingView.getRender()) == null) {
            Log.i(TAG, "setPTSFrameRate failed");
        } else {
            render.setFrameInterval(j);
        }
    }

    public void setUiFirstFlag(int i) {
        IChargingView iChargingView = this.mVFXChargingView;
        if (iChargingView != null) {
            iChargingView.setUiFirstFlag(i);
        }
    }

    public VFXChargingFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mVFXChargingView = null;
        initChargingFrameLayout();
    }
}
