package com.android.systemui.statusbar.notification.stack;

import android.content.Context;
import android.content.res.ColorStateList;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public class SectionHeaderViewEx {
    public void bindContents(TextView textView, ImageView imageView) {
    }

    public void checkIfNeedUpdateSectionHeaderBlurRadius(View view, float f) {
    }

    public void onAttachedToWindow() {
    }

    public void onDetachedFromWindow() {
    }

    public void setForegroundColor(TextView textView, ImageView imageView, int i, Context context) {
        textView.setTextColor(i);
        imageView.setImageTintList(ColorStateList.valueOf(i));
    }

    public void updateSectionHeaderColor() {
    }
}
