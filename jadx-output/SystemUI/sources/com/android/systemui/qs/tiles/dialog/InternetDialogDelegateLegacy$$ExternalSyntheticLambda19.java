package com.android.systemui.qs.tiles.dialog;

import android.graphics.drawable.Drawable;
import android.text.Html;
import android.text.TextUtils;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final /* synthetic */ class InternetDialogDelegateLegacy$$ExternalSyntheticLambda19 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ Object f$0;
    public /* synthetic */ Object f$1;

    public /* synthetic */ InternetDialogDelegateLegacy$$ExternalSyntheticLambda19(int i) {
        this.$r8$classId = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                ((ImageView) this.f$0).setImageDrawable((Drawable) this.f$1);
                break;
            case 1:
                InternetDialogDelegateLegacy internetDialogDelegateLegacy = (InternetDialogDelegateLegacy) this.f$0;
                String str = (String) this.f$1;
                boolean zIsEmpty = TextUtils.isEmpty(str);
                TextView textView = internetDialogDelegateLegacy.mMobileSummaryText;
                if (!zIsEmpty) {
                    textView.setText(Html.fromHtml(str, 0));
                    internetDialogDelegateLegacy.mMobileSummaryText.setBreakStrategy(0);
                    internetDialogDelegateLegacy.mMobileSummaryText.setVisibility(0);
                    break;
                } else {
                    textView.setVisibility(8);
                    break;
                }
            default:
                String str2 = (String) this.f$0;
                TextView textView2 = (TextView) this.f$1;
                if (!TextUtils.isEmpty(str2)) {
                    textView2.setText(Html.fromHtml(str2, 0));
                    textView2.setBreakStrategy(0);
                    textView2.setTextAppearance(R.style.TextAppearance_InternetDialog_Active);
                    break;
                }
                break;
        }
    }
}
