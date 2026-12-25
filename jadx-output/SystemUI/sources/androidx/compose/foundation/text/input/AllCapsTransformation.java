package androidx.compose.foundation.text.input;

import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.internal.ChangeTracker;
import androidx.compose.ui.semantics.SemanticsPropertyReceiver;
import androidx.compose.ui.text.StringKt;
import androidx.compose.ui.text.TextRange;
import androidx.compose.ui.text.TextRangeKt;
import androidx.compose.ui.text.input.KeyboardCapitalization;
import androidx.compose.ui.text.intl.Locale;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class AllCapsTransformation implements InputTransformation {
    private final KeyboardOptions keyboardOptions = new KeyboardOptions(KeyboardCapitalization.Companion.m4332getCharactersIUNYP9k(), 0, 0, 126);
    private final Locale locale;

    public AllCapsTransformation(Locale locale) {
        this.locale = locale;
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public /* bridge */ /* synthetic */ void applySemantics(SemanticsPropertyReceiver semanticsPropertyReceiver) {
        super.applySemantics(semanticsPropertyReceiver);
    }

    public final AllCapsTransformation copy(Locale locale) {
        return new AllCapsTransformation(locale);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof AllCapsTransformation) && Intrinsics.areEqual(this.locale, ((AllCapsTransformation) obj).locale);
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public KeyboardOptions getKeyboardOptions() {
        return this.keyboardOptions;
    }

    public final int hashCode() {
        return this.locale.hashCode();
    }

    public String toString() {
        return "InputTransformation.allCaps(locale=" + this.locale + ')';
    }

    @Override // androidx.compose.foundation.text.input.InputTransformation
    public void transformInput(TextFieldBuffer textFieldBuffer) {
        TextFieldBuffer.ChangeList changes = textFieldBuffer.getChanges();
        for (int i = 0; i < changes.getChangeCount(); i++) {
            ChangeTracker changeTracker = (ChangeTracker) changes;
            long jM827getRangejx7JFs = changeTracker.m827getRangejx7JFs(i);
            changeTracker.m826getOriginalRangejx7JFs(i);
            if (!TextRange.m4215getCollapsedimpl(jM827getRangejx7JFs)) {
                textFieldBuffer.replace(TextRange.m4218getMinimpl(jM827getRangejx7JFs), TextRange.m4217getMaximpl(jM827getRangejx7JFs), StringKt.toUpperCase(TextRangeKt.m4223substringFDrldGo(textFieldBuffer.asCharSequence(), jM827getRangejx7JFs), this.locale));
            }
        }
    }
}
