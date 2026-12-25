package com.android.systemui.complication;

import androidx.lifecycle.ViewModel;
import com.android.systemui.complication.Complication;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes6.dex */
public class ComplicationViewModel extends ViewModel {
    public final Complication mComplication;
    public final ComplicationId mId;

    public ComplicationViewModel(Complication complication, ComplicationId complicationId, Complication.Host host) {
        this.mComplication = complication;
        this.mId = complicationId;
    }

    public Complication getComplication() {
        return this.mComplication;
    }

    public ComplicationId getId() {
        return this.mId;
    }

    public final String toString() {
        return this.mId + "=" + this.mComplication.toString();
    }
}
