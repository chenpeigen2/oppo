package com.oplus.splitscreen;

import android.content.Context;
import android.text.TextUtils;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitToggleHelper$$ExternalSyntheticLambda3 implements Runnable {
    public /* synthetic */ SplitToggleHelper f$0;
    public /* synthetic */ boolean f$1;
    public /* synthetic */ CharSequence f$2;
    public /* synthetic */ int f$3;

    @Override // java.lang.Runnable
    public final void run() {
        String string;
        SplitToggleHelper splitToggleHelper = this.f$0;
        boolean z = this.f$1;
        CharSequence charSequence = this.f$2;
        int i = this.f$3;
        if (z) {
            string = splitToggleHelper.mContext.getString(R.string.oplus_split_screen_for_hide_app_failed_to_dock_text);
        } else {
            boolean zIsEmpty = TextUtils.isEmpty(charSequence);
            Context context = splitToggleHelper.mContext;
            string = zIsEmpty ? context.getString(R.string.recents_incompatible_app_message) : String.format(context.getString(R.string.oplus_split_screen_failed_to_dock_text), charSequence);
        }
        splitToggleHelper.showToast(string, i);
    }
}
