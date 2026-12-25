package com.android.systemui.communal.data.db;

import android.content.ComponentName;
import com.android.systemui.communal.data.model.CommunalWidgetId;
import com.android.systemui.communal.nano.CommunalHubState;
import com.android.systemui.communal.shared.model.SpanValue;
import com.android.systemui.communal.shared.model.SpanValueKt;
import java.lang.invoke.VarHandle;
import java.util.Map;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.flow.Flow;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes3.dex */
public interface CommunalWidgetDao {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0021  */
    /* renamed from: addWidget-wc2mQCs, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    default long mo5571addWidgetwc2mQCs(com.android.systemui.communal.data.model.CommunalWidgetId r11, java.lang.String r12, java.lang.Integer r13, int r14, com.android.systemui.communal.shared.model.SpanValue r15) {
        /*
            r10 = this;
            if (r11 == 0) goto La
            int r0 = r11.value
            r1 = r10
            com.android.systemui.communal.data.db.CommunalWidgetDao_Impl r1 = (com.android.systemui.communal.data.db.CommunalWidgetDao_Impl) r1
            r1.m5576removeAllWidgetsByIdqNBbaOQ(r0)
        La:
            java.util.Map r0 = r10.getWidgetsNow()
            r1 = 0
            if (r13 == 0) goto L21
            int r2 = r13.intValue()
            if (r2 < 0) goto L19
            r2 = r13
            goto L1a
        L19:
            r2 = r1
        L1a:
            if (r2 == 0) goto L21
            int r1 = r2.intValue()
            goto L68
        L21:
            java.util.Set r2 = r0.keySet()
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.Iterator r2 = r2.iterator()
            boolean r3 = r2.hasNext()
            if (r3 != 0) goto L32
            goto L60
        L32:
            java.lang.Object r1 = r2.next()
            com.android.systemui.communal.data.db.CommunalItemRank r1 = (com.android.systemui.communal.data.db.CommunalItemRank) r1
            int r1 = r1.getRank()
            int r1 = r1 + 1
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
        L42:
            boolean r3 = r2.hasNext()
            if (r3 == 0) goto L60
            java.lang.Object r3 = r2.next()
            com.android.systemui.communal.data.db.CommunalItemRank r3 = (com.android.systemui.communal.data.db.CommunalItemRank) r3
            int r3 = r3.getRank()
            int r3 = r3 + 1
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            int r4 = r1.compareTo(r3)
            if (r4 >= 0) goto L42
            r1 = r3
            goto L42
        L60:
            if (r1 == 0) goto L67
            int r1 = r1.intValue()
            goto L68
        L67:
            r1 = 0
        L68:
            if (r13 == 0) goto La1
            java.util.Set r13 = r0.entrySet()
            java.util.Iterator r13 = r13.iterator()
        L72:
            boolean r0 = r13.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r13.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r2 = r0.getKey()
            com.android.systemui.communal.data.db.CommunalItemRank r2 = (com.android.systemui.communal.data.db.CommunalItemRank) r2
            java.lang.Object r0 = r0.getValue()
            com.android.systemui.communal.data.db.CommunalWidgetItem r0 = (com.android.systemui.communal.data.db.CommunalWidgetItem) r0
            int r3 = r2.getRank()
            if (r3 < r1) goto L72
            long r3 = r0.getItemId()
            int r0 = r2.getRank()
            int r0 = r0 + 1
            r2 = r10
            com.android.systemui.communal.data.db.CommunalWidgetDao_Impl r2 = (com.android.systemui.communal.data.db.CommunalWidgetDao_Impl) r2
            r2.updateItemRank(r0, r3)
            goto L72
        La1:
            r13 = r10
            com.android.systemui.communal.data.db.CommunalWidgetDao_Impl r13 = (com.android.systemui.communal.data.db.CommunalWidgetDao_Impl) r13
            long r5 = r13.insertItemRank(r1)
            if (r11 == 0) goto Lae
            int r11 = r11.value
        Lac:
            r3 = r11
            goto Lb8
        Lae:
            com.android.systemui.communal.data.model.CommunalWidgetId$Companion r11 = com.android.systemui.communal.data.model.CommunalWidgetId.Companion
            r11.getClass()
            int r11 = (int) r5
            if (r11 <= 0) goto Lac
            int r11 = -r11
            goto Lac
        Lb8:
            int r8 = com.android.systemui.communal.shared.model.SpanValueKt.toFixed(r15)
            int r9 = com.android.systemui.communal.shared.model.SpanValueKt.toResponsive(r15)
            r2 = r10
            r4 = r12
            r7 = r14
            long r10 = r2.mo5573insertWidgetlVsBIXI(r3, r4, r5, r7, r8, r9)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.systemui.communal.data.db.CommunalWidgetDao.mo5571addWidgetwc2mQCs(com.android.systemui.communal.data.model.CommunalWidgetId, java.lang.String, java.lang.Integer, int, com.android.systemui.communal.shared.model.SpanValue):long");
    }

    void deleteWidgets(CommunalWidgetItem... communalWidgetItemArr);

    /* renamed from: getWidgetByIdNow-qNBbaOQ, reason: not valid java name */
    CommunalWidgetItem mo5572getWidgetByIdNowqNBbaOQ(int i);

    Flow getWidgets();

    Map<CommunalItemRank, CommunalWidgetItem> getWidgetsNow();

    /* renamed from: insertWidget-lVsBIXI, reason: not valid java name */
    long mo5573insertWidgetlVsBIXI(int i, String str, long j, int i2, int i3, int i4);

    default void resizeWidget(int i, SpanValue spanValue, Map<Integer, Integer> map) {
        CommunalWidgetItem communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ = mo5572getWidgetByIdNowqNBbaOQ(i);
        if (communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ != null) {
            updateWidget(communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.m5578copyUmUAVi0(communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.uid, communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.widgetId, communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.componentName, communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.itemId, communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.userSerialNumber, SpanValueKt.toFixed(spanValue), SpanValueKt.toResponsive(spanValue)));
        }
        updateWidgetOrder(map);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default void restoreCommunalHubState(CommunalHubState communalHubState) {
        SpanValue.Fixed fixed;
        CommunalWidgetDao_Impl communalWidgetDao_Impl = (CommunalWidgetDao_Impl) this;
        communalWidgetDao_Impl.clearCommunalWidgetsTable();
        communalWidgetDao_Impl.clearCommunalItemRankTable();
        for (CommunalHubState.CommunalWidgetItem communalWidgetItem : communalHubState.widgets) {
            int i = communalWidgetItem.spanYNew;
            if (i != 0) {
                SpanValue.Responsive responsive = new SpanValue.Responsive();
                responsive.value = i;
                VarHandle.storeStoreFence();
                fixed = responsive;
            } else {
                fixed = null;
            }
            if (fixed == null) {
                int iCoerceIn = RangesKt___RangesKt.coerceIn(communalWidgetItem.spanY, 3, 6);
                fixed = new SpanValue.Fixed();
                fixed.value = iCoerceIn;
                VarHandle.storeStoreFence();
            }
            SpanValue.Fixed fixed2 = fixed;
            int i2 = communalWidgetItem.widgetId;
            CommunalWidgetId communalWidgetId = new CommunalWidgetId();
            communalWidgetId.value = i2;
            VarHandle.storeStoreFence();
            mo5571addWidgetwc2mQCs(communalWidgetId, communalWidgetItem.componentName, Integer.valueOf(communalWidgetItem.rank), communalWidgetItem.userSerialNumber, fixed2);
        }
    }

    void updateWidget(CommunalWidgetItem communalWidgetItem);

    default void updateWidgetOrder(Map<Integer, Integer> map) {
        for (Map.Entry<Integer, Integer> entry : map.entrySet()) {
            int iIntValue = entry.getKey().intValue();
            int iIntValue2 = entry.getValue().intValue();
            CommunalWidgetItem communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ = mo5572getWidgetByIdNowqNBbaOQ(iIntValue);
            if (communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ != null) {
                ((CommunalWidgetDao_Impl) this).updateItemRank(iIntValue2, communalWidgetItemMo5572getWidgetByIdNowqNBbaOQ.getItemId());
            }
        }
    }

    /* renamed from: addWidget-wc2mQCs, reason: not valid java name */
    default long mo5570addWidgetwc2mQCs(CommunalWidgetId communalWidgetId, ComponentName componentName, Integer num, int i, SpanValue spanValue) {
        return mo5571addWidgetwc2mQCs(communalWidgetId, componentName.flattenToString(), num, i, spanValue);
    }
}
