package com.heytap.accessory.constant;

import androidx.compose.runtime.composer.gapbuffer.changelist.ChangeList$$ExternalSyntheticOutline0;
import com.heytap.accessory.logging.SdkLog;
import com.heytap.accessory.utils.HexUtils;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class FastPairConstants {
    public static final int CONNECT_TYPE_BLE = 4;
    public static final int CONNECT_TYPE_BT = 1;
    public static final int CONNECT_TYPE_BT_INSECURE = 32;
    public static final int CONNECT_TYPE_LAN = 16;
    public static final int CONNECT_TYPE_MAX = 63;
    public static final int CONNECT_TYPE_MINI = 1;
    public static final int CONNECT_TYPE_NETWORK_CONNECT = 8;
    public static final int CONNECT_TYPE_P2P = 2;
    public static final int CONNECT_TYPE_UNKNOWN = 0;
    public static final byte GO_INTENT_MAX = 15;
    public static final byte GO_INTENT_MIN = 0;
    public static final byte GO_INTENT_NOT_SET = -1;
    public static final byte GO_INTENT_PHONE_DEFAULT = 8;
    public static final int PAIR_TYPE_BLE_IN_ADV = 128;
    public static final int PAIR_TYPE_BLE_IN_PAIR = 32768;
    public static final int PAIR_TYPE_BR_EDR_IN_ADV = 64;
    public static final int PAIR_TYPE_BR_EDR_IN_PAIR = 16384;
    public static final int PAIR_TYPE_BT_INSECURE_IN_ADV = 4;
    public static final int PAIR_TYPE_BT_INSECURE_IN_PAIR = 512;
    public static final int PAIR_TYPE_LAN_IN_ADV = 8;
    public static final int PAIR_TYPE_LAN_IN_PAIR = 1024;
    public static final int PAIR_TYPE_NETWORK_CONNECT_IN_PAIR = 2048;
    public static final int PAIR_TYPE_NETWORK_IN_ADV = 16;
    public static final int PAIR_TYPE_P2P_FOR_PC_IN_PAIR = 4096;
    public static final int PAIR_TYPE_P2P_IN_ADV = 32;
    public static final int PAIR_TYPE_P2P_IN_PAIR = 8192;
    public static final int PAIR_TYPE_UNKNOWN_IN_PAIR = 0;
    public static final int SCAN_TYPE_BLE = 1;
    public static final int SCAN_TYPE_BT = 2;
    public static final int SCAN_TYPE_MAX = 15;
    public static final int SCAN_TYPE_MINI = 1;
    public static final int SCAN_TYPE_NSD = 4;
    public static final int SCAN_TYPE_OUTOFBAND = 8;
    public static final int SCAN_TYPE_UNKNOWN = 0;
    private static final String TAG = "FastPairConstants";

    public static int convertPairTypeAdvToSdk(int i) {
        int i2 = (i & 32) != 0 ? 2 : 0;
        if ((i & 64) != 0) {
            i2 |= 1;
        }
        if ((i & 128) != 0) {
            i2 |= 4;
        }
        if ((i & 16) != 0) {
            i2 |= 8;
        }
        if ((i & 8) != 0) {
            i2 |= 16;
        }
        return (i & 4) != 0 ? i2 | 32 : i2;
    }

    public static int convertPairTypeSdkToAdv(int i, String str) {
        int i2;
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        if ((i & 2) != 0) {
            sbM.append(", p2p");
            i2 = 32;
        } else {
            i2 = 0;
        }
        if ((i & 1) != 0) {
            sbM.append(", bt");
            i2 |= 64;
        }
        if ((i & 4) != 0) {
            sbM.append(", ble");
            i2 |= 128;
        }
        if ((i & 8) != 0) {
            sbM.append(", network connect");
            i2 |= 16;
        }
        if ((i & 16) != 0) {
            sbM.append(", lan connect");
            i2 |= 8;
        }
        if ((i & 32) != 0) {
            sbM.append(", bt insecure connect");
            i2 |= 4;
        }
        sbM.append(", ");
        sbM.append(HexUtils.intToHexStr(i2));
        SdkLog.d(TAG, sbM.toString());
        return i2;
    }

    public static int convertPairTypeSdkToPair(int i, String str) {
        int i2;
        StringBuilder sbM = ChangeList$$ExternalSyntheticOutline0.m(str);
        if ((i & 2) != 0) {
            sbM.append(", p2p");
            i2 = 8192;
        } else {
            i2 = 0;
        }
        if ((i & 1) != 0) {
            sbM.append(", bt");
            i2 |= PAIR_TYPE_BR_EDR_IN_PAIR;
        }
        if ((i & 4) != 0) {
            sbM.append(", ble");
            i2 |= 32768;
        }
        if ((i & 8) != 0) {
            sbM.append(", network connect");
            i2 |= 2048;
        }
        if ((i & 16) != 0) {
            sbM.append(", lan connect");
            i2 |= 1024;
        }
        if ((i & 32) != 0) {
            sbM.append(", insecureBt connect");
            i2 |= 512;
        }
        sbM.append(", ");
        sbM.append(HexUtils.intToHexStr(i2));
        sbM.append(", settingInSdkType:");
        sbM.append(HexUtils.intToHexStr(i));
        SdkLog.d(TAG, sbM.toString());
        return i2;
    }
}
