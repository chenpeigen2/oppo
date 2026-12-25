package com.oplus.splitscreen.observer;

import com.android.settingslib.bluetooth.BluetoothUtils$$ExternalSyntheticOutline0;
import com.android.wm.shell.splitscreen.DividerOrientation;
import java.util.function.Consumer;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes8.dex */
public final /* synthetic */ class DisplayFoldObserver$$ExternalSyntheticLambda0 implements Consumer {
    public /* synthetic */ DisplayFoldObserver f$0;

    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        DisplayFoldObserver displayFoldObserver = this.f$0;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        BluetoothUtils$$ExternalSyntheticOutline0.m("onFoldedStateChanged mDisplayFolded:", "DisplayFoldObserver", zBooleanValue);
        displayFoldObserver.mDisplayFolded = zBooleanValue;
        DividerOrientation.reset();
    }
}
