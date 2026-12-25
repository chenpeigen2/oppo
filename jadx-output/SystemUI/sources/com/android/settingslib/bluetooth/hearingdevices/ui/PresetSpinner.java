package com.android.settingslib.bluetooth.hearingdevices.ui;

import android.bluetooth.BluetoothHapPresetInfo;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.widget.AdapterView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import android.widget.TextView;
import com.android.systemui.R;
import com.android.systemui.accessibility.hearingaid.PresetLayout$onChangeListener$1;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresetSpinner extends LinearLayout {
    public static final Companion Companion = new Companion();
    private static final String TAG = "PresetSpinner";
    private OnChangeListener onChangeListener;
    private List<BluetoothHapPresetInfo> presetInfos;
    public int selectedPresetIndex;
    private final HearingDevicesSpinnerAdapter spinnerAdapter;
    private final Spinner spinnerView;
    private final TextView titleView;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.settingslib.bluetooth.hearingdevices.ui.PresetSpinner$1, reason: invalid class name */
    public final class AnonymousClass1 implements AdapterView.OnItemSelectedListener {
        public /* synthetic */ PresetSpinner this$0;

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            BluetoothHapPresetInfo bluetoothHapPresetInfo;
            this.this$0.spinnerAdapter.setSelected(i);
            List list = this.this$0.presetInfos;
            if (list == null || (bluetoothHapPresetInfo = (BluetoothHapPresetInfo) CollectionsKt___CollectionsKt.getOrNull(list, i)) == null) {
                return;
            }
            PresetSpinner presetSpinner = this.this$0;
            if (bluetoothHapPresetInfo.getIndex() == presetSpinner.selectedPresetIndex) {
                Log.d(PresetSpinner.TAG, "onItemSelected: Programmatic change, ignored");
                return;
            }
            presetSpinner.selectedPresetIndex = bluetoothHapPresetInfo.getIndex();
            OnChangeListener onChangeListener = presetSpinner.onChangeListener;
            if (onChangeListener != null) {
                ((PresetLayout$onChangeListener$1) onChangeListener).onValueChange(presetSpinner, bluetoothHapPresetInfo.getIndex());
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public final void onNothingSelected(AdapterView adapterView) {
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnChangeListener {
        void onValueChange(PresetSpinner presetSpinner, int i);
    }

    public PresetSpinner(Context context, AttributeSet attributeSet, int i, int i2, HearingDevicesSpinnerAdapter hearingDevicesSpinnerAdapter) {
        super(context, attributeSet, i, i2);
        this.spinnerAdapter = hearingDevicesSpinnerAdapter;
        LinearLayout.inflate(context, R.layout.hearing_device_preset_spinner, this);
        this.titleView = (TextView) findViewById(R.id.preset_title);
        Spinner spinner = (Spinner) findViewById(R.id.preset_spinner);
        this.spinnerView = spinner;
        spinner.setAdapter((SpinnerAdapter) hearingDevicesSpinnerAdapter);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        spinner.setOnItemSelectedListener(anonymousClass1);
    }

    public final List<BluetoothHapPresetInfo> getList() {
        return this.presetInfos;
    }

    public final CharSequence getTitle() {
        return this.titleView.getText();
    }

    public final int getValue() {
        BluetoothHapPresetInfo bluetoothHapPresetInfo;
        List<BluetoothHapPresetInfo> list = this.presetInfos;
        if (list == null || (bluetoothHapPresetInfo = (BluetoothHapPresetInfo) CollectionsKt___CollectionsKt.getOrNull(list, this.spinnerView.getSelectedItemPosition())) == null) {
            return 0;
        }
        return bluetoothHapPresetInfo.getIndex();
    }

    public final CharSequence getValueName() {
        BluetoothHapPresetInfo bluetoothHapPresetInfo;
        String name;
        List<BluetoothHapPresetInfo> list = this.presetInfos;
        return (list == null || (bluetoothHapPresetInfo = (BluetoothHapPresetInfo) CollectionsKt___CollectionsKt.getOrNull(list, this.spinnerView.getSelectedItemPosition())) == null || (name = bluetoothHapPresetInfo.getName()) == null) ? "" : name;
    }

    @Override // android.view.View
    public final boolean isEnabled() {
        return this.spinnerView.isEnabled();
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        this.spinnerView.setEnabled(z);
        setAlpha(z ? 1.0f : 0.38f);
    }

    public final void setList(List<BluetoothHapPresetInfo> list) {
        this.presetInfos = list;
        this.spinnerAdapter.clear();
        HearingDevicesSpinnerAdapter hearingDevicesSpinnerAdapter = this.spinnerAdapter;
        List<BluetoothHapPresetInfo> list2 = list;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator<T> it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((BluetoothHapPresetInfo) it.next()).getName());
        }
        hearingDevicesSpinnerAdapter.addAll(CollectionsKt___CollectionsKt.toList(arrayList));
    }

    public final void setOnChangeListener(OnChangeListener onChangeListener) {
        this.onChangeListener = onChangeListener;
    }

    public final void setTitle(CharSequence charSequence) {
        this.titleView.setText(charSequence);
        this.titleView.setVisibility(charSequence.length() == 0 ? 8 : 0);
    }

    public final void setValue(int i) {
        List<BluetoothHapPresetInfo> list = this.presetInfos;
        if (list == null) {
            return;
        }
        Iterator<BluetoothHapPresetInfo> it = list.iterator();
        int i2 = 0;
        while (true) {
            if (!it.hasNext()) {
                i2 = -1;
                break;
            } else if (it.next().getIndex() == i) {
                break;
            } else {
                i2++;
            }
        }
        if (i2 < 0) {
            return;
        }
        this.spinnerAdapter.setSelected(i2);
        if (this.spinnerView.getSelectedItemPosition() != i2) {
            this.selectedPresetIndex = i;
            this.spinnerView.setSelection(i2, false);
        }
    }

    public PresetSpinner(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0, 0, 28);
    }

    public PresetSpinner(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0, 24);
    }

    public PresetSpinner(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, attributeSet, i, i2, 16);
    }

    public /* synthetic */ PresetSpinner(Context context, AttributeSet attributeSet, int i, int i2, int i3) {
        this(context, (i3 & 2) != 0 ? null : attributeSet, (i3 & 4) != 0 ? 0 : i, (i3 & 8) != 0 ? 0 : i2, new HearingDevicesSpinnerAdapter(context));
    }

    public PresetSpinner(Context context) {
        this(context, (AttributeSet) null, 0, 0, 30);
    }
}
