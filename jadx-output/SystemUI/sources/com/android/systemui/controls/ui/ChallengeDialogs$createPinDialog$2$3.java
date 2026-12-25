package com.android.systemui.controls.ui;

import android.content.DialogInterface;
import android.view.View;
import android.widget.CheckBox;
import android.widget.EditText;
import com.android.systemui.R;
import com.android.systemui.controls.ui.ChallengeDialogs;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class ChallengeDialogs$createPinDialog$2$3 implements DialogInterface.OnShowListener {
    public /* synthetic */ int $instructions;
    public /* synthetic */ ChallengeDialogs.AnonymousClass1 $this_apply;
    public /* synthetic */ boolean $useAlphaNumeric;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.controls.ui.ChallengeDialogs$createPinDialog$2$3$1, reason: invalid class name */
    public final class AnonymousClass1 implements View.OnClickListener {
        public /* synthetic */ EditText $editText;
        public /* synthetic */ CheckBox $useAlphaCheckBox;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            ChallengeDialogs challengeDialogs = ChallengeDialogs.INSTANCE;
            EditText editText = this.$editText;
            boolean zIsChecked = this.$useAlphaCheckBox.isChecked();
            challengeDialogs.getClass();
            if (zIsChecked) {
                editText.setInputType(129);
            } else {
                editText.setInputType(18);
            }
        }
    }

    @Override // android.content.DialogInterface.OnShowListener
    public final void onShow(DialogInterface dialogInterface) {
        EditText editText = (EditText) this.$this_apply.requireViewById(R.id.controls_pin_input);
        editText.setHint(this.$instructions);
        CheckBox checkBox = (CheckBox) this.$this_apply.requireViewById(R.id.controls_pin_use_alpha);
        checkBox.setChecked(this.$useAlphaNumeric);
        ChallengeDialogs challengeDialogs = ChallengeDialogs.INSTANCE;
        boolean zIsChecked = checkBox.isChecked();
        challengeDialogs.getClass();
        if (zIsChecked) {
            editText.setInputType(129);
        } else {
            editText.setInputType(18);
        }
        CheckBox checkBox2 = (CheckBox) this.$this_apply.requireViewById(R.id.controls_pin_use_alpha);
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$editText = editText;
        anonymousClass1.$useAlphaCheckBox = checkBox;
        VarHandle.storeStoreFence();
        checkBox2.setOnClickListener(anonymousClass1);
        editText.requestFocus();
    }
}
