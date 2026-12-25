package com.android.systemui.controls.management;

import android.content.ComponentName;
import android.graphics.drawable.Icon;
import androidx.appcompat.app.AppCompatDelegateImpl$$ExternalSyntheticOutline0;
import com.android.systemui.controls.ControlInterface;
import com.android.systemui.controls.controller.ControlInfo;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ControlInfoWrapper extends ElementWrapper implements ControlInterface {
    private final ComponentName component;
    private final ControlInfo controlInfo;
    private Function2 customIconGetter;
    public boolean favorite;

    public ControlInfoWrapper(ComponentName componentName, ControlInfo controlInfo, boolean z) {
        this.component = componentName;
        this.controlInfo = controlInfo;
        this.favorite = z;
        this.customIconGetter = ControlInfoWrapper$customIconGetter$1.INSTANCE;
    }

    public final ComponentName component1() {
        return this.component;
    }

    public final ControlInfo component2() {
        return this.controlInfo;
    }

    public final ControlInfoWrapper copy(ComponentName componentName, ControlInfo controlInfo, boolean z) {
        return new ControlInfoWrapper(componentName, controlInfo, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ControlInfoWrapper)) {
            return false;
        }
        ControlInfoWrapper controlInfoWrapper = (ControlInfoWrapper) obj;
        return Intrinsics.areEqual(this.component, controlInfoWrapper.component) && Intrinsics.areEqual(this.controlInfo, controlInfoWrapper.controlInfo) && this.favorite == controlInfoWrapper.favorite;
    }

    @Override // com.android.systemui.controls.ControlInterface
    public ComponentName getComponent() {
        return this.component;
    }

    @Override // com.android.systemui.controls.ControlInterface
    public String getControlId() {
        return this.controlInfo.getControlId();
    }

    public final ControlInfo getControlInfo() {
        return this.controlInfo;
    }

    @Override // com.android.systemui.controls.ControlInterface
    public Icon getCustomIcon() {
        return (Icon) this.customIconGetter.invoke(getComponent(), getControlId());
    }

    public final Function2 getCustomIconGetter() {
        return this.customIconGetter;
    }

    @Override // com.android.systemui.controls.ControlInterface
    public int getDeviceType() {
        return this.controlInfo.getDeviceType();
    }

    @Override // com.android.systemui.controls.ControlInterface
    public boolean getFavorite() {
        return this.favorite;
    }

    @Override // com.android.systemui.controls.ControlInterface
    public /* bridge */ /* synthetic */ boolean getRemoved() {
        return super.getRemoved();
    }

    @Override // com.android.systemui.controls.ControlInterface
    public CharSequence getSubtitle() {
        return this.controlInfo.getControlSubtitle();
    }

    @Override // com.android.systemui.controls.ControlInterface
    public CharSequence getTitle() {
        return this.controlInfo.getControlTitle();
    }

    public final int hashCode() {
        return Boolean.hashCode(this.favorite) + ((this.controlInfo.hashCode() + (this.component.hashCode() * 31)) * 31);
    }

    public void setFavorite(boolean z) {
        this.favorite = z;
    }

    public String toString() {
        ComponentName componentName = this.component;
        ControlInfo controlInfo = this.controlInfo;
        boolean z = this.favorite;
        StringBuilder sb = new StringBuilder("ControlInfoWrapper(component=");
        sb.append(componentName);
        sb.append(", controlInfo=");
        sb.append(controlInfo);
        sb.append(", favorite=");
        return AppCompatDelegateImpl$$ExternalSyntheticOutline0.m(")", sb, z);
    }

    public ControlInfoWrapper(ComponentName componentName, ControlInfo controlInfo, boolean z, Function2 function2) {
        this(componentName, controlInfo, z);
        this.customIconGetter = function2;
    }
}
