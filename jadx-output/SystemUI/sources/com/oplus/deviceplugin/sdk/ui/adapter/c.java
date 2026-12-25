package com.oplus.deviceplugin.sdk.ui.adapter;

import androidx.collection.FloatList$$ExternalSyntheticOutline0;
import androidx.compose.foundation.text.input.TextFieldBuffer$$ExternalSyntheticOutline0;
import androidx.constraintlayout.core.widgets.ConstraintWidget$$ExternalSyntheticOutline0;
import androidx.recyclerview.widget.DiffUtil;
import com.android.keyguard.logging.KeyguardLogger$$ExternalSyntheticOutline0;
import com.heytap.mydevices.debug.adapter.a;
import com.oplus.deviceplugin.sdk.entity.ConnectState;
import com.oplus.deviceplugin.sdk.entity.PanelDevice;
import com.oplus.deviceplugin.sdk.utils.PluginLog;
import com.oplus.deviceplugin.sdk.utils.PrivacyMaskUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public final class c extends DiffUtil.Callback {
    public /* synthetic */ List a;
    public /* synthetic */ List b;
    public /* synthetic */ List c;
    public /* synthetic */ List d;
    public /* synthetic */ boolean e;
    public /* synthetic */ d f;

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areContentsTheSame(int i, int i2) {
        int i3;
        if (!Intrinsics.areEqual((a) this.a.get(i), (a) ((ArrayList) this.b).get(i2))) {
            PluginLog.INSTANCE.i("FixedSeparateModelAdapter", TextFieldBuffer$$ExternalSyntheticOutline0.m(i, i2, "Row structure changed: oldPos=", ", newPos="));
            return false;
        }
        if (this.c.size() != this.d.size()) {
            PluginLog.INSTANCE.i("FixedSeparateModelAdapter", TextFieldBuffer$$ExternalSyntheticOutline0.m(this.c.size(), this.d.size(), "Device count changed: old=", ", new="));
            return false;
        }
        if (this.e) {
            PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "PanelState changed, force refresh");
            return false;
        }
        d dVar = this.f;
        List list = this.c;
        if (d.a(dVar, list, i, i2, this.a, (ArrayList) this.b, list, this.d)) {
            return false;
        }
        List list2 = this.a;
        List list3 = this.b;
        List list4 = this.c;
        List list5 = this.d;
        ArrayList arrayList = (ArrayList) list3;
        List<Character> list6 = ((a) list2.get(i)).a;
        if ((list6 instanceof Collection) && list6.isEmpty()) {
            i3 = 0;
        } else {
            i3 = 0;
            for (Character ch : list6) {
                ch.getClass();
                if (d.a(ch) && (i3 = i3 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
        }
        int iA = d.a(i, list2);
        int iA2 = d.a(i2, arrayList);
        int i4 = 0;
        while (true) {
            if (i4 >= i3) {
                return true;
            }
            int i5 = iA + i4;
            int i6 = iA2 + i4;
            boolean z = i5 < list4.size();
            boolean z2 = i6 < list5.size();
            if (z != z2) {
                PluginLog.INSTANCE.i("FixedSeparateModelAdapter", KeyguardLogger$$ExternalSyntheticOutline0.m(FloatList$$ExternalSyntheticOutline0.m("Device existence changed at pos ", i, i4, ", card ", ": oldExists="), z, ", newExists=", z2));
                return false;
            }
            if (z && z2) {
                PanelDevice panelDevice = (PanelDevice) list4.get(i5);
                PanelDevice panelDevice2 = (PanelDevice) list5.get(i6);
                if (!Intrinsics.areEqual(panelDevice, panelDevice2)) {
                    PluginLog pluginLog = PluginLog.INSTANCE;
                    String deviceId = panelDevice.getDeviceId();
                    String deviceId2 = panelDevice2.getDeviceId();
                    String strMaskName = PrivacyMaskUtils.maskName(panelDevice.getName());
                    String strMaskName2 = PrivacyMaskUtils.maskName(panelDevice2.getName());
                    ConnectState connectState = panelDevice.getConnectState();
                    ConnectState connectState2 = panelDevice2.getConnectState();
                    StringBuilder sbM = FloatList$$ExternalSyntheticOutline0.m("Device content changed at pos ", i, i4, ", card ", ": oldId=");
                    ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, deviceId, ", newId=", deviceId2, ", oldName=");
                    ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, strMaskName, ", newName=", strMaskName2, ", oldConnectState=");
                    sbM.append(connectState);
                    sbM.append(", newConnectState=");
                    sbM.append(connectState2);
                    pluginLog.i("FixedSeparateModelAdapter", sbM.toString());
                    return false;
                }
            }
            i4++;
        }
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final boolean areItemsTheSame(int i, int i2) {
        return Intrinsics.areEqual(((a) this.a.get(i)).a, ((a) ((ArrayList) this.b).get(i2)).a);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final Object getChangePayload(int i, int i2) {
        int i3;
        Object obj;
        int i4;
        c cVar = this;
        Object obj2 = null;
        if (cVar.e) {
            PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "PanelState changed, force full refresh");
            return null;
        }
        List<Character> list = ((a) cVar.a.get(i)).a;
        if ((list instanceof Collection) && list.isEmpty()) {
            i3 = 0;
        } else {
            int i5 = 0;
            for (Character ch : list) {
                ch.getClass();
                if (d.a(ch) && (i5 = i5 + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                    throw null;
                }
            }
            i3 = i5;
        }
        d dVar = cVar.f;
        List list2 = cVar.c;
        if (d.a(dVar, list2, i, i2, cVar.a, (ArrayList) cVar.b, list2, cVar.d)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        int iA = d.a(i, cVar.a);
        int iA2 = d.a(i2, cVar.b);
        int i6 = 0;
        while (i6 < i3) {
            int i7 = iA + i6;
            int i8 = iA2 + i6;
            boolean z = i7 < cVar.c.size();
            boolean z2 = i8 < cVar.d.size();
            if (z != z2) {
                arrayList.add(Integer.valueOf(i6));
            } else {
                if (z && z2) {
                    PanelDevice panelDevice = (PanelDevice) cVar.c.get(i7);
                    PanelDevice panelDevice2 = (PanelDevice) cVar.d.get(i8);
                    if (!Intrinsics.areEqual(panelDevice, panelDevice2)) {
                        PluginLog pluginLog = PluginLog.INSTANCE;
                        String deviceId = panelDevice.getDeviceId();
                        String deviceId2 = panelDevice2.getDeviceId();
                        String strMaskName = PrivacyMaskUtils.maskName(panelDevice.getName());
                        obj = obj2;
                        String strMaskName2 = PrivacyMaskUtils.maskName(panelDevice2.getName());
                        ConnectState connectState = panelDevice.getConnectState();
                        ConnectState connectState2 = panelDevice2.getConnectState();
                        i4 = iA;
                        StringBuilder sbM = KeyguardLogger$$ExternalSyntheticOutline0.m(i6, "Device ", " changed: oldId=", deviceId, ", newId=");
                        ConstraintWidget$$ExternalSyntheticOutline0.m(sbM, deviceId2, ", oldName=", strMaskName, ", newName=");
                        sbM.append(strMaskName2);
                        sbM.append(", oldConnectState=");
                        sbM.append(connectState);
                        sbM.append(", newConnectState=");
                        sbM.append(connectState2);
                        pluginLog.i("FixedSeparateModelAdapter", sbM.toString());
                        arrayList.add(Integer.valueOf(i6));
                    }
                }
                i6++;
                cVar = this;
                obj2 = obj;
                iA = i4;
            }
            i4 = iA;
            obj = obj2;
            i6++;
            cVar = this;
            obj2 = obj;
            iA = i4;
        }
        Object obj3 = obj2;
        if (arrayList.isEmpty()) {
            return obj3;
        }
        PluginLog.INSTANCE.i("FixedSeparateModelAdapter", "Partial update: changedDevices=" + CollectionsKt___CollectionsKt.toList(arrayList) + " at pos=" + i);
        return CollectionsKt___CollectionsKt.toList(arrayList);
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getNewListSize() {
        return ((ArrayList) this.b).size();
    }

    @Override // androidx.recyclerview.widget.DiffUtil.Callback
    public final int getOldListSize() {
        return this.a.size();
    }
}
