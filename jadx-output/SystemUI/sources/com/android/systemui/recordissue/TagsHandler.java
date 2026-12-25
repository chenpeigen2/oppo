package com.android.systemui.recordissue;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.widget.ListPopupWindow$$ExternalSyntheticOutline0;
import androidx.fragment.app.Fragment$$ExternalSyntheticBUOutline0;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TagsHandler extends Handler {
    private final IssueRecordingState state;

    public TagsHandler(Looper looper, IssueRecordingState issueRecordingState) {
        super(looper);
        this.state = issueRecordingState;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        int i = message.what;
        if (3 != i) {
            Path$$ExternalSyntheticBUOutline0.m(ListPopupWindow$$ExternalSyntheticOutline0.m(i, "received unknown msg.what: "));
            return;
        }
        ArrayList<String> stringArrayList = message.getData().getStringArrayList("com.android.traceur.tags");
        ArrayList<String> stringArrayList2 = message.getData().getStringArrayList("com.android.traceur.tag_descriptions");
        if (stringArrayList == null || stringArrayList2 == null) {
            Fragment$$ExternalSyntheticBUOutline0.m("Neither keys: ", stringArrayList, ", nor values: ", stringArrayList2, " can be null");
            return;
        }
        IssueRecordingState issueRecordingState = this.state;
        List<Pair> listZip = CollectionsKt___CollectionsKt.zip(stringArrayList, stringArrayList2);
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listZip, 10));
        for (Pair pair : listZip) {
            arrayList.add(pair.getFirst() + IssueRecordingState.TAG_TITLE_DELIMITER + pair.getSecond());
        }
        issueRecordingState.setTagTitles(CollectionsKt___CollectionsKt.toSet(arrayList));
    }
}
