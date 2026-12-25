package com.android.systemui.notifications.intelligence.rules.ui.viewmodel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.graphics.vector.PropertyValuesHolder2D$$ExternalSyntheticOutline0;
import com.android.systemui.notifications.intelligence.rules.shared.model.RuleValue;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class FieldDataModel {
    private final RuleValue currentValue;
    private final Function1 iconId;
    public final int itemTextString;
    private final List<Object> items;
    private final Function1 label;
    private final Function0 onClick;

    public FieldDataModel(RuleValue ruleValue, List<Object> list, Function1 function1, Function1 function12, Function0 function0, int i) {
        this.currentValue = ruleValue;
        this.items = list;
        this.iconId = function1;
        this.label = function12;
        this.onClick = function0;
        this.itemTextString = i;
    }

    public final RuleValue component1() {
        return this.currentValue;
    }

    public final List<Object> component2() {
        return this.items;
    }

    public final Function1 component3() {
        return this.iconId;
    }

    public final Function1 component4() {
        return this.label;
    }

    public final Function0 component5() {
        return this.onClick;
    }

    public final FieldDataModel copy(RuleValue ruleValue, List<Object> list, Function1 function1, Function1 function12, Function0 function0, int i) {
        return new FieldDataModel(ruleValue, list, function1, function12, function0, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FieldDataModel)) {
            return false;
        }
        FieldDataModel fieldDataModel = (FieldDataModel) obj;
        return Intrinsics.areEqual(this.currentValue, fieldDataModel.currentValue) && Intrinsics.areEqual(this.items, fieldDataModel.items) && Intrinsics.areEqual(this.iconId, fieldDataModel.iconId) && Intrinsics.areEqual(this.label, fieldDataModel.label) && Intrinsics.areEqual(this.onClick, fieldDataModel.onClick) && this.itemTextString == fieldDataModel.itemTextString;
    }

    public final RuleValue getCurrentValue() {
        return this.currentValue;
    }

    public final Function1 getIconId() {
        return this.iconId;
    }

    public final int getItemTextString() {
        return this.itemTextString;
    }

    public final List<Object> getItems() {
        return this.items;
    }

    public final Function1 getLabel() {
        return this.label;
    }

    public final Function0 getOnClick() {
        return this.onClick;
    }

    public final int hashCode() {
        return Integer.hashCode(this.itemTextString) + ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(PropertyValuesHolder2D$$ExternalSyntheticOutline0.m(this.currentValue.hashCode() * 31, 31, this.items), 31, this.iconId), 31, this.label), 31, this.onClick);
    }

    public String toString() {
        return "FieldDataModel(currentValue=" + this.currentValue + ", items=" + this.items + ", iconId=" + this.iconId + ", label=" + this.label + ", onClick=" + this.onClick + ", itemTextString=" + this.itemTextString + ")";
    }
}
