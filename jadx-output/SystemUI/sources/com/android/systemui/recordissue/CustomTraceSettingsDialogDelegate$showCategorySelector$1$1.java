package com.android.systemui.recordissue;

import android.content.DialogInterface;
import java.util.Set;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$showCategorySelector$1$1 implements DialogInterface.OnMultiChoiceClickListener {
    public /* synthetic */ Set $checkedTitleSuffixes;
    public /* synthetic */ Set $newTags;
    public /* synthetic */ String[] $titles;

    @Override // android.content.DialogInterface.OnMultiChoiceClickListener
    public final void onClick(DialogInterface dialogInterface, int i, boolean z) {
        String str = this.$titles[i];
        String strSubstringBefore = StringsKt__StringsKt.substringBefore(str, IssueRecordingState.TAG_TITLE_DELIMITER, str);
        String str2 = this.$titles[i];
        String strSubstringAfter = StringsKt__StringsKt.substringAfter(str2, IssueRecordingState.TAG_TITLE_DELIMITER, str2);
        Set set = this.$newTags;
        if (z) {
            set.add(strSubstringBefore);
            this.$checkedTitleSuffixes.add(strSubstringAfter);
        } else {
            set.remove(strSubstringBefore);
            this.$checkedTitleSuffixes.remove(strSubstringAfter);
        }
    }
}
