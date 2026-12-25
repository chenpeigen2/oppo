package com.android.systemui.recordissue;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.widget.TextView;
import com.android.systemui.R;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$showCategorySelector$1$2 implements DialogInterface.OnClickListener {
    public /* synthetic */ Set $checkedTitleSuffixes;
    public /* synthetic */ Set $newTags;
    public /* synthetic */ TextView $root;
    public /* synthetic */ CustomTraceSettingsDialogDelegate this$0;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        TextView textView = this.$root;
        textView.setText(textView.getContext().getResources().getString(R.string.categories) + OplusKeyguardSimInputViewController.LINE_BREAKS + CollectionsKt___CollectionsKt.joinToString$default(this.$checkedTitleSuffixes, null, null, null, null, 63));
        this.this$0.builder.tags = this.$newTags;
    }
}
