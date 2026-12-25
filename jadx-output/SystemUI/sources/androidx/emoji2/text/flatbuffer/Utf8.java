package androidx.emoji2.text.flatbuffer;

import com.android.wm.shell.transition.Transitions;
import com.heytap.accessory.constant.FastPairConstants;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class Utf8 {
    public static Utf8 DEFAULT;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class DecodeUtil {
        public static void handleFourBytes(byte b, byte b2, byte b3, byte b4, char[] cArr, int i) {
            if (!isNotTrailingByte(b2)) {
                if ((((b2 + 112) + (b << 28)) >> 30) == 0 && !isNotTrailingByte(b3) && !isNotTrailingByte(b4)) {
                    int i2 = ((b & 7) << 18) | ((b2 & 63) << 12) | ((b3 & 63) << 6) | (b4 & 63);
                    cArr[i] = (char) ((i2 >>> 10) + 55232);
                    cArr[i + 1] = (char) ((i2 & Transitions.TRANSIT_MOVE_LETTERBOX_REACHABILITY) + 56320);
                    return;
                }
            }
            Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
        }

        public static void handleThreeBytes(byte b, byte b2, byte b3, char[] cArr, int i) {
            if (isNotTrailingByte(b2) || ((b == -32 && b2 < -96) || ((b == -19 && b2 >= -96) || isNotTrailingByte(b3)))) {
                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8");
            } else {
                cArr[i] = (char) (((b & FastPairConstants.GO_INTENT_MAX) << 12) | ((b2 & 63) << 6) | (b3 & 63));
            }
        }

        public static void handleTwoBytes(byte b, byte b2, char[] cArr, int i) {
            if (b < -62) {
                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8: Illegal leading byte in 2 bytes utf");
            } else if (isNotTrailingByte(b2)) {
                Path$$ExternalSyntheticBUOutline0.m("Invalid UTF-8: Illegal trailing byte in 2 bytes utf");
            } else {
                cArr[i] = (char) (((b & 31) << 6) | (b2 & 63));
            }
        }

        public static boolean isNotTrailingByte(byte b) {
            return b > -65;
        }
    }

    public static Utf8 getDefault() {
        if (DEFAULT == null) {
            DEFAULT = new Utf8Safe();
        }
        return DEFAULT;
    }

    public static void setDefault(Utf8 utf8) {
        DEFAULT = utf8;
    }
}
