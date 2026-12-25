package com.vfxvulkan.chargingeffects;

import android.content.Context;
import android.graphics.SurfaceTexture;
import android.util.Log;
import com.oplus.particlesystemcore.VFXPTSTextureView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public class VFXPTSChargingTextureView extends VFXPTSTextureView implements IChargingView {
    private static final String TAG = "VFXPTSChargingTextureView";
    private int mChargingType;
    private boolean mIsRunInLoop;
    private VFXPTSChargeRenderer mRender;

    public VFXPTSChargingTextureView(Context context, int i) {
        super(context);
        this.mRender = null;
        chargingInit(context, i);
    }

    private void chargingInit(Context context, int i) {
        Log.d(TAG, "chargingInit Format:" + i + VFXPTSChargeRenderer.mChargingVersion);
        this.mPTSThreadName = "ChargingRenderT";
        this.mChargingType = 0;
        this.mIsRunInLoop = false;
        VFXPTSChargeRenderer vFXPTSChargeRenderer = new VFXPTSChargeRenderer(context, i);
        this.mRender = vFXPTSChargeRenderer;
        setVFXRenderer(vFXPTSChargeRenderer);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$runExitAnimation$0() {
        Log.d(TAG, "---exitAnimation start ----");
        this.mRender.exitAnimation();
    }

    private void onExitAnimationFinished() {
        ChargingEngine.onExitAnimationFinished();
    }

    @Override // com.vfxvulkan.chargingeffects.IChargingView
    public VFXPTSChargeRenderer getRender() {
        return this.mRender;
    }

    @Override // com.oplus.particlesystemcore.VFXPTSTextureView, android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Log.d(TAG, "surfaceAvailable [ChargingEffects-0.1.14]");
        this.mRender.setChargingTypeAndRunFromLoopFlag(this.mChargingType, this.mIsRunInLoop);
        super.onSurfaceTextureAvailable(surfaceTexture, i, i2);
    }

    @Override // com.oplus.particlesystemcore.VFXPTSTextureView, android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
        Log.d(TAG, "surfaceDestroyed[ChargingEffects-0.1.14]");
        super.onSurfaceTextureDestroyed(surfaceTexture);
        return false;
    }

    @Override // com.vfxvulkan.chargingeffects.IChargingView
    public void runExitAnimation() {
        if (!this.mPTSThreadRunning) {
            Log.d(TAG, "glThread had not start & Do finishRunnable directly");
            onExitAnimationFinished();
            return;
        }
        VFXPTSChargingTextureView$$ExternalSyntheticLambda0 vFXPTSChargingTextureView$$ExternalSyntheticLambda0 = new VFXPTSChargingTextureView$$ExternalSyntheticLambda0();
        vFXPTSChargingTextureView$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        if (queueEvent(vFXPTSChargingTextureView$$ExternalSyntheticLambda0)) {
            Log.d(TAG, "exitAnimation event added");
        } else {
            Log.d(TAG, "glThread is null noNeed do nativeExitAnimation()& Do finishRunnable directly");
            onExitAnimationFinished();
        }
    }

    @Override // com.vfxvulkan.chargingeffects.IChargingView
    public void runInLoopStatus(boolean z) {
        this.mIsRunInLoop = z;
    }

    @Override // com.vfxvulkan.chargingeffects.IChargingView
    public void setChargingType(int i) {
        this.mChargingType = i;
        this.mRender.setChargingType(i);
    }
}
