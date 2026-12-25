package com.oplus.ocs.icdf;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class b {
    public static final Map<Integer, b> c;
    public static final b d;
    public static final b e;
    private final a a;
    private final String b;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum a {
        SUCCESS("Create channel success", 0),
        SUCCESS_PROTOCOL_DEFAULT("Create channel success with default protocol", 2),
        FAILURE("Create channel failed", 1),
        FATAL_ERROR("Common channel reused or OAF fatal error", 3),
        DEVICE_UNREACHABLE("Device unreachable", 10004),
        CHANNEL_ALREADY_EXIST("Channel already exist", 10005),
        PEERAGENT_NO_RESPONSE("PeerAgent no response", 10006),
        PEERAGENT_REJECTED("PeerAgent rejected", 10007),
        INVALID_PEERAGENT("Invalid peerAgent", 10008),
        TOO_FREQUENTLY("Send create channel request too frequently", 10009),
        SERVICE_LIMIT_REACHED("Service limit reached", 10010),
        CHANNELID_MISMATCH("Channel ID not matched", 10011),
        NETWORK_FAILURE("Network failure", 10012),
        ACC_DORMANT_FAILURE("Acc dormant failure", 10018),
        UNKNOWN("Unknown", -1);

        private final String a;
        private final int b;

        a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public static b a(a aVar) {
            return (b) ((HashMap) b.c).get(Integer.valueOf(aVar.b));
        }

        public static int b(a aVar) {
            return aVar.b;
        }
    }

    static {
        HashMap map = new HashMap();
        for (a aVar : a.values()) {
            map.put(Integer.valueOf(aVar.b), new b(aVar, aVar.a));
        }
        c = map;
        a.a(a.SUCCESS);
        a.a(a.SUCCESS_PROTOCOL_DEFAULT);
        d = a.a(a.FAILURE);
        a.a(a.FATAL_ERROR);
        a.a(a.DEVICE_UNREACHABLE);
        a.a(a.CHANNEL_ALREADY_EXIST);
        a.a(a.PEERAGENT_NO_RESPONSE);
        a.a(a.PEERAGENT_REJECTED);
        a.a(a.INVALID_PEERAGENT);
        a.a(a.TOO_FREQUENTLY);
        a.a(a.SERVICE_LIMIT_REACHED);
        a.a(a.CHANNELID_MISMATCH);
        a.a(a.NETWORK_FAILURE);
        a.a(a.ACC_DORMANT_FAILURE);
        e = a.a(a.UNKNOWN);
    }

    private b(a aVar, String str) {
        this.a = aVar;
        this.b = str;
    }

    public static b a(int i) {
        HashMap map = (HashMap) c;
        return map.containsKey(Integer.valueOf(i)) ? (b) map.get(Integer.valueOf(i)) : e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && b.class == obj.getClass()) {
            b bVar = (b) obj;
            if (Objects.equals(this.a, bVar.a) && Objects.equals(this.b, bVar.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b);
    }

    public String toString() {
        return this.b;
    }

    public int a() {
        return a.b(this.a);
    }
}
