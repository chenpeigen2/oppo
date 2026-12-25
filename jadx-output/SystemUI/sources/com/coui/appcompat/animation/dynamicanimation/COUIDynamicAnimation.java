package com.coui.appcompat.animation.dynamicanimation;

import android.os.Looper;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.coui.appcompat.animation.COUIAnimatorMonitor;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import com.oplus.wrapper.os.Debug;
import com.oplus.wrapper.os.Trace;
import java.util.ArrayList;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class COUIDynamicAnimation {
    public static final AnonymousClass1 ALPHA;
    public static final AnonymousClass1 ROTATION;
    public static final AnonymousClass1 ROTATION_X;
    public static final AnonymousClass1 ROTATION_Y;
    public static final AnonymousClass1 SCALE_X;
    public static final AnonymousClass1 SCALE_Y;
    public static final AnonymousClass1 TRANSLATION_X;
    public static final AnonymousClass1 TRANSLATION_Y;
    public float mMinVisibleChange;
    public FloatPropertyCompat mProperty;
    public Object mTarget;
    public COUIAnimatorMonitor mAnimatorMonitor = new COUIAnimatorMonitor();
    public ArrayList mLogicallyCompleteListeners = new ArrayList();
    public float mVelocity = 0.0f;
    public float mValue = Float.MAX_VALUE;
    public boolean mStartValueIsSet = false;
    public boolean mEnableNonMainThread = false;
    public COUIAnimationHandler mAnimationHandler = null;
    public boolean mRunning = false;
    public float mMaxValue = Float.MAX_VALUE;
    public float mMinValue = -3.4028235E38f;
    public long mLastFrameTime = 0;
    public ArrayList mEndListeners = new ArrayList();
    public ArrayList mUpdateListeners = new ArrayList();
    public long mElapsedTime = 0;
    public boolean mIsLogicallyEnd = false;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class MassState {
        public float mValue;
        public float mVelocity;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnAnimationEndListener {
        void onAnimationEnd(COUIDynamicAnimation cOUIDynamicAnimation, boolean z, float f, float f2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public interface OnAnimationUpdateListener {
        void onAnimationUpdate(COUIDynamicAnimation cOUIDynamicAnimation, float f, float f2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes7.dex */
    public interface OnLogicallyCompleteListener {
        void onLogicallyComplete(float f, float f2, boolean z);
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation$1] */
    static {
        final int i = 0;
        TRANSLATION_X = new FloatPropertyCompat(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X) { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i2 = 2;
        TRANSLATION_Y = new FloatPropertyCompat(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y) { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i2) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i3 = 3;
        SCALE_X = new FloatPropertyCompat(MultiAnimViewDelegate.PROPERTY_SCALE_X) { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i3) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i3) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i4 = 4;
        SCALE_Y = new FloatPropertyCompat(MultiAnimViewDelegate.PROPERTY_SCALE_Y) { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i4) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i4) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i5 = 5;
        ROTATION = new FloatPropertyCompat("rotation") { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i5) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i5) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i6 = 6;
        ROTATION_X = new FloatPropertyCompat("rotationX") { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i6) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i6) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i7 = 7;
        ROTATION_Y = new FloatPropertyCompat("rotationY") { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i7) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i7) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
        final int i8 = 1;
        ALPHA = new FloatPropertyCompat("alpha") { // from class: com.coui.appcompat.animation.dynamicanimation.COUIDynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i8) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getAlpha();
                    case 2:
                        return ((View) obj).getTranslationY();
                    case 3:
                        return ((View) obj).getScaleX();
                    case 4:
                        return ((View) obj).getScaleY();
                    case 5:
                        return ((View) obj).getRotation();
                    case 6:
                        return ((View) obj).getRotationX();
                    default:
                        return ((View) obj).getRotationY();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i8) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setAlpha(f);
                        break;
                    case 2:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 3:
                        ((View) obj).setScaleX(f);
                        break;
                    case 4:
                        ((View) obj).setScaleY(f);
                        break;
                    case 5:
                        ((View) obj).setRotation(f);
                        break;
                    case 6:
                        ((View) obj).setRotationX(f);
                        break;
                    default:
                        ((View) obj).setRotationY(f);
                        break;
                }
            }
        };
    }

    public COUIDynamicAnimation(FloatPropertyCompat floatPropertyCompat, Object obj) {
        this.mTarget = obj;
        this.mProperty = floatPropertyCompat;
        if (floatPropertyCompat == ROTATION || floatPropertyCompat == ROTATION_X || floatPropertyCompat == ROTATION_Y) {
            this.mMinVisibleChange = 0.1f;
            return;
        }
        if (floatPropertyCompat == ALPHA) {
            this.mMinVisibleChange = 0.00390625f;
        } else if (floatPropertyCompat == SCALE_X || floatPropertyCompat == SCALE_Y) {
            this.mMinVisibleChange = 0.00390625f;
        } else {
            this.mMinVisibleChange = 1.0f;
        }
    }

    private COUIAnimationHandler getAnimationHandler() {
        COUIAnimationHandler cOUIAnimationHandler = this.mAnimationHandler;
        return cOUIAnimationHandler == null ? COUIAnimationHandler.getInstance() : cOUIAnimationHandler;
    }

    private float getPropertyValue() {
        return this.mProperty.getValue(this.mTarget);
    }

    public static void removeNullEntries(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    public final void addEndListener(OnAnimationEndListener onAnimationEndListener) {
        if (this.mEndListeners.contains(onAnimationEndListener)) {
            return;
        }
        this.mEndListeners.add(onAnimationEndListener);
    }

    public final void addUpdateListener(OnAnimationUpdateListener onAnimationUpdateListener) {
        if (this.mRunning) {
            Expressions$28$$ExternalSyntheticBUOutline0.m("Error: Update listeners must be added beforethe animation.");
        } else {
            if (this.mUpdateListeners.contains(onAnimationUpdateListener)) {
                return;
            }
            this.mUpdateListeners.add(onAnimationUpdateListener);
        }
    }

    public final void cancel() {
        if (!this.mEnableNonMainThread && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be canceled on the main thread");
        }
        if (this.mRunning) {
            endAnimationInternal(true);
        }
    }

    public final boolean doAnimationFrame(long j) {
        long j2 = this.mLastFrameTime;
        if (j2 == 0) {
            this.mLastFrameTime = j;
            setPropertyValue(this.mValue);
            return false;
        }
        long j3 = j - j2;
        onAnimate(j3);
        this.mLastFrameTime = j;
        boolean zUpdateValueAndVelocity = updateValueAndVelocity(j3);
        float fMin = Math.min(this.mValue, this.mMaxValue);
        this.mValue = fMin;
        float fMax = Math.max(fMin, this.mMinValue);
        this.mValue = fMax;
        setPropertyValue(fMax);
        this.mAnimatorMonitor.getClass();
        if (isLogicEnd(this.mElapsedTime)) {
            onLogicallyComplete(false);
        }
        if (zUpdateValueAndVelocity) {
            endAnimationInternal(false);
        }
        return zUpdateValueAndVelocity;
    }

    public final void endAnimationInternal(boolean z) {
        int i = 0;
        this.mRunning = false;
        getAnimationHandler().removeCallback(this);
        COUIAnimatorMonitor cOUIAnimatorMonitor = this.mAnimatorMonitor;
        int iHashCode = hashCode();
        cOUIAnimatorMonitor.getClass();
        if (COUIAnimatorMonitor.DEBUG_ANIMTRACE) {
            try {
                Trace.asyncTraceEnd(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
        }
        this.mLastFrameTime = 0L;
        this.mStartValueIsSet = false;
        onLogicallyComplete(z);
        while (true) {
            int size = this.mEndListeners.size();
            ArrayList arrayList = this.mEndListeners;
            if (i >= size) {
                removeNullEntries(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((OnAnimationEndListener) this.mEndListeners.get(i)).onAnimationEnd(this, z, this.mValue, this.mVelocity);
                }
                i++;
            }
        }
    }

    public float getMinimumVisibleChange() {
        return this.mMinVisibleChange;
    }

    public float getTargetPropertyValue() {
        return getPropertyValue();
    }

    public float getValueThreshold() {
        return this.mMinVisibleChange * 0.75f;
    }

    public abstract boolean isLogicEnd(long j);

    public abstract void onAnimate(long j);

    public final void onLogicallyComplete(boolean z) {
        if (this.mIsLogicallyEnd) {
            return;
        }
        int i = 0;
        while (true) {
            int size = this.mLogicallyCompleteListeners.size();
            ArrayList arrayList = this.mLogicallyCompleteListeners;
            if (i >= size) {
                removeNullEntries(arrayList);
                this.mIsLogicallyEnd = true;
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((OnLogicallyCompleteListener) this.mLogicallyCompleteListeners.get(i)).onLogicallyComplete(this.mValue, this.mVelocity, z);
                }
                i++;
            }
        }
    }

    public final void removeEndListener(OnAnimationEndListener onAnimationEndListener) {
        ArrayList arrayList = this.mEndListeners;
        int iIndexOf = arrayList.indexOf(onAnimationEndListener);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public final void removeUpdateListener(OnAnimationUpdateListener onAnimationUpdateListener) {
        ArrayList arrayList = this.mUpdateListeners;
        int iIndexOf = arrayList.indexOf(onAnimationUpdateListener);
        if (iIndexOf >= 0) {
            arrayList.set(iIndexOf, null);
        }
    }

    public void setAnimationHandler(COUIAnimationHandler cOUIAnimationHandler) {
        this.mAnimationHandler = cOUIAnimationHandler;
    }

    public COUIDynamicAnimation setEnableNonMainThread(boolean z) {
        this.mEnableNonMainThread = z;
        return this;
    }

    public COUIDynamicAnimation setMaxValue(float f) {
        this.mMaxValue = f;
        return this;
    }

    public COUIDynamicAnimation setMinValue(float f) {
        this.mMinValue = f;
        return this;
    }

    public COUIDynamicAnimation setMinimumVisibleChange(float f) {
        if (f <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Minimum visible change must be positive.");
            return null;
        }
        this.mMinVisibleChange = f;
        setValueThreshold(f * 0.75f);
        return this;
    }

    public void setPropertyValue(float f) {
        this.mProperty.setValue(this.mTarget, f);
        int i = 0;
        while (true) {
            int size = this.mUpdateListeners.size();
            ArrayList arrayList = this.mUpdateListeners;
            if (i >= size) {
                removeNullEntries(arrayList);
                return;
            } else {
                if (arrayList.get(i) != null) {
                    ((OnAnimationUpdateListener) this.mUpdateListeners.get(i)).onAnimationUpdate(this, this.mValue, this.mVelocity);
                }
                i++;
            }
        }
    }

    public COUIDynamicAnimation setStartValue(float f) {
        this.mValue = f;
        this.mStartValueIsSet = true;
        return this;
    }

    public COUIDynamicAnimation setStartVelocity(float f) {
        this.mVelocity = f;
        return this;
    }

    public abstract void setValueThreshold(float f);

    public void start() {
        if (!this.mEnableNonMainThread && Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        boolean z = this.mRunning;
        if (z || z) {
            return;
        }
        this.mRunning = true;
        if (!this.mStartValueIsSet) {
            this.mValue = getPropertyValue();
        }
        float f = this.mValue;
        if (f > this.mMaxValue || f < this.mMinValue) {
            Path$$ExternalSyntheticBUOutline0.m("Starting value need to be in between min value and max value");
            return;
        }
        getAnimationHandler().addAnimationFrameCallback(this);
        COUIAnimatorMonitor cOUIAnimatorMonitor = this.mAnimatorMonitor;
        int iHashCode = hashCode();
        cOUIAnimatorMonitor.getClass();
        boolean z2 = COUIAnimatorMonitor.DEBUG_ANIMTRACE;
        if (z2) {
            try {
                Trace.asyncTraceBegin(Trace.TRACE_TAG_VIEW, "spring_animator", iHashCode);
            } catch (Error | Exception unused) {
            }
            if (z2) {
                try {
                    long j = Trace.TRACE_TAG_VIEW;
                    Trace.traceBegin(j, "AnimatorStart " + Debug.getCallers(10));
                    Trace.traceEnd(j);
                } catch (Error | Exception unused2) {
                }
            }
        }
        this.mElapsedTime = 0L;
        this.mIsLogicallyEnd = false;
    }

    public abstract boolean updateValueAndVelocity(long j);
}
