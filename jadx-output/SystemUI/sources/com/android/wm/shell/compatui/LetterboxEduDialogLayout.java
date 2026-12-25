package com.android.wm.shell.compatui;

import android.annotation.Nullable;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.android.wm.shell.R;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class LetterboxEduDialogLayout extends ConstraintLayout implements DialogContainerSupplier {
    private Drawable mBackgroundDim;
    private View mDialogContainer;
    private TextView mDialogTitle;

    public LetterboxEduDialogLayout(Context context) {
        this(context, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void lambda$setDismissOnClickListener$1(View view) {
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
        this.mDialogContainer = findViewById(R.id.letterbox_education_dialog_container);
        this.mDialogTitle = (TextView) findViewById(R.id.letterbox_education_dialog_title);
        Drawable drawableMutate = getBackground().mutate();
        this.mBackgroundDim = drawableMutate;
        drawableMutate.setAlpha(0);
    }

    public void setDismissOnClickListener(@Nullable Runnable runnable) {
        LetterboxEduDialogLayout$$ExternalSyntheticLambda0 letterboxEduDialogLayout$$ExternalSyntheticLambda0;
        if (runnable == null) {
            letterboxEduDialogLayout$$ExternalSyntheticLambda0 = null;
        } else {
            letterboxEduDialogLayout$$ExternalSyntheticLambda0 = new LetterboxEduDialogLayout$$ExternalSyntheticLambda0();
            letterboxEduDialogLayout$$ExternalSyntheticLambda0.f$0 = runnable;
            VarHandle.storeStoreFence();
        }
        findViewById(R.id.letterbox_education_dialog_dismiss_button).setOnClickListener(letterboxEduDialogLayout$$ExternalSyntheticLambda0);
        setOnClickListener(letterboxEduDialogLayout$$ExternalSyntheticLambda0);
        this.mDialogContainer.setOnClickListener(runnable != null ? new LetterboxEduDialogLayout$$ExternalSyntheticLambda1() : null);
    }

    public LetterboxEduDialogLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LetterboxEduDialogLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public LetterboxEduDialogLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }
}
