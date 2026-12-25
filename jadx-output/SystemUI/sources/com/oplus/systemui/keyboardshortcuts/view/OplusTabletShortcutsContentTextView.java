package com.oplus.systemui.keyboardshortcuts.view;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.android.systemui.R;
import com.coui.appcompat.contextutil.COUIContextUtil;
import com.oplus.systemui.keyboardshortcuts.view.OplusTabletShortcutsContentTextView;
import kotlin.text.StringsKt__StringsKt;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class OplusTabletShortcutsContentTextView extends TextView {
    public static final Companion Companion = new Companion();
    private static final String OPLUS_WIN_ICON_PLACE_HOLDER = "*";

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public interface ClickListener {
    }

    /* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
    public final class Companion {
    }

    public OplusTabletShortcutsContentTextView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // android.view.View
    public final void onFinishInflate() {
        super.onFinishInflate();
        SpannableString spannableString = new SpannableString(getResources().getString(R.string.combination_key_to_view_keyboardshortcuts));
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        spannableStringBuilder.append((CharSequence) spannableString);
        new ClickableSpan() { // from class: com.oplus.systemui.keyboardshortcuts.view.OplusTabletShortcutsContentTextView$onFinishInflate$clickableSpan$1
            @Override // android.text.style.ClickableSpan
            public final void onClick(View view) {
                OplusTabletShortcutsContentTextView.Companion companion = OplusTabletShortcutsContentTextView.Companion;
                throw null;
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public final void updateDrawState(TextPaint textPaint) {
                super.updateDrawState(textPaint);
                textPaint.setColor(COUIContextUtil.getAttrColor(this.this$0.getContext(), R.attr.couiColorPrimary));
                textPaint.setUnderlineText(false);
            }
        };
        OplusTabletCenterImageSpan oplusTabletCenterImageSpan = new OplusTabletCenterImageSpan(getContext(), R.drawable.oplus_ic_win_icon);
        int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) getResources().getString(R.string.combination_key_to_view_keyboardshortcuts), OPLUS_WIN_ICON_PLACE_HOLDER, 0, false, 6);
        spannableStringBuilder.setSpan(oplusTabletCenterImageSpan, iIndexOf$default, iIndexOf$default + 1, 34);
        setText(spannableStringBuilder);
        setMovementMethod(LinkMovementMethod.getInstance());
    }

    public final void setOnClickListener(ClickListener clickListener) {
    }
}
