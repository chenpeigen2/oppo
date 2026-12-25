package com.oplus.systemui.media.output;

import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.indicator.COUIPageIndicator;
import com.coui.appcompat.viewpager.COUIViewPager2;
import com.oplus.systemui.media.output.data.BluetoothWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.FlowCollector;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputShareDevicePage$initScanningJob$1$1$1 implements FlowCollector {
    public /* synthetic */ OplusMediaOutputShareDevicePage this$0;

    @Override // kotlinx.coroutines.flow.FlowCollector
    public final Object emit(Object obj, Continuation continuation) {
        RecyclerView.Adapter adapter;
        OplusMediaOutputShareDevicePage oplusMediaOutputShareDevicePage = this.this$0;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (List) obj) {
            BluetoothWrapper bluetoothWrapper = (BluetoothWrapper) obj2;
            List list = oplusMediaOutputShareDevicePage.deviceList;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((BluetoothWrapper) it.next()).getDevice().getAddress(), bluetoothWrapper.getDevice().getAddress())) {
                        break;
                    }
                }
            }
            arrayList.add(obj2);
        }
        if (!arrayList.isEmpty()) {
            oplusMediaOutputShareDevicePage.deviceList.addAll(arrayList);
            COUIViewPager2 cOUIViewPager2 = oplusMediaOutputShareDevicePage.viewPager;
            if (cOUIViewPager2 != null && (adapter = cOUIViewPager2.getAdapter()) != null) {
                adapter.notifyItemRangeInserted(oplusMediaOutputShareDevicePage.deviceList.size(), arrayList.size());
            }
            COUIPageIndicator cOUIPageIndicator = oplusMediaOutputShareDevicePage.indicator;
            if (cOUIPageIndicator != null) {
                cOUIPageIndicator.setDotsCount(oplusMediaOutputShareDevicePage.deviceList.size());
            }
        }
        return Unit.INSTANCE;
    }
}
