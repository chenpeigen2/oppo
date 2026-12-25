package com.android.systemui.logcat;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.os.RemoteException;
import android.os.UserHandle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.Slog;
import android.view.ContextThemeWrapper;
import android.view.InflateException;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.android.internal.annotations.VisibleForTesting;
import com.android.internal.app.ILogAccessDialogCallback;
import com.android.systemui.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class LogAccessDialogActivity extends Activity implements View.OnClickListener {
    public static final int DIALOG_TIME_OUT;
    public AlertDialog mAlert;
    public String mAlertBody;
    public AlertDialog.Builder mAlertDialog;
    public SpannableString mAlertLearnMore;
    public boolean mAlertLearnMoreLink;
    public String mAlertTitle;

    @VisibleForTesting
    protected View mAlertView;
    public ILogAccessDialogCallback mCallback;
    public final AnonymousClass1 mHandler = new Handler() { // from class: com.android.systemui.logcat.LogAccessDialogActivity.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            LogAccessDialogActivity logAccessDialogActivity;
            AlertDialog alertDialog;
            if (message.what == 0 && (alertDialog = (logAccessDialogActivity = LogAccessDialogActivity.this).mAlert) != null && alertDialog.isShowing()) {
                logAccessDialogActivity.mAlert.dismiss();
                logAccessDialogActivity.declineLogAccess();
            }
        }
    };
    public String mPackageName;
    public int mUid;

    static {
        DIALOG_TIME_OUT = Build.IS_DEBUGGABLE ? 60000 : 300000;
    }

    public final void declineLogAccess() {
        try {
            this.mCallback.declineAccessForClient(this.mUid, this.mPackageName);
        } catch (RemoteException unused) {
            finish();
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        try {
            if (view.getId() == R.id.log_access_dialog_allow_button) {
                this.mCallback.approveAccessForClient(this.mUid, this.mPackageName);
            } else if (view.getId() == R.id.log_access_dialog_deny_button) {
                declineLogAccess();
            }
        } catch (RemoteException unused) {
        } catch (Throwable th) {
            this.mAlert.dismiss();
            throw th;
        }
        this.mAlert.dismiss();
    }

    @Override // android.app.Activity
    public final void onCreate(Bundle bundle) throws Resources.NotFoundException {
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            Slog.e("LogAccessDialogActivity", "Intent is null");
        } else {
            ILogAccessDialogCallback iLogAccessDialogCallbackAsInterface = ILogAccessDialogCallback.Stub.asInterface(intent.getExtras().getBinder("EXTRA_CALLBACK"));
            this.mCallback = iLogAccessDialogCallbackAsInterface;
            if (iLogAccessDialogCallbackAsInterface == null) {
                Slog.e("LogAccessDialogActivity", "Missing callback");
            } else {
                String stringExtra = intent.getStringExtra("android.intent.extra.PACKAGE_NAME");
                this.mPackageName = stringExtra;
                if (stringExtra == null || stringExtra.length() == 0) {
                    Slog.e("LogAccessDialogActivity", "Missing package name extra");
                } else {
                    if (intent.hasExtra("android.intent.extra.UID")) {
                        int intExtra = intent.getIntExtra("android.intent.extra.UID", 0);
                        this.mUid = intExtra;
                        try {
                            String str = this.mPackageName;
                            PackageManager packageManager = getPackageManager();
                            this.mAlertTitle = getString(R.string.log_access_confirmation_title, packageManager.getApplicationInfoAsUser(str, 268435456, UserHandle.getUserId(intExtra)).loadLabel(packageManager));
                            this.mAlertBody = getString(R.string.log_access_confirmation_body);
                            boolean z = getResources().getBoolean(R.bool.log_access_confirmation_learn_more_as_link);
                            this.mAlertLearnMoreLink = z;
                            if (z) {
                                SpannableString spannableString = new SpannableString(getString(R.string.log_access_confirmation_learn_more));
                                this.mAlertLearnMore = spannableString;
                                spannableString.setSpan(new URLSpan(getString(R.string.log_access_confirmation_learn_more_url)), 0, this.mAlertLearnMore.length(), 33);
                            } else {
                                this.mAlertLearnMore = new SpannableString(getString(R.string.log_access_confirmation_learn_more_at, new Object[]{getString(R.string.log_access_confirmation_learn_more_url)}));
                            }
                            View viewInflate = LayoutInflater.from(new ContextThemeWrapper(this, R.style.LogAccessDialogTheme)).inflate(R.layout.log_access_user_consent_dialog_permission, (ViewGroup) null);
                            if (viewInflate == null) {
                                throw new InflateException();
                            }
                            ((TextView) viewInflate.findViewById(R.id.log_access_dialog_title)).setText(this.mAlertTitle);
                            if (TextUtils.isEmpty(this.mAlertLearnMore)) {
                                ((TextView) viewInflate.findViewById(R.id.log_access_dialog_body)).setText(this.mAlertBody);
                            } else {
                                ((TextView) viewInflate.findViewById(R.id.log_access_dialog_body)).setText(TextUtils.concat(this.mAlertBody, "\n\n", this.mAlertLearnMore));
                                if (this.mAlertLearnMoreLink) {
                                    ((TextView) viewInflate.findViewById(R.id.log_access_dialog_body)).setMovementMethod(LinkMovementMethod.getInstance());
                                }
                            }
                            ((Button) viewInflate.findViewById(R.id.log_access_dialog_allow_button)).setOnClickListener(this);
                            ((Button) viewInflate.findViewById(R.id.log_access_dialog_deny_button)).setOnClickListener(this);
                            this.mAlertView = viewInflate;
                            AlertDialog.Builder builder = new AlertDialog.Builder(this, R.style.LogAccessDialogTheme);
                            this.mAlertDialog = builder;
                            builder.setView(this.mAlertView);
                            AlertDialog.Builder builder2 = this.mAlertDialog;
                            LogAccessDialogActivity$$ExternalSyntheticLambda0 logAccessDialogActivity$$ExternalSyntheticLambda0 = new LogAccessDialogActivity$$ExternalSyntheticLambda0();
                            logAccessDialogActivity$$ExternalSyntheticLambda0.f$0 = this;
                            VarHandle.storeStoreFence();
                            builder2.setOnCancelListener(logAccessDialogActivity$$ExternalSyntheticLambda0);
                            AlertDialog.Builder builder3 = this.mAlertDialog;
                            LogAccessDialogActivity$$ExternalSyntheticLambda1 logAccessDialogActivity$$ExternalSyntheticLambda1 = new LogAccessDialogActivity$$ExternalSyntheticLambda1();
                            logAccessDialogActivity$$ExternalSyntheticLambda1.f$0 = this;
                            VarHandle.storeStoreFence();
                            builder3.setOnDismissListener(logAccessDialogActivity$$ExternalSyntheticLambda1);
                            AlertDialog alertDialogCreate = this.mAlertDialog.create();
                            this.mAlert = alertDialogCreate;
                            alertDialogCreate.getWindow().setHideOverlayWindows(true);
                            this.mAlert.show();
                            sendEmptyMessageDelayed(0, DIALOG_TIME_OUT);
                            return;
                        } catch (PackageManager.NameNotFoundException e) {
                            Slog.e("LogAccessDialogActivity", "Unable to fetch label of package " + this.mPackageName, e);
                            declineLogAccess();
                            finish();
                            return;
                        }
                    }
                    Slog.e("LogAccessDialogActivity", "Missing EXTRA_UID");
                }
            }
        }
        Slog.e("LogAccessDialogActivity", "Invalid Intent extras, finishing");
        finish();
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        AlertDialog alertDialog = this.mAlert;
        if (alertDialog != null && alertDialog.isShowing()) {
            this.mAlert.dismiss();
        }
        this.mAlert = null;
        super.onDestroy();
    }

    @Override // android.app.Activity
    public final void onStop() {
        AlertDialog alertDialog;
        super.onStop();
        if (isChangingConfigurations() || (alertDialog = this.mAlert) == null) {
            return;
        }
        alertDialog.cancel();
    }
}
