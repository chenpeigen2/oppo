package com.google.android.material.button;

import java.util.Comparator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public final /* synthetic */ class MaterialButtonGroup$$ExternalSyntheticLambda0 implements Comparator {
    public /* synthetic */ MaterialButtonGroup f$0;

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        MaterialButtonGroup materialButtonGroup = this.f$0;
        MaterialButton materialButton = (MaterialButton) obj;
        MaterialButton materialButton2 = (MaterialButton) obj2;
        Object obj3 = MaterialButtonGroup.OVERFLOW_BUTTON_TAG;
        int iCompareTo = Boolean.valueOf(materialButton.checked).compareTo(Boolean.valueOf(materialButton2.checked));
        if (iCompareTo != 0) {
            return iCompareTo;
        }
        int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
        return iCompareTo2 != 0 ? iCompareTo2 : Integer.compare(materialButtonGroup.indexOfChild(materialButton), materialButtonGroup.indexOfChild(materialButton2));
    }
}
