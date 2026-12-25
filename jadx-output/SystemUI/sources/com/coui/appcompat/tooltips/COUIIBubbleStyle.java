package com.coui.appcompat.tooltips;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.coui.appcompat.tooltips.COUIToolTips;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public interface COUIIBubbleStyle {
    void dismissWindow();

    TextView getContentView();

    int[] getDefStyleParams();

    default ImageView getDismissIv() {
        return null;
    }

    int getLayoutId();

    int getMaxWidth();

    int getRealWidth(int i, ViewGroup viewGroup);

    void initBubbleStyle(ViewGroup viewGroup);

    void setContentText(CharSequence charSequence);

    void setContentTextColor(ColorStateList colorStateList);

    default void setContentTextRes(int i) {
    }

    void setContentView(View view);

    default void setDismissTextRes(int i) {
    }

    default void setTitleRes(int i) {
    }

    void setToolTipsAction(COUIToolTips.AnonymousClass5 anonymousClass5, Context context, int i);

    void sizeBubbleStyle(int i, ViewGroup viewGroup);
}
