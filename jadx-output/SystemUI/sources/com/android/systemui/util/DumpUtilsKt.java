package com.android.systemui.util;

import android.util.IndentingPrintWriter;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import com.android.systemui.Dumpable;
import com.android.systemui.accessibility.data.repository.UserA11yQsShortcutsRepository;
import com.android.systemui.recordissue.IssueRecordingState;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public abstract class DumpUtilsKt {
    public static final IndentingPrintWriter asIndenting(PrintWriter printWriter) {
        IndentingPrintWriter indentingPrintWriter = printWriter instanceof IndentingPrintWriter ? (IndentingPrintWriter) printWriter : null;
        return indentingPrintWriter == null ? new IndentingPrintWriter(printWriter) : indentingPrintWriter;
    }

    public static final <T extends Dumpable> void dumpCollection(IndentingPrintWriter indentingPrintWriter, String str, Collection<? extends T> collection) {
        indentingPrintWriter.append(str).append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collection.size());
        indentingPrintWriter.increaseIndent();
        try {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                ((Dumpable) it.next()).dump(indentingPrintWriter, new String[0]);
            }
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public static final <T> void printCollection(IndentingPrintWriter indentingPrintWriter, String str, Collection<? extends T> collection, Function2 function2) {
        indentingPrintWriter.append(str).append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collection.size());
        indentingPrintWriter.increaseIndent();
        try {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                function2.invoke(indentingPrintWriter, it.next());
            }
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public static final void printSection(IndentingPrintWriter indentingPrintWriter, String str, Function0 function0) {
        indentingPrintWriter.append(str).println(UserA11yQsShortcutsRepository.SETTING_SEPARATOR);
        indentingPrintWriter.increaseIndent();
        try {
            function0.invoke();
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public static final void println(IndentingPrintWriter indentingPrintWriter, String str, Object obj) {
        indentingPrintWriter.append(str).append('=').println(obj);
    }

    public static final String visibilityString(int i) {
        return i != 0 ? i != 4 ? i != 8 ? ListPopupWindow$$ExternalSyntheticOutline0.m(i, "unknown:") : "gone" : "invisible" : "visible";
    }

    public static final void withIncreasedIndent(IndentingPrintWriter indentingPrintWriter, Function0 function0) {
        indentingPrintWriter.increaseIndent();
        try {
            function0.invoke();
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public static final void withIncreasedIndent(IndentingPrintWriter indentingPrintWriter, Runnable runnable) {
        indentingPrintWriter.increaseIndent();
        try {
            runnable.run();
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }

    public static final <T> void printCollection(IndentingPrintWriter indentingPrintWriter, String str, Collection<? extends T> collection) {
        indentingPrintWriter.append(str).append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collection.size());
        indentingPrintWriter.increaseIndent();
        try {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                indentingPrintWriter.println(it.next());
            }
        } finally {
            indentingPrintWriter.decreaseIndent();
        }
    }
}
