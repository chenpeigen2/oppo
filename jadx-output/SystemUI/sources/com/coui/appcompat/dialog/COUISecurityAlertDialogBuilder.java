package com.coui.appcompat.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import android.window.OnBackInvokedDispatcher;
import androidx.appcompat.app.AlertDialog;
import com.android.launcher3.icons.IconProvider$$ExternalSyntheticOutline0;
import com.android.systemui.R;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.clickablespan.COUIClickableSpan;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.systemui.statusbar.notification.power.OplusPowerUI;
import com.oplus.systemui.statusbar.notification.power.OplusPowerUI$$ExternalSyntheticLambda1;
import com.oplusos.systemui.common.feature.FeatureOption;
import com.oplusos.systemui.common.util.LogUtil;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUISecurityAlertDialogBuilder extends COUIAlertDialogBuilder {
    public CharSequence mCheckBoxString;
    public final Context mContext;
    public AlertDialog mDialog;
    public boolean mHasCheckBox;
    public boolean mIsChecked;
    public boolean mIsShowStatementText;
    public int mLinkId;
    public DialogInterface.OnKeyListener mOnKeyListener;
    public OnLinkTextClickListener mOnLinkTextClickListener;
    public OnSelectedListener mOnSelectedListener;
    public COUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0 mPredictiveBackCallback;
    public int mStatementId;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnKeyListener {
        public /* synthetic */ COUISecurityAlertDialogBuilder this$0;

        @Override // android.content.DialogInterface.OnKeyListener
        public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
            AlertDialog alertDialog;
            COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder;
            OnSelectedListener onSelectedListener;
            if (i != 4) {
                return false;
            }
            if (keyEvent.getAction() == 1 && (alertDialog = this.this$0.mDialog) != null && alertDialog.isShowing() && (onSelectedListener = (cOUISecurityAlertDialogBuilder = this.this$0).mOnSelectedListener) != null) {
                onSelectedListener.onSelected(-2, cOUISecurityAlertDialogBuilder.mIsChecked);
            }
            return true;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder$2, reason: invalid class name */
    public final class AnonymousClass2 implements View.OnAttachStateChangeListener {
        public /* synthetic */ COUISecurityAlertDialogBuilder this$0;

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            this.this$0.unregisterPredictiveBackCallback();
            view.removeOnAttachStateChangeListener(this);
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder$3, reason: invalid class name */
    public final class AnonymousClass3 implements COUIClickableSpan.SpannableStrClickListener, COUICheckBox.OnStateChangeListener {
        public /* synthetic */ COUISecurityAlertDialogBuilder this$0;

        @Override // com.coui.appcompat.clickablespan.COUIClickableSpan.SpannableStrClickListener
        public void onClick() {
            OnLinkTextClickListener onLinkTextClickListener = this.this$0.mOnLinkTextClickListener;
            if (onLinkTextClickListener != null) {
                OplusPowerUI oplusPowerUI = ((OplusPowerUI$$ExternalSyntheticLambda1) onLinkTextClickListener).f$0;
                Context context = oplusPowerUI.mContext;
                try {
                    Intent intent = new Intent();
                    intent.setAction(FeatureOption.INSTANCE.getGetGoAfterServiceInCN() ? "com.oplus.afterserviceinfo.OPLUS_AFTER_SERVICE" : "com.oplus.afterservice.AFTER_SERVICE_ACT");
                    intent.addFlags(268435456);
                    intent.addFlags(67108864);
                    context.startActivity(intent);
                } catch (Exception e) {
                    LogUtil.e(LogUtil.TAG_COMMON, "Notification--Util", e.getMessage());
                }
                AlertDialog alertDialog = oplusPowerUI.mNonOriginalDialog;
                if (alertDialog != null) {
                    alertDialog.dismiss();
                    oplusPowerUI.mNonOriginalDialog = null;
                }
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder$4, reason: invalid class name */
    public final class AnonymousClass4 implements View.OnTouchListener {
        public /* synthetic */ int val$termsIndex;
        public /* synthetic */ int val$termsLength;

        @Override // android.view.View.OnTouchListener
        public final boolean onTouch(View view, MotionEvent motionEvent) {
            if (!(view instanceof TextView)) {
                return false;
            }
            int actionMasked = motionEvent.getActionMasked();
            int offsetForPosition = ((TextView) view).getOffsetForPosition(motionEvent.getX(), motionEvent.getY());
            int i = this.val$termsIndex;
            boolean z = offsetForPosition <= i || offsetForPosition >= i + this.val$termsLength;
            if (actionMasked != 0) {
                if (actionMasked == 1 || actionMasked == 3) {
                    view.setPressed(false);
                    view.postInvalidateDelayed(70L);
                }
            } else {
                if (z) {
                    return true;
                }
                view.setPressed(true);
                view.invalidate();
            }
            return false;
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUISecurityAlertDialogBuilder$6, reason: invalid class name */
    public final class AnonymousClass6 implements DialogInterface.OnClickListener {
        public /* synthetic */ COUISecurityAlertDialogBuilder this$0;

        @Override // android.content.DialogInterface.OnClickListener
        public final void onClick(DialogInterface dialogInterface, int i) {
            COUISecurityAlertDialogBuilder cOUISecurityAlertDialogBuilder = this.this$0;
            OnSelectedListener onSelectedListener = cOUISecurityAlertDialogBuilder.mOnSelectedListener;
            if (onSelectedListener != null) {
                onSelectedListener.onSelected(i, cOUISecurityAlertDialogBuilder.mIsChecked);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnLinkTextClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface OnSelectedListener {
        void onSelected(int i, boolean z);
    }

    public COUISecurityAlertDialogBuilder(Context context) {
        super(context, R.style.COUIAlertDialog_Security_Bottom);
        this.mHasCheckBox = true;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        this.mOnKeyListener = anonymousClass1;
        this.mContext = context;
        this.mCheckBoxString = context.getString(R.string.coui_security_alertdialog_checkbox_msg);
    }

    private DialogInterface.OnClickListener getDefaultButtonClickListener() {
        AnonymousClass6 anonymousClass6 = new AnonymousClass6();
        anonymousClass6.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass6;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog create() {
        super.setOnKeyListener(this.mOnKeyListener);
        AlertDialog alertDialogCreate = super.create();
        this.mDialog = alertDialogCreate;
        return alertDialogCreate;
    }

    public final void initView() throws Resources.NotFoundException {
        TextView textView;
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog != null) {
            View viewFindViewById = alertDialog.findViewById(android.R.id.message);
            if (viewFindViewById instanceof TextView) {
                ((TextView) viewFindViewById).setTextSize(0, (int) COUIChangeTextUtil.getSuitableFontSize(this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_alert_dialog_builder_message_text_size), this.mContext.getResources().getConfiguration().fontScale, 5));
            }
        }
        AlertDialog alertDialog2 = this.mDialog;
        if (alertDialog2 != null && (textView = (TextView) alertDialog2.findViewById(R.id.coui_security_alertdialog_statement)) != null) {
            if (this.mIsShowStatementText) {
                int i = this.mLinkId;
                Context context = this.mContext;
                String string = i <= 0 ? context.getString(R.string.coui_security_alertdailog_privacy) : context.getString(i);
                int i2 = this.mStatementId;
                Context context2 = this.mContext;
                String string2 = i2 <= 0 ? context2.getString(R.string.coui_security_alertdailog_statement, string) : context2.getString(i2, string);
                int iIndexOf = string2.indexOf(string);
                int length = string.length();
                textView.setVisibility(0);
                textView.setHighlightColor(0);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string2);
                COUIClickableSpan cOUIClickableSpan = new COUIClickableSpan(this.mContext);
                AnonymousClass3 anonymousClass3 = new AnonymousClass3();
                anonymousClass3.this$0 = this;
                VarHandle.storeStoreFence();
                cOUIClickableSpan.setStatusBarClickListener(anonymousClass3);
                spannableStringBuilder.setSpan(cOUIClickableSpan, iIndexOf, iIndexOf + length, 33);
                textView.setText(spannableStringBuilder);
                textView.setMovementMethod(LinkMovementMethod.getInstance());
                AnonymousClass4 anonymousClass4 = new AnonymousClass4();
                anonymousClass4.val$termsIndex = iIndexOf;
                anonymousClass4.val$termsLength = length;
                VarHandle.storeStoreFence();
                textView.setOnTouchListener(anonymousClass4);
            } else {
                textView.setVisibility(8);
            }
        }
        AlertDialog alertDialog3 = this.mDialog;
        if (alertDialog3 == null) {
            return;
        }
        View viewFindViewById2 = alertDialog3.findViewById(R.id.coui_security_alert_dialog_checkbox);
        if (viewFindViewById2 instanceof COUICheckBox) {
            if (!this.mHasCheckBox) {
                viewFindViewById2.setVisibility(8);
                return;
            }
            viewFindViewById2.setVisibility(0);
            COUICheckBox cOUICheckBox = (COUICheckBox) viewFindViewById2;
            cOUICheckBox.setChecked(this.mIsChecked);
            cOUICheckBox.setText(this.mCheckBoxString);
            cOUICheckBox.setTextSize(0, COUIChangeTextUtil.getSuitableFontSize(this.mContext.getResources().getDimensionPixelSize(R.dimen.coui_security_alert_dialog_checkbox_text_size), this.mContext.getResources().getConfiguration().fontScale, 5));
            AnonymousClass3 anonymousClass32 = new AnonymousClass3();
            anonymousClass32.this$0 = this;
            VarHandle.storeStoreFence();
            cOUICheckBox.setOnStateChangeListener(anonymousClass32);
        }
    }

    public COUISecurityAlertDialogBuilder setCheckBoxString(int i) {
        this.mCheckBoxString = this.mContext.getString(i);
        return this;
    }

    public COUISecurityAlertDialogBuilder setChecked(boolean z) {
        this.mIsChecked = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder setHasCheckBox(boolean z) {
        this.mHasCheckBox = z;
        return this;
    }

    public COUISecurityAlertDialogBuilder setNegativeString(CharSequence charSequence) {
        m8898setNegativeButton(charSequence, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setNeutralString(CharSequence charSequence) {
        m8900setNeutralButton(charSequence, getDefaultButtonClickListener());
        return this;
    }

    @Override // androidx.appcompat.app.AlertDialog.Builder
    public COUISecurityAlertDialogBuilder setOnKeyListener(DialogInterface.OnKeyListener onKeyListener) {
        this.mOnKeyListener = onKeyListener;
        super.setOnKeyListener(onKeyListener);
        return this;
    }

    public COUISecurityAlertDialogBuilder setOnLinkTextClickListener(OnLinkTextClickListener onLinkTextClickListener) {
        this.mOnLinkTextClickListener = onLinkTextClickListener;
        return this;
    }

    public COUISecurityAlertDialogBuilder setOnSelectedListener(OnSelectedListener onSelectedListener) {
        this.mOnSelectedListener = onSelectedListener;
        return this;
    }

    public COUISecurityAlertDialogBuilder setPositiveString(CharSequence charSequence) {
        m8902setPositiveButton(charSequence, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setShowStatementText(boolean z) {
        this.mIsShowStatementText = z;
        return this;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder, androidx.appcompat.app.AlertDialog.Builder
    public final AlertDialog show() throws Resources.NotFoundException {
        this.mDialog = super.show();
        initView();
        return this.mDialog;
    }

    public final void unregisterPredictiveBackCallback() {
        AlertDialog alertDialog;
        if (this.mPredictiveBackCallback == null || (alertDialog = this.mDialog) == null) {
            return;
        }
        OnBackInvokedDispatcher onBackInvokedDispatcher = alertDialog.getOnBackInvokedDispatcher();
        if (onBackInvokedDispatcher != null) {
            try {
                onBackInvokedDispatcher.unregisterOnBackInvokedCallback(this.mPredictiveBackCallback);
            } catch (Exception e) {
                IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("unregisterOnBackInvokedCallback fail,e:"), "COUISecurityBuilder");
            }
        }
        this.mPredictiveBackCallback = null;
    }

    @Override // com.coui.appcompat.dialog.COUIAlertDialogBuilder
    public final void updateViewAfterShown() throws Resources.NotFoundException {
        OnBackInvokedDispatcher onBackInvokedDispatcher;
        super.updateViewAfterShown();
        initView();
        AlertDialog alertDialog = this.mDialog;
        if (alertDialog == null || !alertDialog.isShowing() || this.mOnSelectedListener == null) {
            return;
        }
        unregisterPredictiveBackCallback();
        Window window = this.mDialog.getWindow();
        View decorView = window != null ? window.getDecorView() : null;
        if (decorView == null || (onBackInvokedDispatcher = this.mDialog.getOnBackInvokedDispatcher()) == null) {
            return;
        }
        this.mDialog.setCancelable(false);
        COUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0 cOUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0 = new COUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0();
        cOUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        this.mPredictiveBackCallback = cOUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0;
        try {
            onBackInvokedDispatcher.registerOnBackInvokedCallback(0, cOUISecurityAlertDialogBuilder$$ExternalSyntheticLambda0);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            decorView.addOnAttachStateChangeListener(anonymousClass2);
        } catch (Exception e) {
            IconProvider$$ExternalSyntheticOutline0.m(e, new StringBuilder("registerOnBackInvokedCallback fail,e:"), "COUISecurityBuilder");
            this.mPredictiveBackCallback = null;
        }
    }

    public COUISecurityAlertDialogBuilder setNegativeString(int i) {
        m8897setNegativeButton(i, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setNeutralString(int i) {
        m8899setNeutralButton(i, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setPositiveString(int i) {
        m8901setPositiveButton(i, getDefaultButtonClickListener());
        return this;
    }

    public COUISecurityAlertDialogBuilder setCheckBoxString(CharSequence charSequence) {
        this.mCheckBoxString = charSequence;
        return this;
    }
}
