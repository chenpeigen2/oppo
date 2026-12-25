package com.android.systemui.accessibility.hearingaid;

import android.bluetooth.BluetoothHapPresetInfo;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetSpinner;
import com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi;
import com.android.systemui.R;
import com.google.common.collect.BiMap;
import com.google.common.collect.HashBiMap;
import java.lang.invoke.VarHandle;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class PresetLayout extends LinearLayout implements PresetUi {
    public boolean expanded;
    public int launchSourceId;
    private final PresetSpinner.OnChangeListener onChangeListener;
    private final BiMap sideToControlMap;
    private HearingDevicesUiEventLogger uiEventLogger;
    private PresetUi.PresetUiListener uiListener;

    public PresetLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.sideToControlMap = HashBiMap.create();
        PresetLayout$onChangeListener$1 presetLayout$onChangeListener$1 = new PresetLayout$onChangeListener$1();
        presetLayout$onChangeListener$1.this$0 = this;
        VarHandle.storeStoreFence();
        this.onChangeListener = presetLayout$onChangeListener$1;
    }

    public static final void access$logMetrics(PresetLayout presetLayout, int i) {
        HearingDevicesUiEvent hearingDevicesUiEvent = i == 999 ? HearingDevicesUiEvent.HEARING_DEVICES_PRESET_SELECT : HearingDevicesUiEvent.HEARING_DEVICES_PRESET_SELECT_SEPARATED;
        HearingDevicesUiEventLogger hearingDevicesUiEventLogger = presetLayout.uiEventLogger;
        if (hearingDevicesUiEventLogger != null) {
            hearingDevicesUiEventLogger.log(hearingDevicesUiEvent, presetLayout.launchSourceId);
        }
    }

    public final void createControl(int i) {
        if (this.sideToControlMap.containsKey(Integer.valueOf(i))) {
            return;
        }
        PresetSpinner presetSpinner = new PresetSpinner(getContext(), (AttributeSet) null, 0, 0, 30);
        presetSpinner.setTitle(presetSpinner.getContext().getString(i != 0 ? i != 1 ? R.string.hearing_devices_preset_label : R.string.hearing_devices_preset_label_right : R.string.hearing_devices_preset_label_left));
        presetSpinner.setOnChangeListener(this.onChangeListener);
        this.sideToControlMap.put(Integer.valueOf(i), presetSpinner);
    }

    public final int getControlValue() {
        PresetSpinner presetSpinner = (PresetSpinner) this.sideToControlMap.get(999);
        if (presetSpinner != null) {
            return presetSpinner.getValue();
        }
        return 0;
    }

    public final Map<Integer, PresetSpinner> getControls() {
        return this.sideToControlMap;
    }

    public final void setControlEnabled(int i, boolean z) {
        PresetSpinner presetSpinner = (PresetSpinner) this.sideToControlMap.get(Integer.valueOf(i));
        if (presetSpinner != null) {
            presetSpinner.setEnabled(z);
        }
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi, com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    public /* bridge */ /* synthetic */ void setControlExpandable(boolean z) {
        super.setControlExpandable(z);
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi, com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    public void setControlExpanded(boolean z) {
        if (this.expanded != z) {
            this.expanded = z;
            updateControlLayout();
        }
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi
    public void setControlList(int i, List<BluetoothHapPresetInfo> list) {
        PresetSpinner presetSpinner = (PresetSpinner) this.sideToControlMap.get(Integer.valueOf(i));
        if (presetSpinner != null) {
            presetSpinner.setList(list);
            if (list.isEmpty()) {
                presetSpinner.setEnabled(false);
            }
        }
    }

    public final void setControlValue(int i, int i2) {
        PresetSpinner presetSpinner = (PresetSpinner) this.sideToControlMap.get(Integer.valueOf(i));
        if (presetSpinner == null || presetSpinner.getValue() == i2) {
            return;
        }
        presetSpinner.setValue(i2);
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi
    public void setListener(PresetUi.PresetUiListener presetUiListener) {
        this.uiListener = presetUiListener;
    }

    public final void setUiEventLogger(HearingDevicesUiEventLogger hearingDevicesUiEventLogger, int i) {
        this.uiEventLogger = hearingDevicesUiEventLogger;
        this.launchSourceId = i;
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi, com.android.settingslib.bluetooth.hearingdevices.ui.ExpandableControlUi
    public void setVisible(boolean z) {
        setVisibility(z ? 0 : 8);
    }

    @Override // com.android.settingslib.bluetooth.hearingdevices.ui.PresetUi
    public void setupControls(Set<Integer> set) {
        Iterator<T> it = set.iterator();
        while (it.hasNext()) {
            createControl(((Number) it.next()).intValue());
        }
        createControl(999);
        removeAllViews();
        Iterator<Integer> it2 = ExpandableControlUi.VALID_SIDES.iterator();
        while (it2.hasNext()) {
            PresetSpinner presetSpinner = (PresetSpinner) this.sideToControlMap.get(Integer.valueOf(it2.next().intValue()));
            if (presetSpinner != null) {
                addView(presetSpinner, -1, -2);
            }
        }
        updateControlLayout();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void updateControlLayout() {
        /*
            r6 = this;
            com.google.common.collect.BiMap r0 = r6.sideToControlMap
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r0 = r0.iterator()
        La:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r2 = r1.getKey()
            java.lang.Integer r2 = (java.lang.Integer) r2
            java.lang.Object r1 = r1.getValue()
            com.android.settingslib.bluetooth.hearingdevices.ui.PresetSpinner r1 = (com.android.settingslib.bluetooth.hearingdevices.ui.PresetSpinner) r1
            r3 = 0
            r4 = 8
            if (r2 != 0) goto L28
            goto L36
        L28:
            int r2 = r2.intValue()
            r5 = 999(0x3e7, float:1.4E-42)
            if (r2 != r5) goto L36
            boolean r2 = r6.expanded
            if (r2 == 0) goto L3a
        L34:
            r3 = r4
            goto L3a
        L36:
            boolean r2 = r6.expanded
            if (r2 == 0) goto L34
        L3a:
            r1.setVisibility(r3)
            goto La
        L3e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.accessibility.hearingaid.PresetLayout.updateControlLayout():void");
    }

    public PresetLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 12, null);
    }

    public PresetLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 8, null);
    }

    public /* synthetic */ PresetLayout(Context context, AttributeSet attributeSet, int i, int i2, int i3, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2);
    }

    public PresetLayout(Context context) {
        this(context, null, 0, 0, 14, null);
    }
}
