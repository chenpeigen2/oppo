package androidx.slice;

import android.app.PendingIntent;
import android.content.Context;
import android.net.Uri;
import androidx.car.app.serialization.Bundler$$ExternalSyntheticOutline0;
import androidx.compose.runtime.OpaqueKey$$ExternalSyntheticOutline0;
import androidx.core.graphics.drawable.IconCompat;
import androidx.versionedparcelable.CustomVersionedParcelable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Set;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class Slice extends CustomVersionedParcelable {
    public static final String[] NO_HINTS = new String[0];
    public static final SliceItem[] NO_ITEMS = new SliceItem[0];
    public SliceSpec mSpec = null;
    public SliceItem[] mItems = NO_ITEMS;
    public String[] mHints = NO_HINTS;
    public String mUri = null;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api23Impl {
        public static <T> T getSystemService(Context context, Class<T> cls) {
            return (T) context.getSystemService(cls);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public abstract class Api28Impl {
        public static android.app.slice.Slice bindSlice(android.app.slice.SliceManager sliceManager, Uri uri, Set<android.app.slice.SliceSpec> set) {
            return sliceManager.bindSlice(uri, set);
        }
    }

    public static void appendHints(StringBuilder sb, String[] strArr) {
        if (strArr == null || strArr.length == 0) {
            return;
        }
        sb.append('(');
        int length = strArr.length - 1;
        for (int i = 0; i < length; i++) {
            sb.append(strArr[i]);
            sb.append(", ");
        }
        sb.append(strArr[length]);
        sb.append(")");
    }

    public static boolean isValidIcon(IconCompat iconCompat) {
        if (iconCompat == null) {
            return false;
        }
        if (iconCompat.mType != 2 || iconCompat.getResId() != 0) {
            return true;
        }
        Slice$$ExternalSyntheticBUOutline0.m(iconCompat.getResId(), "Failed to add icon, invalid resource id: ");
        return false;
    }

    public String[] getHintArray() {
        return this.mHints;
    }

    public List<String> getHints() {
        return Arrays.asList(this.mHints);
    }

    public SliceItem[] getItemArray() {
        return this.mItems;
    }

    public List<SliceItem> getItems() {
        return Arrays.asList(this.mItems);
    }

    public SliceSpec getSpec() {
        return this.mSpec;
    }

    public Uri getUri() {
        return Uri.parse(this.mUri);
    }

    public final String toString(String str) {
        StringBuilder sbM16m = Bundler$$ExternalSyntheticOutline0.m16m(str, "Slice ");
        String[] strArr = this.mHints;
        if (strArr.length > 0) {
            appendHints(sbM16m, strArr);
            sbM16m.append(' ');
        }
        sbM16m.append('[');
        sbM16m.append(this.mUri);
        sbM16m.append("] {\n");
        String strConcat = str.concat("  ");
        int i = 0;
        while (true) {
            SliceItem[] sliceItemArr = this.mItems;
            if (i >= sliceItemArr.length) {
                return OpaqueKey$$ExternalSyntheticOutline0.m(sbM16m, str, '}');
            }
            sbM16m.append(sliceItemArr[i].toString(strConcat));
            i++;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Builder {
        public int mChildId;
        public SliceSpec mSpec;
        public final Uri mUri;
        public final ArrayList mItems = new ArrayList();
        public final ArrayList mHints = new ArrayList();

        public Builder(Builder builder) {
            this.mUri = builder.getChildUri();
        }

        private Uri getChildUri() {
            Uri.Builder builderAppendPath = this.mUri.buildUpon().appendPath("_gen");
            int i = this.mChildId;
            this.mChildId = i + 1;
            return builderAppendPath.appendPath(String.valueOf(i)).build();
        }

        public final void addAction(PendingIntent pendingIntent, Slice slice, String str) {
            pendingIntent.getClass();
            slice.getClass();
            this.mItems.add(new SliceItem(pendingIntent, slice, str, slice.getHintArray()));
        }

        public final void addHints(String... strArr) {
            this.mHints.addAll(Arrays.asList(strArr));
        }

        public final void addIcon(IconCompat iconCompat, String str, List list) {
            iconCompat.getClass();
            if (Slice.isValidIcon(iconCompat)) {
                addIcon(iconCompat, str, (String[]) list.toArray(new String[list.size()]));
            }
        }

        public final void addInt(String str, int i, String... strArr) {
            this.mItems.add(new SliceItem(Integer.valueOf(i), "int", str, strArr));
        }

        public final void addItem(SliceItem sliceItem) {
            this.mItems.add(sliceItem);
        }

        public final void addSubSlice(Slice slice, String str) {
            slice.getClass();
            this.mItems.add(new SliceItem(slice, "slice", str, slice.getHintArray()));
        }

        public final void addText(CharSequence charSequence, String str, String... strArr) {
            this.mItems.add(new SliceItem(charSequence, "text", str, strArr));
        }

        public final void addTimestamp(long j, String str, String... strArr) {
            this.mItems.add(new SliceItem(Long.valueOf(j), "long", str, strArr));
        }

        public final Slice build() {
            ArrayList arrayList = this.mItems;
            ArrayList arrayList2 = this.mHints;
            String[] strArr = (String[]) arrayList2.toArray(new String[arrayList2.size()]);
            Uri uri = this.mUri;
            SliceSpec sliceSpec = this.mSpec;
            Slice slice = new Slice();
            slice.mSpec = null;
            slice.mItems = Slice.NO_ITEMS;
            slice.mUri = null;
            slice.mHints = strArr;
            slice.mItems = (SliceItem[]) arrayList.toArray(new SliceItem[arrayList.size()]);
            slice.mUri = uri.toString();
            slice.mSpec = sliceSpec;
            return slice;
        }

        public Builder setSpec(SliceSpec sliceSpec) {
            this.mSpec = sliceSpec;
            return this;
        }

        public Builder(Uri uri) {
            this.mUri = uri;
        }

        public final void addIcon(IconCompat iconCompat, String str, String... strArr) {
            iconCompat.getClass();
            if (Slice.isValidIcon(iconCompat)) {
                this.mItems.add(new SliceItem(iconCompat, "image", str, strArr));
            }
        }
    }

    public final String toString() {
        return toString("");
    }
}
