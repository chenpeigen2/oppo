package com.android.systemui.accessibility.fontscaling;

import android.widget.Button;
import android.widget.TextView;
import com.android.systemui.R;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes4.dex */
public final class FontScalingDialogDelegate$changeFontSize$1 implements Runnable {
    public final /* synthetic */ int $r8$classId;
    public /* synthetic */ FontScalingDialogDelegate this$0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$r8$classId) {
            case 0:
                this.this$0.updateSecureSettingsIfNeeded();
                break;
            case 1:
                TextView textView = this.this$0.title;
                if (textView == null) {
                    textView = null;
                }
                textView.setTextAppearance(R.style.TextAppearance_Dialog_Title);
                Button button = this.this$0.doneButton;
                if (button == null) {
                    button = null;
                }
                button.setTextAppearance(R.style.Widget_Dialog_Button);
                Button button2 = this.this$0.doneButton;
                (button2 != null ? button2 : null).setEnabled(true);
                break;
            case 2:
                Button button3 = this.this$0.doneButton;
                (button3 != null ? button3 : null).setEnabled(true);
                break;
            default:
                this.this$0.updateFontScale();
                break;
        }
    }
}
