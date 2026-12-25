package androidx.compose.ui.platform.coreshims;

import android.os.Bundle;
import android.view.ViewStructure;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ViewStructureCompat {
    public Object mWrappedObj;

    public Bundle getExtras() {
        return ((ViewStructure) this.mWrappedObj).getExtras();
    }

    public void setClassName(String str) {
        ((ViewStructure) this.mWrappedObj).setClassName(str);
    }

    public void setContentDescription(CharSequence charSequence) {
        ((ViewStructure) this.mWrappedObj).setContentDescription(charSequence);
    }

    public void setText(CharSequence charSequence) {
        ((ViewStructure) this.mWrappedObj).setText(charSequence);
    }
}
