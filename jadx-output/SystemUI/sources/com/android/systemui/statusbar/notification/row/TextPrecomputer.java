package com.android.systemui.statusbar.notification.row;

import android.text.PrecomputedText;
import android.text.Spannable;
import android.util.Log;
import android.widget.TextView;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public interface TextPrecomputer {

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    /* renamed from: com.android.systemui.statusbar.notification.row.TextPrecomputer$precompute$1, reason: invalid class name */
    public final class AnonymousClass1 implements Runnable {
        public /* synthetic */ boolean $logException;
        public /* synthetic */ Spannable $precomputedText;
        public /* synthetic */ CharSequence $text;
        public /* synthetic */ TextView $textView;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                this.$textView.setText(this.$precomputedText);
            } catch (IllegalArgumentException e) {
                if (this.$logException) {
                    Log.wtf("TextPrecomputer", "PrecomputedText setText failed for TextView:" + this.$textView, e);
                }
                this.$textView.setText(this.$text);
            }
        }
    }

    default Runnable precompute(TextView textView, CharSequence charSequence, boolean z) {
        PrecomputedText precomputedTextCreate = charSequence != null ? PrecomputedText.create(charSequence, textView.getTextMetricsParams()) : null;
        AnonymousClass1 anonymousClass1 = new AnonymousClass1();
        anonymousClass1.$textView = textView;
        anonymousClass1.$precomputedText = precomputedTextCreate;
        anonymousClass1.$logException = z;
        anonymousClass1.$text = charSequence;
        VarHandle.storeStoreFence();
        return anonymousClass1;
    }
}
