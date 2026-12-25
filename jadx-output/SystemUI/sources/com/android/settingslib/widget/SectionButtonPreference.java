package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.preference.Preference;
import androidx.preference.PreferenceViewHolder;
import com.android.systemui.R;
import com.google.android.material.button.MaterialButton;
import java.lang.invoke.VarHandle;
import kotlin.jvm.functions.Function1;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SectionButtonPreference extends Preference {
    private MaterialButton button;
    private Function1 clickListener;

    public static void $r8$lambda$GqiyvBEtn1yGOTamR99JYoDhLs0(SectionButtonPreference sectionButtonPreference, View view) {
        Function1 function1 = sectionButtonPreference.clickListener;
        if (function1 != null) {
            view.getClass();
            function1.invoke(view);
        }
    }

    public SectionButtonPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        setPersistent(false);
        setOrder(Integer.MAX_VALUE);
        setLayoutResource(R.layout.settingslib_section_button);
    }

    private final void setClickListener(Function1 function1) {
        this.clickListener = function1;
        notifyChanged();
    }

    @Override // androidx.preference.Preference
    public void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        preferenceViewHolder.itemView.setClickable(false);
        preferenceViewHolder.itemView.setFocusable(false);
        View viewFindViewById = preferenceViewHolder.findViewById(R.id.settingslib_section_button);
        MaterialButton materialButton = viewFindViewById instanceof MaterialButton ? (MaterialButton) viewFindViewById : null;
        this.button = materialButton;
        if (materialButton != null) {
            materialButton.setText(getTitle());
            materialButton.setFocusable(this.mSelectable);
            materialButton.setClickable(this.mSelectable);
            SectionButtonPreference$$ExternalSyntheticLambda0 sectionButtonPreference$$ExternalSyntheticLambda0 = new SectionButtonPreference$$ExternalSyntheticLambda0();
            sectionButtonPreference$$ExternalSyntheticLambda0.f$0 = this;
            VarHandle.storeStoreFence();
            materialButton.setOnClickListener(sectionButtonPreference$$ExternalSyntheticLambda0);
        }
        MaterialButton materialButton2 = this.button;
        if (materialButton2 != null) {
            materialButton2.setEnabled(isEnabled());
        }
        MaterialButton materialButton3 = this.button;
        if (materialButton3 != null) {
            materialButton3.setIcon(getIcon());
        }
    }

    public final void setOnClickListener(Function1 function1) {
        setClickListener(function1);
    }

    public SectionButtonPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 12, 0);
    }

    public SectionButtonPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 8, 0);
    }

    public /* synthetic */ SectionButtonPreference(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i, 0);
    }

    public SectionButtonPreference(Context context) {
        this(context, null, 0, 14, 0);
    }
}
