package com.android.settingslib.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.CompoundButton;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.TwoStatePreference;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class MainSwitchPreference extends TwoStatePreference implements CompoundButton.OnCheckedChangeListener {
    public final List mSwitchChangeListeners;

    public MainSwitchPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.mSwitchChangeListeners = new ArrayList();
        setLayoutResource(SettingsThemeHelper.isExpressiveTheme(context) ? R.layout.settingslib_expressive_main_switch_layout : R.layout.settingslib_main_switch_layout);
    }

    @Override // androidx.preference.Preference
    public final void onBindViewHolder(PreferenceViewHolder preferenceViewHolder) {
        super.onBindViewHolder(preferenceViewHolder);
        preferenceViewHolder.setDividerAllowedAbove(false);
        preferenceViewHolder.setDividerAllowedBelow(false);
        MainSwitchBar mainSwitchBar = (MainSwitchBar) preferenceViewHolder.itemView.requireViewById(R.id.settingslib_main_switch_bar);
        mainSwitchBar.setTitle(getTitle());
        mainSwitchBar.setSummary(getSummary());
        mainSwitchBar.setIconSpaceReserved(this.mIconSpaceReserved);
        mainSwitchBar.setFocusable(false);
        MainSwitchPreference$$ExternalSyntheticLambda0 mainSwitchPreference$$ExternalSyntheticLambda0 = new MainSwitchPreference$$ExternalSyntheticLambda0();
        mainSwitchPreference$$ExternalSyntheticLambda0.f$0 = this;
        mainSwitchPreference$$ExternalSyntheticLambda0.f$1 = mainSwitchBar;
        VarHandle.storeStoreFence();
        mainSwitchBar.setOnClickListener(mainSwitchPreference$$ExternalSyntheticLambda0);
        mainSwitchBar.mSwitchChangeListeners.clear();
        mainSwitchBar.setChecked(this.mChecked);
        if (!mainSwitchBar.mSwitchChangeListeners.contains(this)) {
            mainSwitchBar.mSwitchChangeListeners.add(this);
        }
        if (this.mVisible) {
            mainSwitchBar.setVisibility(0);
            mainSwitchBar.mSwitch.setOnCheckedChangeListener(mainSwitchBar);
        } else if (mainSwitchBar.getVisibility() == 0) {
            mainSwitchBar.setVisibility(8);
            mainSwitchBar.mSwitch.setOnCheckedChangeListener(null);
        }
    }

    @Override // android.widget.CompoundButton.OnCheckedChangeListener
    public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
        Iterator it = this.mSwitchChangeListeners.iterator();
        while (it.hasNext()) {
            ((CompoundButton.OnCheckedChangeListener) it.next()).onCheckedChanged(compoundButton, z);
        }
    }

    public MainSwitchPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public MainSwitchPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public MainSwitchPreference(Context context) {
        this(context, null);
    }
}
