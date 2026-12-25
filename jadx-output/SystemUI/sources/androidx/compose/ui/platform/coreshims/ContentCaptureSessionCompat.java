package androidx.compose.ui.platform.coreshims;

import android.view.View;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.view.contentcapture.ContentCaptureSession;
import androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper;
import java.lang.invoke.VarHandle;
import java.util.List;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public final class ContentCaptureSessionCompat implements ContentCaptureSessionWrapper {
    public View mView;
    public Object mWrappedObj;

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final AutofillId newAutofillId(long j) {
        return ((ContentCaptureSession) this.mWrappedObj).newAutofillId((AutofillId) ViewCompatShims.getAutofillId(this.mView).mWrappedObj, j);
    }

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final ViewStructureCompat newVirtualViewStructure(AutofillId autofillId, long j) {
        ViewStructure viewStructureNewVirtualViewStructure = ((ContentCaptureSession) this.mWrappedObj).newVirtualViewStructure(autofillId, j);
        ViewStructureCompat viewStructureCompat = new ViewStructureCompat();
        viewStructureCompat.mWrappedObj = viewStructureNewVirtualViewStructure;
        VarHandle.storeStoreFence();
        return viewStructureCompat;
    }

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final void notifyViewAppeared(ViewStructure viewStructure) {
        ((ContentCaptureSession) this.mWrappedObj).notifyViewAppeared(viewStructure);
    }

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final void notifyViewDisappeared(AutofillId autofillId) {
        ((ContentCaptureSession) this.mWrappedObj).notifyViewDisappeared(autofillId);
    }

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final void notifyViewTextChanged(AutofillId autofillId, CharSequence charSequence) {
        ((ContentCaptureSession) this.mWrappedObj).notifyViewTextChanged(autofillId, charSequence);
    }

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final void notifyViewsAppeared(List list) {
        ((ContentCaptureSession) this.mWrappedObj).notifyViewsAppeared(list);
    }

    @Override // androidx.compose.ui.contentcapture.ContentCaptureSessionWrapper
    public final void notifyViewsDisappeared(long[] jArr) {
        ((ContentCaptureSession) this.mWrappedObj).notifyViewsDisappeared((AutofillId) ViewCompatShims.getAutofillId(this.mView).mWrappedObj, jArr);
    }
}
