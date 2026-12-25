package androidx.dynamicanimation.animation;

import android.animation.ValueAnimator;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.dynamicanimation.animation.AnimationHandler;
import com.coe.expr.Expressions$28$$ExternalSyntheticBUOutline0;
import com.oplus.flexibletask.animation.SurfaceAnimValueHolder;
import com.oplus.systemui.plugins.qs.customize.view.animation.drag.animator.MultiAnimViewDelegate;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.WeakHashMap;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class DynamicAnimation {
    public static final AnonymousClass1 ALPHA;
    public static final AnonymousClass1 ROTATION;
    public static final AnonymousClass1 ROTATION_X;
    public static final AnonymousClass1 ROTATION_Y;
    public static final AnonymousClass1 SCALE_X;
    public static final AnonymousClass1 SCALE_Y;
    public static final AnonymousClass1 SCROLL_X;
    public static final AnonymousClass1 SCROLL_Y;
    public static final AnonymousClass1 TRANSLATION_X;
    public static final AnonymousClass1 TRANSLATION_Y;
    public static final AnonymousClass1 TRANSLATION_Z;
    public static final AnonymousClass1 X;
    public static final AnonymousClass1 Y;
    public AnimationHandler mAnimationHandler;
    public final ArrayList mEndListeners;
    public long mLastFrameTime;
    public float mMaxValue;
    public float mMinValue;
    public float mMinVisibleChange;
    public final FloatPropertyCompat mProperty;
    public boolean mRunning;
    public boolean mStartValueIsSet;
    public final Object mTarget;
    public final ArrayList mUpdateListeners;
    public float mValue;
    public float mVelocity;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public final class MassState {
        public float mValue;
        public float mVelocity;
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnAnimationEndListener {
        void onAnimationEnd(DynamicAnimation dynamicAnimation, boolean z, float f, float f2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public interface OnAnimationUpdateListener {
        void onAnimationUpdate(DynamicAnimation dynamicAnimation, float f, float f2);
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes3.dex */
    public abstract class ViewProperty extends FloatPropertyCompat {
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v10, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v11, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v3, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v4, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v5, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v6, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v7, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v8, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    /* JADX WARN: Type inference failed for: r0v9, types: [androidx.dynamicanimation.animation.DynamicAnimation$1] */
    static {
        final int i = 0;
        TRANSLATION_X = new ViewProperty(MultiAnimViewDelegate.PROPERTY_TRANSLATION_X) { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i2 = 5;
        TRANSLATION_Y = new ViewProperty(MultiAnimViewDelegate.PROPERTY_TRANSLATION_Y) { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i2) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i2) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i3 = 6;
        TRANSLATION_Z = new ViewProperty("translationZ") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i3) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i3) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i4 = 7;
        SCALE_X = new ViewProperty(MultiAnimViewDelegate.PROPERTY_SCALE_X) { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i4) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i4) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i5 = 8;
        SCALE_Y = new ViewProperty(MultiAnimViewDelegate.PROPERTY_SCALE_Y) { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i5) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i5) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i6 = 9;
        ROTATION = new ViewProperty("rotation") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i6) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i6) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i7 = 10;
        ROTATION_X = new ViewProperty("rotationX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i7) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i7) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i8 = 11;
        ROTATION_Y = new ViewProperty("rotationY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i8) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i8) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i9 = 12;
        X = new ViewProperty(SurfaceAnimValueHolder.PROPERTY_X) { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i9) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i9) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i10 = 1;
        Y = new ViewProperty(SurfaceAnimValueHolder.PROPERTY_Y) { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i10) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i10) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i11 = 2;
        ALPHA = new ViewProperty("alpha") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i11) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i11) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i12 = 3;
        SCROLL_X = new ViewProperty("scrollX") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i12) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i12) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
        final int i13 = 4;
        SCROLL_Y = new ViewProperty("scrollY") { // from class: androidx.dynamicanimation.animation.DynamicAnimation.1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                switch (i13) {
                    case 0:
                        return ((View) obj).getTranslationX();
                    case 1:
                        return ((View) obj).getY();
                    case 2:
                        return ((View) obj).getAlpha();
                    case 3:
                        return ((View) obj).getScrollX();
                    case 4:
                        return ((View) obj).getScrollY();
                    case 5:
                        return ((View) obj).getTranslationY();
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        return ((View) obj).getTranslationZ();
                    case 7:
                        return ((View) obj).getScaleX();
                    case 8:
                        return ((View) obj).getScaleY();
                    case 9:
                        return ((View) obj).getRotation();
                    case 10:
                        return ((View) obj).getRotationX();
                    case 11:
                        return ((View) obj).getRotationY();
                    default:
                        return ((View) obj).getX();
                }
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                switch (i13) {
                    case 0:
                        ((View) obj).setTranslationX(f);
                        break;
                    case 1:
                        ((View) obj).setY(f);
                        break;
                    case 2:
                        ((View) obj).setAlpha(f);
                        break;
                    case 3:
                        ((View) obj).setScrollX((int) f);
                        break;
                    case 4:
                        ((View) obj).setScrollY((int) f);
                        break;
                    case 5:
                        ((View) obj).setTranslationY(f);
                        break;
                    case 6:
                        WeakHashMap weakHashMap = ViewCompat.sViewPropertyAnimatorMap;
                        ((View) obj).setTranslationZ(f);
                        break;
                    case 7:
                        ((View) obj).setScaleX(f);
                        break;
                    case 8:
                        ((View) obj).setScaleY(f);
                        break;
                    case 9:
                        ((View) obj).setRotation(f);
                        break;
                    case 10:
                        ((View) obj).setRotationX(f);
                        break;
                    case 11:
                        ((View) obj).setRotationY(f);
                        break;
                    default:
                        ((View) obj).setX(f);
                        break;
                }
            }
        };
    }

    public DynamicAnimation(FloatPropertyCompat floatPropertyCompat, Object obj) {
        this.mVelocity = 0.0f;
        this.mValue = Float.MAX_VALUE;
        this.mStartValueIsSet = false;
        this.mRunning = false;
        this.mMaxValue = Float.MAX_VALUE;
        this.mMinValue = -3.4028235E38f;
        this.mLastFrameTime = 0L;
        this.mEndListeners = new ArrayList();
        this.mUpdateListeners = new ArrayList();
        this.mTarget = obj;
        this.mProperty = floatPropertyCompat;
        if (floatPropertyCompat == ROTATION || floatPropertyCompat == ROTATION_X || floatPropertyCompat == ROTATION_Y) {
            this.mMinVisibleChange = 0.1f;
            return;
        }
        if (floatPropertyCompat == ALPHA) {
            this.mMinVisibleChange = 0.00390625f;
        } else if (floatPropertyCompat == SCALE_X || floatPropertyCompat == SCALE_Y) {
            this.mMinVisibleChange = 0.002f;
        } else {
            this.mMinVisibleChange = 1.0f;
        }
    }

    private float getPropertyValue() {
        return this.mProperty.getValue(this.mTarget);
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

    public void cancel() {
        if (!getAnimationHandler().mScheduler.isCurrentThread()) {
            throw new AndroidRuntimeException("Animations may only be canceled from the same thread as the animation handler");
        }
        if (this.mRunning) {
            endAnimationInternal(true);
        }
    }

    public final void endAnimationInternal(boolean z) {
        ArrayList arrayList;
        int i = 0;
        this.mRunning = false;
        AnimationHandler animationHandler = getAnimationHandler();
        animationHandler.mDelayedCallbackStartTime.remove(this);
        int iIndexOf = animationHandler.mAnimationCallbacks.indexOf(this);
        if (iIndexOf >= 0) {
            animationHandler.mAnimationCallbacks.set(iIndexOf, null);
            animationHandler.mListDirty = true;
        }
        this.mLastFrameTime = 0L;
        this.mStartValueIsSet = false;
        while (true) {
            int size = this.mEndListeners.size();
            arrayList = this.mEndListeners;
            if (i >= size) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((OnAnimationEndListener) this.mEndListeners.get(i)).onAnimationEnd(this, z, this.mValue, this.mVelocity);
            }
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            if (arrayList.get(size2) == null) {
                arrayList.remove(size2);
            }
        }
    }

    public AnimationHandler getAnimationHandler() {
        AnimationHandler animationHandler = this.mAnimationHandler;
        return animationHandler != null ? animationHandler : AnimationHandler.getInstance();
    }

    public float getMinimumVisibleChange() {
        return this.mMinVisibleChange;
    }

    public FrameCallbackScheduler getScheduler() {
        AnimationHandler animationHandler = this.mAnimationHandler;
        return animationHandler != null ? animationHandler.getScheduler() : AnimationHandler.getInstance().getScheduler();
    }

    public float getValueThreshold() {
        return this.mMinVisibleChange * 0.75f;
    }

    public DynamicAnimation setMaxValue(float f) {
        this.mMaxValue = f;
        return this;
    }

    public DynamicAnimation setMinValue(float f) {
        this.mMinValue = f;
        return this;
    }

    public DynamicAnimation setMinimumVisibleChange(float f) {
        if (f <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Minimum visible change must be positive.");
            return null;
        }
        this.mMinVisibleChange = f;
        setValueThreshold(f * 0.75f);
        return this;
    }

    public void setPropertyValue(float f) {
        ArrayList arrayList;
        this.mProperty.setValue(this.mTarget, f);
        int i = 0;
        while (true) {
            int size = this.mUpdateListeners.size();
            arrayList = this.mUpdateListeners;
            if (i >= size) {
                break;
            }
            if (arrayList.get(i) != null) {
                ((OnAnimationUpdateListener) this.mUpdateListeners.get(i)).onAnimationUpdate(this, this.mValue, this.mVelocity);
            }
            i++;
        }
        for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
            if (arrayList.get(size2) == null) {
                arrayList.remove(size2);
            }
        }
    }

    public void setScheduler(FrameCallbackScheduler frameCallbackScheduler) {
        AnimationHandler animationHandler = this.mAnimationHandler;
        if (animationHandler == null || animationHandler.getScheduler() != frameCallbackScheduler) {
            if (this.mRunning) {
                throw new AndroidRuntimeException("Animations are still running and the animationhandler should not be set at this timming");
            }
            this.mAnimationHandler = new AnimationHandler(frameCallbackScheduler);
        }
    }

    public DynamicAnimation setStartValue(float f) {
        this.mValue = f;
        this.mStartValueIsSet = true;
        return this;
    }

    public DynamicAnimation setStartVelocity(float f) {
        this.mVelocity = f;
        return this;
    }

    public abstract void setValueThreshold(float f);

    public void start() {
        if (!getAnimationHandler().mScheduler.isCurrentThread()) {
            throw new AndroidRuntimeException("Animations may only be started on the same thread as the animation handler");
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
        AnimationHandler animationHandler = getAnimationHandler();
        if (animationHandler.mAnimationCallbacks.size() == 0) {
            animationHandler.mScheduler.postFrameCallback(animationHandler.mRunnable);
            animationHandler.mDurationScale = ValueAnimator.getDurationScale();
            if (animationHandler.mDurationScaleChangeListener == null) {
                AnimationHandler.FrameCallbackScheduler16 frameCallbackScheduler16 = new AnimationHandler.FrameCallbackScheduler16();
                frameCallbackScheduler16.mLooper = animationHandler;
                VarHandle.storeStoreFence();
                animationHandler.mDurationScaleChangeListener = frameCallbackScheduler16;
            }
            AnimationHandler.FrameCallbackScheduler16 frameCallbackScheduler162 = animationHandler.mDurationScaleChangeListener;
            if (((AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0) frameCallbackScheduler162.mChoreographer) == null) {
                AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0 animationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0 = new AnimationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0();
                animationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0.f$0 = frameCallbackScheduler162;
                VarHandle.storeStoreFence();
                frameCallbackScheduler162.mChoreographer = animationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0;
                ValueAnimator.registerDurationScaleChangeListener(animationHandler$DurationScaleChangeListener33$$ExternalSyntheticLambda0);
            }
        }
        if (animationHandler.mAnimationCallbacks.contains(this)) {
            return;
        }
        animationHandler.mAnimationCallbacks.add(this);
    }

    public abstract boolean updateValueAndVelocity(long j);

    public DynamicAnimation(final FloatValueHolder floatValueHolder) {
        this.mVelocity = 0.0f;
        this.mValue = Float.MAX_VALUE;
        this.mStartValueIsSet = false;
        this.mRunning = false;
        this.mMaxValue = Float.MAX_VALUE;
        this.mMinValue = -3.4028235E38f;
        this.mLastFrameTime = 0L;
        this.mEndListeners = new ArrayList();
        this.mUpdateListeners = new ArrayList();
        this.mTarget = null;
        this.mProperty = new FloatPropertyCompat() { // from class: androidx.dynamicanimation.animation.DynamicAnimation.15
            public final /* synthetic */ DynamicAnimation this$0;

            {
                super("FloatValueHolder");
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return floatValueHolder.getValue();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f) {
                floatValueHolder.setValue(f);
            }
        };
        this.mMinVisibleChange = 1.0f;
    }
}
