package com.oplus.splitscreen;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class SplitToggleHelper$$ExternalSyntheticLambda6 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ SplitToggleHelper f$0;
    public /* synthetic */ Object f$1;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                Toast.makeText(this.f$0.mContext, (String) this.f$1, 0).show();
                break;
            default:
                SplitToggleHelper splitToggleHelper = this.f$0;
                CharSequence charSequence = (CharSequence) this.f$1;
                boolean zIsEmpty = TextUtils.isEmpty(charSequence);
                Context context = splitToggleHelper.mContext;
                splitToggleHelper.showToast(zIsEmpty ? context.getString(R.string.oplus_drag_app_has_opened_text) : String.format(context.getString(R.string.oplus_drag_app_has_opened_format_text), charSequence), 5);
                break;
        }
    }
}
