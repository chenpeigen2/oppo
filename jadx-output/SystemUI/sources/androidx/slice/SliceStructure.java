package androidx.slice;

import android.net.Uri;
import java.util.Iterator;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class SliceStructure {
    public String mStructure;
    public Uri mUri;

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static void getStructure(SliceItem sliceItem, StringBuilder sb) {
        String format = sliceItem.getFormat();
        switch (format.hashCode()) {
            case -1422950858:
                if (format.equals("action")) {
                    sb.append('a');
                    if ("range".equals(sliceItem.getSubType())) {
                        sb.append('r');
                    }
                    getStructure(sliceItem.getSlice(), sb);
                    break;
                }
                break;
            case -1377881982:
                format.equals("bundle");
                break;
            case 104431:
                format.equals("int");
                break;
            case 3327612:
                format.equals("long");
                break;
            case 3556653:
                if (format.equals("text")) {
                    sb.append('t');
                    break;
                }
                break;
            case 100313435:
                if (format.equals("image")) {
                    sb.append('i');
                    break;
                }
                break;
            case 100358090:
                format.equals("input");
                break;
            case 109526418:
                if (format.equals("slice")) {
                    getStructure(sliceItem.getSlice(), sb);
                    break;
                }
                break;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof SliceStructure) {
            return this.mStructure.equals(((SliceStructure) obj).mStructure);
        }
        return false;
    }

    public Uri getUri() {
        return this.mUri;
    }

    public final int hashCode() {
        return this.mStructure.hashCode();
    }

    public static void getStructure(Slice slice, StringBuilder sb) {
        sb.append("s{");
        Iterator<SliceItem> it = slice.getItems().iterator();
        while (it.hasNext()) {
            getStructure(it.next(), sb);
        }
        sb.append("}");
    }
}
