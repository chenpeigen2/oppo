package com.android.wm.shell.compatui;

import android.annotation.Nullable;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
public class RestartDialogLayout extends ConstraintLayout implements DialogContainerSupplier {
    private Drawable mBackgroundDim;
    private View mDialogContainer;
    private TextView mDialogTitle;

    public RestartDialogLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$onFinishInflate$2(View view) {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setRestartOnClickListener$1(Consumer consumer, CheckBox checkBox, View view) {
        consumer.accept(Boolean.valueOf(checkBox.isChecked()));
    }

    @Override // com.android.wm.shell.compatui.DialogContainerSupplier
    public Drawable getBackgroundDimDrawable() {
        return this.mBackgroundDim;
    }

    @Override // com.android.wm.shell.compatui.DialogContainerSupplier
    public View getDialogContainerView() {
        return this.mDialogContainer;
    }

    public TextView getDialogTitle() {
        return this.mDialogTitle;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        View viewFindViewById = findViewById(R.id.letterbox_restart_dialog_checkbox_container);
        CheckBox checkBox = (CheckBox) findViewById(R.id.letterbox_restart_dialog_checkbox);
        this.mDialogContainer = findViewById(R.id.letterbox_restart_dialog_container);
        this.mDialogTitle = (TextView) findViewById(R.id.letterbox_restart_dialog_title);
        Drawable drawableMutate = getBackground().mutate();
        this.mBackgroundDim = drawableMutate;
        drawableMutate.setAlpha(0);
        this.mDialogContainer.setOnClickListener(new RestartDialogLayout$$ExternalSyntheticLambda2());
        RestartDialogLayout$$ExternalSyntheticLambda1 restartDialogLayout$$ExternalSyntheticLambda1 = new RestartDialogLayout$$ExternalSyntheticLambda1(1);
        restartDialogLayout$$ExternalSyntheticLambda1.f$0 = checkBox;
        VarHandle.storeStoreFence();
        viewFindViewById.setOnClickListener(restartDialogLayout$$ExternalSyntheticLambda1);
    }

    public void setDismissOnClickListener(@Nullable Runnable runnable) {
        RestartDialogLayout$$ExternalSyntheticLambda1 restartDialogLayout$$ExternalSyntheticLambda1;
        if (runnable == null) {
            restartDialogLayout$$ExternalSyntheticLambda1 = null;
        } else {
            RestartDialogLayout$$ExternalSyntheticLambda1 restartDialogLayout$$ExternalSyntheticLambda12 = new RestartDialogLayout$$ExternalSyntheticLambda1(0);
            restartDialogLayout$$ExternalSyntheticLambda12.f$0 = runnable;
            VarHandle.storeStoreFence();
            restartDialogLayout$$ExternalSyntheticLambda1 = restartDialogLayout$$ExternalSyntheticLambda12;
        }
        findViewById(R.id.letterbox_restart_dialog_dismiss_button).setOnClickListener(restartDialogLayout$$ExternalSyntheticLambda1);
    }

    public void setRestartOnClickListener(@Nullable Consumer<Boolean> consumer) {
        RestartDialogLayout$$ExternalSyntheticLambda0 restartDialogLayout$$ExternalSyntheticLambda0;
        CheckBox checkBox = (CheckBox) findViewById(R.id.letterbox_restart_dialog_checkbox);
        if (consumer == null) {
            restartDialogLayout$$ExternalSyntheticLambda0 = null;
        } else {
            RestartDialogLayout$$ExternalSyntheticLambda0 restartDialogLayout$$ExternalSyntheticLambda02 = new RestartDialogLayout$$ExternalSyntheticLambda0();
            restartDialogLayout$$ExternalSyntheticLambda02.f$0 = consumer;
            restartDialogLayout$$ExternalSyntheticLambda02.f$1 = checkBox;
            VarHandle.storeStoreFence();
            restartDialogLayout$$ExternalSyntheticLambda0 = restartDialogLayout$$ExternalSyntheticLambda02;
        }
        findViewById(R.id.letterbox_restart_dialog_restart_button).setOnClickListener(restartDialogLayout$$ExternalSyntheticLambda0);
    }

    public RestartDialogLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public RestartDialogLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public RestartDialogLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
