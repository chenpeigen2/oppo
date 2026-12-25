package com.android.wm.shell.compatui;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.android.wm.shell.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes7.dex */
class LetterboxEduDialogActionLayout extends FrameLayout {
    public LetterboxEduDialogActionLayout(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, R.styleable.LetterboxEduDialogActionLayout, i, i2);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(R.styleable.LetterboxEduDialogActionLayout_icon, 0);
        String string = typedArrayObtainStyledAttributes.getString(R.styleable.LetterboxEduDialogActionLayout_text);
        typedArrayObtainStyledAttributes.recycle();
        View viewInflate = FrameLayout.inflate(getContext(), R.layout.letterbox_education_dialog_action_layout, this);
        ((ImageView) viewInflate.findViewById(R.id.letterbox_education_dialog_action_icon)).setImageResource(resourceId);
        ((TextView) viewInflate.findViewById(R.id.letterbox_education_dialog_action_text)).setText(string);
    }

    public LetterboxEduDialogActionLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public LetterboxEduDialogActionLayout(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public LetterboxEduDialogActionLayout(Context context) {
        this(context, null);
    }
}
