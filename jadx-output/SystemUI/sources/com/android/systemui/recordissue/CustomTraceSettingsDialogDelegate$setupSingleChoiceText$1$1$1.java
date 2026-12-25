package com.android.systemui.recordissue;

import android.content.DialogInterface;
import android.content.res.Resources;
import android.widget.TextView;
import com.oplus.keyguard.security.view.OplusKeyguardSimInputViewController;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class CustomTraceSettingsDialogDelegate$setupSingleChoiceText$1$1$1 implements DialogInterface.OnClickListener {
    public /* synthetic */ int $alertTitleRes;
    public /* synthetic */ String[] $names;
    public /* synthetic */ Consumer $onChosen;
    public /* synthetic */ TextView $this_setupSingleChoiceText;
    public /* synthetic */ List $values;

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) throws Resources.NotFoundException {
        TextView textView = this.$this_setupSingleChoiceText;
        textView.setText(textView.getResources().getString(this.$alertTitleRes) + OplusKeyguardSimInputViewController.LINE_BREAKS + this.$names[i]);
        this.$onChosen.accept(((ArrayList) this.$values).get(i));
        dialogInterface.dismiss();
    }
}
