package com.oplus.particlesystemcore;

import android.content.Context;
import android.content.res.AssetManager;
import android.util.Log;
import android.view.Surface;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public abstract class VFXPTSRender {
    private static final long NANOSECONDSPERMICROSECOND = 1000000;
    protected static final long NANOSECONDSPERSECOND = 1000000000;
    public static final String PTSEngineVERSION = "[PTSEngine-0.1.14]";
    public static final int SURFACE_VIEW_TYPE = 1;
    protected static final String TAG = "VFXPTSRenderer";
    public static final int TEXTURE_VIEW_TYPE = 0;
    protected static long mDrawDelayInMicroSecond = 0;
    protected static long mDrawIntervalInMicroSecond = 12;
    protected float mDensity;
    protected float mDensityScale;
    protected int mIdOfCPUBind;
    protected int mSceneDefine;
    protected String mStorageFilePath;
    protected int mUiFirstOSVersion;
    protected long mVulkanNativeSceneHandle;
    protected long mPreLastVsyncTickInMicroSeconds = 0;
    protected long mLastVsyncTickInMicroSeconds = 0;
    protected boolean mIsSurfaceView = false;

    public VFXPTSRender(Context context, int i) {
        this.mSceneDefine = i;
        float f = context.getResources().getDisplayMetrics().density;
        this.mDensity = f;
        this.mDensityScale = f / 3.0f;
        this.mStorageFilePath = context.getFilesDir().getPath();
    }

    private native void nativeBindCPU(int i);

    private static native void nativeOnSurfaceChanged(int i, int i2, long j);

    private static native void nativePointerDown(int i, float f, float f2, long j);

    private static native void nativeSetAssetManager(AssetManager assetManager);

    private static native void nativeSetFileDirectoryPath(String str);

    private static native void nativeTouchesBegin(int i, float f, float f2, long j);

    private static native void nativeTouchesCancel(int[] iArr, float[] fArr, float[] fArr2, long j);

    private static native void nativeTouchesEnd(int i, float f, float f2, long j);

    private static native void nativeTouchesMove(int[] iArr, float[] fArr, float[] fArr2, long j);

    public abstract long createScene(Surface surface, int i);

    public void destroyRender() {
        onDestroy();
    }

    public abstract void drawFrame(float f);

    public float getDensityScale() {
        return this.mDensityScale;
    }

    public int getIdOfCPUBind() {
        return this.mIdOfCPUBind;
    }

    public long getNativeSceneHandle() {
        return this.mVulkanNativeSceneHandle;
    }

    public int getUiFirstOSVersion() {
        return this.mUiFirstOSVersion;
    }

    public void handleActionCancel(int[] iArr, float[] fArr, float[] fArr2) {
        nativeTouchesCancel(iArr, fArr, fArr2, this.mVulkanNativeSceneHandle);
    }

    public void handleActionDown(int i, float f, float f2) {
        nativeTouchesBegin(i, f, f2, this.mVulkanNativeSceneHandle);
    }

    public void handleActionMove(int[] iArr, float[] fArr, float[] fArr2) {
        nativeTouchesMove(iArr, fArr, fArr2, this.mVulkanNativeSceneHandle);
    }

    public void handleActionPointerDown(int i, float f, float f2) {
        nativePointerDown(i, f, f2, this.mVulkanNativeSceneHandle);
    }

    public void handleActionUp(int i, float f, float f2) {
        nativeTouchesEnd(i, f, f2, this.mVulkanNativeSceneHandle);
    }

    public abstract void onDestroy();

    public void onDrawFrame() {
        long j = this.mLastVsyncTickInMicroSeconds;
        long j2 = j - this.mPreLastVsyncTickInMicroSeconds;
        if (j2 < mDrawIntervalInMicroSecond) {
            return;
        }
        this.mPreLastVsyncTickInMicroSeconds = j;
        drawFrame(j2);
    }

    public void onSurfaceChanged(int i, int i2) {
        Log.d(TAG, MutableVectorKt$$ExternalSyntheticOutline0.m("-------onSurfaceChanged W/H:", i, i2, "/", "----"));
        nativeOnSurfaceChanged(i, i2, this.mVulkanNativeSceneHandle);
    }

    public void onSurfaceCreated(Surface surface, AssetManager assetManager) {
        Log.d(TAG, "-----nativeInit-----");
        int i = this.mIdOfCPUBind;
        if (i > 0) {
            nativeBindCPU(i);
        }
        nativeSetAssetManager(assetManager);
        nativeSetFileDirectoryPath(this.mStorageFilePath);
        this.mVulkanNativeSceneHandle = createScene(surface, this.mSceneDefine);
        Log.d(TAG, "-----nativeInit finish-----");
    }

    public void setDelayInMicroSecond(long j) {
        mDrawDelayInMicroSecond = j;
    }

    public void setDensityScale(float f) {
        this.mDensityScale = (this.mDensity / 3.0f) * f;
    }

    public void setFrameInterval(long j) {
        mDrawIntervalInMicroSecond = j;
    }

    public void setIdOfCPUBind(int i) {
        this.mIdOfCPUBind = i;
    }

    public void setUiFirstOSVersion(int i) {
        this.mUiFirstOSVersion = i;
    }

    public void setViewType(int i) {
        if (i != 1) {
            this.mIsSurfaceView = false;
        } else {
            this.mIsSurfaceView = true;
        }
    }

    public void vsyncTickUpdate() {
        this.mLastVsyncTickInMicroSeconds = System.currentTimeMillis();
    }
}
