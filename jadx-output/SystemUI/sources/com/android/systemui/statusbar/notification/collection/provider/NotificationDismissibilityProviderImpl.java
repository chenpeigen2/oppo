package com.android.systemui.statusbar.notification.collection.provider;

import android.util.IndentingPrintWriter;
import com.android.systemui.Dumpable;
import com.android.systemui.dump.DumpManager;
import com.android.systemui.recordissue.IssueRecordingState;
import com.android.systemui.util.DumpUtilsKt;
import java.io.PrintWriter;
import java.util.Iterator;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class NotificationDismissibilityProviderImpl implements NotificationDismissibilityProvider, Dumpable {
    public static final Companion Companion = new Companion();
    private static final String TAG = "NotificationDismissibilityProvider";
    private volatile Set<String> nonDismissableEntryKeys;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* loaded from: classes4.dex */
    public final class Companion {
    }

    public NotificationDismissibilityProviderImpl(DumpManager dumpManager) {
        dumpManager.registerNormalDumpable(TAG, this);
        this.nonDismissableEntryKeys = SetsKt__SetsKt.emptySet();
    }

    public static /* synthetic */ void getNonDismissableEntryKeys$annotations() {
    }

    @Override // com.android.systemui.Dumpable
    public void dump(PrintWriter printWriter, String[] strArr) {
        IndentingPrintWriter indentingPrintWriterAsIndenting = DumpUtilsKt.asIndenting(printWriter);
        Set<String> set = this.nonDismissableEntryKeys;
        indentingPrintWriterAsIndenting.append("non-dismissible entries").append((CharSequence) IssueRecordingState.TAG_TITLE_DELIMITER).println(set.size());
        indentingPrintWriterAsIndenting.increaseIndent();
        try {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                indentingPrintWriterAsIndenting.println(it.next());
            }
        } finally {
            indentingPrintWriterAsIndenting.decreaseIndent();
        }
    }

    public final Set<String> getNonDismissableEntryKeys() {
        return this.nonDismissableEntryKeys;
    }

    @Override // com.android.systemui.statusbar.notification.collection.provider.NotificationDismissibilityProvider
    public boolean isDismissable(String str) {
        return !this.nonDismissableEntryKeys.contains(str);
    }

    public final synchronized void update(Set<String> set) {
        this.nonDismissableEntryKeys = CollectionsKt___CollectionsKt.toSet(set);
    }
}
