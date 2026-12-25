package kotlin.text;

import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.lang.invoke.VarHandle;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class StringsKt__IndentKt extends StringsKt__AppendableKt {
    public static String prependIndent(String str, String str2) {
        Sequence sequenceLineSequence = StringsKt__StringsKt.lineSequence(str);
        StringsKt__IndentKt$$ExternalSyntheticLambda0 stringsKt__IndentKt$$ExternalSyntheticLambda0 = new StringsKt__IndentKt$$ExternalSyntheticLambda0(0);
        stringsKt__IndentKt$$ExternalSyntheticLambda0.f$0 = str2;
        VarHandle.storeStoreFence();
        return SequencesKt___SequencesKt.joinToString(SequencesKt___SequencesKt.map(sequenceLineSequence, stringsKt__IndentKt$$ExternalSyntheticLambda0), OplusKeyguardSimInputViewController.LINE_BREAKS, (62 & 2) != 0 ? "" : null, (62 & 4) == 0 ? ")" : "", -1, "...", null);
    }

    public static final String replaceIndent(String str, String str2) {
        Function1 stringsKt__IndentKt$$ExternalSyntheticLambda1;
        Object objDrop;
        List<String> listLines = StringsKt__StringsKt.lines(str);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLines) {
            if (!StringsKt__StringsKt.isBlank((String) obj)) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj2 = arrayList.get(i2);
            i2++;
            String str3 = (String) obj2;
            int length = str3.length();
            int length2 = 0;
            while (true) {
                if (length2 >= length) {
                    length2 = -1;
                    break;
                }
                if (!CharsKt__CharJVMKt.isWhitespace(str3.charAt(length2))) {
                    break;
                }
                length2++;
            }
            if (length2 == -1) {
                length2 = str3.length();
            }
            arrayList2.add(Integer.valueOf(length2));
        }
        Integer num = (Integer) CollectionsKt___CollectionsKt.minOrNull((Iterable) arrayList2);
        int iIntValue = num != null ? num.intValue() : 0;
        int size2 = (listLines.size() * str2.length()) + str.length();
        if (str2.length() == 0) {
            stringsKt__IndentKt$$ExternalSyntheticLambda1 = new StringsKt__IndentKt$$ExternalSyntheticLambda1();
        } else {
            StringsKt__IndentKt$$ExternalSyntheticLambda0 stringsKt__IndentKt$$ExternalSyntheticLambda0 = new StringsKt__IndentKt$$ExternalSyntheticLambda0(1);
            stringsKt__IndentKt$$ExternalSyntheticLambda0.f$0 = str2;
            VarHandle.storeStoreFence();
            stringsKt__IndentKt$$ExternalSyntheticLambda1 = stringsKt__IndentKt$$ExternalSyntheticLambda0;
        }
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listLines);
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it = listLines.iterator();
        while (true) {
            String str4 = null;
            if (!it.hasNext()) {
                return ((StringBuilder) CollectionsKt___CollectionsKt.joinTo$default(arrayList3, new StringBuilder(size2), OplusKeyguardSimInputViewController.LINE_BREAKS, null, 124)).toString();
            }
            Object next = it.next();
            int i3 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            String str5 = (String) next;
            if (((i != 0 && i != lastIndex) || !StringsKt__StringsKt.isBlank(str5)) && ((objDrop = StringsKt___StringsKt.drop(str5, iIntValue)) == null || (str4 = (String) stringsKt__IndentKt$$ExternalSyntheticLambda1.invoke(objDrop)) == null)) {
                str4 = str5;
            }
            if (str4 != null) {
                arrayList3.add(str4);
            }
            i = i3;
        }
    }

    public static final String replaceIndentByMargin(String str, String str2, String str3) {
        Function1 stringsKt__IndentKt$$ExternalSyntheticLambda1;
        String str4;
        if (StringsKt__StringsKt.isBlank(str3)) {
            Path$$ExternalSyntheticBUOutline0.m("marginPrefix must be non-blank string.");
            return null;
        }
        List<String> listLines = StringsKt__StringsKt.lines(str);
        int size = (listLines.size() * str2.length()) + str.length();
        if (str2.length() == 0) {
            stringsKt__IndentKt$$ExternalSyntheticLambda1 = new StringsKt__IndentKt$$ExternalSyntheticLambda1();
        } else {
            StringsKt__IndentKt$$ExternalSyntheticLambda0 stringsKt__IndentKt$$ExternalSyntheticLambda0 = new StringsKt__IndentKt$$ExternalSyntheticLambda0(1);
            stringsKt__IndentKt$$ExternalSyntheticLambda0.f$0 = str2;
            VarHandle.storeStoreFence();
            stringsKt__IndentKt$$ExternalSyntheticLambda1 = stringsKt__IndentKt$$ExternalSyntheticLambda0;
        }
        int lastIndex = CollectionsKt__CollectionsKt.getLastIndex(listLines);
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : listLines) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
                throw null;
            }
            String str5 = (String) obj;
            if ((i == 0 || i == lastIndex) && StringsKt__StringsKt.isBlank(str5)) {
                str5 = null;
            } else {
                int length = str5.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length) {
                        i3 = -1;
                        break;
                    }
                    if (!CharsKt__CharJVMKt.isWhitespace(str5.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                Object objSubstring = (i3 != -1 && StringsKt__StringsJVMKt.startsWith(str5, str3, i3, false)) ? str5.substring(str3.length() + i3) : null;
                if (objSubstring != null && (str4 = (String) stringsKt__IndentKt$$ExternalSyntheticLambda1.invoke(objSubstring)) != null) {
                    str5 = str4;
                }
            }
            if (str5 != null) {
                arrayList.add(str5);
            }
            i = i2;
        }
        return ((StringBuilder) CollectionsKt___CollectionsKt.joinTo$default(arrayList, new StringBuilder(size), OplusKeyguardSimInputViewController.LINE_BREAKS, null, 124)).toString();
    }

    public static String trimIndent(String str) {
        return replaceIndent(str, "");
    }

    public static final String trimMargin(String str, String str2) {
        return replaceIndentByMargin(str, "", str2);
    }
}
