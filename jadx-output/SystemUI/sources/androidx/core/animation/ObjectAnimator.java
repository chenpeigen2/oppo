package androidx.core.animation;

import android.util.Property;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import androidx.core.animation.AnimationHandler;
import androidx.core.animation.PropertyValuesHolder;
import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class ObjectAnimator extends ValueAnimator {
    public boolean mAutoCancel;
    public Property mProperty;
    public String mPropertyName;
    public WeakReference mTarget;

    public static ObjectAnimator ofFloat(Object obj, Property property, float... fArr) {
        ObjectAnimator objectAnimator = new ObjectAnimator();
        objectAnimator.mAutoCancel = false;
        objectAnimator.setTarget(obj);
        objectAnimator.setProperty(property);
        objectAnimator.setFloatValues(fArr);
        return objectAnimator;
    }

    @Override // androidx.core.animation.ValueAnimator
    public final void animateValue(float f) {
        Object target = getTarget();
        if (this.mTarget != null && target == null) {
            cancel();
            return;
        }
        super.animateValue(f);
        int length = this.mValues.length;
        for (int i = 0; i < length; i++) {
            this.mValues[i].setAnimatedValue(target);
        }
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    /* renamed from: clone */
    public final Animator m4623clone() {
        return (ObjectAnimator) super.m4623clone();
    }

    @Override // androidx.core.animation.ValueAnimator
    public String getNameForTrace() {
        String str = this.mAnimTraceName;
        if (str != null) {
            return str;
        }
        return "animator:" + getPropertyName();
    }

    public String getPropertyName() {
        String str = this.mPropertyName;
        if (str != null) {
            return str;
        }
        Property property = this.mProperty;
        if (property != null) {
            return property.getName();
        }
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        String string = null;
        if (propertyValuesHolderArr != null && propertyValuesHolderArr.length > 0) {
            int i = 0;
            while (i < this.mValues.length) {
                StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(i == 0 ? "" : Bundler$$ExternalSyntheticOutline0.m(string, ","));
                sbM.append(this.mValues[i].getPropertyName());
                string = sbM.toString();
                i++;
            }
        }
        return string;
    }

    public Object getTarget() {
        WeakReference weakReference = this.mTarget;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    @Override // androidx.core.animation.ValueAnimator
    public final void initAnimation$1() {
        if (this.mInitialized) {
            return;
        }
        Object target = getTarget();
        if (target != null) {
            int length = this.mValues.length;
            for (int i = 0; i < length; i++) {
                this.mValues[i].setupSetterAndGetter(target);
            }
        }
        super.initAnimation$1();
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public final boolean isInitialized() {
        return this.mInitialized;
    }

    public void setAutoCancel(boolean z) {
        this.mAutoCancel = z;
    }

    @Override // androidx.core.animation.ValueAnimator
    public void setFloatValues(float... fArr) {
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        if (propertyValuesHolderArr != null && propertyValuesHolderArr.length != 0) {
            super.setFloatValues(fArr);
            return;
        }
        Property property = this.mProperty;
        if (property != null) {
            Class[] clsArr = PropertyValuesHolder.FLOAT_VARIANTS;
            PropertyValuesHolder.FloatPropertyValuesHolder floatPropertyValuesHolder = new PropertyValuesHolder.FloatPropertyValuesHolder(property);
            floatPropertyValuesHolder.setFloatValues(fArr);
            setValues(floatPropertyValuesHolder);
            return;
        }
        String str = this.mPropertyName;
        Class[] clsArr2 = PropertyValuesHolder.FLOAT_VARIANTS;
        PropertyValuesHolder.FloatPropertyValuesHolder floatPropertyValuesHolder2 = new PropertyValuesHolder.FloatPropertyValuesHolder(str);
        floatPropertyValuesHolder2.setFloatValues(fArr);
        setValues(floatPropertyValuesHolder2);
    }

    @Override // androidx.core.animation.ValueAnimator
    public void setIntValues(int... iArr) {
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        if (propertyValuesHolderArr != null && propertyValuesHolderArr.length != 0) {
            super.setIntValues(iArr);
            return;
        }
        Property property = this.mProperty;
        if (property == null) {
            String str = this.mPropertyName;
            Class[] clsArr = PropertyValuesHolder.FLOAT_VARIANTS;
            PropertyValuesHolder.IntPropertyValuesHolder intPropertyValuesHolder = new PropertyValuesHolder.IntPropertyValuesHolder(str);
            intPropertyValuesHolder.setIntValues(iArr);
            setValues(intPropertyValuesHolder);
            return;
        }
        Class[] clsArr2 = PropertyValuesHolder.FLOAT_VARIANTS;
        PropertyValuesHolder.IntPropertyValuesHolder intPropertyValuesHolder2 = new PropertyValuesHolder.IntPropertyValuesHolder(property);
        intPropertyValuesHolder2.setIntValues(iArr);
        if (property instanceof IntProperty) {
            intPropertyValuesHolder2.mIntProperty = (IntProperty) intPropertyValuesHolder2.mProperty;
        }
        setValues(intPropertyValuesHolder2);
    }

    @Override // androidx.core.animation.ValueAnimator
    public void setObjectValues(Object... objArr) {
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        if (propertyValuesHolderArr != null && propertyValuesHolderArr.length != 0) {
            super.setObjectValues(objArr);
            return;
        }
        Property property = this.mProperty;
        if (property != null) {
            PropertyValuesHolder propertyValuesHolder = new PropertyValuesHolder(property);
            propertyValuesHolder.setObjectValues(objArr);
            propertyValuesHolder.setEvaluator(null);
            setValues(propertyValuesHolder);
            return;
        }
        PropertyValuesHolder propertyValuesHolder2 = new PropertyValuesHolder(this.mPropertyName);
        propertyValuesHolder2.setObjectValues(objArr);
        propertyValuesHolder2.setEvaluator(null);
        setValues(propertyValuesHolder2);
    }

    public void setProperty(Property property) {
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        if (propertyValuesHolderArr != null) {
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArr[0];
            String propertyName = propertyValuesHolder.getPropertyName();
            propertyValuesHolder.setProperty(property);
            this.mValuesMap.remove(propertyName);
            this.mValuesMap.put(this.mPropertyName, propertyValuesHolder);
        }
        if (this.mProperty != null) {
            this.mPropertyName = property.getName();
        }
        this.mProperty = property;
        this.mInitialized = false;
    }

    public void setPropertyName(String str) {
        PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
        if (propertyValuesHolderArr != null) {
            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArr[0];
            String propertyName = propertyValuesHolder.getPropertyName();
            propertyValuesHolder.setPropertyName(str);
            this.mValuesMap.remove(propertyName);
            this.mValuesMap.put(str, propertyValuesHolder);
        }
        this.mPropertyName = str;
        this.mInitialized = false;
    }

    @Override // androidx.core.animation.Animator
    public void setTarget(Object obj) {
        if (getTarget() != obj) {
            if (this.mStarted) {
                cancel();
            }
            this.mTarget = obj == null ? null : new WeakReference(obj);
            this.mInitialized = false;
        }
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public final void start() {
        AnimationHandler animationHandler = AnimationHandler.getInstance();
        int size = animationHandler.mAnimationCallbacks.size();
        while (true) {
            size--;
            int i = 0;
            if (size < 0) {
                start(false);
                return;
            }
            AnimationHandler.AnimationFrameCallback animationFrameCallback = (AnimationHandler.AnimationFrameCallback) animationHandler.mAnimationCallbacks.get(size);
            if (animationFrameCallback != null && (animationFrameCallback instanceof ObjectAnimator)) {
                ObjectAnimator objectAnimator = (ObjectAnimator) animationFrameCallback;
                if (objectAnimator.mAutoCancel) {
                    PropertyValuesHolder[] values = objectAnimator.getValues();
                    if (objectAnimator.getTarget() == getTarget() && this.mValues.length == values.length) {
                        while (true) {
                            PropertyValuesHolder[] propertyValuesHolderArr = this.mValues;
                            if (i >= propertyValuesHolderArr.length) {
                                ((Animator) animationHandler.mAnimationCallbacks.get(size)).cancel();
                                break;
                            }
                            PropertyValuesHolder propertyValuesHolder = propertyValuesHolderArr[i];
                            PropertyValuesHolder propertyValuesHolder2 = values[i];
                            if (propertyValuesHolder.getPropertyName() == null || !propertyValuesHolder.getPropertyName().equals(propertyValuesHolder2.getPropertyName())) {
                                break;
                            } else {
                                i++;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.core.animation.ValueAnimator
    public final String toString() {
        String string = "ObjectAnimator@" + Integer.toHexString(hashCode()) + ", target " + getTarget();
        if (this.mValues != null) {
            for (int i = 0; i < this.mValues.length; i++) {
                StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(string, "\n    ");
                sbM16m.append(this.mValues[i].toString());
                string = sbM16m.toString();
            }
        }
        return string;
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    public ObjectAnimator setDuration(long j) {
        super.setDuration(j);
        return this;
    }

    @Override // androidx.core.animation.ValueAnimator, androidx.core.animation.Animator
    /* renamed from: clone */
    public final ValueAnimator m4623clone() {
        return (ObjectAnimator) super.m4623clone();
    }

    @Override // androidx.core.animation.ValueAnimator
    /* renamed from: clone, reason: collision with other method in class */
    public final Object mo4629clone() {
        return (ObjectAnimator) super.m4623clone();
    }
}
