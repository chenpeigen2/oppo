package kotlin.io;

import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public abstract class FilesKt__FilePathComponentsKt {
    public static final File getRoot(File file) {
        return new File(getRootName(file));
    }

    public static final int getRootLength$FilesKt__FilePathComponentsKt(String str) {
        int iIndexOf$default;
        char c = File.separatorChar;
        int iIndexOf$default2 = StringsKt__StringsKt.indexOf$default((CharSequence) str, c, 0, false, 4);
        if (iIndexOf$default2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) str, c, 2, false, 4)) < 0) {
                return 1;
            }
            int iIndexOf$default3 = StringsKt__StringsKt.indexOf$default((CharSequence) str, c, iIndexOf$default + 1, false, 4);
            return iIndexOf$default3 >= 0 ? iIndexOf$default3 + 1 : str.length();
        }
        if (iIndexOf$default2 > 0 && str.charAt(iIndexOf$default2 - 1) == ':') {
            return iIndexOf$default2 + 1;
        }
        if (iIndexOf$default2 == -1 && StringsKt__StringsKt.endsWith((CharSequence) str, ':', false)) {
            return str.length();
        }
        return 0;
    }

    public static final String getRootName(File file) {
        return file.getPath().substring(0, getRootLength$FilesKt__FilePathComponentsKt(file.getPath()));
    }

    public static final boolean isRooted(File file) {
        return getRootLength$FilesKt__FilePathComponentsKt(file.getPath()) > 0;
    }

    public static final File subPath(File file, int i, int i2) {
        return toComponents(file).subPath(i, i2);
    }

    public static final FilePathComponents toComponents(File file) {
        List listEmptyList;
        String path = file.getPath();
        path.getClass();
        int rootLength$FilesKt__FilePathComponentsKt = getRootLength$FilesKt__FilePathComponentsKt(path);
        String strSubstring = path.substring(0, rootLength$FilesKt__FilePathComponentsKt);
        String strSubstring2 = path.substring(rootLength$FilesKt__FilePathComponentsKt);
        if (strSubstring2.length() == 0) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        } else {
            List listSplit = StringsKt__StringsKt.split(strSubstring2, new char[]{File.separatorChar}, false, (6 & 4) != 0 ? 0 : 2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit, 10));
            Iterator it = listSplit.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            listEmptyList = arrayList;
        }
        return new FilePathComponents(new File(strSubstring), listEmptyList);
    }
}
