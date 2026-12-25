package com.android.settingslib.widget;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;
import androidx.car.app.model.constraints.ActionsConstraints$$ExternalSyntheticOutline0;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.settingslib.widget.preference.segmentedbutton.R;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.button.MaterialButtonToggleGroup;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SegmentedButtonPreference extends Preference {
    private MaterialButtonToggleGroup.OnButtonCheckedListener buttonCheckedListener;
    private final Map<Integer, Boolean> buttonEnableData;
    private MaterialButtonToggleGroup buttonGroup;
    private List<TextView> buttonLabels;
    private final Map<Integer, Pair<String, SegmentedButtonIcon>> buttonSetupData;
    private final Map<Integer, Boolean> buttonVisibilityData;
    public int checkedIndex;
    private final SegmentedButtonPreference$internalButtonClickListener$1 internalButtonClickListener;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface SegmentedButtonIcon {

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class DrawableIcon implements SegmentedButtonIcon {
            private final Drawable drawable;

            public DrawableIcon(Drawable drawable) {
                this.drawable = drawable;
            }

            public final Drawable component1() {
                return this.drawable;
            }

            public final DrawableIcon copy(Drawable drawable) {
                return new DrawableIcon(drawable);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof DrawableIcon) && Intrinsics.areEqual(this.drawable, ((DrawableIcon) obj).drawable);
            }

            public final Drawable getDrawable() {
                return this.drawable;
            }

            public final int hashCode() {
                return this.drawable.hashCode();
            }

            public String toString() {
                return "DrawableIcon(drawable=" + this.drawable + ")";
            }
        }

        /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
        public final class ResourceIcon implements SegmentedButtonIcon {
            public final int resId;

            public ResourceIcon(int i) {
                this.resId = i;
            }

            public final ResourceIcon copy(int i) {
                return new ResourceIcon(i);
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof ResourceIcon) && this.resId == ((ResourceIcon) obj).resId;
            }

            public final int getResId() {
                return this.resId;
            }

            public final int hashCode() {
                return Integer.hashCode(this.resId);
            }

            public String toString() {
                return ActionsConstraints$$ExternalSyntheticOutline0.m(this.resId, "ResourceIcon(resId=", ")");
            }
        }
    }

    public SegmentedButtonPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.buttonLabels = new ArrayList();
        this.buttonSetupData = new LinkedHashMap();
        this.buttonVisibilityData = new LinkedHashMap();
        this.buttonEnableData = new LinkedHashMap();
        this.checkedIndex = -1;
        SegmentedButtonPreference$internalButtonClickListener$1 segmentedButtonPreference$internalButtonClickListener$1 = new SegmentedButtonPreference$internalButtonClickListener$1();
        segmentedButtonPreference$internalButtonClickListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.internalButtonClickListener = segmentedButtonPreference$internalButtonClickListener$1;
        setLayoutResource(R.layout.settingslib_expressive_preference_segmentedbutton);
    }

    public final int getCheckedIndex() {
        MaterialButtonToggleGroup materialButtonToggleGroup = this.buttonGroup;
        if (materialButtonToggleGroup != null) {
            int checkedButtonId = materialButtonToggleGroup.getCheckedButtonId();
            MaterialButtonToggleGroup materialButtonToggleGroup2 = this.buttonGroup;
            if (materialButtonToggleGroup2 != null) {
                return materialButtonToggleGroup2.indexOfChild(materialButtonToggleGroup2 != null ? materialButtonToggleGroup2.findViewById(checkedButtonId) : null);
            }
        }
        return -1;
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        View childAt;
        View childAt2;
        View childAt3;
        MaterialButton materialButton;
        View childAt4;
        MaterialButtonToggleGroup materialButtonToggleGroup;
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.setDividerAllowedAbove(false);
        this.buttonGroup = (MaterialButtonToggleGroup) preferenceViewHolder.findViewById(R.id.button_group);
        this.buttonLabels.clear();
        this.buttonLabels.add(0, (TextView) preferenceViewHolder.findViewById(R.id.button_1_text));
        this.buttonLabels.add(1, (TextView) preferenceViewHolder.findViewById(R.id.button_2_text));
        this.buttonLabels.add(2, (TextView) preferenceViewHolder.findViewById(R.id.button_3_text));
        this.buttonLabels.add(3, (TextView) preferenceViewHolder.findViewById(R.id.button_4_text));
        if (!this.buttonSetupData.isEmpty() && (materialButtonToggleGroup = this.buttonGroup) != null) {
            materialButtonToggleGroup.setVisibility(0);
        }
        for (Map.Entry<Integer, Pair<String, SegmentedButtonIcon>> entry : this.buttonSetupData.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            Pair<String, SegmentedButtonIcon> value = entry.getValue();
            String first = value.getFirst();
            SegmentedButtonIcon second = value.getSecond();
            if (second instanceof SegmentedButtonIcon.ResourceIcon) {
                MaterialButtonToggleGroup materialButtonToggleGroup2 = this.buttonGroup;
                KeyEvent.Callback childAt5 = materialButtonToggleGroup2 != null ? materialButtonToggleGroup2.getChildAt(iIntValue) : null;
                materialButton = childAt5 instanceof MaterialButton ? (MaterialButton) childAt5 : null;
                if (materialButton != null) {
                    materialButton.setIconResource(((SegmentedButtonIcon.ResourceIcon) second).getResId());
                }
            } else {
                if (!(second instanceof SegmentedButtonIcon.DrawableIcon)) {
                    LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                    return;
                }
                MaterialButtonToggleGroup materialButtonToggleGroup3 = this.buttonGroup;
                KeyEvent.Callback childAt6 = materialButtonToggleGroup3 != null ? materialButtonToggleGroup3.getChildAt(iIntValue) : null;
                materialButton = childAt6 instanceof MaterialButton ? (MaterialButton) childAt6 : null;
                if (materialButton != null) {
                    materialButton.setIcon(((SegmentedButtonIcon.DrawableIcon) second).getDrawable());
                }
            }
            MaterialButtonToggleGroup materialButtonToggleGroup4 = this.buttonGroup;
            if (materialButtonToggleGroup4 != null && (childAt4 = materialButtonToggleGroup4.getChildAt(iIntValue)) != null) {
                childAt4.setContentDescription(first);
            }
            this.buttonLabels.get(iIntValue).setText(first);
        }
        Iterator<Map.Entry<Integer, Boolean>> it = this.buttonVisibilityData.entrySet().iterator();
        while (true) {
            int i = 8;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry<Integer, Boolean> next = it.next();
            int iIntValue2 = next.getKey().intValue();
            boolean zBooleanValue = next.getValue().booleanValue();
            MaterialButtonToggleGroup materialButtonToggleGroup5 = this.buttonGroup;
            if (materialButtonToggleGroup5 != null && (childAt3 = materialButtonToggleGroup5.getChildAt(iIntValue2)) != null) {
                childAt3.setVisibility(!zBooleanValue ? 8 : 0);
            }
            TextView textView = this.buttonLabels.get(iIntValue2);
            if (zBooleanValue) {
                i = 0;
            }
            textView.setVisibility(i);
        }
        for (Map.Entry<Integer, Boolean> entry2 : this.buttonEnableData.entrySet()) {
            int iIntValue3 = entry2.getKey().intValue();
            boolean zBooleanValue2 = entry2.getValue().booleanValue();
            MaterialButtonToggleGroup materialButtonToggleGroup6 = this.buttonGroup;
            if (materialButtonToggleGroup6 != null && (childAt2 = materialButtonToggleGroup6.getChildAt(iIntValue3)) != null) {
                childAt2.setEnabled(zBooleanValue2);
            }
        }
        MaterialButtonToggleGroup materialButtonToggleGroup7 = this.buttonGroup;
        if (materialButtonToggleGroup7 != null) {
            materialButtonToggleGroup7.onButtonCheckedListeners.clear();
            int i2 = this.checkedIndex;
            MaterialButtonToggleGroup materialButtonToggleGroup8 = this.buttonGroup;
            if (materialButtonToggleGroup8 == null || (childAt = materialButtonToggleGroup8.getChildAt(i2)) == null) {
                MaterialButtonToggleGroup materialButtonToggleGroup9 = this.buttonGroup;
                if (materialButtonToggleGroup9 != null) {
                    materialButtonToggleGroup9.updateCheckedIds(new HashSet());
                }
            } else if (childAt.getId() == -1 || childAt.getVisibility() == 8) {
                MaterialButtonToggleGroup materialButtonToggleGroup10 = this.buttonGroup;
                if (materialButtonToggleGroup10 != null) {
                    materialButtonToggleGroup10.updateCheckedIds(new HashSet());
                }
            } else {
                MaterialButtonToggleGroup materialButtonToggleGroup11 = this.buttonGroup;
                if (materialButtonToggleGroup11 != null) {
                    materialButtonToggleGroup11.checkInternal(childAt.getId(), true);
                }
                int size = this.buttonLabels.size();
                for (int i3 = 0; i3 < size; i3++) {
                    List<TextView> list = this.buttonLabels;
                    if (i3 == i2) {
                        list.get(i3).setTypeface(this.buttonLabels.get(i3).getTypeface(), 1);
                    } else {
                        list.get(i3).setTypeface(Typeface.create(this.buttonLabels.get(i3).getTypeface(), 0));
                    }
                }
            }
            materialButtonToggleGroup7.onButtonCheckedListeners.add(this.internalButtonClickListener);
            MaterialButtonToggleGroup.OnButtonCheckedListener onButtonCheckedListener = this.buttonCheckedListener;
            if (onButtonCheckedListener != null) {
                materialButtonToggleGroup7.onButtonCheckedListeners.add(onButtonCheckedListener);
            }
        }
    }

    public final void setCheckedIndex(int i) {
        if (i == this.checkedIndex) {
            return;
        }
        this.checkedIndex = i;
        notifyChanged();
    }

    public final void setOnButtonClickListener(MaterialButtonToggleGroup.OnButtonCheckedListener onButtonCheckedListener) {
        this.buttonCheckedListener = onButtonCheckedListener;
        notifyChanged();
    }

    public final void setUpButton(int i, String str, int i2) {
        this.buttonSetupData.put(Integer.valueOf(i), new Pair<>(str, new SegmentedButtonIcon.ResourceIcon(i2)));
        notifyChanged();
    }

    public final void setUpButton(int i, String str, Drawable drawable) {
        this.buttonSetupData.put(Integer.valueOf(i), new Pair<>(str, new SegmentedButtonIcon.DrawableIcon(drawable)));
        notifyChanged();
    }

    public SegmentedButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public SegmentedButtonPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ SegmentedButtonPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public SegmentedButtonPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
