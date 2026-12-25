package com.oplus.systemui.notification.row.menupanel.snoozepanel;

import androidx.compose.animation.ChangeSize$$ExternalSyntheticOutline0;
import androidx.compose.animation.core.MonoSpline$$ExternalSyntheticOutline0;
import androidx.compose.material3.internal.TextFieldImplKt$$ExternalSyntheticOutline0;
import com.android.systemui.biometrics.ui.PromptIconState$$ExternalSyntheticOutline0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final class ButtonTemplate {
    private Runnable action;
    public boolean checked;
    private String clickAction;
    private Function1 doClickAction;
    public int maxLines;
    public boolean nonMarginTop;
    private CharSequence text;
    public int textColor;
    public boolean visible;

    public ButtonTemplate(boolean z, boolean z2, boolean z3, int i, int i2, CharSequence charSequence, String str, Runnable runnable, Function1 function1) {
        this.visible = z;
        this.nonMarginTop = z2;
        this.checked = z3;
        this.maxLines = i;
        this.textColor = i2;
        this.text = charSequence;
        this.clickAction = str;
        this.action = runnable;
        this.doClickAction = function1;
    }

    public final CharSequence component6() {
        return this.text;
    }

    public final String component7() {
        return this.clickAction;
    }

    public final Runnable component8() {
        return this.action;
    }

    public final Function1 component9() {
        return this.doClickAction;
    }

    public final ButtonTemplate copy(boolean z, boolean z2, boolean z3, int i, int i2, CharSequence charSequence, String str, Runnable runnable, Function1 function1) {
        return new ButtonTemplate(z, z2, z3, i, i2, charSequence, str, runnable, function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ButtonTemplate)) {
            return false;
        }
        ButtonTemplate buttonTemplate = (ButtonTemplate) obj;
        return this.visible == buttonTemplate.visible && this.nonMarginTop == buttonTemplate.nonMarginTop && this.checked == buttonTemplate.checked && this.maxLines == buttonTemplate.maxLines && this.textColor == buttonTemplate.textColor && Intrinsics.areEqual(this.text, buttonTemplate.text) && Intrinsics.areEqual(this.clickAction, buttonTemplate.clickAction) && Intrinsics.areEqual(this.action, buttonTemplate.action) && Intrinsics.areEqual(this.doClickAction, buttonTemplate.doClickAction);
    }

    public final Runnable getAction() {
        return this.action;
    }

    public final boolean getChecked() {
        return this.checked;
    }

    public final String getClickAction() {
        return this.clickAction;
    }

    public final Function1 getDoClickAction() {
        return this.doClickAction;
    }

    public final int getMaxLines() {
        return this.maxLines;
    }

    public final boolean getNonMarginTop() {
        return this.nonMarginTop;
    }

    public final CharSequence getText() {
        return this.text;
    }

    public final int getTextColor() {
        return this.textColor;
    }

    public final boolean getVisible() {
        return this.visible;
    }

    public final int hashCode() {
        int iM = MonoSpline$$ExternalSyntheticOutline0.m(this.textColor, MonoSpline$$ExternalSyntheticOutline0.m(this.maxLines, ChangeSize$$ExternalSyntheticOutline0.m(ChangeSize$$ExternalSyntheticOutline0.m(Boolean.hashCode(this.visible) * 31, 31, this.nonMarginTop), 31, this.checked), 31), 31);
        CharSequence charSequence = this.text;
        int iHashCode = (iM + (charSequence == null ? 0 : charSequence.hashCode())) * 31;
        String str = this.clickAction;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Runnable runnable = this.action;
        int iHashCode3 = (iHashCode2 + (runnable == null ? 0 : runnable.hashCode())) * 31;
        Function1 function1 = this.doClickAction;
        return iHashCode3 + (function1 != null ? function1.hashCode() : 0);
    }

    public final void setAction(Runnable runnable) {
        this.action = runnable;
    }

    public final void setChecked(boolean z) {
        this.checked = z;
    }

    public final void setClickAction(String str) {
        this.clickAction = str;
    }

    public final void setDoClickAction(Function1 function1) {
        this.doClickAction = function1;
    }

    public final void setMaxLines(int i) {
        this.maxLines = i;
    }

    public final void setNonMarginTop(boolean z) {
        this.nonMarginTop = z;
    }

    public final void setText(CharSequence charSequence) {
        this.text = charSequence;
    }

    public final void setTextColor(int i) {
        this.textColor = i;
    }

    public final void setVisible(boolean z) {
        this.visible = z;
    }

    public String toString() {
        boolean z = this.visible;
        boolean z2 = this.nonMarginTop;
        boolean z3 = this.checked;
        int i = this.maxLines;
        int i2 = this.textColor;
        CharSequence charSequence = this.text;
        String str = this.clickAction;
        Runnable runnable = this.action;
        Function1 function1 = this.doClickAction;
        StringBuilder sbM = TextFieldImplKt$$ExternalSyntheticOutline0.m("ButtonTemplate(visible=", ", nonMarginTop=", ", checked=", z, z2);
        PromptIconState$$ExternalSyntheticOutline0.m(i, ", maxLines=", ", textColor=", sbM, z3);
        sbM.append(i2);
        sbM.append(", text=");
        sbM.append((Object) charSequence);
        sbM.append(", clickAction=");
        sbM.append(str);
        sbM.append(", action=");
        sbM.append(runnable);
        sbM.append(", doClickAction=");
        sbM.append(function1);
        sbM.append(")");
        return sbM.toString();
    }

    public /* synthetic */ ButtonTemplate() {
        this(true, false, false, 1, -16777216, null, null, null, null);
    }
}
