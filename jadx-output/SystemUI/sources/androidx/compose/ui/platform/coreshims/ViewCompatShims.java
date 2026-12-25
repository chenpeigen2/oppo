package androidx.compose.ui.platform.coreshims;

import android.view.View;
import android.view.autofill.AutofillId;
import java.lang.invoke.VarHandle;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes.dex */
public abstract class ViewCompatShims {
    public static AutofillIdCompat getAutofillId(View view) {
        AutofillId autofillId = view.getAutofillId();
        AutofillIdCompat autofillIdCompat = new AutofillIdCompat();
        autofillIdCompat.mWrappedObj = autofillId;
        VarHandle.storeStoreFence();
        return autofillIdCompat;
    }
}
