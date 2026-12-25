package com.android.systemui.statusbar.notification;

import android.util.FloatProperty;
import android.util.Property;
import android.view.View;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PhysicsProperty {
    public final boolean avoidDoubleOvershoot;
    private final FloatProperty<View> offsetProperty;
    private final Property<View, Float> property;
    public final int tag;

    public PhysicsProperty(int i, Property<View, Float> property, boolean z) {
        this.tag = i;
        this.property = property;
        this.avoidDoubleOvershoot = z;
        final String name = property.getName();
        this.offsetProperty = new FloatProperty(name) { // from class: com.android.systemui.statusbar.notification.PhysicsProperty$offsetProperty$1
            @Override // android.util.Property
            public final Float get(Object obj) {
                return this.this$0.getProperty().get((View) obj);
            }

            @Override // android.util.FloatProperty
            public final void setValue(Object obj, float f) {
                View view = (View) obj;
                Object tag = view.getTag(this.this$0.getTag());
                PropertyData propertyData = tag instanceof PropertyData ? (PropertyData) tag : null;
                if (propertyData == null) {
                    return;
                }
                propertyData.setOffset(f);
                this.this$0.getProperty().set(view, Float.valueOf(propertyData.getFinalValue() + f));
            }
        };
    }

    public final Property<View, Float> component2() {
        return this.property;
    }

    public final PhysicsProperty copy(int i, Property<View, Float> property, boolean z) {
        return new PhysicsProperty(i, property, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PhysicsProperty)) {
            return false;
        }
        PhysicsProperty physicsProperty = (PhysicsProperty) obj;
        return this.tag == physicsProperty.tag && Intrinsics.areEqual(this.property, physicsProperty.property) && this.avoidDoubleOvershoot == physicsProperty.avoidDoubleOvershoot;
    }

    public final boolean getAvoidDoubleOvershoot() {
        return this.avoidDoubleOvershoot;
    }

    public final FloatProperty<View> getOffsetProperty() {
        return this.offsetProperty;
    }

    public final Property<View, Float> getProperty() {
        return this.property;
    }

    public final int getTag() {
        return this.tag;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.avoidDoubleOvershoot) + ((this.property.hashCode() + (Integer.hashCode(this.tag) * 31)) * 31);
    }

    public final void setFinalValue(View view, float f) {
        PropertyData propertyDataObtainPropertyData = PhysicsPropertyAnimatorKt.obtainPropertyData(view, this);
        propertyDataObtainPropertyData.setFinalValue(f);
        if (Intrinsics.areEqual(propertyDataObtainPropertyData.getOffset() + propertyDataObtainPropertyData.getFinalValue(), this.property.get(view))) {
            return;
        }
        this.property.set(view, Float.valueOf(propertyDataObtainPropertyData.getOffset() + propertyDataObtainPropertyData.getFinalValue()));
    }

    public String toString() {
        Property<View, Float> property = this.property;
        StringBuilder sb = new StringBuilder("PhysicsProperty(tag=");
        sb.append(this.tag);
        sb.append(", property=");
        sb.append(property);
        sb.append(", avoidDoubleOvershoot=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, this.avoidDoubleOvershoot);
    }

    public PhysicsProperty(int i, Property<View, Float> property) {
        this(i, property, true);
    }
}
