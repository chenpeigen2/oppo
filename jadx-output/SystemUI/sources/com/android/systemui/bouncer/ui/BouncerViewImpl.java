package com.android.systemui.bouncer.ui;

import java.lang.ref.WeakReference;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes2.dex */
public final class BouncerViewImpl implements BouncerView {
    private WeakReference<BouncerViewDelegate> _delegate = new WeakReference<>(null);

    @Override // com.android.systemui.bouncer.ui.BouncerView
    public BouncerViewDelegate getDelegate() {
        return this._delegate.get();
    }

    @Override // com.android.systemui.bouncer.ui.BouncerView
    public void setDelegate(BouncerViewDelegate bouncerViewDelegate) {
        this._delegate = new WeakReference<>(bouncerViewDelegate);
    }
}
