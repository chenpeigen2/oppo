package com.android.systemui.common.ui.binder;

import android.widget.TextView;
import com.android.systemui.common.shared.model.Text;
import kotlin.LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public final class TextViewBinder {
    public static final TextViewBinder INSTANCE = new TextViewBinder();

    public final void bind(TextView textView, Text text) {
        String text2;
        if (text instanceof Text.Resource) {
            text2 = textView.getContext().getString(((Text.Resource) text).getRes());
        } else {
            if (!(text instanceof Text.Loaded)) {
                LazyKt__LazyJVMKt$$ExternalSyntheticBUOutline0.m();
                return;
            }
            text2 = ((Text.Loaded) text).getText();
        }
        textView.setText(text2);
    }
}
