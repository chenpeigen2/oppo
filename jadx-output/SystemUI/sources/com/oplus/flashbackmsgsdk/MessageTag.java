package com.oplus.flashbackmsgsdk;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public abstract class MessageTag {
    public static final List TAGS;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(1);
        arrayList.add(2);
        arrayList.add(4);
        arrayList.add(8);
        arrayList.add(16);
        arrayList.add(32);
        arrayList.add(64);
        arrayList.add(128);
        arrayList.add(256);
        TAGS = Collections.unmodifiableList(arrayList);
    }

    public static String tagToString(int i) {
        StringBuilder sb = new StringBuilder();
        if ((i & 1) != 0) {
            sb.append("default|");
        }
        if ((i & 2) != 0) {
            sb.append("text|");
        }
        if ((i & 4) != 0) {
            sb.append("button|");
        }
        if ((i & 8) != 0) {
            sb.append("media|");
        }
        if ((i & 16) != 0) {
            sb.append("common|");
        }
        if ((i & 32) != 0) {
            sb.append("takeout|");
        }
        if ((i & 64) != 0) {
            sb.append("taxi|");
        }
        if ((i & 128) != 0) {
            sb.append("bus|");
        }
        if ((i & 256) != 0) {
            sb.append("queue|");
        }
        if (sb.length() > 0) {
            sb.setLength(sb.length() - 1);
        }
        return sb.toString();
    }
}
