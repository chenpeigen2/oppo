package com.android.settingslib.bluetooth;

import android.os.Parcelable;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class PrivateBroadcastReceiveData$Companion$CREATOR$1 implements Parcelable.Creator {
    /* JADX WARN: Removed duplicated region for block: B:16:0x0060  */
    @Override // android.os.Parcelable.Creator
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object createFromParcel(android.os.Parcel r8) {
        /*
            r7 = this;
            java.lang.Class<android.bluetooth.BluetoothDevice> r7 = android.bluetooth.BluetoothDevice.class
            java.lang.ClassLoader r7 = r7.getClassLoader()
            java.lang.Class<android.bluetooth.BluetoothDevice> r0 = android.bluetooth.BluetoothDevice.class
            java.lang.Object r7 = r8.readParcelable(r7, r0)
            r1 = r7
            android.bluetooth.BluetoothDevice r1 = (android.bluetooth.BluetoothDevice) r1
            int r2 = r8.readInt()
            int r3 = r8.readInt()
            java.lang.String r7 = r8.readString()
            if (r7 != 0) goto L1f
            java.lang.String r7 = ""
        L1f:
            r4 = r7
            java.lang.Class<com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant$LocalBluetoothLeBroadcastSourceState> r7 = com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState.class
            java.lang.ClassLoader r0 = r7.getClassLoader()
            java.lang.Object r7 = r8.readSerializable(r0, r7)
            r5 = r7
            com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant$LocalBluetoothLeBroadcastSourceState r5 = (com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant.LocalBluetoothLeBroadcastSourceState) r5
            java.lang.Class<java.util.HashSet> r7 = java.util.HashSet.class
            java.lang.ClassLoader r7 = r7.getClassLoader()
            java.lang.Class<java.util.HashSet> r0 = java.util.HashSet.class
            java.lang.Object r7 = r8.readSerializable(r7, r0)
            java.util.HashSet r7 = (java.util.HashSet) r7
            if (r7 == 0) goto L60
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>()
            java.util.Iterator r7 = r7.iterator()
        L46:
            boolean r0 = r7.hasNext()
            if (r0 == 0) goto L58
            java.lang.Object r0 = r7.next()
            boolean r6 = r0 instanceof java.lang.Integer
            if (r6 == 0) goto L46
            r8.add(r0)
            goto L46
        L58:
            java.util.HashSet r7 = kotlin.collections.CollectionsKt___CollectionsKt.toHashSet(r8)
            if (r7 == 0) goto L60
        L5e:
            r6 = r7
            goto L63
        L60:
            java.util.HashSet r7 = com.android.settingslib.bluetooth.LocalBluetoothLeBroadcastAssistant.UNKNOWN_CHANNEL
            goto L5e
        L63:
            com.android.settingslib.bluetooth.PrivateBroadcastReceiveData r0 = new com.android.settingslib.bluetooth.PrivateBroadcastReceiveData
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.PrivateBroadcastReceiveData$Companion$CREATOR$1.createFromParcel(android.os.Parcel):java.lang.Object");
    }

    @Override // android.os.Parcelable.Creator
    public final Object[] newArray(int i) {
        return new PrivateBroadcastReceiveData[i];
    }
}
