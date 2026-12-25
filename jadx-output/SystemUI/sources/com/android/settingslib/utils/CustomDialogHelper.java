package com.android.settingslib.utils;

import android.app.AlertDialog;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public class CustomDialogHelper {
    public final Button mBackButton;
    public final LinearLayout mCustomLayout;
    public final Dialog mDialog;
    public final ImageView mDialogIcon;
    public final TextView mDialogMessage;
    public final TextView mDialogTitle;
    public final Button mNegativeButton;
    public final Button mPositiveButton;

    public CustomDialogHelper(Context context) {
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.dialog_with_icon, (ViewGroup) null);
        this.mDialogIcon = (ImageView) viewInflate.findViewById(R.id.dialog_with_icon_icon);
        this.mDialogTitle = (TextView) viewInflate.findViewById(R.id.dialog_with_icon_title);
        this.mDialogMessage = (TextView) viewInflate.findViewById(R.id.dialog_with_icon_message);
        this.mCustomLayout = (LinearLayout) viewInflate.findViewById(R.id.custom_layout);
        this.mPositiveButton = (Button) viewInflate.findViewById(R.id.button_ok);
        this.mNegativeButton = (Button) viewInflate.findViewById(R.id.button_cancel);
        this.mBackButton = (Button) viewInflate.findViewById(R.id.button_back);
        AlertDialog alertDialogCreate = new AlertDialog.Builder(context).setView(viewInflate).setCancelable(true).create();
        this.mDialog = alertDialogCreate;
        alertDialogCreate.getWindow().setSoftInputMode(4);
    }

    public Dialog getDialog() {
        return this.mDialog;
    }

    public CustomDialogHelper setBackButtonText(int i) {
        this.mBackButton.setText(i);
        return this;
    }

    public final void setButton(int i, int i2, View.OnClickListener onClickListener) {
        if (i == 4) {
            this.mBackButton.setText(i2);
            this.mBackButton.setVisibility(0);
            this.mBackButton.setOnClickListener(onClickListener);
        } else if (i == 5) {
            this.mNegativeButton.setText(i2);
            this.mNegativeButton.setVisibility(0);
            this.mNegativeButton.setOnClickListener(onClickListener);
        } else {
            if (i != 6) {
                return;
            }
            this.mPositiveButton.setText(i2);
            this.mPositiveButton.setVisibility(0);
            this.mPositiveButton.setOnClickListener(onClickListener);
        }
    }

    public CustomDialogHelper setButtonEnabled(boolean z) {
        Button button = this.mPositiveButton;
        if (z) {
            button.setAlpha(1.0f);
        } else {
            button.setAlpha(0.5f);
        }
        this.mPositiveButton.setEnabled(z);
        return this;
    }

    public CustomDialogHelper setIcon(Drawable drawable) {
        this.mDialogIcon.setImageDrawable(drawable);
        return this;
    }

    public CustomDialogHelper setMessage(int i) {
        this.mDialogMessage.setText(i);
        return this;
    }

    public CustomDialogHelper setMessagePadding(int i) {
        this.mDialogMessage.setPadding(i, i, i, i);
        return this;
    }

    public CustomDialogHelper setNegativeButtonText(int i) {
        this.mNegativeButton.setText(i);
        return this;
    }

    public CustomDialogHelper setPositiveButtonText(int i) {
        this.mPositiveButton.setText(i);
        return this;
    }

    public CustomDialogHelper setTitle(int i) {
        this.mDialogTitle.setText(i);
        return this;
    }

    public final void setVisibility(int i, boolean z) {
        int i2 = z ? 0 : 8;
        if (i == 0) {
            this.mDialogIcon.setVisibility(i2);
            return;
        }
        if (i == 1) {
            this.mDialogTitle.setVisibility(i2);
            return;
        }
        if (i == 2) {
            this.mDialogMessage.setVisibility(i2);
            return;
        }
        if (i == 4) {
            this.mBackButton.setVisibility(i2);
        } else if (i == 5) {
            this.mNegativeButton.setVisibility(i2);
        } else {
            if (i != 6) {
                return;
            }
            this.mPositiveButton.setVisibility(i2);
        }
    }

    public CustomDialogHelper setMessage(CharSequence charSequence) {
        this.mDialogMessage.setText(charSequence);
        return this;
    }

    public CustomDialogHelper setTitle(CharSequence charSequence) {
        this.mDialogTitle.setText(charSequence);
        return this;
    }
}
