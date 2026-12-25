package com.android.systemui.statusbar.notification.row;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.widget.TextView;
import com.android.internal.widget.ImageFloatingTextView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public final class PrecomputedImageFloatingTextView extends ImageFloatingTextView implements TextPrecomputer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.PrecomputedImageFloatingTextView$showAsSummarizationAsync$1, reason: invalid class name */
    /* loaded from: classes6.dex */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $showAsSummarization;
        public /* synthetic */ PrecomputedImageFloatingTextView this$0;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.$showAsSummarization) {
                this.this$0.setSingleLine(false);
                this.this$0.setMaxLines(3);
                this.this$0.setTypeface(Typeface.create("variable-body-medium", 2));
            }
        }
    }

    public /* synthetic */ PrecomputedImageFloatingTextView(Context context, AttributeSet attributeSet, int i, int i2) {
        this(context, (i & 2) != 0 ? null : attributeSet, 0);
    }

    @Override // com.android.systemui.statusbar.notification.row.TextPrecomputer
    public /* bridge */ /* synthetic */ Runnable precompute(TextView textView, CharSequence charSequence, boolean z) {
        return super.precompute(textView, charSequence, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Runnable setTextAsync(CharSequence charSequence) {
        return precompute(this, charSequence, true);
    }

    public final Runnable showAsSummarizationAsync(boolean z) {
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$showAsSummarization = z;
        anonymousClass1.this$0 = this;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }

    public PrecomputedImageFloatingTextView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4, 0);
    }

    public PrecomputedImageFloatingTextView(Context context) {
        this(context, null, 6, 0);
    }

    public PrecomputedImageFloatingTextView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
