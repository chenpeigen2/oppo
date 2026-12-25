package com.android.systemui.statusbar.notification;

import android.util.Property;
import android.view.View;
import androidx.compose.foundation.shape.DpCornerSize$$ExternalSyntheticOutline0;
import androidx.dynamicanimation.animation.FloatPropertyCompat;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class OplusPhysicsProperty {
    public final float minimumVisibleChange;
    private final FloatPropertyCompat offsetProperty;
    private final Property<View, Float> property;
    public final int tag;

    public OplusPhysicsProperty(int i, Property<View, Float> property, float f) {
        this.tag = i;
        this.property = property;
        this.minimumVisibleChange = f;
        final String name = property.getName();
        this.offsetProperty = new FloatPropertyCompat(name) { // from class: com.android.systemui.statusbar.notification.OplusPhysicsProperty$offsetProperty$1
            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final float getValue(Object obj) {
                return this.this$0.getProperty().get((View) obj).floatValue();
            }

            @Override // androidx.dynamicanimation.animation.FloatPropertyCompat
            public final void setValue(Object obj, float f2) {
                View view = (View) obj;
                OplusPhysicsProperty oplusPhysicsProperty = this.this$0;
                Object tag = view.getTag(oplusPhysicsProperty.getTag());
                OplusPropertyData oplusPropertyData = tag instanceof OplusPropertyData ? (OplusPropertyData) tag : null;
                if (oplusPropertyData == null) {
                    return;
                }
                oplusPropertyData.setOffset(f2);
                oplusPhysicsProperty.getProperty().set(view, Float.valueOf(oplusPropertyData.getFinalValue() + f2));
            }
        };
    }

    public final Property<View, Float> component2() {
        return this.property;
    }

    public final OplusPhysicsProperty copy(int i, Property<View, Float> property, float f) {
        return new OplusPhysicsProperty(i, property, f);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof OplusPhysicsProperty)) {
            return false;
        }
        OplusPhysicsProperty oplusPhysicsProperty = (OplusPhysicsProperty) obj;
        return this.tag == oplusPhysicsProperty.tag && this.minimumVisibleChange == oplusPhysicsProperty.minimumVisibleChange;
    }

    public final float getMinimumVisibleChange() {
        return this.minimumVisibleChange;
    }

    public final FloatPropertyCompat getOffsetProperty() {
        return this.offsetProperty;
    }

    public final Property<View, Float> getProperty() {
        return this.property;
    }

    public final int getTag() {
        return this.tag;
    }

    public final int hashCode() {
        return (Float.hashCode(this.minimumVisibleChange) * 31) + Integer.hashCode(this.tag);
    }

    public final void setFinalValue(View view, float f) {
        OplusPropertyData oplusPropertyDataObtainPropertyData = OplusPhysicsPropertyAnimatorKt.obtainPropertyData(view, this.tag);
        oplusPropertyDataObtainPropertyData.setFinalValue(f);
        if (Intrinsics.areEqual(oplusPropertyDataObtainPropertyData.getOffset() + oplusPropertyDataObtainPropertyData.getFinalValue(), this.property.get(view))) {
            return;
        }
        this.property.set(view, Float.valueOf(oplusPropertyDataObtainPropertyData.getOffset() + oplusPropertyDataObtainPropertyData.getFinalValue()));
    }

    public String toString() {
        Property<View, Float> property = this.property;
        StringBuilder sb = new StringBuilder("OplusPhysicsProperty(tag=");
        sb.append(this.tag);
        sb.append(", property=");
        sb.append(property);
        sb.append(", minimumVisibleChange=");
        return DpCornerSize$$ExternalSyntheticOutline0.m(this.minimumVisibleChange, ")", sb);
    }

    public OplusPhysicsProperty(int i, Property<View, Float> property) {
        this(i, (Property) property, 0);
    }

    public /* synthetic */ OplusPhysicsProperty(int i, Property property, int i2) {
        this(i, (Property<View, Float>) property, 0.1f);
    }
}
