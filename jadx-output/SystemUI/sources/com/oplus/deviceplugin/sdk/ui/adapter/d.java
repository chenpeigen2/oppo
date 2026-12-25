package com.oplus.deviceplugin.sdk.ui.adapter;

import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.runtime.collection.MutableVectorKt$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.RecyclerView;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.android.systemui.plugins.qs.IHostAbility;
import com.heytap.mydevices.debug.adapter.a;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.entity.PanelState;
import com.oplus.deviceplugin.sdk.ui.view.separatecardview.NoDeviceEntranceCardView;
import com.oplus.deviceplugin.sdk.ui.view.separatecardview.RectangleDeviceCardView;
import com.oplus.deviceplugin.sdk.ui.view.separatecardview.RectangleEntranceCardView;
import com.oplus.deviceplugin.sdk.ui.view.separatecardview.SquareDeviceCardView;
import com.oplus.deviceplugin.sdk.ui.view.separatecardview.SquareEntranceCardView;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class d extends RecyclerView.Adapter {
    public static int h;
    public List a;
    public List b;
    public g c;
    public int d;
    public IHostAbility e;
    public PanelState f;
    public LinkedHashMap g;

    public static final boolean a(d dVar, List list, int i, int i2, List list2, ArrayList arrayList, List list3, List list4) {
        int i3;
        List<Character> list5 = ((a) list2.get(i)).a;
        if ((list5 instanceof Collection) && list5.isEmpty()) {
            i3 = 0;
        } else {
            i3 = 0;
            for (Character ch : list5) {
                ch.getClass();
                if (a(ch) && (i3 = i3 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        if (i3 == 0) {
            return false;
        }
        int iA = a(i, list2);
        int iA2 = a(i2, arrayList);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (int i4 = 0; i4 < i3; i4++) {
            int i5 = iA + i4;
            int i6 = iA2 + i4;
            if (i5 < list.size() && i6 < list4.size()) {
                arrayList2.add(((PanelDevice) list3.get(i5)).getDeviceId());
                arrayList3.add(((PanelDevice) list4.get(i6)).getDeviceId());
            }
        }
        boolean zEquals = arrayList2.equals(arrayList3);
        boolean z = !zEquals;
        if (!zEquals) {
            PluginLog pluginLog = PluginLog.INSTANCE;
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList2, null, null, null, null, 63);
            String strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(arrayList3, null, null, null, null, 63);
            StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i, "Device order changed at pos ", ", oldDeviceIds=", strJoinToString$default, ", newDeviceIds=");
            sbM.append(strJoinToString$default2);
            pluginLog.i("FixedSeparateModelAdapter", sbM.toString());
        }
        return z;
    }

    public final void a$2() throws Resources.NotFoundException {
        PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "updateThemeDrawable");
        Iterator it = this.g.values().iterator();
        while (it.hasNext()) {
            ArrayList arrayList = ((b) it.next()).b;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                View view = (View) obj;
                if (view instanceof SquareDeviceCardView) {
                    ((SquareDeviceCardView) view).g();
                } else if (view instanceof RectangleDeviceCardView) {
                    ((RectangleDeviceCardView) view).g();
                } else if (view instanceof NoDeviceEntranceCardView) {
                    ((NoDeviceEntranceCardView) view).g();
                } else if (view instanceof SquareEntranceCardView) {
                    ((SquareEntranceCardView) view).g();
                } else if (view instanceof RectangleEntranceCardView) {
                    ((RectangleEntranceCardView) view).g();
                }
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.a.size();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:47:0x01fc  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x021d  */
    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onBindViewHolder(com.oplus.deviceplugin.sdk.ui.adapter.b r29, int r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.deviceplugin.sdk.ui.adapter.d.onBindViewHolder(com.oplus.deviceplugin.sdk.ui.adapter.b, int):void");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "onCreateViewHolder");
        View viewInflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.row_item_layout, viewGroup, false);
        viewInflate.getClass();
        b bVar = new b(viewInflate);
        bVar.a = (LinearLayout) viewInflate.findViewById(R.id.row_layout);
        bVar.b = new ArrayList();
        VarHandle.storeStoreFence();
        return bVar;
    }

    public final int a(int i) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            List<Character> list = ((a) this.a.get(i4)).a;
            if ((list instanceof Collection) && list.isEmpty()) {
                i2 = 0;
            } else {
                i2 = 0;
                for (Character ch : list) {
                    ch.getClass();
                    if (a(ch) && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
            i3 += i2;
        }
        return i3;
    }

    public static int a(int i, List list) {
        int i2;
        int i3 = 0;
        for (int i4 = 0; i4 < i; i4++) {
            List<Character> list2 = ((a) list.get(i4)).a;
            if ((list2 instanceof Collection) && list2.isEmpty()) {
                i2 = 0;
            } else {
                i2 = 0;
                for (Character ch : list2) {
                    ch.getClass();
                    if (a(ch) && (i2 = i2 + 1) < 0) {
                        CollectionsKt__CollectionsKt.throwCountOverflow();
                        throw null;
                    }
                }
            }
            i3 += i2;
        }
        return i3;
    }

    public static boolean a(Character ch) {
        if (ch != null && ch.charValue() == 'A') {
            return true;
        }
        return ch != null && ch.charValue() == 'B';
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i, List list) throws Throwable {
        Unit unit;
        StringBuilder sb;
        b bVar = (b) viewHolder;
        PluginLog pluginLog = PluginLog.INSTANCE;
        pluginLog.i("FixedSeparateModelAdapter", "onBindViewHolder payloads: " + list + ", position: " + i);
        if (list.isEmpty()) {
            onBindViewHolder(bVar, i);
            return;
        }
        int i2 = 0;
        List list2 = (List) list.get(0);
        int iA = a(i);
        StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("onBindViewHolder payloads: position=", i, iA, ", startDeviceIndex=", ", changedIndices=");
        sbM.append(list2);
        pluginLog.i("FixedSeparateModelAdapter", sbM.toString());
        ArrayList arrayList = new ArrayList();
        List list3 = bVar.c;
        if (list3 != null) {
            for (Object obj : list3) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                    throw null;
                }
                Character ch = (Character) obj;
                ch.getClass();
                if (a(ch)) {
                    arrayList.add(Integer.valueOf(i2));
                }
                i2 = i3;
            }
        }
        PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "onBindViewHolder payloads: deviceCardIndices=" + arrayList + ", rowItems=" + bVar.c);
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            int iIntValue = ((Number) it.next()).intValue();
            int i4 = iA + iIntValue;
            if (i4 < this.b.size() && iIntValue < arrayList.size()) {
                int iIntValue2 = ((Number) arrayList.get(iIntValue)).intValue();
                View view = (View) CollectionsKt___CollectionsKt.getOrNull(bVar.b, iIntValue2);
                if (view != null) {
                    PluginLog pluginLog2 = PluginLog.INSTANCE;
                    StringBuilder sbM2 = FloatList$$ExternalSyntheticOutline0.m("onBindViewHolder payloads: updating device ", iIntValue, iIntValue2, " -> card ", " (absolute: ");
                    sbM2.append(i4);
                    sbM2.append(")");
                    pluginLog2.i("FixedSeparateModelAdapter", sbM2.toString());
                    if (view instanceof SquareDeviceCardView) {
                        ((SquareDeviceCardView) view).d((PanelDevice) this.b.get(i4));
                        sb = new StringBuilder("onBindViewHolder payloads: updated SquareDeviceCardView at card ");
                    } else if (view instanceof RectangleDeviceCardView) {
                        ((RectangleDeviceCardView) view).e((PanelDevice) this.b.get(i4));
                        sb = new StringBuilder("onBindViewHolder payloads: updated RectangleDeviceCardView at card ");
                    } else {
                        pluginLog2.w("FixedSeparateModelAdapter", KeyguardLogger$$ExternalSyntheticOutline0.m("onBindViewHolder payloads: card ", iIntValue2, " is not a device card view: ", view.getClass().getSimpleName()));
                        unit = Unit.INSTANCE;
                    }
                    sb.append(iIntValue2);
                    pluginLog2.i("FixedSeparateModelAdapter", sb.toString());
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                if (unit == null) {
                    PluginLog.INSTANCE.e("FixedSeparateModelAdapter", MutableVectorKt$$ExternalSyntheticOutline0.m("onBindViewHolder payloads: card ", iIntValue2, bVar.b.size(), " not found in holder.cardViews (size=", ")"));
                }
            } else {
                PluginLog pluginLog3 = PluginLog.INSTANCE;
                int size = arrayList.size();
                int size2 = this.b.size();
                StringBuilder sbM3 = FloatList$$ExternalSyntheticOutline0.m("onBindViewHolder payloads: deviceRelativeIndex ", iIntValue, size, " out of range (deviceCardIndices.size=", ", deviceDataList.size=");
                sbM3.append(size2);
                sbM3.append(")");
                pluginLog3.e("FixedSeparateModelAdapter", sbM3.toString());
            }
        }
    }
}
