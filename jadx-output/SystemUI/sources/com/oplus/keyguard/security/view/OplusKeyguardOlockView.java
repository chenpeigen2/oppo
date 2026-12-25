package com.oplus.keyguard.security.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class OplusKeyguardOlockView extends FrameLayout {
    private TextView appealButton;
    private TextView titleText;
    private TextView tpisText;
    private Button unlockButton;

    public OplusKeyguardOlockView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.titleText = (TextView) requireViewById(R.id.olock_title_text);
        this.tpisText = (TextView) requireViewById(R.id.olock_tips_text);
        this.unlockButton = (Button) requireViewById(R.id.olock_unlock_button);
        this.appealButton = (TextView) requireViewById(R.id.olock_appeal_button);
    }

    public final void setAppealButtonVisible(boolean z) {
        TextView textView = this.appealButton;
        if (textView != null) {
            textView.setVisibility(z ? 0 : 4);
        }
    }

    public final void setOlockTipsText(int i) {
        TextView textView = this.tpisText;
        if (textView != null) {
            textView.setText(i);
        }
    }

    public final void setUnlockListen(View.OnClickListener onClickListener) {
        Button button = this.unlockButton;
        if (button != null) {
            button.setOnClickListener(onClickListener);
        }
    }
}
