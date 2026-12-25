package androidx.constraintlayout.motion.utils;

import android.util.Log;
import android.view.View;
import androidx.constraintlayout.core.motion.utils.KeyCycleOscillator;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintAttribute;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class ViewOscillator extends KeyCycleOscillator {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class AlphaSet extends ViewOscillator {
        public final /* synthetic */ int $r8$classId;

        public /* synthetic */ AlphaSet(int i) {
            this.$r8$classId = i;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(float f, View view) {
            switch (this.$r8$classId) {
                case 0:
                    view.setAlpha(get(f));
                    break;
                case 1:
                    view.setElevation(get(f));
                    break;
                case 2:
                    view.setRotation(get(f));
                    break;
                case 3:
                    view.setRotationX(get(f));
                    break;
                case 4:
                    view.setRotationY(get(f));
                    break;
                case 5:
                    view.setScaleX(get(f));
                    break;
                case 6:
                    view.setScaleY(get(f));
                    break;
                case 7:
                    view.setTranslationX(get(f));
                    break;
                case 8:
                    view.setTranslationY(get(f));
                    break;
                default:
                    view.setTranslationZ(get(f));
                    break;
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class CustomSet extends ViewOscillator {
        public ConstraintAttribute mCustom;
        public float[] mValue;

        @Override // androidx.constraintlayout.core.motion.utils.KeyCycleOscillator
        public void setCustom(Object obj) {
            this.mCustom = (ConstraintAttribute) obj;
        }

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(float f, View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            float[] fArr = this.mValue;
            fArr[0] = get(f);
            CustomSupport.setInterpolatedValue(this.mCustom, view, fArr);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class PathRotateSet extends ViewOscillator {
        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(float f, View view) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class ProgressSet extends ViewOscillator {
        public boolean mNoMethod;

        @Override // androidx.constraintlayout.motion.utils.ViewOscillator
        public final void setProperty(float f, View view) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            Method method;
            if (view instanceof MotionLayout) {
                ((MotionLayout) view).setProgress(get(f));
                return;
            }
            if (this.mNoMethod) {
                return;
            }
            try {
                method = view.getClass().getMethod("setProgress", Float.TYPE);
            } catch (NoSuchMethodException unused) {
                this.mNoMethod = true;
                method = null;
            }
            if (method != null) {
                try {
                    method.invoke(view, Float.valueOf(get(f)));
                } catch (IllegalAccessException e) {
                    Log.e("ViewOscillator", "unable to setProgress", e);
                } catch (InvocationTargetException e2) {
                    Log.e("ViewOscillator", "unable to setProgress", e2);
                }
            }
        }
    }

    public ViewOscillator() {
        this.mWaveShape = 0;
        this.mWaveString = null;
        this.mVariesBy = 0;
        this.mWavePoints = new ArrayList();
    }

    public static ViewOscillator makeSpline(String str) {
        int i;
        int i2;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10 = 1;
        if (str.startsWith("CUSTOM")) {
            CustomSet customSet = new CustomSet();
            customSet.mValue = new float[1];
            return customSet;
        }
        i = 9;
        i2 = 8;
        i3 = 7;
        i4 = 6;
        i5 = 5;
        i6 = 4;
        i7 = 3;
        i8 = 2;
        i9 = 0;
        switch (str) {
            case "rotationX":
                return new AlphaSet(i7);
            case "rotationY":
                return new AlphaSet(i6);
            case "translationX":
                return new AlphaSet(i3);
            case "translationY":
                return new AlphaSet(i2);
            case "translationZ":
                return new AlphaSet(i);
            case "progress":
                ProgressSet progressSet = new ProgressSet();
                progressSet.mNoMethod = false;
                return progressSet;
            case "scaleX":
                return new AlphaSet(i5);
            case "scaleY":
                return new AlphaSet(i4);
            case "waveVariesBy":
                return new AlphaSet(i9);
            case "rotation":
                return new AlphaSet(i8);
            case "elevation":
                return new AlphaSet(i10);
            case "transitionPathRotate":
                return new PathRotateSet();
            case "alpha":
                return new AlphaSet(i9);
            case "waveOffset":
                return new AlphaSet(i9);
            default:
                return null;
        }
    }

    public abstract void setProperty(float f, View view);
}
