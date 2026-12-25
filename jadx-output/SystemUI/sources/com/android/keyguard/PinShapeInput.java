package com.android.keyguard;

import android.view.View;

/* compiled from: go/retraceme 4af3db2ea527bcd03674ba62c989b6c4123fb8f2965fef6009c964f7d8ada396 */
/* loaded from: classes5.dex */
public interface PinShapeInput {
    void append();

    void delete();

    View getView();

    void reset();

    void setDrawColor(int i);
}
