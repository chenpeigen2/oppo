package com.android.settingslib.bluetooth.hearingdevices;

import android.bluetooth.BluetoothHapPresetInfo;
import java.util.Comparator;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PresetController$getPresetInfos$$inlined$sortedBy$1 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return ComparisonsKt__ComparisonsKt.compareValues(Integer.valueOf(((BluetoothHapPresetInfo) obj).getIndex()), Integer.valueOf(((BluetoothHapPresetInfo) obj2).getIndex()));
    }
}
