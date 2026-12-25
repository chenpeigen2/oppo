package com.oplus.ocs.icdf;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class c {
    public static final Map<Integer, c> c;
    public static final c d;
    private final a a;
    private final String b;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public enum a {
        SUCCESS("Find peerAgent success", 0),
        FAILURE("Find peerAgent failed", 1),
        SERVICE_NOT_FOUND("Remote does not provide this service", 10002),
        SERVICE_NOT_REGISTERED("Service not registered, try findPeerAgent later", 10004),
        DEVICE_NOT_CONNECTED("Device not connected", 10001),
        TIME_OUT("Find peerAgent time out", 10010),
        TOO_FREQUENTLY("Send request too frequently", 10003),
        UNKNOWN("Unknown", -1);

        private final String a;
        private final int b;

        a(String str, int i) {
            this.a = str;
            this.b = i;
        }

        public static c a(a aVar) {
            return (c) ((HashMap) c.c).get(Integer.valueOf(aVar.b));
        }
    }

    static {
        HashMap map = new HashMap();
        for (a aVar : a.values()) {
            map.put(Integer.valueOf(aVar.b), new c(aVar, aVar.a));
        }
        c = map;
        a.a(a.SUCCESS);
        a.a(a.FAILURE);
        a.a(a.SERVICE_NOT_FOUND);
        a.a(a.SERVICE_NOT_REGISTERED);
        a.a(a.DEVICE_NOT_CONNECTED);
        a.a(a.TIME_OUT);
        a.a(a.TOO_FREQUENTLY);
        d = a.a(a.UNKNOWN);
    }

    private c(a aVar, String str) {
        this.b = str;
        this.a = aVar;
    }

    public static c a(int i) {
        HashMap map = (HashMap) c;
        return map.containsKey(Integer.valueOf(i)) ? (c) map.get(Integer.valueOf(i)) : d;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && c.class == obj.getClass()) {
            c cVar = (c) obj;
            if (Objects.equals(this.a, cVar.a) && Objects.equals(this.b, cVar.b)) {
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
}
