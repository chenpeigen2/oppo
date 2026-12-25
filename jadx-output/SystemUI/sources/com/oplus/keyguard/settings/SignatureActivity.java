package com.oplus.keyguard.settings;

import android.content.DialogInterface;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.Editable;
import android.view.View;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.Button;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import com.android.internal.widget.LockPatternUtils;
import com.android.keyguard.KeyguardUpdateMonitor;
import com.android.systemui.R;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUIEditText;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.theme.COUIThemeOverlay;
import com.oplus.systemui.keyguard.domain.quickaffordance.util.AppInfoUtil;
import com.oplusos.keyguard.utils.KgdLogUtil;
import java.lang.invoke.VarHandle;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class SignatureActivity extends AppCompatActivity {
    private static final String ACTION_SIGNATURE_SETTINGS = "com.oplus.systemui.action.SignatureActivity";
    public static final Companion Companion = new Companion();
    private static final String INTENT_KEY_MESSAGE = "intent_key_message";
    private static final String SIGNATURE_KEY_DATA = "signature_key_data";
    private static final String TAG = "SignatureActivity";
    public int currentUiMode;
    private AlertDialog editSignatureDialog;
    private COUIAlertDialogBuilder editSignatureDialogBuilder;
    private final Lazy lockPatternUtils$delegate;
    private String callerPkg = "";
    private String editCurrentSignatureInfo = "";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.settings.SignatureActivity$showEditSignatureDialog$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public /* synthetic */ SignatureActivity this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.setResult(-1, new Intent().putExtra(SignatureActivity.SIGNATURE_KEY_DATA, this.this$0.editCurrentSignatureInfo));
            this.this$0.finish();
            this.this$0.overridePendingTransition(0, R.anim.coui_bottom_dialog_exit);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.oplus.keyguard.settings.SignatureActivity$showEditSignatureDialog$3, reason: invalid class name */
    public final class AnonymousClass3 implements View.OnClickListener {
        public /* synthetic */ SignatureActivity this$0;

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            AlertDialog alertDialog = this.this$0.editSignatureDialog;
            View viewFindViewById = alertDialog != null ? alertDialog.findViewById(R.id.input_first) : null;
            if ((viewFindViewById instanceof COUIInputView) && SignatureActivity.access$confirmUiToSetOwnerInfo(this.this$0, (COUIInputView) viewFindViewById)) {
                this.this$0.dismiss$1();
            }
        }
    }

    public SignatureActivity() {
        SignatureActivity$$ExternalSyntheticLambda0 signatureActivity$$ExternalSyntheticLambda0 = new SignatureActivity$$ExternalSyntheticLambda0();
        signatureActivity$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.lockPatternUtils$delegate = LazyKt__LazyJVMKt.lazy(signatureActivity$$ExternalSyntheticLambda0);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean access$confirmUiToSetOwnerInfo(com.oplus.keyguard.settings.SignatureActivity r5, com.coui.appcompat.edittext.COUIInputView r6) throws android.content.res.Resources.NotFoundException {
        /*
            com.coui.appcompat.edittext.COUIEditText r0 = r6.getEditText()
            android.text.Editable r0 = r0.getText()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            java.lang.String r1 = "confirmUiToSetOwnerInfo signatureInfo = "
            java.lang.String r1 = r1.concat(r0)
            java.lang.String r2 = "SignatureActivity"
            com.oplusos.keyguard.utils.KgdLogUtil.i(r2, r1)
            kotlin.ranges.IntRange r1 = kotlin.text.StringsKt__StringsKt.getIndices(r0)
            boolean r3 = r1 instanceof java.util.Collection
            r4 = 1
            if (r3 == 0) goto L2a
            r3 = r1
            java.util.Collection r3 = (java.util.Collection) r3
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L2a
            goto L43
        L2a:
            kotlin.collections.IntIterator r1 = r1.iterator()
        L2e:
            boolean r3 = r1.hasNext()
            if (r3 == 0) goto L43
            int r3 = r1.nextInt()
            char r3 = r0.charAt(r3)
            boolean r3 = kotlin.text.CharsKt__CharJVMKt.isWhitespace(r3)
            if (r3 != 0) goto L2e
            goto L8e
        L43:
            int r1 = r0.length()
            if (r1 <= 0) goto L8e
            android.content.res.Resources r5 = r5.getResources()
            r0 = 2131954156(0x7f1309ec, float:1.9544803E38)
            java.lang.String r5 = r5.getString(r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "confirmUiToSetOwnerInfo showError = "
            r0.<init>(r1)
            r0.append(r5)
            java.lang.String r0 = r0.toString()
            com.oplusos.keyguard.utils.KgdLogUtil.i(r2, r0)
            r6.setEnableError(r4)
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            com.coui.appcompat.edittext.COUIEditText r1 = r6.mEditText
            r2 = 0
            if (r0 == 0) goto L75
            r1.setErrorState(r2)
            goto L81
        L75:
            r1.setErrorState(r4)
            boolean r0 = r6.mEnableError
            if (r0 == 0) goto L81
            android.widget.TextView r0 = r6.mErrorText
            r0.setVisibility(r2)
        L81:
            android.widget.TextView r0 = r6.mErrorText
            r0.setText(r5)
            com.coui.appcompat.edittext.COUIEditText r5 = r6.getEditText()
            showSoftInput(r5)
            return r2
        L8e:
            r5.setOwnerInfoEnable(r4)
            r5.setOwnerInfo(r0)
            java.lang.String r6 = r5.editCurrentSignatureInfo
            kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            r5.editCurrentSignatureInfo = r0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.keyguard.settings.SignatureActivity.access$confirmUiToSetOwnerInfo(com.oplus.keyguard.settings.SignatureActivity, com.coui.appcompat.edittext.COUIInputView):boolean");
    }

    private final int getCurrentUser() {
        return KeyguardUpdateMonitor.getCurrentUser();
    }

    private final LockPatternUtils getLockPatternUtils() {
        return (LockPatternUtils) this.lockPatternUtils$delegate.getValue();
    }

    private final String getOwnerInfo() {
        return getLockPatternUtils().isOwnerInfoEnabled(getCurrentUser()) ? getLockPatternUtils().getOwnerInfo(getCurrentUser()) : "";
    }

    private final void setOwnerInfo(String str) {
        getLockPatternUtils().setOwnerInfo(str, getCurrentUser());
    }

    private final void setOwnerInfoEnable(boolean z) {
        getLockPatternUtils().setOwnerInfoEnabled(z, getCurrentUser());
    }

    public static void showSoftInput(COUIEditText cOUIEditText) {
        cOUIEditText.setFocusable(true);
        cOUIEditText.setFocusableInTouchMode(true);
        cOUIEditText.requestFocus();
        Object systemService = cOUIEditText.getContext().getSystemService("input_method");
        InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
        if (inputMethodManager != null) {
            inputMethodManager.showSoftInput(cOUIEditText, 1);
        }
    }

    public final void dismiss$1() {
        KgdLogUtil.i(TAG, "dismiss");
        AlertDialog alertDialog = this.editSignatureDialog;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
        this.editSignatureDialog = null;
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) throws PackageManager.NameNotFoundException {
        super.onConfigurationChanged(configuration);
        int i = configuration.uiMode & 48;
        if (this.currentUiMode != i) {
            this.currentUiMode = i;
            AlertDialog alertDialog = this.editSignatureDialog;
            if (alertDialog == null || !alertDialog.isShowing()) {
                return;
            }
            dismiss$1();
            showEditSignatureDialog();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        COUIThemeOverlay.getInstance().applyThemeOverlays(this);
        Intent intent = getIntent();
        KgdLogUtil.i(TAG, "checkStartActivityValid:" + intent.getAction());
        if (Intrinsics.areEqual(intent.getAction(), ACTION_SIGNATURE_SETTINGS)) {
            String callingPackage = getCallingPackage();
            this.callerPkg = callingPackage;
            if (!AppInfoUtil.isValidCaller(this, callingPackage)) {
                this.callerPkg = "";
                Intent intent2 = new Intent();
                intent2.putExtra(INTENT_KEY_MESSAGE, "Fail to launch Activity");
                setResult(0, intent2);
                KgdLogUtil.e(TAG, "Fail to launch Activity");
                finish();
                return;
            }
            Intent intent3 = new Intent();
            intent3.putExtra(INTENT_KEY_MESSAGE, "Launch Activity successfully");
            setResult(-1, intent3);
        }
        this.currentUiMode = getResources().getConfiguration().uiMode & 48;
        showEditSignatureDialog();
    }

    public final void showEditSignatureDialog() {
        Button button;
        KgdLogUtil.i(TAG, "showEditSignatureDialog");
        COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this, R.style.COUIAlertDialog_SingleEdit);
        cOUIAlertDialogBuilder.setTitle(R.string.kgd_signature_title_tips);
        cOUIAlertDialogBuilder.setMessage(R.string.kgd_signature_message_tips);
        cOUIAlertDialogBuilder.m8901setPositiveButton(R.string.kgd_signature_edit_finish, (DialogInterface.OnClickListener) null);
        SignatureActivity$showEditSignatureDialog$1$1 signatureActivity$showEditSignatureDialog$1$1 = new SignatureActivity$showEditSignatureDialog$1$1();
        signatureActivity$showEditSignatureDialog$1$1.this$0 = this;
        VarHandle.storeStoreFence();
        cOUIAlertDialogBuilder.m8897setNegativeButton(R.string.kgd_signature_edit_cancel, (DialogInterface.OnClickListener) signatureActivity$showEditSignatureDialog$1$1);
        cOUIAlertDialogBuilder.setCancelable(true);
        cOUIAlertDialogBuilder.setView(R.layout.oplus_setting_signature_alert_dialog_layout);
        this.editSignatureDialogBuilder = cOUIAlertDialogBuilder;
        AlertDialog alertDialogCreate = cOUIAlertDialogBuilder.create();
        this.editSignatureDialog = alertDialogCreate;
        if (alertDialogCreate != null) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            alertDialogCreate.setOnDismissListener(anonymousClass2);
        }
        AlertDialog alertDialog = this.editSignatureDialog;
        if (alertDialog != null) {
            alertDialog.show();
        }
        COUIAlertDialogBuilder cOUIAlertDialogBuilder2 = this.editSignatureDialogBuilder;
        if (cOUIAlertDialogBuilder2 != null) {
            cOUIAlertDialogBuilder2.updateViewAfterShown();
        }
        AlertDialog alertDialog2 = this.editSignatureDialog;
        if (alertDialog2 != null && (button = alertDialog2.mAlert.mButtonPositive) != null) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3();
            anonymousClass3.this$0 = this;
            VarHandle.storeStoreFence();
            button.setOnClickListener(anonymousClass3);
        }
        AlertDialog alertDialog3 = this.editSignatureDialog;
        if (alertDialog3 != null) {
            KgdLogUtil.i(TAG, "autoShowKeyboard");
            String ownerInfo = getOwnerInfo();
            View viewFindViewById = alertDialog3.findViewById(R.id.input_first);
            this.editCurrentSignatureInfo = ownerInfo;
            if (viewFindViewById instanceof COUIInputView) {
                COUIInputView cOUIInputView = (COUIInputView) viewFindViewById;
                COUIEditText editText = cOUIInputView.getEditText();
                cOUIInputView.getEditText().setTextDirection(1);
                cOUIInputView.getEditText().setText(Editable.Factory.getInstance().newEditable(ownerInfo));
                SignatureActivity$autoShowKeyboard$1$1 signatureActivity$autoShowKeyboard$1$1 = new SignatureActivity$autoShowKeyboard$1$1();
                signatureActivity$autoShowKeyboard$1$1.this$0 = this;
                signatureActivity$autoShowKeyboard$1$1.$view = (COUIInputView) viewFindViewById;
                VarHandle.storeStoreFence();
                editText.setOnEditorActionListener(signatureActivity$autoShowKeyboard$1$1);
                cOUIInputView.setHint(getResources().getString(R.string.kgd_signature_edit_tips));
                showSoftInput(cOUIInputView.getEditText());
            }
            Window window = alertDialog3.getWindow();
            if (window != null) {
                window.setSoftInputMode(5);
            }
        }
    }
}
