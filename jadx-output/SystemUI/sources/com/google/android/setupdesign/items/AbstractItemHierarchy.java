package com.google.android.setupdesign.items;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.compose.foundation.text.input.internal.RecordingInputConnection$$ExternalSyntheticOutline0;
import com.google.android.setupdesign.R$styleable;
import com.google.android.setupdesign.items.ItemHierarchy;
import java.util.ArrayList;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public abstract class AbstractItemHierarchy implements ItemHierarchy {
    public int id;
    public ArrayList observers = new ArrayList();

    public AbstractItemHierarchy(Context context, AttributeSet attributeSet) {
        this.id = -1;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.SudAbstractItem);
        this.id = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // com.google.android.setupdesign.items.ItemHierarchy
    public abstract /* synthetic */ int getCount();

    public int getId() {
        return this.id;
    }

    public int getViewId() {
        return getId();
    }

    public final void notifyChanged() {
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            ((ItemHierarchy.Observer) obj).onChanged$8();
        }
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        if (i < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "notifyItemRangeChanged: Invalid position=", "AbstractItemHierarchy");
            return;
        }
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((ItemHierarchy.Observer) obj).onItemRangeChanged(this, i);
        }
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        if (i < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "notifyItemRangeInserted: Invalid position=", "AbstractItemHierarchy");
            return;
        }
        if (i2 < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i2, "notifyItemRangeInserted: Invalid itemCount=", "AbstractItemHierarchy");
            return;
        }
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((ItemHierarchy.Observer) obj).onItemRangeInserted(this, i, i2);
        }
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        if (i < 0) {
            RecordingInputConnection$$ExternalSyntheticOutline0.m(i, "notifyItemRangeInserted: Invalid position=", "AbstractItemHierarchy");
            return;
        }
        ArrayList arrayList = this.observers;
        int size = arrayList.size();
        int i3 = 0;
        while (i3 < size) {
            Object obj = arrayList.get(i3);
            i3++;
            ((ItemHierarchy.Observer) obj).onItemRangeRemoved(this, i);
        }
    }

    public void setId(int i) {
        this.id = i;
    }
}
