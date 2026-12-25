package androidx.compose.ui.autofill;

import android.view.autofill.AutofillValue;
import androidx.compose.ui.autofill.FillableData;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public abstract class FillableData_androidKt {
    public static final FillableData createFromAutofillValue(FillableData.Companion companion, AutofillValue autofillValue) {
        return new AndroidFillableData(autofillValue);
    }

    public static final FillableData createFromBoolean(FillableData.Companion companion, boolean z) {
        return new AndroidFillableData(AutofillValue.forToggle(z));
    }

    public static final FillableData createFromDateMillis(FillableData.Companion companion, long j) {
        return new AndroidFillableData(AutofillValue.forDate(j));
    }

    public static final FillableData createFromListIndex(FillableData.Companion companion, int i) {
        return new AndroidFillableData(AutofillValue.forList(i));
    }

    public static final FillableData createFromText(FillableData.Companion companion, CharSequence charSequence) {
        return new AndroidFillableData(AutofillValue.forText(charSequence));
    }

    public static final AutofillValue toAutofillValue(FillableData fillableData) {
        AndroidFillableData androidFillableData = fillableData instanceof AndroidFillableData ? (AndroidFillableData) fillableData : null;
        if (androidFillableData != null) {
            return androidFillableData.getAutofillValue$ui();
        }
        return null;
    }
}
