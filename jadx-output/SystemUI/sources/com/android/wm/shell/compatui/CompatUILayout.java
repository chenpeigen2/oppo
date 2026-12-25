package com.android.wm.shell.compatui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class CompatUILayout extends LinearLayout {
    private CompatUIWindowManager mWindowManager;

    public CompatUILayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$0(View view) {
        this.mWindowManager.onRestartButtonClicked();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ boolean lambda$onFinishInflate$1(View view) {
        this.mWindowManager.onRestartButtonLongClicked();
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$onFinishInflate$2(View view) {
        setSizeCompatHintVisibility(false);
    }

    private void setViewVisibility(int i, boolean z) {
        View viewFindViewById = findViewById(i);
        int i2 = z ? 0 : 8;
        if (viewFindViewById.getVisibility() == i2) {
            return;
        }
        viewFindViewById.setVisibility(i2);
    }

    public void inject(CompatUIWindowManager compatUIWindowManager) {
        this.mWindowManager = compatUIWindowManager;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        ImageButton imageButton = (ImageButton) findViewById(R.id.size_compat_restart_button);
        CompatUILayout$$ExternalSyntheticLambda0 compatUILayout$$ExternalSyntheticLambda0 = new CompatUILayout$$ExternalSyntheticLambda0(0);
        compatUILayout$$ExternalSyntheticLambda0.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnClickListener(compatUILayout$$ExternalSyntheticLambda0);
        CompatUILayout$$ExternalSyntheticLambda1 compatUILayout$$ExternalSyntheticLambda1 = new CompatUILayout$$ExternalSyntheticLambda1();
        compatUILayout$$ExternalSyntheticLambda1.f$0 = this;
        VarHandle.storeStoreFence();
        imageButton.setOnLongClickListener(compatUILayout$$ExternalSyntheticLambda1);
        LinearLayout linearLayout = (LinearLayout) findViewById(R.id.size_compat_hint);
        ((TextView) linearLayout.findViewById(R.id.compat_mode_hint_text)).setText(R.string.restart_button_description);
        CompatUILayout$$ExternalSyntheticLambda0 compatUILayout$$ExternalSyntheticLambda02 = new CompatUILayout$$ExternalSyntheticLambda0(1);
        compatUILayout$$ExternalSyntheticLambda02.f$0 = this;
        VarHandle.storeStoreFence();
        linearLayout.setOnClickListener(compatUILayout$$ExternalSyntheticLambda02);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.mWindowManager.relayout();
    }

    public void setRestartButtonVisibility(boolean z) {
        setViewVisibility(R.id.size_compat_restart_button, z);
        if (z) {
            return;
        }
        setSizeCompatHintVisibility(false);
    }

    public void setSizeCompatHintVisibility(boolean z) {
        setViewVisibility(R.id.size_compat_hint, z);
    }

    public CompatUILayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CompatUILayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public CompatUILayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
