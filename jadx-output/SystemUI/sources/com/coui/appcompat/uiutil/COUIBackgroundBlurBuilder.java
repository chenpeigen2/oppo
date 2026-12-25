package com.coui.appcompat.uiutil;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.android.systemui.R;
import com.coui.appcompat.COUIMaterialStateManager;
import com.coui.appcompat.OnMaterialStateChangeListener;
import com.coui.appcompat.darkmode.COUIDarkModeUtil;
import com.coui.appcompat.log.COUILog;
import com.coui.appcompat.roundcorner.RoundCornerUtil;
import com.coui.appcompat.version.COUIVersionUtil;
import com.oplus.graphics.OplusBlurParam;
import com.oplus.view.ViewRootManager;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public class COUIBackgroundBlurBuilder implements OnMaterialStateChangeListener {
    public Drawable mBackgroundBlurDrawable;
    public int mBlurRadius;
    public OnBlurryStateChangeListener mBlurryStateChangeListener;
    public final Context mContext;
    public float mCornerRadiusBottomLeft;
    public float mCornerRadiusBottomRight;
    public float mCornerRadiusTopLeft;
    public float mCornerRadiusTopRight;
    public final boolean mIsDarkMode;
    public Drawable mOriginalBackground;
    public View mRootView;
    public float mSmoothWeight;
    public View mTargetView;
    public boolean mUseBackgroundBlur;
    public ViewRootManager mViewRootManager;
    public float[] mBlendColorLight = null;
    public float[] mBlendColorDark = null;
    public float[] mMixColorLight = null;
    public float[] mMixColorDark = null;
    public boolean mMaterialBlurState = false;
    public boolean mMaterialStateListenerRegistered = false;
    public int mMode = -1;
    public boolean mIsBlurryState = false;
    public boolean mAlwayBlur = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnBlurryStateChangeListener {
        void onBlurryStateChanged(boolean z);
    }

    public COUIBackgroundBlurBuilder(Context context) {
        this.mContext = context;
        this.mIsDarkMode = COUIDarkModeUtil.isCOUIDarkThemeOrNightMode(context);
    }

    private int getEffectiveBlurRadius() {
        if (shouldEnableBlur()) {
            return this.mBlurRadius;
        }
        return 0;
    }

    private void setBlurEnable(String str) {
        if (this.mViewRootManager == null || this.mTargetView == null) {
            COUILog.w("BackgroundBlurBuilder", "setBlurEnable skipped: mViewRootManager or mTargetView is null, tag:" + str);
            return;
        }
        boolean zShouldEnableBlur = shouldEnableBlur();
        if (zShouldEnableBlur && this.mBackgroundBlurDrawable != null) {
            Drawable background = this.mTargetView.getBackground();
            Drawable drawable = this.mBackgroundBlurDrawable;
            if (background != drawable) {
                drawable.setAlpha((int) (this.mTargetView.getAlpha() * 255.0f));
                this.mTargetView.setBackground(this.mBackgroundBlurDrawable);
            }
        }
        this.mViewRootManager.setBlurRadius(getEffectiveBlurRadius());
        if (!zShouldEnableBlur) {
            this.mTargetView.setBackground(this.mOriginalBackground);
        }
        this.mTargetView.invalidate();
        COUILog.i("BackgroundBlurBuilder", "setBlurEnable mLastBlurState = " + this.mMaterialBlurState + ",tag:" + str);
    }

    public final void applyBlurBackground() {
        if (this.mUseBackgroundBlur) {
            COUILog.i("BackgroundBlurBuilder", "applyBlurBackground");
            if (!this.mMaterialStateListenerRegistered) {
                COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
                cOUIMaterialStateManager.registerMaterialStateObserver(this.mContext, 16);
                cOUIMaterialStateManager.addOnMaterialStateChangedListener(this);
                this.mMaterialStateListenerRegistered = true;
            }
            if (this.mTargetView == null) {
                Path$$ExternalSyntheticBUOutline0.m$1("Must setTargetView before applyBlurBackground");
                return;
            }
            if (this.mViewRootManager == null) {
                if (this.mRootView != null) {
                    this.mViewRootManager = new ViewRootManager(this.mRootView);
                } else {
                    this.mViewRootManager = new ViewRootManager(this.mTargetView);
                }
            }
            Drawable backgroundBlurDrawable = this.mViewRootManager.getBackgroundBlurDrawable();
            if (backgroundBlurDrawable != null) {
                this.mBackgroundBlurDrawable = backgroundBlurDrawable;
                if (this.mTargetView.getBackground() != backgroundBlurDrawable) {
                    this.mOriginalBackground = this.mTargetView.getBackground();
                }
                backgroundBlurDrawable.setAlpha((int) (this.mTargetView.getAlpha() * 255.0f));
                if (shouldEnableBlur()) {
                    this.mTargetView.setBackground(backgroundBlurDrawable);
                }
            }
            if (this.mViewRootManager != null) {
                this.mViewRootManager.setBlurParams(createBlurParams());
                this.mViewRootManager.setBlurRadius(getEffectiveBlurRadius());
                refreshCornerRadius();
            }
            setBlurEnable("ApplyBlurBackground");
            updateBlurryState();
        }
    }

    public final OplusBlurParam createBlurParams() {
        float[] fArr;
        float[] fArr2;
        OplusBlurParam oplusBlurParam = new OplusBlurParam();
        oplusBlurParam.setBlurType(2);
        if (this.mMode == -1) {
            this.mMode = this.mIsDarkMode ? 2 : 3;
        }
        if (this.mIsDarkMode) {
            fArr = this.mBlendColorDark;
            fArr2 = this.mMixColorDark;
        } else {
            fArr = this.mBlendColorLight;
            fArr2 = this.mMixColorLight;
        }
        oplusBlurParam.setMaterialParams(this.mMode, fArr, fArr2);
        if (RoundCornerUtil.isSupportRoundCornerWhenBlur()) {
            oplusBlurParam.setSmoothCornerWeight(this.mSmoothWeight);
            COUILog.i("BackgroundBlurBuilder", "Current version supports roundCorner when using blur");
            if (COUIVersionUtil.checkOPlusViewSubSDK(38, 41)) {
                oplusBlurParam.setSmoothCornerType(1);
            }
        }
        return oplusBlurParam;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final CharSequence onDump() {
        return "BackgroundBlurBuilder: blurEnabled=" + this.mMaterialBlurState;
    }

    @Override // com.coui.appcompat.OnMaterialStateChangeListener
    public final void onMaterialStateChange(int i, boolean z) {
        if (i != 16 || this.mMaterialBlurState == z) {
            return;
        }
        this.mMaterialBlurState = z;
        setBlurEnable("MaterialStateManager");
        updateBlurryState();
    }

    public final void refreshBlurParams() {
        if (!this.mUseBackgroundBlur || this.mViewRootManager == null) {
            return;
        }
        this.mViewRootManager.setBlurParams(createBlurParams());
        this.mViewRootManager.setBlurRadius(getEffectiveBlurRadius());
        refreshCornerRadius();
        View view = this.mTargetView;
        if (view != null) {
            view.invalidate();
        }
    }

    public final void refreshCornerRadius() {
        ViewRootManager viewRootManager = this.mViewRootManager;
        if (viewRootManager != null) {
            viewRootManager.setCornerRadius(this.mCornerRadiusTopLeft, this.mCornerRadiusTopRight, this.mCornerRadiusBottomLeft, this.mCornerRadiusBottomRight);
        }
    }

    public final void release() {
        if (this.mMaterialStateListenerRegistered) {
            COUIMaterialStateManager.INSTANCE.removeOnMaterialStateChangedListener(this);
            this.mMaterialStateListenerRegistered = false;
        }
        View view = this.mTargetView;
        if (view != null && this.mBackgroundBlurDrawable != null && view.getBackground() == this.mBackgroundBlurDrawable) {
            this.mTargetView.setBackground(this.mOriginalBackground);
        }
        this.mViewRootManager = null;
        this.mBackgroundBlurDrawable = null;
        this.mOriginalBackground = null;
        COUILog.i("BackgroundBlurBuilder", "release");
    }

    public COUIBackgroundBlurBuilder setAlwayBlur(boolean z) {
        this.mAlwayBlur = z;
        return this;
    }

    public void setBlendColorDark(float[] fArr) {
        this.mBlendColorDark = fArr;
    }

    public void setBlendColorLight(float[] fArr) {
        this.mBlendColorLight = fArr;
    }

    public COUIBackgroundBlurBuilder setBlurRadius(int i) {
        this.mBlurRadius = i;
        return this;
    }

    @Deprecated
    public void setColorNoBlur(int i) {
    }

    public COUIBackgroundBlurBuilder setCornerRadius(float f) {
        this.mCornerRadiusTopLeft = f;
        this.mCornerRadiusTopRight = f;
        this.mCornerRadiusBottomLeft = f;
        this.mCornerRadiusBottomRight = f;
        return this;
    }

    @Deprecated
    public void setDetachBlurDrawableWhenDisabled(boolean z) {
    }

    @Deprecated
    public void setManageColorViaOverlay(boolean z) {
    }

    public void setMixColorDark(float[] fArr) {
        this.mMixColorDark = fArr;
    }

    public void setMixColorLight(float[] fArr) {
        this.mMixColorLight = fArr;
    }

    public void setMode(int i) {
        this.mMode = i;
    }

    public void setOnBlurryStateChangeListener(OnBlurryStateChangeListener onBlurryStateChangeListener) {
        this.mBlurryStateChangeListener = onBlurryStateChangeListener;
    }

    public void setOriginDrawable(Drawable drawable) {
        this.mOriginalBackground = drawable;
        setBlurEnable("setOriginDrawable");
    }

    public COUIBackgroundBlurBuilder setRootView(View view) {
        this.mRootView = view;
        return this;
    }

    public COUIBackgroundBlurBuilder setSmoothWeight(float f) {
        this.mSmoothWeight = f;
        return this;
    }

    public COUIBackgroundBlurBuilder setTargetView(View view) {
        this.mTargetView = view;
        return this;
    }

    public final void setUseBackgroundBlur(boolean z, AnimLevel animLevel) {
        boolean z2 = this.mContext.getResources().getBoolean(R.bool.coui_blur_enable);
        COUIMaterialStateManager cOUIMaterialStateManager = COUIMaterialStateManager.INSTANCE;
        boolean zCheckThemeEnable = z2 & cOUIMaterialStateManager.checkThemeEnable(this.mContext);
        if (ShadowUtils.checkOPlusViewElevationSDK() && UIUtil.confirmLevelAnim(animLevel) && zCheckThemeEnable) {
            this.mUseBackgroundBlur = z;
            if (z && !this.mMaterialStateListenerRegistered) {
                cOUIMaterialStateManager.registerMaterialStateObserver(this.mContext, 16);
                cOUIMaterialStateManager.addOnMaterialStateChangedListener(this);
                this.mMaterialStateListenerRegistered = true;
            }
        } else {
            Log.e("BackgroundBlurBuilder", "Machines below V do not support setting blurred backgrounds or current animLevel is too low or is in third party theme");
            this.mUseBackgroundBlur = false;
        }
        updateBlurryState();
    }

    public final boolean shouldEnableBlur() {
        if (this.mUseBackgroundBlur) {
            return this.mAlwayBlur || this.mMaterialBlurState;
        }
        return false;
    }

    public final void updateBlurryState() {
        boolean zShouldEnableBlur = shouldEnableBlur();
        if (this.mIsBlurryState != zShouldEnableBlur) {
            this.mIsBlurryState = zShouldEnableBlur;
            OnBlurryStateChangeListener onBlurryStateChangeListener = this.mBlurryStateChangeListener;
            if (onBlurryStateChangeListener != null) {
                onBlurryStateChangeListener.onBlurryStateChanged(zShouldEnableBlur);
            }
        }
    }
}
