package com.oplus.flexibletask.animation;

import android.os.SystemProperties;
import android.util.Log;
import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import com.oplus.animation.FloatPropertyCompat;
import com.oplus.flexibletask.utils.FlexibleUtils;
import java.util.HashSet;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class SurfaceAnimValueHolder {
    private static final boolean DEBUG = SystemProperties.getBoolean("persist.sys.assert.panic", false);
    public static final String PROPERTY_ALPHA = "alpha";
    public static final String PROPERTY_CORNER_RADIUS = "cornerRadius";
    public static final String PROPERTY_ROTATION = "rotation";
    public static final String PROPERTY_SCALE = "scale";
    public static final String PROPERTY_SCALE_X = "scale_x";
    public static final String PROPERTY_SCALE_Y = "scale_y";
    public static final String PROPERTY_SHARE = "share";
    public static final String PROPERTY_TRANSLATION = "translation";
    public static final String PROPERTY_WIN_CROP = "winCrop";
    public static final String PROPERTY_WIN_CROP_H = "winCropH";
    public static final String PROPERTY_X = "x";
    public static final String PROPERTY_Y = "y";
    private static final String TAG = "SurfaceAnimValueHolder";
    private final SurfaceProperty mAlphaProperty = new SurfaceProperty("alpha", 1.0f, 1.0f);
    private final SurfaceProperty mScaleProperty = new SurfaceProperty(PROPERTY_SCALE, 1.0f, 1.0f);
    private final SurfaceProperty mScaleXProperty = new SurfaceProperty(PROPERTY_SCALE_X, 1.0f, 1.0f);
    private final SurfaceProperty mScaleYProperty = new SurfaceProperty(PROPERTY_SCALE_Y, 1.0f, 1.0f);
    private final SurfaceProperty mTranslationProperty = new SurfaceProperty(PROPERTY_TRANSLATION, 0.0f, 0.0f);
    private final SurfaceProperty mCropProperty = new SurfaceProperty(PROPERTY_WIN_CROP, 0.0f, 0.0f);
    private final SurfaceProperty mCropHProperty = new SurfaceProperty(PROPERTY_WIN_CROP_H, 0.0f, 0.0f);
    private final SurfaceProperty mXProperty = new SurfaceProperty(PROPERTY_X, 0.0f, 0.0f);
    private final SurfaceProperty mYProperty = new SurfaceProperty(PROPERTY_Y, 0.0f, 0.0f);
    private final SurfaceProperty mShareProperty = new SurfaceProperty(PROPERTY_SHARE, 0.0f, 0.0f);
    private final SurfaceProperty mRotationProperty = new SurfaceProperty("rotation", 0.0f, 0.0f);
    private final SurfaceProperty mCornerRadiusProperty = new SurfaceProperty(PROPERTY_CORNER_RADIUS, 0.0f, 0.0f);
    private final HashSet<SurfaceProperty> mPropertys = new HashSet<>();

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$initialize$0(SurfaceProperty surfaceProperty) {
        surfaceProperty.initialize();
        if (DEBUG) {
            Log.d(TAG, "initialize*** " + surfaceProperty);
        }
    }

    public float getAlpha() {
        return this.mAlphaProperty.mCurVal;
    }

    public float getCornerRadius() {
        return this.mCornerRadiusProperty.mCurVal;
    }

    public float getCrop() {
        return this.mCropProperty.mCurVal;
    }

    public float getCropH() {
        return this.mCropHProperty.mCurVal;
    }

    public float getFinalCornerRadius() {
        return this.mCornerRadiusProperty.mFinalVal;
    }

    public float getFinalCrop() {
        return this.mCropProperty.mFinalVal;
    }

    public float getFinalCropH() {
        return this.mCropHProperty.mFinalVal;
    }

    public float getFinalRotation() {
        return this.mRotationProperty.mFinalVal;
    }

    public float getFinalScale() {
        return this.mScaleProperty.mFinalVal;
    }

    public float getFinalScaleX() {
        return this.mScaleXProperty.mFinalVal;
    }

    public float getFinalScaleY() {
        return this.mScaleYProperty.mFinalVal;
    }

    public float getFinalX() {
        return this.mXProperty.mFinalVal;
    }

    public float getFinalY() {
        return this.mYProperty.mFinalVal;
    }

    public HashSet<SurfaceProperty> getPropertys() {
        return this.mPropertys;
    }

    public float getRotation() {
        return this.mRotationProperty.mCurVal;
    }

    public float getScale() {
        return this.mScaleProperty.mCurVal;
    }

    public float getScaleX() {
        return this.mScaleXProperty.mCurVal;
    }

    public float getScaleY() {
        return this.mScaleYProperty.mCurVal;
    }

    public float getShareProgress() {
        return this.mShareProperty.mCurVal;
    }

    public float getTranslation() {
        return this.mTranslationProperty.mCurVal;
    }

    public float getX() {
        return this.mXProperty.mCurVal;
    }

    public float getY() {
        return this.mYProperty.mCurVal;
    }

    public void initialize() {
        this.mPropertys.forEach(new SurfaceAnimValueHolder$$ExternalSyntheticLambda0());
    }

    public SurfaceAnimValueHolder setAlpha(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mAlphaProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setAlphaMinimumVisibleChange(float f) {
        this.mAlphaProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setAlphaSpringForce(float f, float f2, float f3) {
        this.mAlphaProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setCornerRadius(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mCornerRadiusProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setCornerRadiusMinimumVisibleChange(float f) {
        this.mCornerRadiusProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setCornerRadiusSpringForce(float f, float f2, float f3) {
        this.mCornerRadiusProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setCrop(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mCropProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setCropH(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mCropHProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setCropHSpringForce(float f, float f2, float f3, float f4) {
        this.mCropHProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3).setMinimumVisibleChange(f4);
        return this;
    }

    public SurfaceAnimValueHolder setCropMinimumVisibleChange(float f) {
        this.mCropProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setCropSpringForce(float f, float f2, float f3, float f4) {
        this.mCropProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3).setMinimumVisibleChange(f4);
        return this;
    }

    public SurfaceAnimValueHolder setProgressAsPrimary(boolean z) {
        this.mShareProperty.setPrimaryProperty(z);
        return this;
    }

    public SurfaceAnimValueHolder setRotation(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mRotationProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setRotationMinimumVisibleChange(float f) {
        this.mRotationProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setRotationSpringForce(float f, float f2, float f3) {
        this.mRotationProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setScale(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mScaleProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setScaleMinimumVisibleChange(float f) {
        this.mScaleProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setScaleSpringForce(float f, float f2, float f3) {
        this.mScaleProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setScaleX(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mScaleXProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setScaleXMinimumVisibleChange(float f) {
        this.mScaleXProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setScaleXSpringForce(float f, float f2, float f3) {
        this.mScaleXProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setScaleY(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mScaleYProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setScaleYMinimumVisibleChange(float f) {
        this.mScaleYProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setScaleYSpringForce(float f, float f2, float f3) {
        this.mScaleYProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setShare(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mShareProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setShareMinimumVisibleChange(float f) {
        this.mShareProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setShareSpringForce(float f, float f2, float f3) {
        this.mShareProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setTranslation(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mTranslationProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setTranslationMinimumVisibleChange(float f) {
        this.mTranslationProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setTranslationSpringForce(float f, float f2, float f3, float f4) {
        this.mTranslationProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setX(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mXProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setXAsPrimary(boolean z) {
        this.mXProperty.setPrimaryProperty(z);
        return this;
    }

    public SurfaceAnimValueHolder setXMinimumVisibleChange(float f) {
        this.mXProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setXSpringForce(float f, float f2, float f3) {
        this.mXProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    public SurfaceAnimValueHolder setY(float f, float f2) {
        SurfaceProperty surfaceProperty = this.mYProperty;
        surfaceProperty.mStartVal = f;
        surfaceProperty.mFinalVal = f2;
        this.mPropertys.add(surfaceProperty);
        return this;
    }

    public SurfaceAnimValueHolder setYMinimumVisibleChange(float f) {
        this.mYProperty.setMinimumVisibleChange(f);
        return this;
    }

    public SurfaceAnimValueHolder setYSpringForce(float f, float f2, float f3) {
        this.mYProperty.setDampingRatio(f).setStiffness(f2).setStartVelocity(f3);
        return this;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public class SurfaceProperty extends FloatPropertyCompat<SurfaceAnimValueHolder> {
        float mCurVal;
        float mDampingRatio;
        float mFinalVal;
        private float mMinVisibleChange;
        private final String mName;
        boolean mPrimaryProperty;
        float mStartVal;
        float mStartVelocity;
        float mStiffness;

        public SurfaceProperty(String str, float f, float f2) {
            super(str);
            this.mDampingRatio = FlexibleUtils.BOUNCE_0_TO_DAMPING_RATIO;
            this.mStiffness = FlexibleUtils.RESPONSE_0_4_TO_STIFFNESS;
            this.mStartVelocity = 0.0f;
            this.mName = str;
            this.mStartVal = f;
            this.mFinalVal = f2;
            this.mCurVal = f;
        }

        public float getDampingRatio() {
            return this.mDampingRatio;
        }

        public float getFinalVal() {
            return this.mFinalVal;
        }

        public float getMinimumVisibleChange() {
            return this.mMinVisibleChange;
        }

        public float getStartVal() {
            return this.mStartVal;
        }

        public float getStartVelocity() {
            return this.mStartVelocity;
        }

        public float getStiffness() {
            return this.mStiffness;
        }

        public void initialize() {
            this.mCurVal = this.mStartVal;
        }

        public boolean isPrimaryProperty() {
            return this.mPrimaryProperty;
        }

        public SurfaceProperty setDampingRatio(float f) {
            this.mDampingRatio = f;
            return this;
        }

        public SurfaceProperty setMinimumVisibleChange(float f) {
            this.mMinVisibleChange = f;
            return this;
        }

        public void setPrimaryProperty(boolean z) {
            this.mPrimaryProperty = z;
        }

        public SurfaceProperty setStartVelocity(float f) {
            this.mStartVelocity = f;
            return this;
        }

        public SurfaceProperty setStiffness(float f) {
            this.mStiffness = f;
            return this;
        }

        public String toString() {
            StringBuilder sb = new StringBuilder("SurfaceProperty{mName='");
            sb.append(this.mName);
            sb.append("', mPrimary=");
            sb.append(this.mPrimaryProperty);
            sb.append(", mMinVisibleChange=");
            sb.append(this.mMinVisibleChange);
            sb.append(", mDampingRatio=");
            sb.append(this.mDampingRatio);
            sb.append(", mStiffness=");
            sb.append(this.mStiffness);
            sb.append(", mStartVal=");
            sb.append(this.mStartVal);
            sb.append(", mFinalVal=");
            sb.append(this.mFinalVal);
            sb.append(", mCurVal=");
            return ChangeSize$$ExternalSyntheticOutline0.m(sb, this.mCurVal, '}');
        }

        public void setValue(SurfaceAnimValueHolder surfaceAnimValueHolder, float f) {
            this.mCurVal = f;
        }

        public float getValue(SurfaceAnimValueHolder surfaceAnimValueHolder) {
            return this.mCurVal;
        }
    }
}
