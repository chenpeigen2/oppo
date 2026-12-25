package com.android.systemui.statusbar.notification.icon.ui.viewbinder;

import android.util.IndentingPrintWriter;
import com.android.systemui.CoreStartable;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class StatusBarIconViewBindingFailureTracker implements CoreStartable {
    private Collection<String> aodFailures = CollectionsKt__CollectionsKt.emptyList();
    private Collection<String> statusBarFailures = CollectionsKt__CollectionsKt.emptyList();
    private Collection<String> shelfFailures = CollectionsKt__CollectionsKt.emptyList();

    @Override // com.android.systemui.CoreStartable, com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Collection<String> collection = this.aodFailures;
        indentingPrintWriterAsIndenting.append("AOD Icon binding failures:").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collection.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = collection.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
            indentingPrintWriterAsIndenting.decreaseIndent();
            Collection<String> collection2 = this.statusBarFailures;
            indentingPrintWriterAsIndenting.append("Status Bar Icon binding failures:").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collection2.size());
            indentingPrintWriterAsIndenting.increaseIndent();
            try {
                Iterator<T> it2 = collection2.iterator();
                while (it2.hasNext()) {
                    indentingPrintWriterAsIndenting.println(it2.next());
                }
                indentingPrintWriterAsIndenting.decreaseIndent();
                Collection<String> collection3 = this.shelfFailures;
                indentingPrintWriterAsIndenting.append("Shelf Icon binding failures:").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(collection3.size());
                indentingPrintWriterAsIndenting.increaseIndent();
                try {
                    Iterator<T> it3 = collection3.iterator();
                    while (it3.hasNext()) {
                        indentingPrintWriterAsIndenting.println(it3.next());
                    }
                } finally {
                }
            } finally {
            }
        } finally {
        }
    }

    public final Collection<String> getAodFailures() {
        return this.aodFailures;
    }

    public final Collection<String> getShelfFailures() {
        return this.shelfFailures;
    }

    public final Collection<String> getStatusBarFailures() {
        return this.statusBarFailures;
    }

    public final void setAodFailures(Collection<String> collection) {
        this.aodFailures = collection;
    }

    public final void setShelfFailures(Collection<String> collection) {
        this.shelfFailures = collection;
    }

    public final void setStatusBarFailures(Collection<String> collection) {
        this.statusBarFailures = collection;
    }

    @Override // com.android.systemui.CoreStartable
    public final void start() {
    }
}
