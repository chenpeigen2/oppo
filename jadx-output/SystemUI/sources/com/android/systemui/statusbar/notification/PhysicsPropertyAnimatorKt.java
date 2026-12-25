package com.android.systemui.statusbar.notification;

import android.util.Log;
import android.view.View;
import com.android.internal.dynamicanimation.animation.SpringForce;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class PhysicsPropertyAnimatorKt {
    public static final void limitOvershoot(SpringForce springForce, float f, float f2) {
        if (f2 <= 0.0f) {
            Path$$ExternalSyntheticBUOutline0.m("Failed requirement.");
            return;
        }
        double dAbs = Math.abs(f);
        if (dAbs == 0.0d) {
            return;
        }
        double stiffness = springForce.getStiffness();
        double dampingRatio = springForce.getDampingRatio();
        if (dampingRatio <= 0.0d || dampingRatio >= 1.0d) {
            Log.w(PhysicsPropertyAnimator.Companion.getTAG$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), "limitOvershoot can be applied to under-damped springs only, but is " + dampingRatio);
            return;
        }
        double d = f2;
        if (d >= dAbs) {
            return;
        }
        double dLog = Math.log(dAbs / d);
        double dSqrt = dLog / Math.sqrt(Math.pow(dLog, 2.0d) + Math.pow(3.141592653589793d, 2.0d));
        if (dSqrt < dampingRatio) {
            return;
        }
        if (dSqrt < 1.0d) {
            springForce.setStiffness((float) Math.pow((Math.asin(dSqrt) + 1.5707963267948966d) / (Math.sqrt(1.0d - Math.pow(dSqrt, 2.0d)) * ((Math.asin(dampingRatio) + 1.5707963267948966d) / (Math.sqrt(1.0d - Math.pow(dampingRatio, 2.0d)) * Math.sqrt(stiffness)))), 2.0d));
            springForce.setDampingRatio((float) dSqrt);
            return;
        }
        Log.w(PhysicsPropertyAnimator.Companion.getTAG$vendor__oplus__packages__apps__systemui__android_common__SystemUI_core(), "Unexpected required damping of " + dSqrt + ". (original: " + dampingRatio + ", displacement: " + dAbs + ", maxOvershoot: " + f2 + ")");
    }

    public static final PropertyData obtainPropertyData(View view, PhysicsProperty physicsProperty) {
        Object tag = view.getTag(physicsProperty.getTag());
        PropertyData propertyData = tag instanceof PropertyData ? (PropertyData) tag : null;
        if (propertyData != null) {
            return propertyData;
        }
        PropertyData propertyData2 = new PropertyData(physicsProperty.getProperty().get(view).floatValue(), 0.0f, null, null, null, 0.0f, null);
        view.setTag(physicsProperty.getTag(), propertyData2);
        return propertyData2;
    }
}
