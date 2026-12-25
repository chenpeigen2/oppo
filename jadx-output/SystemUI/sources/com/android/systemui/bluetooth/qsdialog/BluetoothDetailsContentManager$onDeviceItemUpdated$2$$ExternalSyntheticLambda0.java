package com.android.systemui.bluetooth.qsdialog;

import android.os.SystemClock;
import android.view.View;
import androidx.core.app.NotificationCompat$Builder$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.systemui.util.time.SystemClockImpl;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class BluetoothDetailsContentManager$onDeviceItemUpdated$2$$ExternalSyntheticLambda0 implements Function0 {
    public /* synthetic */ BluetoothDetailsContentManager f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ boolean f$2;
    public /* synthetic */ int f$3;
    public /* synthetic */ List f$4;
    public /* synthetic */ long f$5;

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        int iNextIndex;
        BluetoothDetailsContentManager bluetoothDetailsContentManager = this.f$0;
        boolean z = this.f$1;
        boolean z2 = this.f$2;
        int i = this.f$3;
        List<DeviceItem> list = this.f$4;
        long j = this.f$5;
        View view = bluetoothDetailsContentManager.seeAllButton;
        if (view == null) {
            view = null;
        }
        view.setVisibility(z ? 0 : 8);
        View view2 = bluetoothDetailsContentManager.pairNewDeviceButton;
        if (view2 == null) {
            view2 = null;
        }
        view2.setVisibility(z2 ? 0 : 8);
        View view3 = bluetoothDetailsContentManager.scrollViewContent;
        if (view3 == null) {
            view3 = null;
        }
        view3.getLayoutParams().height = -2;
        ((SystemClockImpl) bluetoothDetailsContentManager.systemClock).getClass();
        bluetoothDetailsContentManager.lastUiUpdateMs = SystemClock.elapsedRealtime();
        bluetoothDetailsContentManager.lastItemRow = i;
        if (!bluetoothDetailsContentManager.isInDialog) {
            ListIterator<DeviceItem> listIterator = list.listIterator(list.size());
            while (listIterator.hasPrevious()) {
                DeviceItem deviceItemPrevious = listIterator.previous();
                if (deviceItemPrevious.isActive || deviceItemPrevious.getType() == DeviceItemType.CONNECTED_BLUETOOTH_DEVICE) {
                    iNextIndex = listIterator.nextIndex();
                    break;
                }
            }
            iNextIndex = -1;
            bluetoothDetailsContentManager.lastConnectedDeviceIndex = iNextIndex;
            View view4 = bluetoothDetailsContentManager.seeAllButton;
            if (view4 == null) {
                view4 = null;
            }
            view4.setBackground(iNextIndex != list.size() + (-1) ? bluetoothDetailsContentManager.entryBackgroundInactiveEnd : bluetoothDetailsContentManager.entryBackgroundInactive);
            RecyclerView recyclerView = bluetoothDetailsContentManager.deviceListView;
            (recyclerView != null ? recyclerView : null).invalidateItemDecorations();
        }
        bluetoothDetailsContentManager.logger.logDeviceUiUpdate(bluetoothDetailsContentManager.lastUiUpdateMs - j, list);
        Iterator<E> it = bluetoothDetailsContentManager.listeners.iterator();
        if (it.hasNext()) {
            throw NotificationCompat$Builder$$ExternalSyntheticOutline0.m(it);
        }
        return Unit.INSTANCE;
    }
}
