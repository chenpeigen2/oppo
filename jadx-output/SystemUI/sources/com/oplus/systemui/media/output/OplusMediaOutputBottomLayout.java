package com.oplus.systemui.media.output;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import com.android.systemui.R;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusMediaOutputBottomLayout extends LinearLayout {
    public View divider;
    public Button leftButton;
    public Button rightButton;

    public /* synthetic */ OplusMediaOutputBottomLayout(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        this.leftButton = (Button) findViewById(R.id.warning_fix_button);
        this.rightButton = (Button) findViewById(android.R.id.button1);
        this.divider = findViewById(R.id.qs_detail_button_divider);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void refreshDividerVisibility() {
        /*
            r4 = this;
            android.view.View r0 = r4.divider
            r1 = 0
            if (r0 != 0) goto L6
            r0 = r1
        L6:
            android.widget.Button r2 = r4.leftButton
            if (r2 != 0) goto Lb
            r2 = r1
        Lb:
            int r2 = r2.getVisibility()
            r3 = 0
            if (r2 != 0) goto L20
            android.widget.Button r4 = r4.rightButton
            if (r4 != 0) goto L17
            goto L18
        L17:
            r1 = r4
        L18:
            int r4 = r1.getVisibility()
            if (r4 != 0) goto L20
            r4 = 1
            goto L21
        L20:
            r4 = r3
        L21:
            if (r4 == 0) goto L24
            goto L26
        L24:
            r3 = 8
        L26:
            r0.setVisibility(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.oplus.systemui.media.output.OplusMediaOutputBottomLayout.refreshDividerVisibility():void");
    }

    public final void setButtonPadding(int i) {
        Button button = this.leftButton;
        if (button == null) {
            button = null;
        }
        button.setPadding(button.getPaddingLeft(), button.getPaddingTop(), button.getPaddingRight(), i);
        Button button2 = this.rightButton;
        Button button3 = button2 != null ? button2 : null;
        button3.setPadding(button3.getPaddingLeft(), button3.getPaddingTop(), button3.getPaddingRight(), i);
    }

    public final void setLeftButton(String str, View.OnClickListener onClickListener) {
        Button button = this.leftButton;
        if (button == null) {
            button = null;
        }
        button.setVisibility(0);
        Button button2 = this.leftButton;
        if (button2 == null) {
            button2 = null;
        }
        button2.setText(str);
        Button button3 = this.leftButton;
        (button3 != null ? button3 : null).setOnClickListener(onClickListener);
        refreshDividerVisibility();
    }

    public final void setRightButton(String str, View.OnClickListener onClickListener) {
        Button button = this.rightButton;
        if (button == null) {
            button = null;
        }
        button.setVisibility(0);
        Button button2 = this.rightButton;
        if (button2 == null) {
            button2 = null;
        }
        button2.setText(str);
        Button button3 = this.rightButton;
        (button3 != null ? button3 : null).setOnClickListener(onClickListener);
        refreshDividerVisibility();
    }

    public OplusMediaOutputBottomLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public OplusMediaOutputBottomLayout(Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
    }
}
