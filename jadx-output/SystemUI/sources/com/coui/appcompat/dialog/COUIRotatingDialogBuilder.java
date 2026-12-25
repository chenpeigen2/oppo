package com.coui.appcompat.dialog;

import android.content.Context;
import android.content.DialogInterface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.android.systemui.R;
import com.coui.appcompat.textutil.COUIChangeTextUtil;
import com.oplus.anim.EffectiveAnimationView;
import java.lang.invoke.VarHandle;
import okio.Path$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class COUIRotatingDialogBuilder {
    public AlertDialog mAlertDialog;
    public final int mAnimationViewMaxSize;
    public boolean mBlurBackgroundWindow;
    public final Context mContext;
    public String mDialogTitle;
    public DialogInterface.OnDismissListener mDismissListener;
    public String mFileName;
    public final String mMessageText;
    public TextView mMessageView;
    public int mRawResource;
    public int mRepeatCount;
    public EffectiveAnimationView mRotatingAnimationView;
    public COUIAlertDialogBuilder mRotatingDialogBuilder;
    public DialogInterface.OnShowListener mShowListener;
    public int mStyle;

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIRotatingDialogBuilder$1, reason: invalid class name */
    public final class AnonymousClass1 implements DialogInterface.OnShowListener {
        public /* synthetic */ COUIRotatingDialogBuilder this$0;

        @Override // android.content.DialogInterface.OnShowListener
        public final void onShow(DialogInterface dialogInterface) {
            COUIRotatingDialogBuilder cOUIRotatingDialogBuilder = this.this$0;
            cOUIRotatingDialogBuilder.mRotatingAnimationView.setRepeatCount(cOUIRotatingDialogBuilder.mRepeatCount);
            this.this$0.mRotatingAnimationView.playAnimation();
            DialogInterface.OnShowListener onShowListener = this.this$0.mShowListener;
            if (onShowListener != null) {
                onShowListener.onShow(dialogInterface);
            }
        }
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.coui.appcompat.dialog.COUIRotatingDialogBuilder$2, reason: invalid class name */
    public final class AnonymousClass2 implements DialogInterface.OnDismissListener {
        public /* synthetic */ COUIRotatingDialogBuilder this$0;

        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            this.this$0.mRotatingAnimationView.pauseAnimation();
            DialogInterface.OnDismissListener onDismissListener = this.this$0.mDismissListener;
            if (onDismissListener != null) {
                onDismissListener.onDismiss(dialogInterface);
            }
        }
    }

    public COUIRotatingDialogBuilder(Context context, String str) {
        this.mRepeatCount = -1;
        this.mRawResource = -1;
        this.mFileName = null;
        this.mStyle = 0;
        this.mBlurBackgroundWindow = false;
        this.mContext = context;
        this.mMessageText = str;
        this.mAnimationViewMaxSize = context.getResources().getDimensionPixelSize(R.dimen.coui_spinner_loading_height);
    }

    public final AlertDialog create() {
        if (this.mRotatingDialogBuilder == null) {
            if (this.mStyle == 0) {
                this.mStyle = R.style.COUIAlertDialog_Rotating;
            }
            COUIAlertDialogBuilder cOUIAlertDialogBuilder = new COUIAlertDialogBuilder(this.mContext, this.mStyle);
            this.mRotatingDialogBuilder = cOUIAlertDialogBuilder;
            String str = this.mDialogTitle;
            if (str != null) {
                cOUIAlertDialogBuilder.setTitle((CharSequence) str);
            }
            this.mRotatingDialogBuilder.setBlurBackgroundDrawable(this.mBlurBackgroundWindow);
            AlertDialog alertDialogCreate = this.mRotatingDialogBuilder.create();
            this.mAlertDialog = alertDialogCreate;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1();
            anonymousClass1.this$0 = this;
            VarHandle.storeStoreFence();
            alertDialogCreate.setOnShowListener(anonymousClass1);
            AlertDialog alertDialog = this.mAlertDialog;
            AnonymousClass2 anonymousClass2 = new AnonymousClass2();
            anonymousClass2.this$0 = this;
            VarHandle.storeStoreFence();
            alertDialog.setOnDismissListener(anonymousClass2);
        }
        return this.mAlertDialog;
    }

    public EffectiveAnimationView getAnimationView() {
        return this.mRotatingAnimationView;
    }

    public TextView getMessageView() {
        return this.mMessageView;
    }

    public COUIRotatingDialogBuilder setBlurBackgroundWindow(boolean z) {
        this.mBlurBackgroundWindow = z;
        return this;
    }

    public COUIRotatingDialogBuilder setDialogTitle(int i) {
        setDialogTitle(this.mContext.getString(i));
        return this;
    }

    public COUIRotatingDialogBuilder setDismissListener(DialogInterface.OnDismissListener onDismissListener) {
        this.mDismissListener = onDismissListener;
        return this;
    }

    public COUIRotatingDialogBuilder setFileName(String str) {
        this.mFileName = str;
        return this;
    }

    public COUIRotatingDialogBuilder setLayoutParamsMaxSize(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        int i = this.mAnimationViewMaxSize;
        layoutParams.width = i;
        layoutParams.height = i;
        view.setLayoutParams(layoutParams);
        return this;
    }

    @Deprecated
    public COUIRotatingDialogBuilder setLayoutParamsWrapContent(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.width = -2;
        layoutParams.height = -2;
        view.setLayoutParams(layoutParams);
        return this;
    }

    public COUIRotatingDialogBuilder setRawResource(int i) {
        this.mRawResource = i;
        return this;
    }

    public COUIRotatingDialogBuilder setRepeatCount(int i) {
        this.mRepeatCount = i;
        return this;
    }

    public COUIRotatingDialogBuilder setShowListener(DialogInterface.OnShowListener onShowListener) {
        this.mShowListener = onShowListener;
        return this;
    }

    public void setStyle(int i) {
        this.mStyle = i;
    }

    public final AlertDialog show() {
        AlertDialog alertDialogCreate = create();
        alertDialogCreate.show();
        this.mRotatingDialogBuilder.updateViewAfterShown();
        View decorView = alertDialogCreate.getWindow().getDecorView();
        this.mRotatingAnimationView = (EffectiveAnimationView) decorView.findViewById(R.id.progress);
        TextView textView = (TextView) decorView.findViewById(R.id.progress_tips);
        this.mMessageView = textView;
        String str = this.mMessageText;
        if (str != null) {
            textView.setText(str);
            COUIChangeTextUtil.adaptFontSize(this.mMessageView, 4);
        }
        EffectiveAnimationView effectiveAnimationView = this.mRotatingAnimationView;
        if (effectiveAnimationView != null) {
            int i = this.mRawResource;
            if (i != -1 && this.mFileName != null) {
                Path$$ExternalSyntheticBUOutline0.m("mRawResource and mFileName cannot be used at the same time. Please use only one at once.");
                return null;
            }
            if (i != -1) {
                effectiveAnimationView.setAnimation(i);
                setLayoutParamsMaxSize(this.mRotatingAnimationView);
                return alertDialogCreate;
            }
            String str2 = this.mFileName;
            if (str2 != null) {
                effectiveAnimationView.setAnimation(str2);
                setLayoutParamsMaxSize(this.mRotatingAnimationView);
            }
        }
        return alertDialogCreate;
    }

    public COUIRotatingDialogBuilder setDialogTitle(String str) {
        this.mDialogTitle = str;
        return this;
    }

    public COUIRotatingDialogBuilder(Context context) {
        this(context, null);
    }
}
