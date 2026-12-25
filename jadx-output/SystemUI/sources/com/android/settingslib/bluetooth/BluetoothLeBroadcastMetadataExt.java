package com.android.settingslib.bluetooth;

import android.bluetooth.BluetoothLeAudioContentMetadata;
import android.bluetooth.BluetoothLeBroadcastChannel;
import android.bluetooth.BluetoothLeBroadcastMetadata;
import android.bluetooth.BluetoothLeBroadcastSubgroup;
import android.util.Base64;
import android.util.Log;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import kotlin.Pair;
import kotlin.UInt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class BluetoothLeBroadcastMetadataExt {
    private static final String DELIMITER_ELEMENT = ";";
    private static final String DELIMITER_KEY_VALUE = ":";
    public static final BluetoothLeBroadcastMetadataExt INSTANCE = new BluetoothLeBroadcastMetadataExt();
    private static final String KEY_BTSG_BIS_SYNC = "BS";
    private static final String KEY_BTSG_METADATA = "SM";
    private static final String KEY_BTSG_NUM_BISES = "NB";
    private static final String KEY_BTVSD_VENDOR_DATA = "VS";
    private static final String KEY_BT_ADVERTISER_ADDRESS = "AD";
    private static final String KEY_BT_ADVERTISER_ADDRESS_TYPE = "AT";
    private static final String KEY_BT_ADVERTISING_SID = "AS";
    private static final String KEY_BT_BROADCAST_CODE = "BC";
    private static final String KEY_BT_BROADCAST_ID = "BI";
    private static final String KEY_BT_BROADCAST_NAME = "BN";
    private static final String KEY_BT_HIGH_QUALITY = "HQ";
    private static final String KEY_BT_NUM_SUBGROUPS = "NS";
    private static final String KEY_BT_PA_INTERVAL = "PI";
    private static final String KEY_BT_PUBLIC_METADATA = "PM";
    private static final String KEY_BT_STANDARD_QUALITY = "SQ";
    private static final String SUFFIX_QR_CODE = ";;";
    private static final String TAG = "BtLeBroadcastMetadataExt";

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:173:0x03db  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.bluetooth.BluetoothLeBroadcastMetadata parseQrCodeToMetadata(java.lang.String r34) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1312
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.android.settingslib.bluetooth.BluetoothLeBroadcastMetadataExt.parseQrCodeToMetadata(java.lang.String):android.bluetooth.BluetoothLeBroadcastMetadata");
    }

    public final BluetoothLeBroadcastMetadata convertToBroadcastMetadata(String str) {
        if (!StringsKt__StringsJVMKt.startsWith(str, "BLUETOOTH:UUID:184F;", false)) {
            Log.e(TAG, "String \"" + str + "\" does not begin with \"BLUETOOTH:UUID:184F;\"");
            return null;
        }
        try {
            Log.d(TAG, "Parsing QR string: " + str);
            String strRemoveSuffix = StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(str, (CharSequence) "BLUETOOTH:UUID:184F;"), (CharSequence) SUFFIX_QR_CODE);
            Log.d(TAG, "Stripped to: " + strRemoveSuffix);
            return parseQrCodeToMetadata(strRemoveSuffix);
        } catch (Exception e) {
            Log.w(TAG, "Cannot parse: " + str, e);
            return null;
        }
    }

    public final String toQrCodeString(BluetoothLeBroadcastMetadata bluetoothLeBroadcastMetadata) {
        BluetoothLeAudioContentMetadata publicBroadcastMetadata;
        byte[] rawMetadata;
        ArrayList arrayList = new ArrayList();
        if (bluetoothLeBroadcastMetadata.getBroadcastName() == null) {
            Path$$ExternalSyntheticBUOutline0.m("Broadcast name is mandatory for QR code");
            return null;
        }
        String broadcastName = bluetoothLeBroadcastMetadata.getBroadcastName();
        arrayList.add(new Pair(KEY_BT_BROADCAST_NAME, Base64.encodeToString(broadcastName != null ? broadcastName.getBytes(Charsets.UTF_8) : null, 2)));
        arrayList.add(new Pair(KEY_BT_ADVERTISER_ADDRESS_TYPE, String.valueOf(bluetoothLeBroadcastMetadata.getSourceAddressType())));
        int i = 0;
        arrayList.add(new Pair(KEY_BT_ADVERTISER_ADDRESS, StringsKt__StringsJVMKt.replace(bluetoothLeBroadcastMetadata.getSourceDevice().getAddress(), ":", "", false)));
        arrayList.add(new Pair(KEY_BT_BROADCAST_ID, String.format("%X", Arrays.copyOf(new Object[]{Long.valueOf(bluetoothLeBroadcastMetadata.getBroadcastId())}, 1))));
        if (bluetoothLeBroadcastMetadata.getBroadcastCode() != null) {
            arrayList.add(new Pair(KEY_BT_BROADCAST_CODE, Base64.encodeToString(bluetoothLeBroadcastMetadata.getBroadcastCode(), 2)));
        }
        if (bluetoothLeBroadcastMetadata.getPublicBroadcastMetadata() != null && ((publicBroadcastMetadata = bluetoothLeBroadcastMetadata.getPublicBroadcastMetadata()) == null || (rawMetadata = publicBroadcastMetadata.getRawMetadata()) == null || rawMetadata.length != 0)) {
            BluetoothLeAudioContentMetadata publicBroadcastMetadata2 = bluetoothLeBroadcastMetadata.getPublicBroadcastMetadata();
            arrayList.add(new Pair(KEY_BT_PUBLIC_METADATA, Base64.encodeToString(publicBroadcastMetadata2 != null ? publicBroadcastMetadata2.getRawMetadata() : null, 2)));
        }
        if ((bluetoothLeBroadcastMetadata.getAudioConfigQuality() & 1) != 0) {
            arrayList.add(new Pair(KEY_BT_STANDARD_QUALITY, "1"));
        }
        if ((bluetoothLeBroadcastMetadata.getAudioConfigQuality() & 2) != 0) {
            arrayList.add(new Pair(KEY_BT_HIGH_QUALITY, "1"));
        }
        arrayList.add(new Pair(KEY_BT_ADVERTISING_SID, String.format("%X", Arrays.copyOf(new Object[]{Long.valueOf(bluetoothLeBroadcastMetadata.getSourceAdvertisingSid())}, 1))));
        arrayList.add(new Pair(KEY_BT_PA_INTERVAL, String.format("%X", Arrays.copyOf(new Object[]{Long.valueOf(bluetoothLeBroadcastMetadata.getPaSyncInterval())}, 1))));
        arrayList.add(new Pair(KEY_BT_NUM_SUBGROUPS, String.format("%X", Arrays.copyOf(new Object[]{Long.valueOf(bluetoothLeBroadcastMetadata.getSubgroups().size())}, 1))));
        for (BluetoothLeBroadcastSubgroup bluetoothLeBroadcastSubgroup : bluetoothLeBroadcastMetadata.getSubgroups()) {
            BluetoothLeBroadcastMetadataExt bluetoothLeBroadcastMetadataExt = INSTANCE;
            List<BluetoothLeBroadcastChannel> channels = bluetoothLeBroadcastSubgroup.getChannels();
            bluetoothLeBroadcastMetadataExt.getClass();
            int channelIndex = 0;
            int i2 = 0;
            for (BluetoothLeBroadcastChannel bluetoothLeBroadcastChannel : channels) {
                if (bluetoothLeBroadcastChannel.getChannelIndex() > 0) {
                    i2++;
                    if (bluetoothLeBroadcastChannel.isSelected()) {
                        channelIndex |= 1 << (bluetoothLeBroadcastChannel.getChannelIndex() - 1);
                    }
                }
            }
            Pair pair = channelIndex == 0 ? new Pair(UInt.m10829boximpl(-1), UInt.m10829boximpl(i2)) : new Pair(UInt.m10829boximpl(channelIndex), UInt.m10829boximpl(i2));
            int i3 = ((UInt) pair.component1()).data;
            int i4 = ((UInt) pair.component2()).data;
            arrayList.add(new Pair(KEY_BTSG_BIS_SYNC, String.format("%X", Arrays.copyOf(new Object[]{Long.valueOf(i3 & 4294967295L)}, 1))));
            if (Integer.compareUnsigned(i4, 0) > 0) {
                arrayList.add(new Pair(KEY_BTSG_NUM_BISES, String.format("%X", Arrays.copyOf(new Object[]{Long.valueOf(i4 & 4294967295L)}, 1))));
            }
            if (bluetoothLeBroadcastSubgroup.getContentMetadata().getRawMetadata().length != 0) {
                arrayList.add(new Pair(KEY_BTSG_METADATA, Base64.encodeToString(bluetoothLeBroadcastSubgroup.getContentMetadata().getRawMetadata(), 2)));
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            Pair pair2 = (Pair) obj;
            arrayList2.add(pair2.getFirst() + ":" + pair2.getSecond());
        }
        String strM = Bundler$$ExternalSyntheticOutline0.m("BLUETOOTH:UUID:184F;", CollectionsKt___CollectionsKt.joinToString$default(arrayList2, DELIMITER_ELEMENT, null, null, null, 62), SUFFIX_QR_CODE);
        Log.d(TAG, "Generated QR string : ".concat(strM));
        return strM;
    }
}
